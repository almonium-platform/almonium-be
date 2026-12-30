# The dictionary, from the backend's side

The dictionary is not made here and not stored here. Its entries are written in the studio
(`../almonium-studio`, `lexicon/` and `docs/LEXICON.md`: the shapes, the prompts, the writers, the
checks, the word lists) and kept and served by the dictionary service (`../almonium-lexicon`). This
backend asks the service through `Dictionary` (`learning/lexicon/door`). Until 4 December 2026 the
writers' scripts were in this repository under `scripts/lexicon_research/`; git history has them,
with the measurement samples and the old word lists that were not carried over.

## Productive affixes

`GET /public/lexicon/{language}/affixes` asks `Dictionary.affixes` for the editorial
catalogue in the requested language. A language without a catalogue returns an empty list.
Discover accepts marked prefixes, suffixes and circumfixes (e.g. `ge-...-t`).
The variants carry their own usage conditions. A pattern can have an explicit
productivity level alongside its written advice. The service sets `baseAvailable`
and `wordAvailable` for each example from published headwords in that language.
Only those destinations get links. Only an explicit result can show word formation.
Affix entries are independent of word senses, word generation and frequency.
The studio owns the shape and the dictionary service packages the checked export.

`GET /public/lexicon/{language}/formations?word=…` asks `Dictionary.formations`
for the exact headword. The service combines guide examples with independently
reviewed word–base pairs. Each result names a marked guide form, kind and base.
Open the entire guide without selecting a meaning. Link the base only when
`baseAvailable` is true. An unknown word returns an empty list.

## Public dictionary pages and sitemaps

Spring renders `/public/dictionary`, `/public/dictionary/{language}` and
`/public/dictionary/{language}/{headword}` as HTML. The web host exposes these
without the API prefix. A headword request uses `Dictionary.publishedEntry`
directly. It requires an exact spelling and case, a published version and
senses. It never invokes Discover, queues work or calls a translation provider.
A missing word returns 404 and a failed lookup returns 503. A language page
can redirect a case-insensitive search to the exact spelling.

The pages look like the web client but are served without it, so
`dictionary/page.html` repeats the client's colours, public bar and footer by
hand (27 December 2026): a change to those in `almonium-fe` is made there too.
The fonts are the client's own files, copied to `/fonts/` by its build. The
pages follow the system's light or dark setting and work without JavaScript; a
short script swaps the browser's audio player for a speaker button, runs the
share buttons and counts opened links. Each speaker tries its recording first.
On browsers with speech synthesis, a missing or failed clip falls back to
the device voice for the reading's language tag, as in Discover and the reader.
The device reads the spelling and may give the same stress for two readings.
`DictionaryLabels` turns an entry's keys (`en-GB`, `Dat,Loc`, `Imp`) into
words, the same words Discover uses.

Discover on the web and the phone app share this page (27 December 2026).
`?sense=` with the first eight characters of a sense key opens it at one
meaning: that meaning is marked, scrolled to, and named in the title,
description and `og:url`, while the canonical address stays the word's own.
An unknown key shows the plain page. Every entry page names a picture for
messengers, `/dictionary/{language}/{headword}/preview.png`, drawn by
`DictionaryPreview` with the word, the meaning and its first example. The
pronunciation is left out because the bundled Literata lacks some IPA letters.
The clients build the address in their own `entry-share.ts`.

The page has the same share button on the word and on every meaning. A link to a
whole word carries `?via=share`, since nothing else would tell it from a visit
from search; a link to a meaning needs no mark, because only sharing names one.
The page sends PostHog the client's two events, `share_link_created` and
`share_link_opened`, with `kind` (`word` or `sense`), `language` and `place`
`dictionary`. As in the client, no looked-up text goes with them: the address
is sent as `/dictionary`, and the page the reader came from only as its domain.
It sends them from the reader's browser, so the programs that fetch a preview
for a messenger are not counted, and one tab counts an address once. It loads
no analytics library and stores no visitor id: it uses the client's when the
browser already has one. `app.analytics-key` is set for staging and production
only.

Dictionary entries offer the browser extension when `app.chrome-store-url`
points to its Chrome Web Store listing. On desktop the page checks for the
extension's public icon on load and when the window regains focus, as Discover
does. It reads the extension ID from the listing URL. On loopback hosts it
also checks the unpacked build from the local `dist/almonium-chrome` folder.
Chrome assigns that ID by folder path. With JavaScript disabled the link
remains visible on desktop.

For a published headword, `BookExampleService.examplesForDictionary` reads
Studio's saved passages once. Studio checks the sentence still occurs in
the chapter. The page matches Studio's sense keys to current Lexicon keys.
There is no matching by sense position and no model call. A missing match
or an unavailable examples service leaves the definition intact.

The web proxy does not forward the reader's location. Shared HTML therefore
quotes only published editions in the entry language whose work has no
country or global block. Discover can additionally show works open in the
reader's own country. The public page shows one passage immediately and up
to two more from different works in an expandable section. Among equally
clear examples it prefers originals, which name the author. Adaptations
and translations carry their own labels. The reader link preserves the
edition slug and chapter sequence and passes the first 300 Unicode code
points as `?passage=` so the reader can find and highlight the sentence.

`DictionaryRefreshTask` checks `sitemapRevisions` five seconds after startup
and every five minutes while sitemap scheduling is enabled. Lexicon computes
a revision per language from current headwords, lexeme IDs, versions and
timestamps, so a withdrawal also changes it. For each changed language
`DictionaryIndex` fetches `sitemapWords` in batches of up to 10,000 using the
last headword as the cursor. Each URL uses the latest lexeme modification
time across homographs, and the root index lists each file with the newest
of them as its `lastmod`. The index skips words that cannot safely occupy one
path segment. Aliases, inflections without their own entries, pending requests
and search queries have no sitemap rows.

The directory lists every language with at least one addressable published
headword, largest dictionaries first. Below 1,000 headwords the card reads
“Early coverage”. The same distinction appears on the Lexicon API page.
The threshold affects presentation only. Each published entry can appear
in a sitemap immediately on refresh. Studio output files and lists of
potential headwords do not count towards public coverage.

The language lists and XML are one in-memory snapshot. A failed refresh
preserves the previous snapshot until the next successful check. On cold
start, the root `/sitemap.xml` lists `/sitemap-books.xml` immediately. The
directory and dictionary maps return 503 with Retry-After until ready.
The index then also lists `/sitemap-dictionary.xml` for the directories and
`/sitemap-dictionary-{language}-{part}.xml` for entries. Entry pages remain
available independently of the index. See the web client's `docs/SEO.md` for
routing and checks.

## The backend reads schema 4

Since 18 November 2026. What is published is the **clean entry** ingest derives, not the entry a
writer returned: the backend needs what ingest adds. `published_schema.py` derives the schema of a
clean entry from `entry.schema.v4.json` (ids, `homograph`, `patterns`, `sense_ids` on a form,
`aliases`, `dropped`, `retired`, `source`, and ingest's counts) and writes the dictionary service's
copy, `src/main/resources/lexicon/entry.schema.json` in `../almonium-lexicon`; a test fails when
that copy is stale (it needs the service's repository checked out beside this one), so after a
change to the writers' schema run `published_schema.py`, update `tour.py`, and regenerate
the studio's `docs/LEXICON_TOUR.md` (`lexicon/tests/test_tour.py` there checks that new schema
keys are accounted for). All of these are in the studio's `lexicon/`. The
backend refuses anything else, an entry of schema 2 or 3 included: there is one shape.

    # in ../almonium-studio
    .venv/bin/python lexicon/ingest_v4.py
    .venv/bin/python lexicon/publish_entries.py [--langs en,de] [--words lead,sign]

Ingest reads component inflection values written under `inflection` or `role` as `inflects`
when they match the schema's values. It puts a single style label in the schema's list,
reads a spelling's `form` field as `text`, and uses `CONJ` for a coordinating conjunction
the writer labelled `CCONJ`.

What the backend does with an entry (`LexiconPublicationService`):

- **A sense is keyed by the id ingest gives it.** Ingest owns sense identity: the id survives a
  rewrite while the definition stays mostly the same words, which ingest decides against the clean
  entry of the last run. The backend's own matcher is gone. A card and a report name a sense by
  that key; the history of a key (`/ops`) shows every version that had it and the version that
  dropped it. The ids live in `out/lexicon-s4/`, which the data repository tracks since
  3 December 2026, so every machine that syncs ingests on from the same ids. A machine that
  ingests from nothing gives a sense the id of its definition, so a definition rewritten since
  the last publish would get a new key there: sync before ingesting.
- **A lexeme** lands on the row of its language, lemma, part of speech and homograph number, so its
  pronunciations stay where they are and the clips recorded for them stay attached. It keeps its
  place in the entry (`lexeme.position`, since 26 December 2026), and a reader sees the parts of
  speech of a word in that order: the one the writer listed them in, the most used first. Until
  that day they stood in the alphabetical order of their codes, the adverb of *bang* above its
  verb and its noun. Senses within one part of speech were always in the writer's order.
- **Labels** are stored as written, each axis by itself; the single register of schema 3 is not
  filled any more. Frames, their parts (`patterns`), collocations, antonyms, the spellings of a
  lexeme by variety, the parts of a multiword, a form's varieties and senses, a reading with its
  notation and the Japanese accent are all kept and all served by
  `GET /public/lexicon/{language}/entries`.
- **Pronunciation context** travels with each reading through the dictionary and Discover to the web and mobile sheets. Readings with the same variety and IPA stay separate when their conditions differ. Republish entries carrying pronunciation context from the clean JSON to expose it on previously published words.
- **A region** written as a bare variety (`en-GB`) is stored as only there.
- **A spelling the entry answers for** goes to `lexicon.entry_alias`: the entry's `aliases` (a form
  or a spelling that was asked for as a headword and refused) and the other spellings of its
  lexemes. A reader's word that is no headword, lemma or listed form is looked up there, so
  *colour* shows *color* and *signed* shows *sign*.
- **A variety**, wherever an entry names one (a transcription, a spelling, a form, grammar that
  differs by variety), must be one the product's catalogue lists for the language.
- **Glosses come with the entry, cues do not.** Since 26 December 2026 a sense may hold `translations`
  (the studio's `docs/LEXICON.md`, "Translations of senses"); the dictionary service answers them as the
  sense's `glosses`, each with an optional `when` in the reader's language, and Discover hands on the ones
  of the requested translation language. Where a language has no word for a sense (an article, a case, an
  auxiliary) the entry says what it does instead, the service answers that as the sense's `noWord` by
  language, and Discover hands on the reader's language's as the sense's `noWord`. The studio's pass has been
  filling them since that day, the lowest levels first. The table for cues stays, empty, for its pass.

Not done with it, in the order it will be felt:

1. **A translation line on the sheet.** A learner who cannot read the definition yet sees no
   translation for a lexicon word until its senses have `translations` (above). The clients show a
   gloss's text, its `when` and the sense's `noWord`.
2. ~~Regular forms.~~ Done on 3 December 2026: schema 4 lists only the forms a learner could not
   guess, and the lookup now asks Wiktionary's table of spellings for the rest, so *walked* opens
   *walk* ("When the dictionary has no entry").
3. **Shown by both clients since 18 November**, from the Discover sheet's response (each sense its
   labels, regions, grammar, frames, collocations and antonyms with their parts of speech, and `lexemes` with the grammar,
   spellings, forms and relations of each word): the web sheet and the mobile lookup sheet. The
   reader's word card, on the web and in the app, shows the definition where there is no
   translation and keeps it as the card's meaning. Each client has an `entry-shape.ts` that turns
   the entry's keys into words; a new label or grammar value is named in both. `patterns`, the
   parts of a multiword and a reading without a transcription are served by the entries endpoint
   and shown nowhere yet.
4. **The entries published before** (schema 2, with glosses) stay in a database until their
   headword is published again or the owner clears the lexicon. The columns only schema 3 filled
   (`sense.register`, `usage`, `domain`, `lexeme.pattern`, `regions`, `lexeme_form.regions`) were
   dropped the same day by a change set of their own, so those older entries no longer have a
   register or a field. A version of the backend from before schema 4 cannot read the lexicon
   once that change set has run.
5. A reading with no transcription (Japanese) is stored and served by the entries endpoint, and the
   Discover sheet has no place for it yet.
## When the dictionary has no entry

Built on 3 December 2026, the first of three steps. Before it a word without an entry got one
answer, a translation from the provider or nothing, whatever the word was. Counted on the 60,000
most frequent spellings of each language that the local dictionary did not answer: 18 to 39 in a
hundred were forms of a word it already had (*walked*), 3 to 25 were names, 30 to 55 were words
worth an entry, and 18 to 36 were spellings Wiktionary does not know (English words in the other
languages' lists, pieces of web addresses). So most misses were not missing words, and none of
them needs a model to be told apart.

**The table.** `lexicon.spelling` holds Wiktionary's verdict on every spelling of the six
languages, 4,926,264 rows, from the same index the writers' gate reads (`wiktionary/<lang>.tsv`).
One row per spelling in lower case: the words it is a form of, how it is written as a word of its
own (*Haus* for *haus*), and why a headword list would leave it out (`name`, `form`,
`alternative`, `shortened`, `fragment`, `marginal`), empty for a word worth an entry. Nothing of
it is shown to a reader; it only decides where a word leads. `publish_spellings.py` loads it
through the signed `PUT /internal/lexicon/spellings`, 5,000 rows a call, 3 min 48 s for all six
on the owner's machine; the last batch of a language removes what an older build held and this
one does not. It takes 712 MB of a database (411 MB of rows, 301 MB of indexes). It is loaded
again only when the index is rebuilt from a new Wiktionary dump.

**The order a word is looked up in** (`LexiconLookupService.lookup`), each step only when the one
before found nothing:

1. the headword or lemma as typed, a form an entry lists, an alias. Capitals are set aside, so
   *US* and *us*, *IT* and *it* are both found; the lexeme written as the reader wrote the word is
   first, and for a word that only begins with a capital the one in small letters (25 December
   2026). Since 23 December 2026 a
   spelling that names no lexeme and is a form one entry lists also opens the words the table
   files it under: *parti* opens *partire*, which lists the form for its stress, and *parte*,
   whose plural no entry lists. The studio began that day to list the stem-stressed present of
   every regular Italian verb (*àbito*, *àbitano*) and the French verb forms written like another
   word (*ils couvent*), so a listed form is common where it was rare, and without this it would
   have hidden the other word. A form that a pronoun, determiner, auxiliary or other closed-class
   word lists is answered by the entries alone (since 23 December 2026, later the same day): such
   an entry lists every form the word has, and the table files *ihm* under *ich*, *du* and *wir*
   as well as *er* and *es*. A spelling that names a lexeme is still answered by the entries
   alone: *loupe* opens the noun and not *louper*, because part of what the table files under a
   headword is no inflection (*number* under *numb*);
2. the same without accents, with a plain apostrophe and no soft hyphen (`lexicon.fold`, a function
   of the database with indexes on it): *cafe* finds *café*, *uber* finds *über*, *don’t* finds
   *don't*. This closes "the lookup normaliser" of the pending list;
   Since 25 December 2026 an abbreviation is an entry (kind `abbreviation`, with how it is read
   aloud), and one is also found by its letters alone, points and spaces set aside
   (`lexicon.letters`): *usw* finds *usw.*, *z.B* and *zb* find *z. B.*, *EEUU* finds *EE. UU.* A
   tap in a book sends a word without its last point, and nobody types the spaces. Only lexemes of
   that kind are matched this way, so *in dem* does not find *indem*. A form the abbreviation lists
   is found the same way: *гг* finds *гг.*, the plural of *г.*, and *pp* finds *pp.* Both readers
   ask first whether a wider abbreviation around a tapped word is known, the widest first (*и т. д.*
   before *т. д.*, *z. B.*, *n°*, *c/o*), and open the first that is. The last they ask about is the
   word with the point after it. For such a text, where the word alone names an entry and an
   abbreviation is written exactly so (*No.*, *Art.*, *в.*), the service answers with the word first
   and the abbreviation after it, since the page does not say whether the point ends the sentence;
   *no.* and *Hause.* it does not know, and the word opens alone. An abbreviation with a slash is
   kept in a file named without one (*N/A* in `N%2FA.json`), which this backend never sees, and
   since 26 December 2026 the slash is set aside with the points, so *tm* finds *t/m* and *na*
   finds *N/A* where no entry is named by those letters themselves (service `aa85786`);
3. the table: a spelling that is a form of words we have opens their entries, so *walked* opens
   *walk*, *gehst* opens *gehen* and *etait* opens *être*, though no entry lists those forms. This
   closes "Regular forms" under "The backend reads schema 4".
   Since 22 December 2026 it takes a second step where the first ends at another form: *opérée* is a
   form of *opéré*, which is one of *opérer*, so it opens *opérer*. A word with a capital is not
   stepped over, because the table files German *Spieler* under *spielen*;
4. German only, the verb around a *zu* (22 December 2026): *einzusteigen* opens *einsteigen*, when
   what is left without the *zu* is a verb we have;
5. French and Italian only, the word behind an apostrophe (22 December 2026): *l'homme* opens
   *homme*, *all'iniziativa* opens *iniziativa*. Where only a pronoun, an article or a form of "to
   be" stands behind a fuller word, that word opens: *lorsqu'ils* opens *lorsque*, *com'è* opens
   *come*. What may stand before the apostrophe is a closed list (`JoinedWords`). A joined spelling
   with an entry of its own (*aujourd'hui*) is found in step 1. One without an entry stays a miss, so
   that it is written, only when it is on the writers' list and Wiktionary has it as a word of its
   own: the list was cut from corpus tokens and holds thousands like *dell'altezza*.

When steps 4 and 5 lead to a word without an entry, the miss names that word (*amour* for
*d'amour*), so it is the one a writer is asked for.

**What is said when nothing is found** (`LexiconLookupService.explain`, the `miss` of the Discover
sheet's response, null whenever an entry was shown):

| `kind` | When | The sheet says |
|---|---|---|
| `NOT_WRITTEN` | Wiktionary has it as a word; `word` is the word to write, the base word when a form was typed (*flâneries* gives *flânerie*) | "has no entry yet" |
| `NAME` | a person, a place, a brand | "is a name" |
| `SHORTENED_OR_MISSPELLED` | Wiktionary lists it as an abbreviation or a misspelling | says so, and offers the entries spelled nearly like it |
| `FRAGMENT` | a letter, a sign, a prefix or suffix | says so |
| `UNKNOWN` | Wiktionary has no such spelling | "no such word that we know of", and offers the entries spelled nearly like it |

"Did you mean" offers up to three headwords of the language: one edit away for a word shorter
than six letters, up to two from six, accents aside, two letters swapped counted as one edit
(`EditDistance`), only those at the fewest edits, the most frequent first. *recieve* is offered
*receive*, *definately* *definitely*. Nothing is offered for a word of three letters or fewer
that Wiktionary does not know, or for text with a space in it. The provider's translation, where
there is one, is still shown under the line that says what the word is.

An abbreviation no list of headwords holds can be asked for (26 December 2026, service `1b25010`),
in the languages the writers take requests in (twelve since 26 December 2026, service `b16cbd1`:
Russian, Ukrainian, Polish, Dutch, Swedish and Turkish beside the first six). Wiktionary's index calls an abbreviation and a
misspelling by one name, so the dictionary goes by how the text is written:

| The text | The miss | The entry is written under |
|---|---|---|
| with its points, or around a slash, and the index has it (*bzgl.*, *z. B.*) | `NOT_WRITTEN`, `ON_DEMAND` | the text as written |
| with its points, or around a slash, and the index does not have it (*km/h*, *z. Hd.*) | `UNKNOWN`, `ON_DEMAND` | the text as written |
| a few letters the index has with a point after them (a tap sends *approx* for *approx.*) | `NOT_WRITTEN`, `ON_DEMAND` | the spelling with the point |
| up to six letters the index calls a shortening (*thx*, *attn*; a misspelling that short too) | `SHORTENED_OR_MISSPELLED`, `ON_DEMAND`, near spellings kept | the text as written |

One word and a point, where the index does not have that and does have the word alone (*Hause.*),
is a word before a full stop and is left as it was. The writer decides the rest: it refuses a
misspelling, and for an abbreviation asked for without its point it says how it is
written (*attn* is "written attn."), which the studio then writes and publishes; the reader's own
spelling finds it by its letters. Both clients show such a miss as before, with the request button
for a Premium or Unlimited member, and "we're writing the entry" once it is asked for.

Both clients show it: the web sheet and the reader's word card, the mobile lookup sheet and the
reader's status line.

**Phrases** (the owner's question of 3 December). Wiktionary has them, and in English richly:
141,580 spellings with a space that are words of their own (116,082 nouns, 14,400 verbs, 3,178
phrases, 2,590 prepositional phrases, 1,060 proverbs), 15,952 in French, 15,417 in Spanish, 8,958
in Italian, 7,285 in Portuguese and 3,534 in German, with their forms (*kicked the bucket*, *gave
up*). So a phrase goes through the three steps above like a word: *gave up* opens *give up*, and
*kicked the bucket* says that *kick the bucket* has no entry yet. What is missing is the entries:
the dictionary holds two phrases in English and none in the other five languages, because every
headword list is cut from single tokens of a frequency list (`tranche.py`, `w.isalpha()`), so a
phrase is never asked for. Three things follow.

1. **A list of phrases needs its own source.** The entries name it already: of the collocations
   the writers gave, 3,578 in English, 2,062 in French, 1,928 in Spanish, 1,021 in Portuguese, 522
   in Italian and 325 in German are headwords of Wiktionary's with a space in them (*sans doute*
   is one). Those are phrases a learner's word leads to, and ingest can link each to the word
   that named it. Not built.
2. **Wiktionary is too generous with nouns** (*red car* is in it, and so is
   every species and dish). For a phrase "Wiktionary has it" is a reason to ask the writer,
   not to keep what comes back: the writer's rule for refusing a headword names abbreviations,
   forms and misspellings and says nothing of a phrase whose meaning is only its words. It needs
   that line before phrases are written in number.
3. **What Wiktionary does not have is a phrase said another way**: *took it for granted* (a word
   between, and a form), *run out of* (its entry is *run out*), *avoir besoin* (*avoir besoin
   de*), *sich freuen auf* (kept under *freuen*). No table answers these; they are the cheap
   model's work in step 3, whose question must ask for the dictionary form of a fixed expression
   and tell it from two words that only stand together (*big or large*).

**Step 2, built on 4 December 2026: a word marked `NOT_WRITTEN` is written while the reader
waits.** The lookup itself is the request; there is no button, and a signed-out reader's lookup
asks like a member's.

- For an exact approved headword without an entry, `DiscoverLookupService` asks the dictionary
  `want(language, text)` before fetching frequency or fallback translation. The writer can start
  while the lookup gathers that information. The lookup returns the canonical word, state and
  optional phase in `wanted`.
- The dictionary service keeps the list (`lexicon.wanted_word`, one row a word), because it is one
  for both environments. The studio's `answer_wanted.py` writes the entry with the dictionary's
  own writer and publishes it at once; the publication closes the request. The studio's
  `docs/LEXICON.md`, "Entries written on request", has that side.
- `state` is `QUEUED` (in line), `WRITING` (a writer has it), `WRITTEN` (the entry is there: look
  it up again), `LATER` (no longer answered: it stood for the daily allowance, removed on 5 December 2026; the clients show its wording themselves when a wait outlasts five minutes), `FAILED` (it
  was tried and cannot be written). `NOT_WANTED` is never on a lookup; it is the light endpoint's
  answer for a word the dictionary would not write.
- `GET /public/discover/wanted/{language}?entry=` reads that status without calling the provider,
  recording another lookup, or requesting another entry. The
  provider's translation, where there is one, is shown meanwhile.
- **Nobody asks on a timer (5 December 2026).** With `&wait=20` that request is held while the
  word is `QUEUED` or `WRITING` and answered when its phase changes, publication commits, the writer refuses it, or
  after that many seconds (25 at most). `DiscoverEntryWait` holds it by asking the dictionary
  `awaitedSince(language, text, seconds, phase)` for a reader reporting its last phase,
  or `awaited(language, text, seconds)` otherwise. The service holds each question for up to ten seconds
  (this backend waits fifteen for any answer of the service's). A waiting sheet sends one such
  request after another for at most five minutes and makes one full lookup when it says `WRITTEN`.
  A held request keeps a thread, so 50 are held at once; past that, and whenever the service does
  not hold the question, the request is answered as it stands, and the sheet waits two seconds
  before the next (three after a failed one).
- Web Discover, the web reader card, mobile lookup and the mobile reader all follow the word
  and fetch its complete entry once it is published.
- There is no ceiling by the day. The service's allowance of 300 words was removed on 5 December
  2026 at the owner's word; what bounds the pace is the writer's places (three at once on the
  host, some 18 words a minute) and the studio's gateway, which holds a call when a plan is
  switched off or at its limit. Measured locally before the live line, a word was on the screen
  23 s after the lookup for $0.0088.

Live status also includes an optional `phase`. A reader sends the last phase (or the coarse state) as `after` on its held status request. A change since that observation returns immediately. The queue is durable in PostgreSQL. On claim the phase is PREPARING; a model call can report GENERATING, followed by CHECKING and PUBLISHING, and the entry's committed publication yields WRITTEN. A transient failure yields QUEUED with RETRYING and is retried with backoff. Explicit editorial refusals alone yield FAILED. Only subscribers to that language and canonical word are woken. Readers can see a later phase directly when a fast stage finished between observations.

Web and mobile show definition and example text under “Draft preview” as the Claude writer emits
it. The wanted response carries the latest snapshot in `draft`. The client sends
`phase/draft.revision` as `after`, so more text can wake it during the same phase. Retries clear
the old draft. Once publication commits, the usual lookup replaces the preview with the checked
entry.

**Not built yet.** Step 3: a cheap model's verdict on spellings Wiktionary does not know, and a
rule for who may ask (a guest's lookups and a member's count the same today).

## One dictionary for both environments

Decided on 3 December 2026 (the owner: "it's time to have only one copy of entries, books,
linguistic indexes"). Until then staging and production each held the whole lexicon, 2.1 GB with
the index of spellings, and every entry, clip and spelling was published twice.

**Two plans were dropped the same day.** The first put staging's tables into a schema of
production's database, beside one `lexicon` schema both backends read, wrote and migrated: two
environments in one database is less separation than the owner wants ("we will maintain clear env
separation"). The second kept the dictionary in production's database and had staging's backend
ask production's backend for it: one copy, but staging would have depended on production's
application for every word. Neither was released.

**What it is: the dictionary is a service of its own.** The repository `almonium-lexicon` (the
same stack as this one) runs once, at `lexicon.almonium.com`, with a database of its own,
`almonium_lexicon`. It holds the entries, the pronunciation clips and the index of spellings, and
takes what the writers publish. Production's backend and staging's backend both ask it. Each
environment keeps its own database for accounts and cards, and neither reads the other's. The
same service is what a paid API will be sold from: a front door for API customers (keys, quotas)
is to be added to it, beside the back door the backends use.

For example: a reader on staging looks up "walked". Staging's backend sends the dictionary
service one signed question, gets the entry for "walk", and builds the Discover sheet from it. A
reader in production gets the same entry from the same place.

**In this backend** `Dictionary` (`learning/lexicon/door`) is every question the application has
for the dictionary: an entry for a word, why a word has none, the languages that have it,
suggestions while typing, the words of Higher or Lower, the readings and details of Spell the
Sound, how many lemmas a language has, what a report is about and how the reported word stands
now, the facts a comparison is written from, the versions of a sense. `RemoteDictionary` is the
one implementation: it asks the service at `app.lexicon.url` (`LEXICON_URL`). The backend has no
login to the dictionary's database, no table of it and no change set for it
(`NoDictionaryTablesTest`).

A question travels as `POST /internal/lexicon/ask` with the body
`{"ask": "lookup", "with": ["en", "walked"]}`, signed with `LEXICON_SECRET` exactly as a
publication is. The deployed backends leave it unset and sign with the publisher secret
(`ALMONIUM_STUDIO_PUBLISHER_SECRET` here, `LEXICON_PUBLISHER_SECRET` in the service: one value);
a laptop signs with the service's asker secret (`LEXICON_ASKER_SECRET` there), which asks and
publishes nothing. The answer comes back as JSON, `null` for nothing found. The
question is a method of `Dictionary` by name and its arguments in order (`DictionaryWire`).

**The interface is kept twice**, here and in the service (`ask/Dictionary.java`), and the two
must say the same. `DictionaryContractTest` in each repository writes its copy out as text (every
question with its types, every record and enum an answer is made of) and compares it with
`src/test/resources/lexicon/dictionary-contract.txt`, which is the same file in both. A change
on one side fails that side's test until the file is updated, and the file is copied to the
other repository, whose test then fails until its interface follows. `RemoteDictionaryTest`
sends every question through a stand-in for the service's answering end and fails when one is
added and not sent.

**A change to the dictionary only adds.** The service is released on its own, before the backends
that need the change, and it serves both environments at once. So a new question, a new field of
an answer, a new table or a nullable column are safe; a renamed or removed one is not, until no
released backend reads it. The same holds for its database, which the studio also reads
directly. This is written into the service's `AGENTS.md`.

**What this backend still does itself:**

- answers 502 on a dictionary read while the service does not answer (a Discover lookup included:
  the dictionary is what a lookup is made of);
- sends a request for a pronunciation clip, or for the entry schema, on to the service with a 302
  (`LexiconRedirectController`), because an entry names its clips by a path under the API base
  and the web client links the schema there. `LEXICON_PUBLIC_URL` is the service's address as a
  browser reaches it, where that differs from `LEXICON_URL`;
- does not start without `LEXICON_URL`.

**What a member does to the dictionary lives with the members**, in each environment's own
database: `entry_report` (its reporter a foreign key to the account), `sense_comparison_request`
(who asked for a comparison that had to be written, which is what the daily allowance counts)
and `sense_comparison` (the comparison itself, written by this backend's model and kept so that
a pair can be reused by content hash, `20261203-sense-comparison-with-accounts`).
On a local cache miss, staging first checks the published production summary
through a read-only foreign table exposing only hash and summary. A hit writes
no request or spend. A new comparison and its cost stay in the requesting
environment. All three
name the word, the sense or the comparison by id, key or hash without a constraint, as a card
names its sense: the dictionary is another database's, and is rewritten by publishing. What the
operators' queue shows of a reported word (its definition now, how common it is, its current
version) is asked of the dictionary (`Dictionary.standing`).

**What it costs.** Measured on the laptop with the backend asking a second process for the
dictionary instead of its own database: an entry over the public API 30 ms against 22 ms, a
Discover lookup 87 ms against 79 ms (medians); the largest answer, every reading of English for
Spell the Sound, 2 MB in under a second. The other cost is to testing: there is one dictionary,
so a change to it is in production the moment it is released. That is why it only adds, and why
a change is tried on a laptop (a scratch service, `docs/LOCAL_DEVELOPMENT.md`, "The
dictionary") and by both repositories' tests.

**A laptop has no copy either** (the owner, 16 December 2026). Until then local Compose ran a
second dictionary that the publish scripts filled by hand. It fell behind: that day it held
14,441 French headwords, half of them from October, while the live one held 31,149, and its
numbers were taken for the live ones. A local backend now asks `lexicon.almonium.com`, with the
asker secret. A word looked up there that has no entry is requested from the live dictionary like
any reader's: the Oracle host writes it, and it is there for everyone.

**Publishing.** Entries, audio and spellings go to the service
(`https://lexicon.almonium.com/v1/internal/lexicon/...`, the paths and the signature they always
had). The Oracle host's publish program does it (infra, `ansible/files/lexicon/publish-entries`,
every five minutes): entries whenever the data repository has new commits, and the index of
spellings when the `wiktionary/<lang>.tsv` files on the host differ from what it last sent whole.
Audio is still sent from the laptop. The publish scripts have no default address: each is
told where it publishes (`--backend`).

**The studio** resolves lexemes and senses by reading the dictionary's database directly,
through a login that may only read (`almonium_books_lexicon_prod` on `almonium_lexicon`):
`docs/PROCESSOR_READER_CONTRACT.md`.

**Books follow the same rule** of one copy and are written up in `docs/CI_CD_OVERVIEW.md`
("Runtime topology"): staging has no processor, reads production's, and orders nothing from it.

**What was left behind.** Every database made before this has a `lexicon` schema with the old
copy of the dictionary, and its Liquibase history names the change sets that made it. Nothing
read it after that release. It was not dropped by it, because the release before it was
still running in the other slot while it started; the change set
`20261204-drop-old-dictionary-schema` dropped it on 4 December 2026 (some 1 GB in each of
production's and staging's databases). Reports and comparisons written before 3 December 2026 are in that schema and are not
carried over.

**The release**, made on 3 December 2026 in this order. It is recorded because a second
environment or a rebuilt host repeats it.

1. Infra `950cd82`: the database `almonium_lexicon` and its login (the **Deploy Postgres DB**
   workflow ran by itself), the service's deployment, and `LEXICON_URL` handed to both backends,
   which the release then running ignored.
2. The repository `almonium-lexicon` was created on GitHub and pushed: its pipeline built the
   image and deployed the service. Its migration made the tables, empty.
3. The host's publishing was stopped, and the workflow "Move the dictionary into its own
   database" (`playbook-move-lexicon-data.yaml`) copied the rows out of production's backend
   database and compared the counts: 158,889 lexemes, 267,889 senses, 228,127 entry versions.
   Production had no pronunciation clips and no index of spellings, so the service began with
   none.
4. Infra `ae530a1`: the studio's reading login was granted the new database, and
   production's processor was redeployed with the image it already ran.
5. The backend release (`9a667f95`), staging and then production. From there a backend holds no
   dictionary.
6. The host's publishing is pointed at the service and started again (infra, by the session that
   owns publishing).

Between steps 3 and 5 nothing was published: an entry sent to a backend after the rows were
copied would have been left behind in the old schema.

The host's first pass after it loaded the index of spellings whole (4,926,264 spellings in six
languages). Still open: the clips are to be published to the service;
the old `lexicon` schema was dropped from both backend databases on 4 December 2026. The books steps were done on
4 December 2026, the day the book processor became the studio (`studio.almonium.com`): staging's
backend reads production's studio, which announced its library to it once (`manage.py
announce_library`, 533 editions), and staging's studio is no longer deployed. What staging's studio
had stored (database `almonium_books_staging`, its roles and vhost, `/home/almonium/books/staging`)
is left on the server for the owner to drop.

## Discover autocomplete

Discover also searches the wording shown under **Patterns** and **Goes with**. The service indexes
collocations and literal frames by language and sense in `usage_phrase`. Publishing replaces these
links with the sense, including publications from the previous slot during a rollout. Autocomplete
offers a phrase once as `SERVED_BY_LEXICON`, without borrowing its parent's gloss. Recognition
checks the same phrases before a long query goes to passage resolution.

The ordinary entry lookup wins, including aliases and forms. Otherwise an exact usage opens only
the matching senses, with their own headwords and keys. The longest headword at the beginning
comes first, then frequency. For *marry into money*, Discover opens *marry into* before *money*.
The dictionary marks this fallback with `usageMatch`. Discover groups those results by headword
before calculating frequency, numbering senses or comparing pronunciations. The first sheet stays
at the top level and `additionalEntries` holds each further sheet in search order. Each sheet keeps
the original query in `entry`. Web and mobile render separate cards under the phrase.
Saving keeps the parent sense. This creates no new headword or translation.
Slots are literal (*marry into sth*), with no inference about fillers.
Standalone entry publication and requests still check the entry itself.

When both the entry and the usage miss, the dictionary can retry without one standalone
infinitive marker (English *to*, German *zu*, Dutch *te*, Swedish *att*, Danish *at*,
Norwegian *å*, Icelandic *að* or Romanian *a*). It accepts a verb headword or an exact usage
starting with a known base verb, even when the usage belongs to a noun. For example,
*to marry into the royal family* opens *royal family*. Each sheet includes the shorter
`matchedText` for highlighting. Autocomplete retains the marker and recognition uses the same
retry before passage resolution. An exact match like *to boot* still wins.

For an inflected verb, the dictionary tries the verb's listed forms and the spelling
index, even when the typed word has its own entry. For example, *married* alone can be an
adjective, while *married into money* matches *marry into money* on both parent cards.
Autocomplete keeps the inflection, and each card uses the matched phrase in `matchedText`
for highlighting.

After the full query misses, Discover can also recognize a complete verb phrase after up to
three leading words. It tries the longest suffix first, checks the verb against the dictionary
and keeps every word after it. A final sentence mark is optional. *She married into money.*
therefore opens the same two cards, with the full query still in the field. A longer lead-in,
a sentence boundary or extra words after the expression leave the text for passage analysis
unless the dictionary also knows that longer expression.

The public suggestions endpoint accepts two- and three-letter language codes, including languages
without a writing list. The dictionary combines published headwords, aliases and forms with the
studio's offline prefix index. Each suggestion carries `availability`. A spelling with an entry
the dictionary can serve is `SERVED_BY_LEXICON`. A spelling on a studio headword list that still
needs a published entry is `APPROVED_UNWRITTEN`. Other indexed spellings are `INDEX_NOT_APPROVED`.
Typed and selected words share the same dictionary-side approval check. An approved spelling
queues on lookup unless the caller explicitly requests a read-only lookup. Discover checks exact
recognition before routing a longer expression to passage resolution. For an indexed spelling
whose Wiktionary analysis supplies a writable headword in a writer language (the twelve the
studio writes: de en es fr it pt nl pl ru sv tr uk), a miss carries
`generation=ON_DEMAND`. Premium and Unlimited members can explicitly POST that spelling to
`/lexicon/{language}/requests`. The dictionary rechecks eligibility and uses the same queue and
publication notifications. A text written as an abbreviation is (points, a slash), and a few
letters Wiktionary calls a shortening, carry it too (see "What is said when nothing is found").
Names, fragments, other unknown input and unsupported languages have no on-demand action. Normal translation and dictionary fallbacks still apply. Suggestion requests themselves only read the dictionary.

On a standalone miss, Discover checks other languages for published entries, then exact indexed
words and inflections. For example, an Italian search for *lost the plot* can open the English
sheet for *lose the plot* while the entry is still unwritten. Guests and members studying the
matched language can be redirected. Other members see the matching language as a suggestion.

## Book word lookups

Published book text can carry a saved dictionary sense for a particular occurrence. Studio checks the chapter fingerprint before serving the ranges. The backend embeds each confirmed range in the reader HTML as a span with `data-sense-id`. The ranges of one expression that other words come between (*turned* the job *down*) also carry the same `data-sense-unit` number, which is unique within the paragraph; both readers light every piece when one is tapped. Web and mobile pass that ID to Discover as `senseId`. Discover resolves its current headword and verifies the entry still contains the sense. Missing matches use the ordinary lookup for the tapped text.

## Opening a word in context

Books and Discover open a dictionary sheet immediately, using a supplied sense UUID or
a completed Studio passage where available. The public passage endpoint reads the cache.
An explicit member action submits the source text to `POST /discover/resolve/{lang}`.
A Free member can try three targeted word requests per account. Whole passages require
Premium. See `ACCESS_MATRIX.md` for counting and polling. Opening a word never spends an attempt.
For a tap, both clients send the selected surface as `entry` and its zero-based Unicode
code point offset as `wordStart` in the exact `text` (GET lookup uses `context`). The backend
centers long excerpts on that occurrence and adjusts the offset before asking Studio.
Studio returns a sentence's `start` in the passage and sentence-relative `parts`.
Any component of a cached expression can reopen its sheet. A matched GET returns
`contextParts`, the half-open Unicode code point ranges of the expression in the original
`context` before whitespace normalization. Highlight every range, including separated particles. Omitting `entry` requests the
whole breakdown. A partial result cannot satisfy that request. Publication and edits
leave whole-chapter processing to the manual Studio command.

Studio shares passage jobs by text, language and resolver version. The selected sense appears
first with its original dictionary index. If identical surfaces have different senses, supply
the offset or the occurrence's known UUID to distinguish them. A text-only ambiguous selection opens the
ordinary sheet. Contextual translation uses the selected sense's target-language translations.

An expanded Discover breakdown can switch between definitions and translations.
POST `/public/discover/translations/{lang}/{fluent}` takes an array of up to 2,000 sense UUIDs
and returns their published translations by UUID in display order. The dictionary answers
`senseTranslations` in one read. The client keeps each occurrence separate and shows its
definition when it has no translation. Switching views never submits the passage to Studio.

A dictionary ranking (including a preferred inflection) doesn't establish a meaning in the
sentence. In Reader and Discover, an ambiguous word opened in context has no selected sense
until the reader chooses one or a confirmed match is available. An explicit unmatched result
also stays unselected.

A saved unit can include a grammar label, an explanation and a verb form. A word lookup
exposes these as `contextGrammar`. When opening a unit from a full analysis the clients
already have the note and pass its `verbForm` alongside the resolved sense. For English
verbs whose past and lemma have the same spelling, the sheet uses the dictionary's
matching past form recording and IPA for the verb senses. Other senses keep their own
readings. Without an occurrence the same sense can appear twice with different forms,
so no form is inferred.

The note's `ref` identifies a completed analysis and `index` selects the occurrence
in its list of grammar notes. Clients send only the reference to translate all
notes together into a fluent language. Studio caches these by language. English
remains available while the translation loads and if it fails. Translating a
saved analysis leaves the meaning, verb form and trial allowance unchanged.

Opening a word checks Studio's cache with 900 ms connect and read timeouts and retries
one connection or read failure. If both fail, the ordinary entry opens. Trial checks and explicit analysis use their normal
timeouts. The frequency badge is the Zipf stored on the entry, so it costs no request. A phrase, or a
word without a measure, has no badge.

**Model decision, 5 December 2026.** Sol is the minimum quality for lexical-unit discovery,
sense selection and missing-sense review. Use Sol by default. Opus is an approved alternative.
Do not route these stages to Luna under load or when a plan runs out. In the paired trial,
Luna skipped the pronouns and articles in the English passage. A reviewer asked only about
uncertain decisions and gaps never saw those skips. Requalify any new model against ordinary
word coverage, separated expressions and missing-entry and missing-sense cases.

## How a word is said: what leads, and the respelling (27 December 2026)

Two things reach a client beside each transcription, so that a reader who does not read the phonetic alphabet is
not left with `/ʃɪ.ˈbuː.kə/` alone.

**What tells a learner how a word of the language is said.** The Discover sheet carries `pronunciationGuide`, one of:

| value | what the client leads with | languages |
|---|---|---|
| `transcription` | the transcription | English, German, French, Portuguese, Dutch, Swedish |
| `stress` | the word with its stress marked (a reading's `reading`: рука́, àncora); the transcription is one tap away | Ukrainian, Russian, Italian |
| `spelling` | the spelling itself; the transcription is one tap away | Spanish, Polish, Turkish, Korean |
| `reading` | the reading in the language's own phonetic script (kana, pinyin) | Japanese, Chinese |

The backend keeps no list of languages for this. The table is the studio's (`prompting.PRONUNCIATION_GUIDE`). It
says what is shown, not what an entry keeps: a transcription is kept whatever the value, since the voices are driven
by it (`docs/TTS_IPA_FINDINGS.md`). The dictionary service names the value in every answer (`LexiconEntryResponse.pronunciationGuide`), and the sheet passes it on.
It is null when no lexicon entry stands behind the sheet.

**Syllables in the original spelling.** For English, Discover can give a pronunciation (including a matched
form) a `syllables` array. Its `text` parts join to the exact spelling. One has `stress: "primary"`, others
can have `"secondary"` or no stress. Web and mobile show the parts with middle dots and emphasize the stressed
syllable. The public dictionary page uses the same `WrittenSyllable` rule. The headword stays whole.

The dots follow that reading's IPA syllables, so a verb and noun like *record* can stress different parts.
`SpellingAligner` maps the sounds onto letters, splitting a doubled consonant between vowels (*hap·py*) and
keeping *ti* with the following vowel in *na·tion*. This is an approximation for pronunciation, independent
of line wrapping and word formation. Single syllables, phrases, missing stress and ambiguous alignments such
as a silent group on the boundary receive no extra line. No entry rewrite or model call is needed.

**Shared pronunciation text.** When accents of one reading have identical written syllables and stress,
show that guide once. If the IPA also matches, share it too and keep a labelled playback control for
each available recording. A difference in a boundary alone matters (*photography*). Keep alternative
readings and meanings distinct. The clients group the display only, so the API still gives every accent,
its pronunciation and its own clip.

**The respelling.** Each pronunciation on the sheet carries `respelling`: its transcription written out in the
letters of the reader's language (the sheet's `translationLanguage`), syllables parted by hyphens and the stressed
one in capitals: *shih-BOO-kuh* for an English reader, *ши-БУ-ке* for a Ukrainian one. `Respelling` makes it by
rule when the sheet is built; nothing is stored and no entry holds it. A syllable is read sound by sound, the
longest sound the table names first. The tables are `src/main/resources/respelling/<reader>.json` (English and
Ukrainian so far); their header says how a value is read (`alone`, `final`, `vowel`, `other`, `in`, `joins`).
There is no respelling for a reader whose language has no table, for a word of the reader's own language, or for
a transcription with a sound the table does not name (2 of some 500,000 distinct transcriptions on the day it was built,
both writer's slips).

A respelling is an approximation and the transcription stays the exact form: English letters cannot say /x/ or
/y/, so *Sprache* is *SHPRAH-khuh* and *Mühe* is *MUE-uh*.

How the tables were checked: a second model (GPT-6.2) was shown only the respelled words, 396 for each reader
across eleven languages, twice, and wrote down how a reader would say them; its transcription was compared with
the entry's. The stress came back right in about 98%. The first round found letters that English spelling habits
misread, and those were changed: *er* was read as in *her* (now *ehr*), *ge* as in *gem* (now *ghe*), *sown* for
Portuguese *-ão* as in *grown* (now *soun*). What remains is what the letters cannot say: *kh* read as *k*, *ue*
as *yoo*, a Ukrainian *е* for the English schwa. `RespellingTest` holds the rule to 319 real transcriptions.

A new reader language is one more table and its name in `Respelling.READERS`; have a second model read its
respellings blind before it ships.

## Follow-ups from the schema 4 assessment

These proposals reuse entries written with prompts v4.10 and v4.11. Neither learning feature requires regenerating the dictionary.

### Highlight a pronunciation in a passage

Web and mobile already show each reading's free-text condition. Keep that explanation for the learner. For automatic highlighting, first use the saved sense when it uniquely identifies a reading, as with English *bass* (fish or instrument). Some distinctions need other evidence. English *read* in “Yesterday I read it” needs the grammatical form because the present and past can share a sense.

For conditions that depend on neighboring words, pilot an optional named rule on a reading. Use one evaluator for both clients, with language-specific rules. Each rule can report *applies*, *does not apply*, or *unknown*. Highlight only when the available evidence selects one reading unambiguously. Entries with prose alone still display it.

Discover marks the reading a passage calls for with `matchesContext`. One rule does it for every word and language (`ReadingInPassage`), from what each reading says of itself in code; no word and no language is named in it.

- **`before`: Vowel or Cons.** The reading is the one said when the next word begins that way. *six amis* and *six oranges* use /siz/, *six livres* and *six héros* /si/; *un grand homme* uses /ɡʁɑ̃t/; *the apple* uses /ði/ and *the university* /ðə/.
- **`before`: Pause.** Nothing follows the word in its phrase: *Page six.* uses /sis/.
- **`weak`.** Another word follows: *I can swim* uses /kən/, *Yes, I can.* does not.

How the next word begins is `WordStart`: Discover looks the word up and reads its `initial` (Vowel, Cons, Impure or Both: how the word before treats its start), which the entry states wherever the first sound does not decide: in French a word in h, one that begins with /j/, /w/ or /ɥ/ (*les oiseaux* links, *les ouistitis* does not) and a vowel treated as a consonant (*onze*, *uhlan*). Where the entry states none it goes by the first sound of the form, or of the lemma, in the reading's own variety (*the herb* is /ðə/ in en-GB and /ði/ in en-US). In French and Italian an h or a glide without a value stays undecided, as do a value of Both and a form that begins unlike its lemma with a glide (*yeux*); elsewhere a glide is a consonant. A next word with an apostrophe inside goes by the part before it (*que l'homme*: the next word is *l'*). Examples and notes are never read.

Three things keep the rule from saying more than the passage tells.

- **A word changes only before a word it goes with**: a numeral or an adjective before a noun or adjective (*six ans*, *grand homme*; not *six et demi*, *grand et fort*), a pronoun before its verb (*vous êtes*; not *avec vous et moi*), an adverb before an adjective or adverb (*très utile*); any other word before whatever follows (*the*, *to*, *dans*).
- **The passage has to tell which lexeme of the word it holds**: *can* is a verb and a tin, *petit* an adjective and a child, *a* an article and a letter, and only one of each has the reading. It does when the reader's sense is known (a passage the studio has resolved carries it), when the word has one lexeme, when every lexeme says it the same way (*the*, *de*, *que*; *Page six.* is /sis/ for the numeral and the noun alike), or when the next word can only be one this lexeme goes with: *six amis* and *grand homme* are marked without a sense, *le petit a faim* is not (*a* is a verb too), and neither is *six livres* (*livres* is also a form of *livrer*) until the sense is known.
- **Nothing is marked** for a bare search, a word that stands in the passage twice or inside a hyphenated word, an unknown next word, a form of the word (*grands* has its own sound), or a reading with a note on who says it (casual /i/ for *il* before a consonant is what some say, not the reading of the passage). A reading that states nothing in code is never marked.

The codes are the studio's (`before` and `weak` on a pronunciation, prompt v4.14, its `docs/LEXICON.md`): ingest reads them from the clause the entries already had and adds the readings the commonest words lacked. Until 22 December 2026 this was a rule for the one word *six* with its three transcriptions written in the code (`FrenchSixPronunciation`), which also guessed /sis/ before *à* and an infinitive; that guess is gone. Both reader cards and both Discover screens render the same decision.

Mobile Discover and the reader follow the selected sense by its stable `index`, even when
a saved meaning appears first. A matching passage or inflected form takes priority among
the readings for that sense. Otherwise, they highlight readings specific to that sense or
its group. Readings shared by every sense stay neutral. Discover keeps the other sounds
available, while the reader shows only those applicable to the selection.

### Use form evidence when a sense is unresolved

Discover keeps the spelling searched or tapped alongside the dictionary headword. An exact inflection match can bring a single associated sense to the front (*Wörter* for individual words, *Worte* for an utterance). A saved sense takes precedence. If several senses remain possible, the ordinary order stays intact.

For each variety with a single matching IPA, Discover adds a pronunciation with the inflected spelling in `form`, its own clip if available and `matchesContext` set. Web and mobile can then highlight *œufs* /ø/ alongside the headword *œuf*. Two different sounds for the spelling within one lexeme and variety give none. No entry regeneration is required.

Since 23 December 2026 (`DiscoverLexiconMapper.matchForm`):

- a form that has no transcription but a spelling with the stress marked is given as a pronunciation too, with `ipa` null and the stressed spelling in `details.reading`, in the one variety the lexeme is transcribed in. Every stem-stressed present the studio lists for a regular Italian verb is such a form: *abitano* in a passage shows *àbitano* beside /a.bi.ˈta.re/;
- a spelling that is one lexeme's headword and a listed form of another (*couvent* the convent and *ils couvent* of *couver*; *abito* the suit and *àbito* of *abitare*) gives the form its sound as well, with the senses it belongs to, but without `matchesContext` and with no sense preferred: the passage has not said which word it is. Once the sense is known, only that sense's lexeme is read, and its form is marked as before.
- where the reader's word is the headword of some of the lexemes found, only those are read for its sounds: the others are there because they list the word as a form, and the sound of their headword is not a way the word is said. *them* shows /ˈðem/, /ðəm/ and /əm/ of its own entry and not /ˈðeɪ/ of *they*; *couvent* shows the noun's sound and the form /ˈkuv/, not /ku.ˈve/ of *couver*. An unmarked form row that only repeats one of the word's own readings is left out. The forms of pronouns, determiners and auxiliaries have entries of their own since that day (the studio's `docs/LEXICON.md`, "Prompt v4.16"), each with a `form_of` relation whose `features` say which form of the base word it is; Discover passes them on in `lexemes[].relations[].features`;
- two lexemes that say one spelling differently are both given, unmarked, each with its senses: *capitano* shows *capitàno* for *capitanare* and *càpitano* for *capitare*, and the one the sense belongs to is marked once the sense is known.

### Resolve word relations before using them in exercises

Studio includes a target lexeme UUID and homograph number on a resolved relation. Lexicon resolves the destination against its current rows when it serves the entry. Discover passes the destination's ID to web and mobile, which open and highlight its group and keep every meaning accessible. A plain or stale link opens the normal word sheet. Discover also passes the stored relation evidence as `why`, displayed beside the target on both clients.

### Additional information on the Discover sheet

Written readings are valid without IPA. The pronunciation's optional `details` keeps the reading, notation, spelling, Tokyo pitch accent (including zero) and pronunciation qualifier together. Different details keep readings distinct even when the IPA matches. Word structure and separability, word parts, spelling scripts and sense-specific spellings appear where supplied. Both clients show homophones.

The web and mobile form labels also explain animacy, definiteness, numeral type, possession,
pronoun type and reflexivity. A `form_of` link uses the same labels. For Spanish *las*, the
definite article links to *el* and the personal pronoun links to *él*.

The original usage frames stay visible alongside expansions from `patterns` showing open slots and constraints. Cues and gloss precision or ambiguity appear only when the corresponding passes have supplied them. Discover uses the requested translation language for glosses. These fields come from the existing dictionary response.

### Preserve sense identity through editorial changes

Cards, book occurrences and reports refer to a sense by UUID. Studio binds reviewed definition edits to the existing UUID and the wording the reviewer saw. Rebuilding the entry preserves that identity even after a complete rephrase. Whole-entry rewrites still use exact wording and then word overlap. Before a bulk rewrite, review uncertain matches, splits and merges explicitly.

### Pilot phrase and pattern recall in Review

A learner saves the **promise** sense of German *Wort*. That sense already has an example and the collocations *sein Wort geben* (give one's word) and *sein Wort halten* (keep one's word). A production review could show “Du kannst mir glauben, ich gebe dir mein ___” with the cue “give someone your word.” On reveal, show *Wort*, restore the sentence, and show both expressions. This practises producing the word in a phrase the learner can use.

A **collocation** gives typical word partners. A **pattern** also describes which parts can change. For *prevent someone from doing something*, “The rain prevented us ___ leaving” practises the fixed word *from*. “The rain prevented us from ___ (leave)” practises the required form *leaving*. An unrestricted blank after *from* has many valid answers, so it would make a poor automatically graded prompt.

Start with one optional prompt on an existing saved sense. Use its own attested example when the target occurs once, the blank is contiguous, and the cue supports a clear answer. Reveal the complete example and related phrases. Keep the usual review prompt where those checks fail. Add grammatical-slot exercises once the stored pattern and the example establish the expected form. Split expressions and prompts with several plausible answers can wait.

## Tour verification

[Coverage by feature](LEXICON_TOUR_COVERAGE.md) records the last reviewed run. From the backend
run `python3 scripts/lexicon-tour/run.py` with all four sibling repositories checked out,
Studio's Python environment and private writer outputs in place, Java 25, Docker, both clients'
npm dependencies and Playwright Chromium installed. Start the local English Angular app on
`http://localhost:9999` first. This is an opt-in integration test because the corpus is private.

The runner rebuilds only `target/lexicon-tour`. It reproduces Studio's documented tour from
the selected raw entries and compares the generated Markdown with Studio's copy. It adds
the two redirect destinations, a strict plural-only example and supplemental lookups for
fields absent from the feature tour. The supplemental entries are derived from the writers'
files in the build directory, as the tour's are, so a check reads what the files hold now and
does not wait for the server's derived copy; only the three whose redirect is a fact of the
whole corpus are taken from it. Two hand-written entries in `grammar-examples.json` cover
the Arabic root and Swahili noun class. The signed dictionary lookup also checks the machine
codes for a following consonant and a weak form before Discover renders the context text.
Studio publishes to an isolated Lexicon on loopback with a disposable PostgreSQL database.
The test calls the recognition and Discover controllers through MockMvc and the signed
dictionary client. It stubs unrelated dependencies including member data, tracking, translation
and frequency. It never requests entry generation.

Playwright replays the responses in the web app. Vitest mounts the mobile lookup screen with
React Test Renderer, the response parser and React Query, replacing the API and native host
controls. Both select senses to reveal more text. These checks cover the English UI and the
documented examples. Device layout, audio playback, authentication and deployment are outside
their scope.

Studio owns the assertions in `lexicon/tests/discover/`. Its ordinary test suite checks
every declared property against `fields.json`, including nested grammar, region, antonym
and morphological feature keys. Run `python3 lexicon/tour_contract.py` in Studio for this
check alone. The backend runner consumes the validated contract through its `--json` output.

When the Studio tour changes, review `checks.jsonl` and `additional.jsonl` alongside it. Each
line pins API values by path and expected text inside a particular reading, word, sense or
sheet. Indexes start at zero. A leading `!` forbids a snippet and `>` separates ordered snippets.
Titles match exactly. Optional `Web` and `Mobile` checks supplement shared expectations.
The runner fails on missing or reordered cases and mismatches. After a successful run copy
`target/lexicon-tour/coverage.md` to `docs/LEXICON_TOUR_COVERAGE.md` if it changed.

## Study decks

`/study-decks/{language}` stores private, named filters per learner. A deck is
evaluated on opening it and as the learner pages through it, with alternatives
inside a filter and all selected filters required on one meaning. The catalogue
in `study-decks.json` follows Studio's schema 4 labels, topics v2 and functions
v1. The dictionary's `deck` question reads current published meanings, joined
to Studio's signed sense classifications only for topic or function filters.
New meanings appear under ordinary filters at publication and under those two
filters after classification. See Studio's `docs/LEXICON_TOPICS.md`.

The filter sheet sends the current rules to `POST /study-decks/{language}/count`.
The dictionary's `deckCount` uses the same filter conditions as `deck` and
returns distinct headwords as `words` and matching senses as `meanings`
across the full result. A multiword expression counts as one headword.

Practice shows an example, definition and available translation. Keeping a
meaning creates a regular card with its sense key. Editing or deleting a filter
never changes those cards. Shared word lists at `/decks` stay independent.
