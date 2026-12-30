# Processor-backed edition reader — 2026-09-15

The product now selects companions by edition, not just language. A work can
contain an original, same-language adaptations and translations of their common
source. Publication still creates one Book per edition; it does not create or
approve processor content. Adaptation publication no longer settles translation
orders/jobs.

## Implemented contract

- `GET /public/books/{slug}`: `languageVariants` includes sibling/descendant
  editions of the same work, with `editionSlug`, `language`, `editionType`,
  `cefrLevel`, `sourceEditionSlug`. Withdrawn books stay excluded. This is a list
  of available editions, **not** a guarantee that every pair is aligned.
- `GET /public/books/{slug}/parallel-edition/{companionSlug}` selects exactly the
  requested edition, including same-language pairs. Reject self/different work;
  the processor validates actual correspondence. An unavailable processor pair
  becomes an explicit not-found response.
- Existing language-addressed/native endpoints remain available; Firebase
  bearer and browser-cookie boundaries are unchanged. Expo's edition picker and
  sentence-highlighting UI are a follow-up, not delivered here.
- Processor inherited-pair payload schema 2 carries stable block/group IDs,
  both texts and sentence spans, a pair revision, and optional sentence groups.
  Sentence groups contain zero-based `primary`/`secondary` index arrays and a
  `certain` flag. Many-to-many groups are intentional. No positional zipping.
- The product's HTML adapter emits `data-side="primary|secondary"` independently
  of `lang`, and preserves confirmed groups with `data-alignment`. Unicode
  code-point offsets are converted to JVM string offsets before escaping text.
  Uncertain/unmatched/missing alignment falls back to ordinary paragraph text.

## Verification and next work

Focused service tests and a real PostgreSQL repository test cover exact edition
selection, siblings, same-language levels, withdrawal, Unicode, escaping and
many-to-one rendering. The Angular browser test exercises the new endpoint and
click/keyboard highlighting, including a slow base-content response.

Next valuable slices:

1. Publish deliberately approved editions locally/staging and exercise the
   complete authenticated hand-off → catalogue → reader. Do not label the current
   B2-target Frankenstein draft verified B2: editorial level is still unset.
2. Carry processor chapter descriptions, computed difficulty/coverage and useful
   vocabulary through an explicit chapter DTO; build chapter navigation/SEO from
   those entities instead of scraping headings from HTML.
3. Add pair-eligibility discovery, source/revision and generation/review metadata
   to the product DTO, so unavailable pairs are not offered as reading choices.
   Keep editorial level separate from computed estimates and define override
   ownership before republishing richer metadata.
4. Expand the sentence preview to a chapter, then refine selected groups into
   clause spans; add Expo consumption. Do not generate every language/level pair.

Full Maven verification currently fails in pre-existing Firebase web-slice tests
because `LastSeenRecorder` is missing from their test context (14 context errors;
464 tests attempted, zero assertion failures, three skipped). Those authentication
files were not changed by this iteration. This is not a green full-build claim.
# Public chapter enrichment (2026-09-15)

`GET /public/books/{editionSlug}/chapters` requires a product catalogue entry and
fetches the processor's public, published-only chapter route. It returns an array
of `BookChapter`: `id` (UUID), `sequence` (the number used by HTML `chapter-N`
anchors), `title`, `analysisStatus`, nullable `cefrEstimate`, and `descriptions`
(ordered spoiler-free window descriptions, not a synthetic chapter summary).
`part` (25 December 2026) is null for a whole chapter. A chapter over 60,000
characters with no headings inside is cut by the Studio into parts of about
20,000, each a row here with its own `sequence`; such a row has
`part: {first, number, count}`, where `first` is the `sequence` of the part the
chapter begins with. That row carries the title. The later parts have an empty
`title`, so a client must not number an untitled row as a chapter of the book
when `part` is set.
No other row has an empty `title` (Studio `38a3020`, 25 December 2026): a
chapter the Studio holds without a title is served under a name it gives as it
answers, in the list and as `chapter_title` in the text alike. That is the name
the file has where the import missed it, else the book's title for the pages
before the story and for a book that is one text, "Notes" for the pages after
it, else "Chapter 7" in the book's own language ("Kapitel 7"), the seventh
chapter of the story. Clients show `title` as it comes. Their own words for an
empty one ("Chapter N" in the page heading and the web contents, "Untitled
chapter" on mobile) are reached only by a later part.
Which pieces make up a chapter is recorded where the file is cut (Studio
`Chapter.continues`) and sent with the publication and the import event, so no
client works it out (25 December 2026): `chapterCount` counts the author's
chapters, and `outline.chapters` lists each chapter as the `sequence`s of its
pieces, `[[0], [1, 2, 3], [4]]`. The backend keeps it (`BookOutline`) and says a
place as `{chapter, part, parts}` (`ChapterPlace`; `part` and `parts` are null
for a whole chapter): `place` on a shelf book and on book details,
`sourcePlace` on a saved word. `currentChapter`, `sourceChapter` and
`POST /books/{id}/progress?chapter=` stay the piece's number, which most books
count from 0; it is for links and is not shown. A saved word's place is worked
out once, when it is saved, from `sourceBookId` or, for the reader's own upload,
`sourceImportId`. A guide's `chapterCount` is of pieces, because its recaps link
to them.
The chapters served are the rows the Studio stores. For some hours on 25
December 2026 they were not (Studio `6d9f8e4`): *Effi Briest* and *Der Tod in
Venedig*, imported in pieces cut by size, were cut into their chapters as they
were served. The same day both were stored in those chapters, 36 and 5 in every
edition, under the ids they had been served with, and the serving cut was
removed (Studio `f085a8d`, `4aef6ea`). The backend needed no change either
time.
Only complete current chapter estimates and complete current descriptions appear.
These are AI estimates, not editorial CEFR overrides or learner measurements.
No private import data, recaps or staff evidence are exposed; GET never calls AI.

A reader's own upload is read the same way (25 December 2026), by its owner alone:
`GET /book-imports/{id}/chapters` and `/book-imports/{id}/chapters/{sequence}/vocabulary`
answer in these shapes, and Studio makes both kinds of book with one piece of code
(`api/reading.py`), so what is added to one is in the other. An upload has no level
estimates or descriptions, which are paid for per book.
`POST /book-imports/{id}/progress?percentage=` keeps the owner's place, returned as
`readingPercentage` (`progress` is the import's own). `vocabulary` on the upload is
null until its words are counted; Studio sends the import event again then.

Angular consumes this additive endpoint. Expo can use the same public metadata
without changing its Firebase bearer boundary; its reader integration is pending.
# Sentence mapping validation (2026-09-16)

Before emitting clickable sentence spans, the renderer validates both sides'
Unicode code-point offsets and complete, nonduplicated index coverage. Invalid
mapping or invalid companion offsets disable sentence highlighting on both sides
of that paragraph; book text remains readable. An uncertain/unmatched group is
valid data but is not rendered as a clickable correspondence.

## Chapter vocabulary (2026-09-16)

`GET /public/books/{editionSlug}/chapters/{sequence}/vocabulary` resolves a
non-withdrawn product catalogue edition, then the processor's published-only
chapter vocabulary resource. Unknown/unpublished chapters remain 404; a
temporarily missing/stale lexical artifact returns its explicit status, not
invented words. GET performs no NLP or provider request.

`ChapterVocabulary` contains chapter UUID/sequence, language, status, selection
policy, words and nullable provenance. Word entries contain dictionary lemma,
attested surface, source context, block ID, code-point offsets and frequency
band. Provenance includes the input hash, lexical processor version and spaCy
model/version. This is a curated subset of existing book useful-word candidates
occurring in the chapter, not an exhaustive dictionary or CEFR vocabulary band.

The processor retains chapter examples during its existing lexical pass; it
rejects stale hashes, fallback lemmas, wrong chapters and mismatched text ranges.
The public contract is additive; native clients may consume it through their
existing Firebase bearer transport. No changes to authentication or publication.

## Rights

At the start of a production the processor asks
`POST /internal/books/publications/rights-check` (signed like publications)
whether the work may be prepared: free in Ukraine and Germany. It holds a
PROTECTED work before any paid step, goes ahead on UNKNOWN or when the check
cannot be reached, and records the answer on the run. Publication checks again:
a work protected in UA or DE is refused with **409** and a short, self-explaining
`message`, which the processor shows verbatim. See `COPYRIGHT_AND_CATALOGUE.md`.

## The factory

The host that makes the books asks `POST /internal/books/factory/queue` for the
wanted works nobody is preparing, reserves one with
`POST /internal/books/factory/preparations` and pushes its progress to
`POST /internal/books/factory/preparations/{id}/status`, all signed like
publications. See `COPYRIGHT_AND_CATALOGUE.md`, "The factory".

## Live source ingests (2026-11-27)

`POST /internal/source-ingests/` takes two more optional fields from this
backend. `live: true` says a reader is waiting: the processor fetches and
splits the text on its live queue, does not wait for a library that is down,
and publishes the edition as soon as its sentences are split, with
`levelProvisional: true` and a stand-in `cefrLevel` in the publication.
`fallbacks` is a list of `{download_url, source_kind, source_page_url}`, other
free texts of the same book tried in order. The ingest status carries
`source: {kind, page_url, download_url}`, the text the edition was made from,
and reports `failed` with the publication's reason when the shelf refused a
live text. A publication without `levelProvisional` is a judged level. See
`COPYRIGHT_AND_CATALOGUE.md`, "Reading a book now (live)".

## The lexicon (2026-10-18)

Since 3 December 2026 the dictionary is the `almonium-lexicon` service's, in
the `lexicon` schema of its own database `almonium_lexicon`. Everything this
section says the backend takes or serves under `/internal/lexicon/...` and
`/public/lexicon/...` is that service's, at the same paths under
`https://lexicon.almonium.com/v1`,
with the same signature. The backend keeps `/public/lexicon/{language}/entries`
and `/suggestions`, which it answers by asking the service, and redirects
`/public/lexicon/clips/{id}` and `/public/lexicon/schema` there. The processor
reads the schema directly with its read-only login, now on `almonium_lexicon`.
`docs/LEXICON.md`, "One dictionary for both environments".

The service owns the dictionary, in the `lexicon` schema. Entries are
published to `PUT /internal/lexicon/entries`, signed like publications, with one
`{writer, entry, meta, built_at, zipf}` body or an array of them (`zipf`, the
headword's frequency from wordfreq, is optional). Since 2026-11-18 `entry` is
the clean entry of schema version 4 that the studio's `lexicon/ingest_v4.py`
derives from what a writer wrote, with the ids of its lexemes and senses; it is
checked against `src/main/resources/lexicon/entry.schema.json`, which
the studio's `lexicon/published_schema.py` derives from the writers'
schema. Entries of the older schemas are refused. `meta` is the writer's
`<headword>.meta.json`. Each entry is taken in its own transaction and
replaces whatever stood for its headword; pronunciations are updated in place
by variety, rank and form so audio clips keep pointing at them. A single entry
is refused with **400** and the schema's message; a batch answers **200** with
one result per entry. the studio's `lexicon/publish_entries.py` is the
loader. It signs with the backend's own `ALMONIUM_STUDIO_PUBLISHER_SECRET`,
exported or read from `.env`. That is the vault's
`almonium_shared.books.publisher_secret`, which the studio receives
under the same name.

Clients read `GET /public/lexicon/{language}/entries?text=` without
authentication: the lexemes the word names by headword or lemma, then those it
is a form of (`matchedForm` says which), and, when it is neither, those of the
entry that answers for the spelling (*colour* under *color*), each with forms, pronunciations,
senses, relations, `capabilities` and `provenance`; **404** when the word is
unknown.

### Pronunciation clips (2026-10-18)

The audio phase runs on the Python side: it asks the backend which
pronunciations have no clip, synthesises and verifies each one, and hands the
bytes back. The backend alone holds the bucket credentials and the rows;
readers fetch clips through it. Both internal routes are signed exactly like
`PUT /internal/lexicon/entries` (`X-Almonium-Studio-Timestamp` and
`X-Almonium-Studio-Signature`); the GET signs an empty body.

- `GET /internal/lexicon/pronunciations?language=fr&without=clip&limit=500&offset=0`
  answers a JSON array of `{id, lexemeId, headword, lemma, pos, formId, form,
  variety, rank, phonemic, reading, engineInput}` for the pronunciations of
  that language with no `audio_clip` row, ordered by headword then rank (with
  variety and id as tie-breakers, so offset paging is stable). `without` is
  required and only `clip` is accepted; `limit` is capped at 2000.
- `PUT /internal/lexicon/pronunciations/{id}/clips` takes
  `{engine, voice, model, pace, format, engine_input, status, duration_ms,
  transcript, character_cost, audio_base64}` and answers **200**
  `{clip_id, object_key, stored}`. `status` is `verified` or `unverified`;
  `transcript` is what the verifier heard when it differed; `character_cost`
  what the engine charged. **404** for an unknown pronunciation, **400** for
  bad or empty base64, an unknown status, a format other than `mp3_*`, or a
  missing field. The call also records `engine_input` on the pronunciation.

Clips are immutable, content-addressed and write-once. The object key is
`audio/{variety}/{voice}/{sha256 hex of "engine|voice|model|pace|format|engine_input"}.{ext}`,
pace rendered with two decimals (`1.00`) and `ext` taken from the format
(`mp3_44100_128` -> `mp3`). A submission whose key already exists writes
nothing (`stored: false`) and reuses the existing row, so the same rendering
submitted twice is one clip with one id; nothing ever deletes or overwrites an
object. One bucket is shared by staging and production.

Readers fetch a clip through `GET /public/lexicon/clips/{clipId}`, which
streams it with `Content-Type: audio/mpeg`, `Content-Length`, `Cache-Control:
public, max-age=31536000, immutable` and an `ETag` equal to the hash part of
the key; **404** when the row or the object is missing. In the entry response
each pronunciation carries `clips: [{id, engine, voice, pace, format,
durationMs, status, url}]`, verified clips first, where `url` is the path
`/public/lexicon/clips/{id}` for the client to prepend its API base to;
`capabilities.ipaAudio` is true when any pronunciation of the lexeme has a
verified clip.

## Character mentions

Studio resolves exact names and aliases from the approved cast for each edition.
Only cards unlocked strictly before the displayed chapter can match. The API
embeds escaped character details in the existing reader HTML, using the same
Unicode offsets as dictionary spans. Both readers open the same reminder.
Book access and country checks apply through the existing text endpoints.

## Vocabulary of an edition (2026-12-22)

Studio counts every headword of an edition with its frequency rank, in the lexical step and
without a model call (`docs/RUNBOOK.md` there, "Word counts"). `POST /internal/books/publications`
carries the summary as a nullable `vocabulary` (`VocabularyProfile`); the full list of headwords
and counts stays in Studio. The backend stores it in `book.vocabulary` (jsonb) and returns it as
`vocabulary` on book details (`GET /public/books/{slug}`, `GET /books/{id}`) and on every row of
`languageVariants`. The shelves do not carry it.

| Field | Meaning |
|---|---|
| `words`, `names` | words of the text, and how many of them are names |
| `headwords` | different headwords, names left out |
| `sentenceWords` | average words a sentence, nullable |
| `wordsFor95`, `wordsFor98` | how many of the language's most frequent headwords cover 95% and 98% of the text; null when the frequency list ends first |
| `coverage` | `[{words, share}]`: the share known at 14 vocabulary sizes from 500 to 30,000 |

It is null until an edition is counted. A live book is published first and announced again with
its counts, and a changed text loses its old counts until it is counted again. Compare editions
only within one language: German builds far more words from parts than English does. The shares
say nothing about grammar or sentence length, so clients call them vocabulary, not difficulty.

## Spelling of an English edition (2026-12-22)

Studio counts, for every English edition, the words British and American English spell differently
("colour" and "color"), from a fixed table and without a model call (`docs/RUNBOOK.md` there,
"Spelling"). `POST /internal/books/publications` carries the answer as a nullable `spelling`
(`EditionSpelling`). The backend stores it in `book.spelling` and returns it as `spelling` on book
details (`GET /public/books/{slug}`, `GET /books/{id}`) and on every row of `languageVariants`.
The shelves do not carry it.

| Value | Meaning |
|---|---|
| `en-US` | American spelling |
| `en-GB` | British spelling |
| `mixed` | the text uses both; only an English text taken in as it was printed can say this |
| `de-1996` | German as it is spelled since the reform of 1996 ("dass") |
| `de-1901` | German as it was spelled from 1901 until then ("daß") |
| `pt-BR` | Brazilian Portuguese ("está fazendo", "trem") |
| `pt-PT` | European Portuguese ("está a fazer", "comboio") |
| null | another language, too few telling words to say, or not counted yet |

Texts taken in (originals and human translations) are labelled, so `mixed` is a true description
of some of them. Texts Studio writes (levels, machine translations) are held to one spelling: a
level follows its original, and where the original spells both ways it takes the English its
author wrote (American where nobody knows); a translation into English is American. A value this
backend does not know is read as null, so a newer Studio never fails a publication over a label;
clients do the same.

### An original whose spelling was updated (2026-12-23)

One kind of original is respelled: a printing from the other side of the ocean (a British printing
of an American novel) that Studio put back into the English its author wrote, in today's spelling
and without changing a word. The publication then carries `spellingUpdated: true`; it is absent for
every other book. The backend stores it in `book.spelling_updated` (false by default) and returns
it as `spellingUpdated` on book details. Clients say so in one line beside the spelling label
("Spelling updated to modern American. No words were changed."), because the text is no longer
letter for letter what any printing had. The line says what was done and not whose the words
are: nobody compared the printing's words with the author's. `spelling` is then `en-US` or
`en-GB`, never `mixed`. Levels and translations never carry it: they are Studio's own writing.

### German (2026-12-23)

Studio counts German editions the same way, from the words the reform of 1996 respelled, and sends
`de-1996` or `de-1901` (`EditionSpelling.GERMAN_1996`, `GERMAN_1901`; the column holds the enum's
name, 16 characters at most). Every German text is in today's spelling: Studio puts an original
printed before 1996 into it where it stands, spelling only, and such an original carries
`spellingUpdated: true` with `spelling: de-1996`. Clients show no label for German, where there
is nothing to choose between, and say the one line for an updated original ("Spelling updated to
today's German. No words were changed."). `de-1901` is what an original says until it is updated;
clients show nothing for it.

### Portuguese (2026-12-23)

Brazil and Portugal differ in grammar and in words, not only in letters, so this label is the
variety of the text and no table decides it. Studio sends `pt-BR` or `pt-PT`
(`EditionSpelling.PORTUGUESE_BR`, `PORTUGUESE_PT`). An original says which Portuguese its author
wrote (asked once a work; Machado de Assis `pt-BR`, Eça de Queirós `pt-PT`). A level or a
translation Studio wrote is counted by how it says that something is going on ("está fazendo" in
Brazil, "está a fazer" in Portugal) and says the one it clearly is; one that goes both ways sends
null. What Studio writes in Portuguese is Brazilian, and a level follows its author. Clients show
the label ("Brazilian Portuguese", "European Portuguese") where they show the English one.
`spellingUpdated` is never sent with it: a Portuguese original is not respelled.

## Book sentences as dictionary examples (2026-12-24)

Studio picks sentences from published books and tags each with the dictionary meaning it shows
(`docs/BOOK_EXAMPLES.md` there). Studio keeps them. The backend stores none: it asks for a word
when a reader looks it up, keeps the books this reader may open, and answers the clients.

**What the backend asks Studio** (`StudioClient.bookSentences`, public, no secret):
`GET /public/examples/?language=<lower-case ISO code>&word=<the entry as typed, trimmed>`

```json
{"language": "en", "word": "bank", "examples": [
  {"senseKey": "<uuid>", "editionSlug": "dubliners-en-original-b1", "chapterSequence": 3,
   "blockId": "b-000123", "text": "We lay on the bank for some time without speaking.",
   "wordStart": 15, "wordEnd": 19, "clear": true, "score": 0.97}]}
```

`wordStart` and `wordEnd` are code-point offsets of the looked-up form in `text`, end exclusive.
`clear` says a learner can follow the sentence alone; `score` is Studio's own, higher is better.
The backend waits three seconds (`StudioClient.EXAMPLES_TIMEOUT`). A timeout, a 4xx, a 5xx or a
body it cannot read counts as no examples; a 404 is logged at debug, since a Studio that has not
released the route answers so. A row without a sense, an edition or offsets inside its text is
left out. An entry longer than 100 characters (`BookExampleService.LONGEST_ENTRY`) is not asked.

**What the clients get:** `GET /public/discover/examples/{lang}?entry=<word>`, no sign-in, always
200.

```json
{"entry": "bank", "language": "EN", "senses": [
  {"senseKey": "<uuid>", "examples": [
    {"text": "We lay on the bank for some time without speaking.", "wordStart": 15, "wordEnd": 19,
     "chapterSequence": 3,
     "book": {"editionSlug": "dubliners-en-original-b1", "title": "Dubliners",
              "author": "James Joyce", "cefrLevel": "B1", "editionType": "adaptation"}}]}]}
```

`senseKey` is the `key` of a sense on the lookup sheet (`/public/discover/lookup`, `senses[].key`).
The rules, in `BookExampleService`:

- An example stays only when its `editionSlug` is a published, not withdrawn book whose work the
  reader's country may read (`ReadingRights`, the check `GET /public/books/{slug}/text` makes).
  All the books are read in one query. Studio leaves private imports out; this is the second lock.
- Title, author, level and edition type come from the backend's book, not from Studio.
- Within a meaning: `clear` sentences first, then editions that are not translations (machine or
  human), then the higher `score`. One sentence a work, three a meaning
  (`EXAMPLES_PER_SENSE`).
- Meanings come in the order Studio's rows first name them. A meaning left with no sentence is
  absent, and no examples at all is `"senses": []`.

## Book summaries

Studio's 15-minute planner works through the published originals on the Claude
plan. It reuses current plot recaps and reads missing sections from the original.
A second pass must approve the article. A refusal withholds only the summary.
The public chapter descriptions stay spoiler-free. Studio owns the paid calls,
retry ledger and private evidence. See its `docs/CHAPTER_ANALYSIS.md`.

The backend reads two internal Studio GET routes with its existing
`X-Almonium-Studio-Secret` header. `internal/book-summaries/` lists work and
edition slugs, source hash, chapter count and language. The backend caches
this index for one minute. `internal/book-summaries/{workSlug}/` rechecks
the current edition and returns one approved article or 404. The public API
uses the same country checks as the book. A work slug, edition slug, hash
or count mismatch prevents access. The sitemap picks up newly released
summaries on its periodic rebuild, even if no book republication follows.

A book page offers the guide on every edition of the work in the guide's language, so an
adapted level links to the guide of the edition it was adapted from. The sitemap still
lists each guide once, under its own edition.

`GET /public/summaries/{workSlug}` retains the book, nutshell and chapter
links, including reader sequence zero. Studio guides add `language`, `quick`,
`detailed`, `ending`, `characters` and `themes`. The last two contain label
and explanation pairs. All copy is plain text. The three bundled pilot
summaries have no extended sections and yield to the Studio guide once listed.

## Book pitches (2026-12-26)

A pitch is what a reader is told to make them want a book they have never
heard of: `hook`, one line for the book's card (80 characters at most), and
`whyRead`, one paragraph for its page (two or three sentences) that says what
the book is about and why it is worth reading. It belongs to the work, so
every edition shows the same, and it is written in the interface's language
(English, the only one), not the book's. The description stays what it was:
neutral, in the book's language, and the only text a reader's own upload has.

Studio writes a pitch from the catalogue's facts of the work, has a second
model on another plan look up every claim about the world outside the story,
and sends only one that passed: `PUT /internal/books/pitches`, signed like a
publication, with `workSlug`, `language`, `hook` and `whyRead`. The backend
keeps one row a work and language (`book_pitch`); a newer pitch replaces the
one kept, and nothing removes one. Studio's `announce_library` sends them all
again to a backend that was emptied. See Studio's `docs/BOOK_PITCHES.md`.

Shelf rows (`BookDto`) carry `hook`; the book page's answer (`BookDetails`)
carries `hook` and `whyRead`. Both are null for a work without a pitch. The
clients show `whyRead` in place of `description` where there is one, and the
hook on the card.

## Book subjects (2026-12-26)

What a work is about is kept in the codes of a published subject list, so that
a list we add to later does not mean asking about every book again. The list
is Thema, version 1.7, which EDItEUR publishes for the book trade: codes for
genre (`FF` crime and mystery, `FM` fantasy), for the themes a story turns on
(`FXD` love and relationships, `FXL` death, grief and loss), for form (`FYB`
short stories, `DC` poetry, `DD` plays), and qualifiers for where (`1…`) and
when (`3…`) a story is set. A code is a prefix of the narrower ones under it,
so a filter on `FF` takes `FFC` and `FFD` with it.

Studio asks a model once a work for all of them and sends
`PUT /internal/books/subjects`, signed like a publication, with `workSlug`,
`scheme` (`thema-1.7`) and `codes`, the most telling first. The backend keeps
one row a work (`book_subjects`) and does not know the list: it stores the
codes as written, refusing only what is not shaped like a code. A newer answer
replaces the one kept whole.

Shelf rows (`BookDto`) carry `subjects`, the work's codes in the order sent,
and an empty list for a work nobody has described and for a reader's own
upload. The names a client shows for a group of codes are its own shelf names;
the list's own headings stay EDItEUR's, and are not copied into the clients.

## Switching reading levels

The web and mobile readers use the aligned, same-language editions in the
current source family. The original or translation is the base of its own
adaptations. Changing level opens the selected edition as the primary text,
so saves and progress belong to that edition. A translation companion remains
a separate choice.

For ordinary paragraphs and block quotes, both single and parallel HTML carry
Studio’s shared alignment UUID in `data-group` when available. This identifies
the passage across rewrites even if the sentences change. The switch keeps
the chapter sequence and looks for that group. Without a match the reader
uses the relative position in the same chapter. Paragraph counts and sentence
indexes are not correspondence keys. A partial edition may lack the current
chapter, in which case the reader stays in the current edition.
