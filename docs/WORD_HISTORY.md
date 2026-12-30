# Word history

A learner can open **Word history** in Discover, on a Reader word card and
after answering a Review prompt. The Review overview lists the whole language.
Choosing an entry there filters the history without counting another lookup.
This includes words the learner never kept. History is private to the signed-in
account. Clearing the device's recent search shortcuts leaves this history alone.

## What counts

| Evidence | When it appears | Effect on scheduling |
| --- | --- | --- |
| Shown on screen | A saved word was visible in the primary reading text after scrolling settled. Once per word per open book visit. | None |
| Looked up | A deliberate lookup displayed a result, including a miss. Suggestions, background checks and automatic retries do not count. | None |
| Requested translation | A reader requested a translation of a short selection or explicitly switched a word sheet to translations. | None |
| Saved | A learning item was created. Book title, chapter and saved context appear when available. | Enters the queue |
| Reviewed | The server graded a session answer or recorded a mistype correction. Meaning and form recall, hints, misses and confusions stay distinct. | The ordinary Review rules apply |

The system cannot infer that a visible word was read or understood. The
reader matches complete single tokens locally, case-insensitively. It does
not guess inflections, reconstruct phrases across markup or upload whole
pages. Explicit phrase lookups work. A translated selection belongs to that
selection, never to every word in it. The word limit is 255 characters.
Observations are best effort while online. Games are outside this release.

## API

Both clients use the usual authenticated API. The browser sends its session
cookie and CSRF header, the native app a Firebase bearer token. The caller
cannot supply another owner, timestamps or grades.

- `POST /encounters` takes a language, source (`DISCOVER` or `READER`), kind
  (`INSPECTED`, `TRANSLATED` or `DISPLAYED`) and an array of entries. Context
  (up to 2,000 characters), book title and chapter are optional. Only a
  Reader display carries a visit UUID and may batch up to 50 words. The
  database verifies ownership and deduplicates displays within that visit.
- `GET /encounters/{language}` returns `events` newest first and `more`.
  Supply `entry` to narrow to a spelling. Increase `offset` by the number
  returned to read earlier pages of up to 20 events.

Observations belong to the account and are removed with it. The timeline
reads saves and session grades from cards and review events, including those
already present. Deleting a card removes that card's save and review evidence
with it. Independent lookups and displays remain. No historical lookups can
be inferred from a saved card.

## Daily Read

Home opens **Your daily read** at `/read/daily`. Each signed-in learner can create one
private story per active language per local day. History keeps each story as written.
A bookmark marks it for easy return. Creating a story never adds a card or grades a review.

- `GET /daily-reads/{language}` returns today's issue when present, the learner's CEFR
  level (B1 when unspecified), interests and the number of available candidates.
- `POST /daily-reads/{language}` creates or returns today's issue. Both calls accept
  `offset` in minutes east of UTC, from −720 to 840. The server determines the date.
  Pass `queue=false` to leave all vocabulary out of the generation request.
- `GET /daily-reads/{language}/history` lists the newest 15 stories. Pass `saved=true`
  for bookmarks and `before` with the last day on a page for earlier stories.
  `GET /daily-reads/{language}/{id}` reopens one. `PUT /daily-reads/{language}/{id}/bookmark`
  with `saved=true` or `false` changes only its bookmark.

Generation is on demand. The model receives the language, level, interests, up to
five recent titles and, by default, up to 16 entries with short meaning hints.
Due words and recent difficulties come first. Items removed from review for
repeated misses are excluded. The writer chooses a compatible topic and words,
or writes from interests and level alone. With no interests it chooses an everyday
topic. The service checks the text for actual spellings before offering optional
highlights. A visible target counts as a Reader display, once per visit.
Any word can open the dictionary with its paragraph as context.

A single database claim covers concurrent devices without keeping a database
connection open across the model call. A busy request returns 409. A failed
attempt releases its claim, or the claim expires after two minutes if the writer
disappears. Provider outages return 503. A released request that received no
metered answer can reuse its attempt. Three rejected answers or expired
claims exhaust the day and return 429. The ops spend report
includes model usage even for answers rejected during validation. Its usage
records contain no learner or passage text.

## Planned passage practice

**Learn by heart** keeps the exact passage the learner chose. Start with
the complete text, hide selected queue words, then progressively remove
more words until the learner can write the passage from memory. Give
word-by-word feedback and let the learner reveal a word when stuck.
Track passage rehearsal separately from word review. A reveal or a passage
completion alone cannot establish unaided recall. Future comprehension
and production exercises should record the specific evidence they test.

## Words from your books

Review groups the signed-in learner’s saves by catalogue edition. A save adds
the existing learning item to the list immediately. Removing the card removes
it from the list. Looking up or seeing a word in another book leaves its saved
source unchanged. Private uploads have no stored catalogue edition ID.

- `GET /review/books/{language}` lists each edition with saved and due counts.
- `GET /review/books/{language}/{bookId}` returns that learner’s words, meanings
  and sentences. Group by printed chapter. Keep the original sequence (including
  zero) for opening a passage and practising the saves from that reader section.
  Saves without a printed chapter stay available under Other saves.
- `POST /review/books/{language}/{bookId}/sessions` starts a normal session
  with up to ten due items from that edition, earliest due first. The backlog
  is local to the book. The session uses the same cards and grading as Review.
- Practising at chapter end or revealing a meaning while browsing a collection
  happens on the device. Neither records a grade nor changes the schedule.
