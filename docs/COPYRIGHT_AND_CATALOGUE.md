# Book catalogue, copyright engine, and reading by country

Almonium makes graded and translated editions in Ukraine, hosts them on a
server in Germany, and markets them first to German readers. Making an
edition is an adaptation, so a work may be prepared only if it is free in
**both** Ukraine and Germany. Whether a reader may open a published edition
then depends on the reader's country as well.

Three pieces implement this:

| Piece | Package | What it does |
| --- | --- | --- |
| Catalogue | `learning.catalog` | Every notable book (about 386,000 works), metadata only, imported from Wikidata and Project Gutenberg. Search lands on it. |
| Copyright engine | `learning.rights.engine` | Works out, per country and year, whether a work is free, protected, or unknown, from its publication year and its authors' lives. |
| Reading rights | `learning.rights.service` | Which countries each shelf work is hidden in; the reader's country from their IP address; the publish-time check; /ops takedowns and the report button. |

## One published library

Production imports the catalogue and receives Studio publications and
withdrawals. Its edition and catalogue UUIDs are also the ones returned by
staging. Staging serves its own API and joins its local records to those
rows through read-only PostgreSQL foreign tables. These expose editions,
catalogue works and titles, series, text sources and their checks, aliases,
author profiles, pitches, subjects and the published country blocks. Only
production runs the writers and accepts edits to shared data. Each slot
loads the blocks at startup and refreshes them every minute. Reports,
staff identities, override reasons and user records stay in their own DB.

Studio sends the lowest reviewed adaptation level for the whole work in
`adaptsTo`. Publishing any edition sets or clears that field across the
work's active editions, including translations. Each edition keeps its own
`cefrLevel`. A passing chapter probe alone never sets a floor.

For fuzzy search, staging signs a POST to the production backend at
`/internal/books/catalog/titles` with just the folded title and result
limit. The trigram operator otherwise brings the entire title index across
the connection. Production returns ranked rows. Staging logs demand, folds
series and applies local member and country information. A failed ranking
request returns 503 and records no false miss.

The staging-only `20261228-shared-library` migration clears disposable
references to the old IDs and removes their foreign keys. PostgreSQL cannot
enforce a local foreign key to a foreign table. Withdrawals keep the edition
ID. A staging want cannot keep an unlinked work in a production import.

The [local backend](LOCAL_DEVELOPMENT.md#the-library) reads published
metadata and guides with a dedicated read-only API key. It keeps a local
cache so progress and favourites join to the same UUIDs without a database
connection across the internet. A signed search sends the folded title
and limit. The desktop records its own demand and applies country checks
locally. The published shelf and related series are cached together.
The rest of the catalogue is fetched on demand. Tests own their fixtures.

## The catalogue

`CatalogImportService` builds the catalogue in one transaction:

1. **Wikidata, through QLever** (`app.catalog.sparql-url`). A work is any item
   that is an instance of literary work, novel, novella, short story, poem,
   play, poetry or story collection, fairy tale, epic poem, book or written
   work, and that has at least one Wikipedia article. Since 26 December 2026
   also the four kinds Wikidata files many classics under instead: dramatic
   work (Q116476516, The Cherry Orchard), short novel (Q12799318, the
   повість: Кайдашева сім'я, Захар Беркут), literary cycle (Q867335, The
   Tales of Belkin) and narrative poetry (Q474090, Kotliarevsky's Eneida).
   A work given several languages (War and Peace: Russian and French) is in
   its author's native one when that is among them. Flat SPARQL
   queries: works (sitelink count as popularity, language, earliest
   publication year, else inception year, else a play's first performance,
   P1191), work→author pairs, authors (name, birth,
   death, "mort pour la France" as award Q3324507), titles in the product
   languages plus `mul` plus the work's own language, and Gutenberg ids
   (P2034). The whole fetch takes about 35 seconds.
2. **Project Gutenberg's catalogue file** (`pg_catalog.csv`). Each text is
   matched to a Wikidata work by Gutenberg id, else by exact title (any
   language) plus every author surname. A match fills a death year Wikidata
   lacks. Texts nothing matches become their own works (one per title and first
   author), with popularity 0.

### A year the studio found, and an import without a browser (26 December 2026)

Wikidata gives no year for 232,673 of the 370,754 works (63%), and a work
without one cannot go to the shelf (`FactoryService.shelve`, `LiveBookService`).
The year is not guessed for the whole catalogue. The studio asks two models
for it only for a book it is bringing in, and tells the catalogue:
`POST /internal/books/catalog/years`, signed like a publication, body
`{catalogWorkId, publicationYear}`, answer `{publicationYear, taken}`
(`CatalogYears`).

- The catalogue's own year wins: a work that has one answers it with
  `taken: false` and nothing changes.
- The year must fit the authors' lives, or the call answers 409 with the
  reason: not before the first-born author was 10 (`YOUNGEST_AUTHOR`), not
  more than 50 years after the last death (`LONGEST_AFTER_DEATH`), not in the
  future. A year outside them is usually another edition, a translation or a
  film.
- It is kept in `catalog_work.found_publication_year` as well as in
  `publication_year`. An import rewrites `publication_year`; while Wikidata
  still has none it puts the found year back, and once Wikidata has one, that
  wins. The work's production status is worked out again at once.

`POST /internal/books/catalog/import` (empty JSON body, signed the same way)
starts a catalogue import, as the /ops button does, and
`POST /internal/books/catalog/import/last` answers how the last one went. The
studio's `catalogue_import` command calls them, so an import can be started
from a shell on the studio's server with no operator session.

QLever quirk: comparing `wikibase:sitelinks` directly drops every row;
`BIND(?links + 0 AS ?n) FILTER(?n > 0)` works.

Rows keep their id across imports (matched by Wikidata id, or by Gutenberg id
for Gutenberg-only works). `work_slug` links a catalogue work to the shelf and
is never overwritten by an import, only filled. Works an import no longer
produces are deleted unless linked.

`catalog_title` holds every title, every author name, and one "title + author"
row per work, folded (`TitleFolding`: lower case, no accents or apostrophes,
punctuation as spaces) and indexed with `pg_trgm`. Search (`GET
/public/catalog/search?q=`) ranks an ops alias first, then an exact match on a
work's own title or original title, then quarter-point bands of word
similarity, the better-known work first within a band. An exact title wins only
while no work containing the whole query is ten times better known
(`CatalogStore.EXACT_TITLE_POPULARITY_FACTOR`), so an undated "Frankenstein"
yields to Shelley's novel; demoted, it ranks with the titles that contain the
query, as does an exact match on any other label. Queries take 10–60 ms on the
full catalogue, a one-word query like "it" about 180 ms.

Works carry the series Wikidata files them in ("part of the series", P179),
with their place in it (the P1545 qualifier, as written: "1", "0.5"). A work in
several series keeps one: one that gives it a place first, then the smallest.
Series names come from the English label, else the language-neutral `mul`
label (where Harry Potter's lives), else any. When two or more hits of a search
belong to one series of at most 30 works
(`CatalogSearchService.MAX_FOLDED_SERIES`), the whole series takes the place of
its best hit in reading order (numeric places first, then year), and each of
those hits carries `series: {id, title, position, size}`; the clients fold such
a run into one entry. Larger "series" (350 Doctor Who books, the 62-work
Sherlock Holmes canon) are not folded.

The import runs on the first start against an empty catalogue, on the 2nd of
every month at 04:30 UTC, and on demand from `POST /ops/catalog/import`. The
production status of every work is recounted nightly, since it only changes as
the year turns.

## The copyright engine

`CountryTerms` holds each country's term as of 2026. Most of the world,
including Ukraine, Germany, and the rest of the EU, is life plus 70, which is
also the default for any unlisted country. Special cases:

| Country | Rule |
| --- | --- |
| United States (and territories) | Published before 1978: 95 years from publication (renewal lapses ignored). Otherwise life + 70. |
| France (and overseas departments) | Life + 70. For an author declared "mort pour la France": the old life + 50, plus 30, plus the war extensions for works published by 1947 (8 years 120 days) and by 1920 (6 years 152 days), rounded up to year ends, when longer. |
| Spain | Authors who died in 1987 or before: life + 80. |
| Ukraine | Life + 70, counted from rehabilitation for a repressed author rehabilitated after death. |
| Russia | Life + 70; + 4 for authors who died in 1941 or later (wartime work); from rehabilitation where it applies. Works whose old life + 50 (+ 4) had run out by 1993 stay free. |
| Canada, New Zealand | Life + 50 for authors who died in 1971 or before, otherwise life + 70. |
| Japan | Life + 50 for authors who died in 1957 or before (the 1967 cutoff pulled back for the wartime extension on Allied works), otherwise life + 70. |
| South Korea | Life + 50 for authors who died in 1962 or before, otherwise life + 70. |
| Life + 50 | BY, CN, EG, HK, IR, KE, MO, MY, NP, PH, PK, SA, TH, TW, VN, ZA |
| Life + 60 | BD, IN, VE |
| Life + 75 / 80 / 95 / 99 / 100 | GT, HN, VC, WS / CO, GQ / JM / CI / MX |

**The table errs long where a country is uncertain.** A term guessed too long
only hides a book; one guessed too short publishes one. On 2026-10-06 it was
checked against Wikipedia's "List of copyright duration by country": no
country there has a longer life-based term than the table, and about 80 have
a shorter one (life + 50), which the table deliberately leaves at 70. It is
not a legal review: have a lawyer confirm the rules for Ukraine, Germany and
the main markets before relying on it.

Missing facts widen the answer instead of guessing. An author with no recorded
death is assumed to have died between the publication and 110 years after
their birth (taken as ten years before the publication when the birth is not
recorded either). A work is free only if it is free for every death in that
window, protected only if protected for every one, and unknown otherwise.
Unknown is never shown as "under copyright" and never blocks: /ops fixes the
facts or decides.

**Repressed authors.** Ukraine and Russia count the term of an author who was
executed or died in the purges and rehabilitated after death from the
rehabilitation, not the death: Valerian Pidmohylny (shot 1937, rehabilitated
1956) is protected in Ukraine until the end of 2026, though free in Germany
since 2008. Wikidata records no rehabilitation dates, so the import marks as
`repressed` every author of a Soviet citizenship (USSR, Ukrainian SSR, Russian
SFSR) whose manner of death is capital punishment, homicide or "unnatural
death" and who died in 1930–1953. For such an author with no recorded
rehabilitation year, the engine lets the rehabilitation be any year up to
1991, so their works come out unknown, not free, in Ukraine and Russia:
production goes ahead (unknown passes) but the processor records why, and
/ops can allow or block the work country by country. Other countries are
unaffected.

Since 2026-12-26 the years that are known are a table in this repository,
`src/main/resources/catalog/rehabilitations.tsv` (`Rehabilitations`): an
author's Wikidata id and the year. The import gives the year to every work of
that author, so the engine answers exactly: Pidmohylny's Місто is protected
in Ukraine to the end of 2026 and free on 1 January 2027, where without the
year it stayed unknown until 2062. A year too early would publish a book
before it is free, so a line is added only from a source that states the
year; the table holds Pidmohylny alone so far. It takes effect at the next
catalogue import.

Known gaps, handled by /ops overrides rather than by the table: human
translators' own rights (the catalogue models works, not editions), exact
rehabilitation dates, posthumous first-publication rights (Germany §71,
Ukraine's 70 years from a publication within 30 years of the death), and the
EU rule of the shorter term.

## Reading by country

`work_rights_block` lists the countries each shelf work is hidden in (`*` for
everywhere), recomputed by `WorkRightsService` whenever its inputs change:
after every catalogue import, on every publication, on every /ops override,
and nightly. Each application slot keeps an in-memory copy reloaded every
minute, so a takedown reaches every reader within a minute.

A work is hidden:

- **everywhere** when it is protected in a production country (Ukraine or
  Germany) and no override allows it there;
- **in a country** when the engine says it is protected there;
- as /ops overrides say, which always win.

The facts for a shelf work come from the catalogue work linked to its
`work_slug`. An unlinked work is judged by its own edition's publication year
and author name only, which still settles the US rule.

The reader's country comes from their IP address (`ReaderLocation`), looked up
in DB-IP's free IP-to-Country Lite database (`GeoIpCountries`), which is
downloaded at startup and monthly (about 8 MB, held in memory). Traefik is the
only way in and the application trusts its forwarded headers
(`server.forward-headers-strategy: framework`), so `getRemoteAddr()` is the
reader's address. An address that cannot be placed counts as
`app.rights.unknown-country` (Germany). DB-IP's licence (CC BY 4.0) requires
crediting DB-IP on the site; the frontend footer does.

Lists (the shelf, the public catalogue of editions) silently leave out what the
reader's country may not read. Opening one directly answers **451 Unavailable
For Legal Reasons**. Catalogue search marks such a work `NOT_IN_YOUR_COUNTRY`.
The sitemap leaves out only works hidden everywhere.

After a publication, republication, or withdrawal commits, the serving
backend slot refreshes its sitemap on the next request or scheduled tick.
The Studio exposes chapters after the publication call returns. The backend
retries missing chapters every five minutes and uses the last known chapter
sequences during a Studio outage. Each slot also rebuilds hourly to pick up
other changes. The public sitemap response requires HTTP caches to revalidate
before serving it again.

**The backend keeps its own copy of every page a reader opens**
(`book_text_copy`, 24 December 2026), so a book opens at once, and also when
Studio is slow or away. The copy never decides who may read: withdrawal,
country and pairing by work are checked first, from the backend's own tables.
A publication refreshes the copies of that edition and of every parallel page it
is on; a withdrawal deletes them. A page last checked more than five minutes ago
is served as it stands and checked behind the reader, one book at a time. In
production `BookTextCopyTask` also fills in books nobody has opened yet and checks
each one daily. The browser may keep a page but must ask before using it
(`ETag`, `no-cache`), so an unchanged book answers 304 without a body and a
withdrawn one stops opening. The rows hold nothing original: delete them freely.

**Studio may tell the backend to keep the page it holds** (26 December 2026). A
published level is corrected in place, and until that day every rewritten
paragraph reached readers as it was written, before the meaning check had read
it. A refresh of a page the backend already holds now asks with `kept=1`
(`PublishedBookContentService.newerTextFor`, `newerParallelTextFor`). Studio
answers 304 while the level's rewritten paragraphs are unread by its check or a
serious finding is open (studio `publishing/gate.py`, `text_held`), and
`BookTextCopies` keeps the stored page and notes that it asked. A page the
backend does not hold yet is asked for without `kept` and is always given the
text as it stands, because nothing older exists. Deleting a held level's row
therefore lets its newest wording through.

## Searching the shelf

The public and learner shelves include `otherTitles` from published editions of
each readable work. Searching any of these names keeps the reader in the
selected language. Clients filter by `editionType` before grouping editions by
work. Both machine and human translations appear under Translations. An
adaptation has a source too, so the source link alone cannot classify it.

`GET /books/language/{language}` includes translations by default. Setting
`includeTranslations=false` removes both kinds from available books,
favourites and reading progress in that response. It leaves stored progress
alone. Parallel text requires another language of the same work, including
sibling translations. The learner shelf checks the reader's fluent languages.
The public shelf accepts any other language. Studio lists published pairs with
shared paragraph groups or explicit block alignments in
`GET /public/editions/aligned-editions/`. Each backend slot caches that index
for a minute and keeps the last successful result during an outage. Each
language variant's `aligned` flag is relative to the edition being opened.
Unaligned translations still count as published and can be read on their own.
Studio checks the selected pair again when the reader opens parallel text.

## Publishing

`ProductionGate` refuses a publication whose work is protected in Ukraine or
Germany: the internal publication endpoint answers 409 with the reason
("Under copyright in UA and DE until the end of 2046 (by the catalogue's
dates)."). The studio can ask the same question before it spends
anything: `POST /internal/books/publications/rights-check`, signed like
publications, body `{workSlug, title, author, publicationYear}`, answer
`{status, freeFrom, countries, catalogWorkId, catalogTitle, catalogAuthor,
explanation}`. Unknown passes.

## Edition language varieties (planned)

Studio records the confirmed variety on each edition using an optional language
tag from the [variety catalogue](VARIETY_AND_TTS.md). The label describes the
text the learner reads, including any spelling choices made by a publisher,
translator, or adapter. For example, the 1925 New York edition of *The Great
Gatsby* uses *cream color*, while the Gutenberg text Studio imported uses
*cream colour* in the same passage.
[1925 edition](https://en.wikisource.org/wiki/Page%3AThe_Great_Gatsby_-_Fitzgerald_-_1925.djvu/64)
· [Gutenberg text](https://www.gutenberg.org/files/64317/64317-h/64317-h.htm)

- **Source-text QA.** Extend the existing offline scan to collect spelling and
  vocabulary evidence from the edition's normalized text. Start with English
  and Portuguese rules. Show examples linked to chapters so an editor can tell
  whether the evidence comes from narration, dialogue, quotations, or a single
  part of the book. Report a suggested variety, mixed usage, or insufficient
  evidence. An editor confirms the label. Editions can publish with a blank
  variety. The scan adds zero AI calls.
- **New adaptations and translations.** Pass the intended variety into the
  existing writing prompt when one has been chosen. If review feedback on
  inconsistent usage is added, extend the existing review prompt and response
  schema to return examples in the same call. Keep the intended variety and
  the observed evidence available for editorial review.
- **Catalogue backfill.** Scan existing normalized editions in place, confirm
  the clearest English and Portuguese candidates, and publish the confirmed
  metadata through the existing Studio publication flow. Keep edition slugs
  and IDs stable. Leave mixed or uncertain editions blank. The backfill
  requires zero AI calls and uses the existing text. The December 2026
  inventory had 158 published English editions. The initial spelling screen
  found 114 UK-leaning, 15 US-leaning, and 29 mixed or sparse editions. Those
  counts describe spelling evidence and are provisional.
- **Read.** Show confirmed labels and prefer the learner's variety when
  several editions of the same work fit the current filters. Keep an edition
  the learner has already started as the default when it still fits. Once
  there is enough labelled content to make filtering useful, add an explicit
  variety filter that shows options present on the shelf. Default to **All
  varieties**, which includes editions without a label. Selecting a variety
  shows editions confirmed for that variety.

Carry the optional tag through Studio promotion and publication and the
backend's edition responses. Make the contract additive so old and new
deployments can exchange editions during rollout. The backfill is an editorial
metadata update.

## Reports and takedowns

- **Report button:** `POST /public/books/{editionSlug}/rights-reports`, open to
  guests (they must leave an email), five per address per hour. Each report is
  stored and mailed to `app.rights.copyright-address`
  (`copyright@almonium.com`) at once. A report hides nothing by itself.
- **/ops → Rights** (`/ops/rights`): the report queue (dismiss, or act),
  `POST /overrides` with a work slug, `*` or a country, `BLOCK` or `ALLOW`, a
  reason and optionally the report it answers; `DELETE /overrides/{id}` hands
  the country back to the engine; `GET /works` and `/works/{slug}` show the
  facts, the verdict per country and the blocks; `PUT /works/{slug}/catalog`
  links a shelf work to the right catalogue work.

A takedown everywhere is one call, effective within a minute.

## Configuration

All keys have defaults in `application.yaml`; none needs an environment
variable.

| Key | Default |
| --- | --- |
| `app.catalog.scheduled` | `true` (`false` in tests) |
| `app.catalog.sparql-url` | `https://qlever.dev/api/wikidata` |
| `app.catalog.gutenberg-csv-urls` | Gutenberg's `pg_catalog.csv`, tried in order: gutenberg.org, then the PGLAF mirror for when it is down |
| `app.catalog.title-languages` | `en,mul,de,uk,ru,fr,es,it,pl,pt,nl,cs,sv` |
| `app.rights.production-countries` | `UA,DE` |
| `app.rights.unknown-country` | `DE` |
| `app.rights.geoip.enabled` | `true` (`false` in tests) |
| `app.rights.geoip.url-template` | DB-IP Lite, `%s` = `yyyy-MM` |
| `app.rights.copyright-address` | `copyright@almonium.com` |
| `app.rights.reload-interval` | `PT1M` |

## Wanted books

A reader can want any catalogue work that is not under copyright where we make
books, in the language they would read it in (`POST /books/wants
{catalogWorkId, language}`; `DELETE /books/wants/{workId}/{language}` takes it
back, silently). Wanting is free and unmetered: it promises a place in a public
order, nothing else, and editorial still chooses what to prepare. A want for a
new book and a want for a new language of a shelf work are the same record.

`GET /books/wanted[?mine=true]` is the Wanted page: up to two works being
prepared, the queue ranked by distinct readers (ties by the first want), and
what arrived in the last 14 days. Counts are hidden below three readers, so a
lone want never reads as "1 reader". The answer to a want carries the work's
rank, for the "It's 2nd in line" toast. Catalogue search takes `language` and
then says, per hit, how many want it and whether the viewer does.

A published edition settles every standing want of its work in its language
(found through the catalogue link on its work slug), and each wanter hears
once, in the app and by email.

`/ops/demand?days=30` replaces the book-requests tab: the wanted rows (Start
moves a row to "Being prepared" and links to the editorial catalogue
prefilled; Decline drops it), searches whose top hit is under copyright (with
Wikidata's publisher, as research for a licensing conversation), and searches
that found nothing, where "Link to work" (`POST /ops/demand/aliases`) teaches
search that the query means a work. Every search is logged with its top hit;
a guest is told apart by a keyed hash of their address under a key that lives
only as long as the process, and a query the same searcher extended within a
minute counts as still typing.

`book_request` is no longer read or written. It stays in the schema so the
slot still running the previous release keeps working during a rollout; drop
it in a later release. Translation orders (the paid "add a language" flow with
its monthly allowance) are unchanged.

## Public Domain Day and the countdown

`catalog_work.production_free_from` holds the year a work becomes free where we
make books only when the facts pin it to one year (Christie's Styles: 2047),
never a lower bound (Rowling: 2068 at the earliest), so a client may count
down to 1 January of that year. `GET /public/catalog/coming-free[?year=]`
lists literary works that become free on 1 January, next year by default.
After checking the reader's country, the API ranks the candidates by
Wikidata sitelinks, counting them twice for works originally written in
the requested language. Without a language the raw count applies. Ties
go by title, then work ID. The result limit applies after ranking.
This does not change the reader-voted queue.

## Free texts and preparing a wanted work

The import records where each work's text can be fetched, through an API and
legally: Project Gutenberg's books (by id; EPUB 3 from
`gutenberg.org/ebooks/{id}.epub3.images`) and Wikisource pages, both about the
work and about its editions (EPUB from Wikisource's own export tool,
`ws-export.wmcloud.org`). About 225,000 catalogue works have at least one.
Each source keeps its language and, for a translation, its translators' lives
(Gutenberg's catalogue names translators with dates; Wikidata editions carry
translator P655). A source is free only when the work is free where we make
books and its translators are too; a translation whose translators are not
known is unknown, never free. A page in another language than the work's is a
translation; a work with no language recorded takes its author's native one.

Since 2026-10-24 the import also reads two more libraries and attaches their
texts, by folded title and author surname, to the works they are copies of
(never making a work of them, since a library rarely records the author's
dates the engine needs): Standard Ebooks (`STANDARD_EBOOKS`, English, read
from its public listing twelve books a page, referenced by its path) and
Wolne Lektury (`WOLNE_LEKTURY`, Polish prose from its open API, referenced by
slug). The Bibliothèque électronique du Québec and Ebooks libres et gratuits
(`BEQ`, `ELG`) are kinds with addresses but no importer yet.

Since 2026-12-26 it reads ELTeC too (`ELTEC`, the European Literary Text
Collection, github.com/COST-ELTeC; `EltecCatalogSource`): novels of 1840 to
1920, a repository for each language, each novel one TEI file that the studio
fetches as it lies there. The owner asked for it after the Ukrainian and
Russian Wikisource pages came in copied over and cut short. Each collection
publishes one table of its novels (`ELTeC-<collection>_metadata.tsv`); a text
is referenced by its file's address. Only the collections named in
`app.catalog.eltec-collections` are read, `ukr` so far (49 novels); another is
added once the studio has read its files whole. Two things differ from the
other libraries, and hold for any that follows:

- **The author is matched on the years of birth and death** where the library
  gives them, and by surname only otherwise. The table writes "Франко, Іван"
  and the catalogue "Ivan Franko", so no Ukrainian novel matched by surname.
- **A text may be listed under several titles**, the fullest first, and is
  attached once, under the first that names a work. The table's titles carry
  what kind of book it is ("Земля. Оповідання", "Чорна рада, хроніка 1663
  року"), so each is also offered cut at its first sentence, before a bracket
  and at its first comma.

Of the 49 Ukrainian novels about fifteen name a work the catalogue knows with
its author (measured against production's search on 2026-12-26: Чорна рада,
Інститутка, Захар Беркут, Тіні забутих предків, Хіба ревуть воли, Земля,
Перехресні стежки among them); the rest are works Wikidata does not list, or
lists with no author, which the rights engine cannot judge.

Since 2026-12-26 it reads UkrLib too (`UKRLIB`, ukrlib.com.ua, the library of
Ukrainian literature; `UkrlibCatalogSource`). The owner named it after six
school classics came from Ukrainian Wikisource as a title page: Wikisource
holds scans of old printings (Кайдашева сім'я as the Lviv edition of 1879, in
the spelling of its day), UkrLib the text in today's spelling. The site
publishes no list a program can read, so its works are a table in this
repository, `src/main/resources/catalog/ukrlib-school.tsv`: the works of the
site's school-programme pages (classes 5 to 11, read on 2026-12-26), each
with the number the site knows the text by, its title, its author as the site
writes the name and the author's years of birth and death from Wikidata, on
which it is matched. Only authors dead by 1956 are in it (216 texts of 42
authors, and Fata Morgana added by hand); the site also carries living authors, and their texts are left
out. A text is referenced by the site's number: its page is
`/books/printit.php?tid=<number>` and the file the studio fetches is the
site's EPUB, `/books/getfile.php?tid=<number>&type=2`. For Ukrainian the order
is ELTeC, UkrLib, Gutenberg, Wikisource. To add a work, add its line to the
table; it is attached at the next import. The site asks for a link to it
wherever its material is used, which is the source link every book shows;
the EPUB's own metadata carries a notice against reproduction and commercial
use, which the owner knows of (2026-12-26).

Since the same day it reads ilibrary.ru (`ILIBRARY`, Alexei Komarov's library
of Russian classics, kept since 1996; `IlibraryCatalogSource`). The Russian
books taken from Wikisource came cut into scraps (Братья Карамазовы as 259
chapters, 105 of them a few lines), and the owner asked for a better source
in place of mending those pages one by one. The site takes its texts from
academic editions, names the edition, and has each chapter on a page of its
own. The file-sharing libraries the owner also named (flibusta, royallib)
were not taken: they say nothing of where a text comes from, and both forbid
a program to fetch their downloads. The site publishes no list a program can
read, so its works are a table in this repository,
`src/main/resources/catalog/ilibrary.tsv`, read from the site's author pages
on 2026-12-26: the text, its title, its author as the site writes the name
and the author's years from Wikidata, on which it is matched. A text is the
site's number for a work (`96`), or the page of a collection one of its
parts starts on (`1070/p.3`, Тарас Бульба in Миргород); its page and the
address the studio is given are both
`https://ilibrary.ru/text/<text>/index.html`, and the studio fetches the
pages behind it and packs them. The table holds 1,055 texts of 53 Russian
authors dead by 1955: prose, plays and long poems. Short verse (several
thousand poems), the site's translations of foreign authors, and authors
still protected everywhere (Akhmatova) are left out. For Russian the order
is ilibrary.ru, ELTeC, Gutenberg, Wikisource. To add a work, add its line to
the table; it is attached at the next import. The site states no licence;
its footer claims the selection, the design and the programming, not the
texts. Whether a work may be brought in is the engine's to say as for every
source: an author in the table may still be protected in one country
(a work first printed long after its author's death, a term lengthened for
the war years).

A Wikisource page is exported by its whole name since the same day. The
address was cut to its last part, so a work inside a collection
(`Твори_Григорія_Квітки-Основяненка/I/Маруся`) was asked for as `Маруся`,
which on Ukrainian Wikisource is a list of four works of that name.

A work's sources come best first: free before unknown before protected; then a
file the studio found suspect in shape sinks below the rest; then one
edition's text before a page that may only list editions, originals before
translations, the libraries in the order the text's language prefers, and a
file measured sound before one never measured. The order per language is
`app.catalog.source-order` (`en=STANDARD_EBOOKS,ELTEC,GUTENBERG,WIKISOURCE;
pl=WOLNE_LEKTURY,…;uk=ELTEC,UKRLIB,GUTENBERG,WIKISOURCE;
ru=ILIBRARY,ELTEC,GUTENBERG,WIKISOURCE;*=…`; a library that does not carry a language is not on
its list). The processor's verdicts arrive signed at
`POST /internal/books/sources/shape` after every ingest and shake-down and live
in `catalog_source_shape` by download address, apart from the source rows every
import replaces.

`GET /public/catalog/works/{id}/sources` shows a reader the same list with the
default marked (the first free one), each with its library's page and whether
it was checked; the web client prints "From Standard Ebooks · checked" under
a book not yet on the shelf and unfolds the other free texts as "Other
editions". Choosing one wants the book from it: `POST /books/wants` takes
`sourceDownloadUrl`, kept on the want by the address the processor fetches
(the catalogue's source ids change with every import), and the factory takes a
waiting reader's choice before the catalogue's default, the first choice found
winning for everyone waiting on that book. The mobile client has no catalogue
search yet, so no host for the picker there.

`GET /ops/catalog/works/{id}/sources` lists them, free first. In /ops →
Demand, Start can name one (`{"sourceId": …}`): the backend asks the book
processor (`POST /internal/source-ingests/`) to fetch that EPUB and ingest it,
and every three minutes reads its progress back. The Wanted page shows a work
being prepared as four stages (text, chapters, level and words, on the
shelf), counted in order from the pipeline stages the processor reports. A
source under copyright cannot be chosen; the processor checks the rights
again before any paid step.

## Reading a book now (live)

Added 2026-11-27. A reader can open a catalogue work that is not on the shelf
and read its original within the minute: `POST /books/live {catalogWorkId,
sourceDownloadUrl?}` (`LiveBookService`). This deployment's processor fetches
the text with the reader waiting, and the unadapted original goes on the shelf
for everyone as soon as its sentences are split. Levels, word explanations and
translations still come the slow way.

- **Which text.** Only a source that is FREE where we make books (an UNKNOWN
  one needs the human check /ops is), from a library whose file the processor
  fetches (`LiveBookService.FETCHED`: Gutenberg, Standard Ebooks, Wolne
  Lektury, Wikisource), in a language the product has. Without
  `sourceDownloadUrl` it is the original's best text in the catalogue's order,
  a library's ready file before Wikisource's export (built on request, a
  minute for a long book), and up to three more of the same language stand by
  (`FALLBACKS`): the processor takes the next when a library is down or its
  file cannot become a book. A text the reader chose stands alone.
- **Who.** Never for a reader whose country still protects the work
  (`UnlockDates.in`), and a work with no known publication year is left to be
  wanted, since it could not be published.
- **One book, one wait.** A work on the shelf in that language answers READY
  at once. A preparation under way is joined, whoever started it: ARRIVING for
  a live one, BEING_PREPARED for the factory's or /ops's. A failed one is
  started over with a new id at the processor.
- **Limits.** One book arriving per reader, `app.books.live.max-at-once` (4)
  for everybody, `app.books.live.daily-limit` (5) a reader a day
  (`LiveBookLimiter`, in memory). All three answer 429 with a sentence for the
  reader. A book that never finishes stops counting after 15 minutes
  (`LiveBookService.ARRIVAL`).
- **Watching.** The answer is `LiveBook`: `state` ARRIVING, READY, FAILED or
  BEING_PREPARED; while ARRIVING a `step` of FETCHING, CHAPTERS, SENTENCES or
  SHELVING; `editionSlug` once READY; `error` when FAILED; and the library the
  text came from. The client asks `GET /books/live/{preparationId}` about once
  a second; the backend asks the processor unless it did within the second
  (`PreparationService.watch`), and the three-minute poll covers a wait nobody
  watches. The preparation's reporter is `live`.
- **The level.** The processor publishes the text with
  `levelProvisional: true` and C1 as a stand-in (of 110 originals judged by
  November 2026, 109 were C1). `book.level_provisional` carries it to
  `BookDto` and `BookDetails` as `levelProvisional`, for clients to say "not
  rated yet". A later publication with a judged level clears it. Text warnings
  do not hold a live book.
- **Not built yet.** Nothing makes a live book's levels afterwards: its
  publication settles the wants like any other, and the factory cannot reserve
  a work whose preparation is finished. The host would have to pull the
  edition from this deployment (promotion keeps ids) before producing.

Measured on the deployed host on 2026-11-27, from a queued file to readable
text: 13.5 s for 742 blocks, 22 s for 2,126, 26 s for 3,004, 46 s for 6,547,
53 s for 8,850 (processor `docs/CHANGELOG.md`).

## The factory

Books are made on the owner's host, where the Codex and Claude plan accounts
are signed in; this deployment's processor cannot run the writers and judges.
So the factory lives in the studio on that host
(`catalog/factory.py`, a systemd timer every 15 minutes), and this backend
offers it four signed calls under `/internal/books/factory`, signed exactly
like a publication:

- `POST /queue` (empty body): the wanted works nobody is preparing, ranked as
  /ops Demand ranks them (readers, then the first want), each with the best
  free text to start from: in the wanted language if a free one exists, else
  the work's own, else any free text the processor reads. Twenty rows at most.
- `POST /preparations {catalogWorkId, language, sourceId}`: the factory's
  reservation. The same checks as Start in /ops (the source is the work's and
  not under copyright, its language is one the processor reads, nothing else
  is preparing the row), but this deployment's processor is not asked: the host
  fetches the text itself. The wants move to IN_PROGRESS with nobody deciding;
  the answer is the preparation id, which the host uses as the ingest's id.
- `POST /shelf {catalogWorkId}` (added 2026-12-25): the studio's claim on a
  work it brings to the shelf in bulk, as the original text alone, with no
  levels, translations or summaries and nobody waiting. The text is chosen as
  for a reader who opens the work (`LiveBookService.originals`: the original's
  best free text from a library the studio fetches, a ready file before
  Wikisource's export, and up to three that stand by). Answered 409 when the
  work has no such text, no known year, is on the shelf in that language
  already, or is being prepared. The wants are not touched. The answer is
  `{preparationId, title, author, publicationYear, language, source,
  fallbacks}`, the title being the one the work was written under where the
  catalogue knows it ("Cuore", not "Heart"); the studio starts the ingest under the preparation id and
  reports its progress like any factory book.
- `POST /preparations/{id}/status`: the host pushes the same status body the
  backend otherwise polls from its processor, with the production's word on
  top: `producing` while the levels and translations are made, `published`
  once promoted and published, `failed` with the production's reason when a
  gate held the book.

`preparation.reporter` says which kind a row is: `processor` rows are polled
every three minutes as before, `factory` rows are never polled. The Wanted page
and /ops Demand show both alike. Publication settles the wants as it always
did, so a factory book arrives for its readers without anyone pressing
anything. Whether there is room to start another book is the host's call,
from its plan meters (`FACTORY_RESERVE_PERCENT`, `FACTORY_MAX_PRODUCTIONS` in
the processor's environment).


## Unlock dates: when and where a work becomes free (W6, W7, W8)

Added 2026-10-22. Every catalogue hit carries three more fields: `readerCountry`
(where the request comes from, by `ReaderLocation`), `readerFreeFrom` (the year
the reader can open the work, from 1 January) and `freeIn` (up to three
countries where it is already free, best known first). The reader's year is
the later of two exact years, the production countries' and the reader's
country's, because an edition can only be made once Ukraine and Germany free
the work; it is null unless both years are exact, the one case a countdown
may count to. `UnlockDates` computes all of it from `CopyrightEngine`.

`GET /public/catalog/works/{id}/unlocks` answers for every ISO country: status
this year, the exact free year when the facts pin it down, and the rule behind
the term in a reader's words (`CountryTerms.rule`, e.g. "Author's life + 100
years"). The clients draw it as a map with a year slider on the web and as a
list grouped by year on the phone. Countries the table does not list show the
default life-plus-70 rule; the clients call a country with no exact year "Not
checked yet" rather than guessing.

A work under copyright can be wanted ahead of the day when its production free
year is within five years (`WantService.freesSoon`): "Tell me on the day" is an
ordinary want, so it sorts into the queue and is settled when the edition
arrives. The Public Domain Day list (`GET /public/catalog/coming-free`) is
computed dynamically for the reader's country using `CountryTerms.candidateWindow`
and `UnlockDates.readerFreeFrom`: a work is listed when the later of its
production free year and its reader-country free year is the target year (so
readers in the US, Spain, Mexico, France, Russia, etc. see the works that unlock
for them on 1 January). `readerCountry` is populated only from
`ReaderLocation.detectedCountry()` (null when the IP cannot be placed, such as
localhost, so the UI falls back to the neutral date heading instead of naming
the `DE` access-control fallback).

The rules are a careful estimate for showing dates, not legal advice: the
table simplifies non-retroactive extensions, wartime extensions and the US
publication rule, and it needs a legal check before launch.

## Authors and series on the shelf

GET `/public/library` lists authors and series with work slugs in the reader's
country. Join them to `/public/books` by workSlug, keeping the local byline.
The Authors page uses `GET /public/library/authors` for the same profiles and
a compact list of distinct titles with work slug, language and edition type.
Both lists come from one country-filtered set of editions. It skips series
and lets the page search and filter without downloading the whole shelf.
The books sitemap uses the same grouping with its usual worldwide exclusions
and lists `/authors` and `/series` (the shelves of all authors and all series),
`/works/authors/{slug}` and `/works/series/{slug}` once each.

`src/main/resources/library/authors.tsv` is the editorial register. Columns
are Wikidata person ID, name (also the basis of the URL), aliases, work
slugs, short description, reading guide and portrait source or a dash.
Aliases and works use pipes. A work may have several credits. The initial
IDs and short descriptions come from Wikidata via English Wikipedia's page
summary metadata. Portraits are Commons thumbnails marked public domain on
the linked file pages, stored by QID. Check the file page before adding one.
The guides are original English copy. For a newly published work without
editorial credits, catalogue author QIDs connect it to existing profiles or
supply basic pages. A name alone gets a work-specific credit until identified.
This register never supplies facts to the copyright engine.

The first book creates a basic page immediately. Studio's factory tick
leases one identified author without a guide from the signed
`/internal/books/catalog/author-profiles/next` endpoint. A verified
introduction arrives by signed PUT to `/internal/books/catalog/author-profiles`.
An empty answer leaves the basic page in place. The lease expires after an
hour. Editorial text and portraits take precedence. The page retains the
catalogue dates unless the introduction already includes all known years.
The backend checks the person's Wikidata image on Commons separately and
retains the file page. Commons must mark the portrait uncopyrighted.
The image must also pass the public-domain cover checks or carry the exact
[`PD-anon-expired`](https://commons.wikimedia.org/wiki/Template:PD-anon-expired)
tag for anonymous publication at least 95 years ago. This additional tag
applies only to portraits when the configured threshold is 95 years or less.
For portraits the full Commons category "Author died more than 100 years
ago public domain images" also counts as `PD-old-100`.

If no Wikidata image works, the backend checks the lead images of up to
four Wikipedia biographies linked from that person. Each biography must
point back to the same Wikidata ID. Only distinct Commons JPEG or PNG
images named for the author and shaped like portraits are considered.
The same licence, source and download checks apply. This uses no AI.
With no suitable image the page stays text-only and the worker checks
again in 30 days. A temporary service failure leaves the hour-long lease
to expire for an earlier retry.

Readers follow a person by QID. The first original edition of a new work
writes one inbox row per follower, including when they follow several
coauthors. The release marker and rows share the publishing transaction.
Book pushes go to opted-in devices after commit. A translation, adaptation,
replacement or revival produces no new alert. Opening the book still checks
the reader's country.

Each edition carries its own byline in `book.author`. After the copyright
check and catalogue match, `BookBylines` uses the directory's author IDs and
the edition language for originals, adaptations and translations. It replaces
a catalogue credit or a copied original name and preserves a distinct name
from the edition's title page. `library/bylines.tsv` lists editorial spellings
by Wikidata person ID and language, including pen names and short forms.
Other names come from the exact language label on Wikidata. Without an
identified author or a complete label for every author, the supplied credit
stays. The directory continues to list the edition names as searchable aliases.

On startup, after publications and after a catalogue import, the backend
checks the published shelf and fetches missing names in batches outside
the publication transaction. It updates only still-matching credits. A
new author can therefore appear first under the supplied name. The local
cache holds missing labels until restart. Studio keeps its source metadata
and can republish without undoing the language choice.

`series.tsv` gives slug, title, ordered or independent, then catalogue work
QIDs with an optional `:work-slug` for an editorial match in reading
order (publication order for independent
stories). A row without QIDs is reading advice for a catalogue series, whose
lower-case QID is its slug; its name there is a comment. A QID follows the
work onto the shelf when linked. Uncurated
groups of two or more readable works use the catalogue series, sorted by
numeric position and then publication year. The `works` list is readable
slugs only. The `volumes` list also includes unlinked catalogue entries.
Protected works have no request action. Country-hidden or withdrawn
editions are omitted. Ordered stories count missing volumes and never
skip one when recommending what to read next.

## Cover art

All editions of a work share its art. Studio tries the book's own illustrations
on Commons first. When fewer than 24 files clear the first pass, the backend
checks up to four more Wikipedia articles for the same Wikidata work,
starting with its original language if still unchecked. It looks for files
named for the work or an illustration and checks at most 20 more files
against the same Commons licence rules. Studio still reviews the art and crop.
Its second pass searches local copies of The Met and Art
Institute of Chicago open-access catalogues for period art, then Commons.
Studio signs the selected source record. The API accepts only Commons and the
museum image locations in `CoverSource`, including a pinned Chicago image
snapshot matched by artwork ID. It downloads its own copy and checks for an
existing use of the source page within the final write transaction. A work
can reframe its own approved picture when the source page and bytes match.
This keeps the original credit. Focus values are CSS background positions,
so 0 and 100 align opposite edges of the square with the original image.

The signed candidate endpoints accept `allowPartial`. A positive
`retryAfterSeconds` means that the returned pictures may be used, but a
negative verdict is inconclusive. An empty, completed search is eligible again
after 30 days. A takedown stays down until an operator explicitly resets it.

`GET /public/covers` and the operations list expose `imageVersion`, the first
24 hex digits of the image’s SHA-256 digest. PostgreSQL stores it with the
row so the index stays small. Clients use
`/public/covers/{workSlug}/image?v={imageVersion}`. A replacement changes
both the URL and the index ETag. A crop edit changes only the index.
Matching URLs are cacheable for a year. Missing or stale versions return
the current image with `no-store`. Taken-down images return 404 and leave the
index, so no page asks for them; a browser that already has one may keep its
copy.

The image is sent as a print (`CoverPrints`): grey, because every client prints
covers in one ink, and at most 400 px on its shorter side. The database keeps
the original. The version is the original's, so a change to how prints are
made does not reach browsers that hold the old one unless the URL changes too.

Production owns the deployed cover collection. Studio sends its decisions
only to production. The local and staging web clients get the public cover
index and versioned images directly from
`https://api.almonium.com/v1/public/covers`. Each uses its own backend for
books and user data. The production API allows credential-free GETs from
staging and loopback origins on the two public cover routes. Local and
staging backends redirect direct cover links and run no artwork writers.
Operators manage covers in production.

## Personal books

The signed-in language shelf returns readable editions in `continueReading`,
`available` and `favorites`. An edition can also be a favourite, so clients
deduplicate by edition ID. Ordered `recent` IDs and `finished` pairs of book ID
and first completion date refer to those same country-filtered editions.
Only `continueReading` feeds Home. Private uploads stay in their own library.

Opening the reader records a visit. A first visit takes 180 seconds of active
forward reading to join Reading. Returning at least one minute after the
previous opening takes 15 seconds. The clients count intervals of at most a
minute between movements and exclude time in the background. Add and Remove
work independently of the saved place. Removal and completion restart the
qualification period. A sample cannot earn a completion. Read again resets
the place and adds the edition to Reading, keeping the original completion
and certificate. Clearing Recent only clears the history timestamps.
