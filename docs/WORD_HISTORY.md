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

## Planned reading practice

**Daily Read** uses the active review queue by default. Choose a natural
cluster of due or difficult words together with a compatible interest and
the learner's CEFR level. Keep discovery open on every word. When there is
no good cluster, offer an interest-and-level reading and say how it was
chosen. Allow that choice on demand too. Offer optional highlighting.
Opening a passage puts it in reading history. Bookmarking it and practising
it are separate choices.

**Learn by heart** keeps the exact passage the learner chose. Start with
the complete text, hide selected queue words, then progressively remove
more words until the learner can write the passage from memory. Give
word-by-word feedback and let the learner reveal a word when stuck.
Track passage rehearsal separately from word review. A reveal or a passage
completion alone cannot establish unaided recall. Future comprehension
and production exercises should record the specific evidence they test.
