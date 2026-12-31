# Access matrix: who can do what

**Last checked against the code:** 2026-11-28 (first chapters and requests for the rest: 2026-12-29)

This is the one place that answers "may a signed-out visitor, a Free member, or
a Premium member do X?" Every row says what the backend **enforces today**.
Where a decision or the pricing page says something different, the row says
so; the full list of disagreements is under [Open gaps](#open-gaps).

The reasoning behind the split (what should be free, what should be paid, and
why) stays in [ALMONIUM_FREEMIUM.md](ALMONIUM_FREEMIUM.md). Prices and checkout
live in [PADDLE_BILLING.md](PADDLE_BILLING.md). When you change a gate or a
limit, update this file in the same commit.

## The four kinds of visitor

| Who | How the backend knows |
|---|---|
| **Signed out** | No session cookie and no Firebase bearer token. Only `/public/**` answers (`WebSecurityConfig.PUBLIC_URL_PATTERNS`); every other route returns 401. |
| **Free** | Signed in, entitlement `FREE`. This is the default when there is no active subscription and no grant. |
| **Premium** | Entitlement `PREMIUM`: a paid monthly or yearly plan, a founding-member place (20 places, $80/year), or an operator grant. |
| **Unlimited** | Entitlement `UNLIMITED`: the `INSIDER` plan or an operator grant, for internal and QA accounts. The code counts it as Premium everywhere (`isPremium` means "not FREE"), and it has fewer limit rows. |

`EffectiveAccessService` is the only correct way to ask about a person's
entitlement: an operator grant overrides the plan, including downwards.

Legend: ✅ allowed · ❌ refused by the backend · 🔢 allowed up to a limit
(numbers in the next section) · 👁 view only.

## Matrix

### Books and reading

| Action | Signed out | Free | Premium | Notes |
|---|---|---|---|---|
| Browse the shelf, catalogue search, book pages, covers | ✅ | ✅ | ✅ | `/public/books`, `/public/catalog`, `/public/covers` |
| View author pages, series and missing titles | ✅ | ✅ | ✅ | `GET /public/library` lists only country-readable editions. Requests use the usual Wanted rules. |
| Follow or unfollow an identified author and receive new book alerts | ❌ | ✅ | ✅ | `GET /books/author-follows` and `PUT` or `DELETE /books/author-follows/{person}` apply to the current reader. |
| Read a published plot summary and chapter recaps | ✅ | ✅ | ✅ | `GET /public/summaries` omits country-blocked books. `GET /public/summaries/{workSlug}` applies the same 451 gate as reading. Withdrawn or replaced sources return 404. `GET /public/summaries/{workSlug}/{language}` is the same guide in the language of our translation of the book, under the same gate; it is 404 without the original's guide or once the translated edition has changed. `editions` in the answer names the texts a chapter can be read in: the guide's own, then its adapted levels cut into the same pieces. |
| Read a book's full text, chapters, chapter vocabulary and character reminders | ✅ | ✅ | ✅ | No plan check. Reading is subject only to the reader's country (from IP, answers 451); see [COPYRIGHT_AND_CATALOGUE.md](COPYRIGHT_AND_CATALOGUE.md) |
| Parallel text and companion editions | ✅ | ✅ | ✅ | |
| Level-adapted editions (B1/B2/C1) | ✅ | ✅ | ✅ | **Gap:** FREEMIUM says Free previews one chapter, and the pricing page sells "every book at your level" as Premium. Nothing gates it. |
| Read a level published as its first chapter | ✅ | ✅ | ✅ | The book's `sample` says how many of its chapters are here. Of a collection it is one story (`oneStory`), not always the first. No certificate: `POST /books/{bookId}/certificate` answers 409 until the whole book is here. |
| Ask for the rest of such a book | ❌ | ✅ | ✅ | `PUT`, `DELETE` and `GET /books/{bookId}/rest`: free, no monthly limit, one standing request a reader and book. The studio reads the list (signed `POST /internal/books/samples/requests`) and writes the most asked for first; it promises no date. When the whole book is published at the same address the reader is told once, in the app and by email. On staging the request is kept and nothing reads it. |
| Open a catalogue work that is not on the shelf yet (`POST /books/live`) | ❌ | 🔢 | 🔢 | 5 per reader per day on every plan (`app.books.live.daily-limit`) |
| Personal books (Reading, Favourites, Finished, Recent) | ❌ | ✅ | ✅ | Per learning language. Recent keeps the last 30 distinct reader openings. Removing a title or clearing history preserves progress and completion. |
| Reading progress, certificates of completion | ❌ | ✅ | ✅ | Anyone can view a certificate at `/public/certificates/...`. The place in a reader's own upload is kept too (`POST /book-imports/{id}/progress`); an upload earns no certificate. |
| Request a book translation | ❌ | 🔢 | 🔢 | Premium requests are counted first in the ops queue |
| Pay once to have a missing translation made now | ❌ | ✅ | ✅ | `POST /books/{bookId}/language/{language}/purchase` opens a single Paddle payment (not a plan). When it is paid the job starts by itself, with no operator and outside the month's translation budget; the edition joins the shelf for everyone. The request it opens is marked `paid`, costs none of the month's requests and cannot be withdrawn. The account's first payment comes with a month of Premium, for a reader who is neither a member nor under a grant (`GET /books/purchases/offer` says whether it would). A book of any length is sold, for the same price (the owner, 26 December 2026). The job for an original over 120,000 words (`app.books.edition-purchase.owner-yes-over-words`) does not start by itself: it waits in the `/ops` translation queue, where approving the pair starts it and declining it refunds the reader. The money goes back in full when the edition is not made: after 3 failed jobs, after 14 days without publication, when an operator declines the pair, or on a double payment. Levels are not sold this way yet. Web only: the store builds of the mobile app sell nothing. |
| Suggest a book for the library | ❌ | ✅ | ✅ | Premium suggestions are counted first in the ops queue |
| Import a private book | ❌ | ❌ | 🔢 | Its text, chapters and word lists are served to its owner alone. Free's limit is 0. **Gap:** the pricing page says "2 a month"; the backend allows 10 on the shelf at a time, with no monthly reset. |
| Report a rights problem with a book | ✅ | ✅ | ✅ | A signed-out visitor must leave an email; 5 per address per hour |

On staging the rows that make the processor work answer 409 for everyone: a private import, a
live book, and on `/ops`
a library ingest, a wanted book's start and a translation's approval. A payment for a missing
edition answers 409 there for everyone but an operator (admin): the money is Paddle's test money
and the translation is made for real by production's processor, so only an operator may try it
(`GET /books/purchases/offer` answers `sold: false` to everyone else, and no client offers it).
Staging reads production's library (`ALMONIUM_BOOKS_READ_ONLY`, `docs/CI_CD_OVERVIEW.md`).

### Dictionary (Discover / lexicon)

| Action | Signed out | Free | Premium | Notes |
|---|---|---|---|---|
| Read saved contextual senses in Books and Discover | ✅ | ✅ | ✅ | Public lookups and POST `/public/discover/resolve/{lang}` read completed results only. |
| Read grammar translations | ✅ Saved only | ✅ | ✅ | POST `/public/discover/grammar/{target}` reads saved notes. POST `/discover/grammar/{target}` can translate a completed analysis into a member’s fluent language without using another context attempt. |
| Find a word’s meaning in context | ❌ | 🔢 | ✅ | POST `/discover/resolve/{lang}` with a nonblank `entry` resolves a word in up to 2,000 characters. Free accounts have three attempts in total across languages and devices. GET `/discover/context-allowance` returns `premium` and `remaining` (only meaningful for Free). |
| Read a saved passage translation | ✅ | ✅ | ✅ | POST `/public/discover/translate/{source}/{target}` reads the sequence of sentences for the language pair. A miss returns an empty list and never calls a model. |
| Translate a passage | ❌ | 🔢 | 🔢 | POST `/{product}/translate/{source}/{target}` on explicit request in Discover, Reader or the Chrome extension (`discover`, `reader`, `extension`). Reader and extension selections can reuse a public answer, but new ones are private to the account. Up to 2,000 characters per passage. Google Cloud Translation receives the sentences together. The allowance is 10,000 new characters per account over 24 hours and 20 fresh requests per minute, shared across products, languages and devices. Saved results and failed calls cost no allowance. Reaching either limit returns 429 for new translations. |
| Resolve a whole passage | ❌ | ❌ | ✅ | POST `/discover/resolve/{lang}` without an entry. Studio shares results and queues gaps for enrichment. |
| Look up a word, word frequency | ✅ | ✅ | ✅ | `/public/discover`. A signed-in member's active and fluent languages steer the result when the language asked for is missing. A miss falls through to an external provider for everyone, with no limit. Only an exact approved unwritten headword queues automatically on lookup, for everyone; there is no limit per reader or per day (the service's 300 a day was removed on 5 December 2026). |
| Browse prefixes and suffixes | ✅ | ✅ | ✅ | GET `/public/lexicon/{language}/affixes`. No account data or generation. |
| Book sentences that show a looked-up word | ✅ | ✅ | ✅ | GET `/public/discover/examples/{lang}?entry=`. Sentences from published books under the meaning each shows, at most three a meaning. Only books the reader's country may open, by the same check as the book's text; a private import never appears. |
| Explicitly generate an eligible indexed entry | ❌ | ❌ | ✅ | Authenticated POST `/lexicon/{language}/requests`. Effective Premium includes Unlimited. The dictionary checks eligibility and deduplicates by canonical headword. |
| Browse the public dictionary and read headword pages | ✅ | ✅ | ✅ | `/public/dictionary` and its language and entry pages. Exact published entries only. A miss initiates no work. Each meaning may show up to three passages from published books available worldwide. |
| Dictionary entries, suggestions, pronunciation clips, entry counts per language | ✅ | ✅ | ✅ | `/public/lexicon`. On web and mobile, dictionary and reader speakers use device speech when a clip is missing or fails. This includes alternate readings and requires no Premium plan. |
| Word audio (`/lang/...`) | ❌ | ✅ | ✅ | No plan check. **Gap:** the pricing page sells "audio in every variety" as Premium. |
| Report a dictionary entry, compare entries | ❌ | ✅ | ✅ | |

### Learning

| Action | Signed out | Free | Premium | Notes |
|---|---|---|---|---|
| Browse and practise dictionary decks, save private rules | ❌ | ✅ | ✅ | `/study-decks/{language}` scopes saved rules to the learner. Set-aside languages are read-only. Practice leaves the schedule alone. Keeping a meaning uses the usual card API. |
| Create a [Daily Read](WORD_HISTORY.md#daily-read) | ❌ | 🔢 | 🔢 | One private story per active language per local day on every plan. Up to three attempts. Provider outages without a metered answer do not use an attempt. Reopening history and managing bookmarks are free. |
| Record and read personal [word history](WORD_HISTORY.md) | ❌ | ✅ | ✅ | `POST /encounters` and `GET /encounters/{language}` use the signed-in account only. Guests can still use public lookup. |
| Save words and cards | ❌ | ✅ | ✅ | **Gap:** Free's limit of 100 saved words is decided and shown on the membership page, but the backend does not enforce it (it has no limit key for it; see `almonium-fe/src/app/models/plan-offer.ts`). |
| Review sessions, learning stats | ❌ | ✅ | ✅ | Includes [Words from your books](WORD_HISTORY.md#words-from-your-books) and practice from saved sentences. |
| Target languages on the account | ❌ | 🔢 | 🔢 | How many may exist at all, the same on every plan |
| Target languages active at once | ❌ | 🔢 | 🔢 | When a member downgrades, extra languages are switched off, never deleted |
| Fluent (bridge) languages | ❌ | 🔢 | ✅ | |
| Practise with the fluency trainer | ❌ | 🔢 | 🔢 | POST `/fluency/{language}/prompts` (three exercises) and `/feedback` or `/feedback/stream` (NDJSON drafts followed by final feedback, 400 characters). Active target only. Use a fluent language or the target for explanations. |
| Revisit or forget recurring fluency patterns | ❌ | ✅ | ✅ | GET `/fluency/{language}/reviews?bridge=…` and DELETE `/fluency/{language}/reviews/{id}` only for the signed-in learner’s active target. Neither operation spends an AI check. |
| Chat with Almo | ❌ | 🔢 | 🔢 | 10 replies on Free, 60 on Premium and Unlimited per rolling 24 hours, shared across languages and devices. |
| Play Higher or Lower | ✅ | ✅ | ✅ | Words from `/public/play/higher-lower/{language}/words`, no limit. A signed-in member's best run per language is kept (`/play/higher-lower/bests`); a guest's run is not. Nothing touches the deck or review. |
| Play the card game (Forbidden Library) | ❌ | ✅ | ✅ | Rooms under `/cardgame/rooms` and the table's socket at `/cardgame/ws` need a signed-in member; no plan limit. Only the host adds bots, empties a seat or starts. A bot may play an absent member's seat when that member or the host says so. A member who is not seated may watch a table by its id and sees no hand. Nothing touches the deck or review. See `docs/CARDGAME.md`. |

### Sharing and social

| Action | Signed out | Free | Premium | Notes |
|---|---|---|---|---|
| View a shared card or deck | 👁 | ✅ | ✅ | `/public/shares` |
| Add words from a shared card or deck | ❌ | ✅ | ✅ | Free is held to its one active language |
| Share a dictionary word or one meaning | ✅ | ✅ | ✅ | From Discover or from the public page itself. The link is that page, `/dictionary/{language}/{word}` with `?sense=` or `?via=share`, with its picture at `/preview.png`. No account data is in it. |
| Share a card or deck | ❌ | ✅ | ✅ | Every card and deck has a public link (`publicId`, `shareId`) on every plan. **Gap:** the pricing page sells "share word packs with friends" as Premium. FREEMIUM says Free may receive packs but not create them. Nothing gates it. |
| View public profiles | 👁 | ✅ | ✅ | `/public/profiles` |
| Friends, chat with friends, notifications | ❌ | ✅ | ✅ | Premium only shows as a badge (avatar, chat, share card) |

### Account and billing

| Action | Signed out | Free | Premium | Notes |
|---|---|---|---|---|
| Sign up, verify email, reset password | ✅ | — | — | `/public/auth`, rate-limited per address |
| See plans, prices, founding places left | ✅ | ✅ | ✅ | `/public/plans`, `/public/billing`, `/public/founding-members` |
| Subscribe, manage or cancel a subscription | ❌ | ✅ | ✅ | Paddle |
| Pay once for a missing edition | ❌ | ✅ | ✅ | Paddle, a single payment; see "Books and reading" |
| Send feedback | ✅ | ✅ | ✅ | Rate-limited |
| Operations console (`/ops/**`) | ❌ | ❌ | ❌ | Admin role only, whatever the plan |

## Limits

These are the `plan_limit` rows, read from a fully migrated database on
2026-11-28. A missing row means no limit.

| `PlanFeature` | Free | Premium | Unlimited | Enforced in |
|---|---|---|---|---|
| `MAX_TARGET_LANGS` (on the account) | 10 | 10 | 10 | `LearnerService` |
| `MAX_ACTIVE_LANGS` (at once) | 1 | 3 | no limit | `ActiveLanguageService` |
| `MAX_FLUENT_LANGS` | 1 | no limit | no limit | `UserService` |
| `MAX_BOOK_IMPORTS_ON_SHELF` | 0 | 10 | 10 | `UserBookImportService` |
| `MAX_TRANSLATION_REQUESTS_PER_MONTH` | 1 | 3 | 3 | `TranslationOrderService` |

The word-context trial is enforced separately by `ContextTrial`. A fresh submission uses one attempt even if the completed analysis has no exact match. Different occurrences of a repeated word are separate requests. Cached results and repeat polls for the same occurrence within three minutes cost no additional attempts. Rejected submissions and reported failures release the reservation. Premium and Unlimited bypass the counter.

Fluency reviews use only completed corrections with a practice prompt. The review table keeps a pattern key, a short category, the latest generated exercise, its level and language, and up to eight learner-specific fingerprints for duplicate detection. It does not store submitted sentences. Two distinct examples qualify a pattern. Up to three matching the current level and explanation language appear when the trainer opens. Practising the specific pattern successfully or choosing **Forget pattern** clears its record. The shared exercise pool remains generic.

With memory enabled for an active language, a completed Almo turn can contribute one mistake from the learner’s latest message to the same fluency reviews. A repeated sentence across chat and writing counts once. The optional `bridge` on a reply selects a fluent language for the generated exercise. This uses the existing chat call and spends no trainer checks. Pausing memory stops new contributions from that chat. Existing review records can be removed in the trainer. The chat’s visible correction style and the explicit confirmation for saving personal notes are unchanged.

Almo uses `almo.free-daily-message-ceiling` (10) and `almo.daily-message-ceiling` (60) with effective access, including grants. Only completed replies count, including redirects back to language practice. Clear code requests, attempts to override instructions and messages over 1,200 characters can receive a local redirect without spending model tokens. Redirects never affect vocabulary reviews. Pending requests reserve a place and failed attempts release it. Channel setup, reply responses and `GET /almo/chats/allowance` return the limit and the next available time when full. Each place opens 24 hours after the corresponding turn began.

On `POST /almo/chats/{language}/replies?stream=true`, the requesting tab can see a checked reply preview before the final reply receipt. Only the final message is stored in Stream. Previews have no separate allowance, memory or review effects.

Every signed-in plan can customize Almo at `GET` and `PUT /almo/chats/{language}/preferences` for an active language without spending a reply. Languages use the account personality (initially Friendly) unless the learner chooses an override. A change to the shared personality affects only languages following it. Corrections and reply length always belong to the current language.

Almo memory is available on every signed-in plan. Personal notes are shared across the account. Language notes stay in their target language. New notes default to personal, and Almo suggests the language scope for specific learning goals. Learners can change the scope before saving. A reply may suggest a quote from the latest learner message. Only a learner's explicit save writes notes. Managing them at `GET` and `PUT /almo/chats/{language}/memory` costs no replies. Pausing a chat stops recall of both kinds of notes and suggestions in that chat. Clearing notes leaves chat history and review progress intact. The editor must send both revisions it read, so a stale tab cannot restore deleted notes. A set-aside language still allows reading, pausing and removal.

Limits that do not depend on the plan:

| Limit | Value | Where |
|---|---|---|
| Almo memory | 8 personal notes plus 8 per learner language, up to 140 characters each | `AlmoMemory` |
| Fluency trainer | 10 requests per rolling minute per signed-in account, shared across both operations and languages, per server instance | `FluencyService` |
| Live books | 5 per reader per day | `app.books.live.daily-limit` |
| Rights reports from signed-out visitors | 5 per email address per hour | `learning.rights` |

## Open gaps

Each of these needs either a backend gate or a change of copy. Keep this list
current: delete an item when it is resolved.

1. **Saved-word cap.** Free's 100 is decided and shown on the membership page,
   but nothing enforces it. FREEMIUM calls it "the load-bearing limit".
2. **Level-adapted editions.** Sold as Premium and planned as "preview one
   chapter" for Free, but open to everyone, including signed-out visitors.
3. **Audio.** Sold as Premium ("audio in every variety", "narrated
   audiobooks"), but word audio is open to every signed-in member and
   pronunciation clips are public.
4. **Creating share links.** Sold as Premium, but open to Free.
5. **Book import allowance.** The pricing page says "2 a month"; the backend
   allows 10 on the shelf at a time.
6. **Active languages for Premium.** The backend allows 3. The pricing page
   follows the backend, but the shared card and shared deck pages say "Member
   covers five" (`shared-card.component.html`, `shared-deck.component.html` in
   `almonium-fe`).
7. **"Unlimited new entries in all 328 languages", "10% off printed
   editions".** Nothing in the backend distinguishes either by plan.
8. **AI dessert stories (Free 3 a week).** Listed in FREEMIUM, not built.
9. **Cross-device sync as a Premium feature.** Listed in FREEMIUM. Every
   account syncs, because all state lives on the server.
10. **Discover provider calls.** A lookup that misses the dictionary calls an
    external provider for anyone, signed out or not, with no limit.
    Since 4 December 2026 it also asks for the missing entry to be written
    (a paid model call), again for anyone, with no ceiling: the dictionary
    service's 300 words a day was removed on 5 December 2026. A visitor who
    scripts lookups can have entries written as fast as the writer's three
    places allow, some 18 a minute, out of the plan the list writers share.
    `RATE_LIMIT_POLICY.md` is a proposal; most of it is not built.
11. **No single limits table for yes/no features.** Numeric limits live in
    `plan_limit`, but on/off gates such as whole-passage resolution are `isPremium` checks in each service. FREEMIUM's Enforcement
    section asks for one place.

## Where the truth lives

- Signed-out access: `src/main/java/com/almonium/config/security/WebSecurityConfig.java`
  (`/public/**` is open, everything else needs a signed-in user).
- Entitlement: `subscription/service/EffectiveAccessService.java`.
- Numeric limits: the `plan_limit` table (Liquibase patches under
  `db/changelog/changes/patches`), read through `PlanValidationService`.
- On/off Premium gates: search for `effectiveAccessService.isPremium`.
- Copy shown to users: `almonium-fe/src/app/models/plan-offer.ts`
  (`paidTierFeatures`) and the matching mobile screens.
