# Almonium: competitive edge, feature by feature

**Date:** 2026-09-05 (revised; first written 2026-07-28; receptive/productive
claim corrected 2026-12-22, Iterum and Lexo reviewed 2026-12-31)
**Competitor set:** Readlang, LingQ, **Langua**, Beelinguapp, Migaku,
Clozemaster, Language Reactor, Anki, Lute, Doppeltext / farkastranslations, Iterum, Lexo
**Scoring:** Uniqueness and Value are 1–5. Cost is marginal cost to serve, not
build cost.

---

## The scoreboard

| Feature | Who already does it | Unique | Value | Marginal cost | Verdict |
|---|---|---|---|---|---|
| **Confusion-aware wrong answer** ("that means B") | Nobody I could find | 5 | 4 | ~0 | Highest edge per hour of work in the whole product |
| **Multi-fluent-language meaning triangulation** | Nobody | 5 | 3 general / 5 polyglot | ~0, cached | Real novelty, narrow audience, cheap to keep |
| **AI level-adapted editions** (read *Frankenstein* at B1, step up to B2) | Lexo offers novels from A2 to C2 | 2 | 5 | $1–5 per book per level | Show how easily a reader can try another level |
| **Receptive vs productive learning intents** | Iterum measures recognition and production. Anki schedules reversed cards separately; **Qrim** (open source, pre-release) stores separate receptive and productive cards. Compare what happens when recall fails | 3 | 5 | ~0 | Deepest idea you have, hardest to put on a landing page |
| **Paraphrase rotation** (anti shape-memorisation) | Nobody | 4 | 4 | ~0, precomputed | Cheap, demoable, fixes a pain every SRS user feels |
| **Phrase-level coloured alignment** | Nobody at scale | 4 | 3 | moderate, per pair, one-time | Your best screenshot |
| **Word encounter history** ("first seen in ch. 3, confused with X") | Nobody | 4 | 3 | ~0 | Emotional differentiator, nearly free |
| **Progressive graded hints** | Some SRS apps have a hint field; none grade the assistance | 3 | 3 | 0 | Minor but distinctive |
| **High-density generated rehearsal texts** | Some AI lesson generators; density targeting is rare | 3 | 4 | cents | Needs validation before you invest |
| **Frequency as learning priority (0–100)** | Iterum shows frequency at lookup, Migaku ships frequency lists, LingQ counts known words, Clozemaster orders by frequency | 2 | 3 | ~0 with `wordfreq` | Presentation edge only. Do not claim invention |
| **Paragraph-aligned parallel reading** | **Beelinguapp**, LingQ dual text, Doppeltext, farkastranslations, Lute | 2 | 4 | one-time, cheap | Demo asset, not a moat. See below |
| **Dessert story from the words you just failed** | **Langua** generates stories featuring your saved words, and drills the words you struggled with after a chat | 2 | 4 | fractions of a cent | Ship it, your trigger is better. But it is no longer a claim |
| **Sharing cards and packs with friends** | Anki shared decks, Quizlet, Memrise community | 2 | 4 | ~0 | Valuable as an acquisition loop, weak as a novelty claim |
| **Custom EPUB / text import** | Readlang, LingQ, Migaku, Iterum | 2 | 5 | $1–5 per book | Table stakes. Credit-gate it |
| **Native mobile apps** | LingQ, Beelinguapp, Clozemaster, Iterum and Lexo have them. **Readlang does not** | 2 | 5 | dev time | Genuine gap against Readlang specifically |
| **Click-to-translate in reader** | Readlang, LingQ, Migaku, Language Reactor, Iterum | 1 | 5 | ~0 cached | Table stakes. Must be excellent, cannot be a selling point |
| **Due-queue-seeded conversation** | **Langua** vocab chats weave your saved words into the dialogue on purpose | 1 | 4 | cents | Shipped elsewhere. Build it because the loop needs it, not to lead with it |
| **Save a word from context, with a context-aware gloss** | Readlang, LingQ, Migaku, **Langua**, Iterum | 1 | 5 | ~0 | Table stakes across reading *and* speaking apps now |
| **Browser extension** | Readlang, Language Reactor, Migaku, Toucan, Iterum | 1 | 4 | ~0 | Table stakes for this niche |
| **Games / PvP** | Quizlet Live, Clozemaster, Duolingo | 1 | 2 | dev time | Park it |
| **Chat** | WhatsApp, Telegram, Discord | 0 | 1 | hosting | Keep, never market |
| **Conversation practice with an AI partner** | Langua, Talkpal, Praktika, and a dozen more funded by people who are not you | 0 | 4 | per-minute voice | Not your fight. Do not enter it |

---

## The first uncomfortable finding: parallel text is a shipped category

**Beelinguapp** is a parallel-text app with over four million downloads, sixty
thousand store ratings, and parallel text as its entire stated method. It ships
native-narrated audiobooks with karaoke-style synchronised scrolling across
roughly fourteen to twenty-three languages.

Your belief that only hobby projects did parallel reading is wrong, and any
marketing that claims parallel reading as your unique idea will be corrected by
the first commenter on Reddit.

What Beelinguapp does **not** do, and this is where you survive:

- No vocabulary lifecycle. It explicitly markets "no memorisation and no
  flashcards needed."
- No spaced repetition, no memory state, no confusion tracking.
- Short stories, news, and fairy tales rather than full novels.
- Level-graded original content rather than level-adapted real literature.
- No import of your own books.

So the honest framing: Beelinguapp is parallel reading **as the destination**.
Yours is parallel reading **as the entrance to a memory system**. Say that.
Do not say you invented the format.

---

## The second, worse finding: Langua already ships the loop

**Langua** (by LanguaTalk, a human-tutor marketplace that pivoted to lead with
AI) was not on the original list. It should have been. Its own feature list
includes, shipped today:

- Save words and phrases from anywhere in the product, with **context-aware**
  translations.
- Spaced-repetition flashcards generated **from your conversations**.
- Vocab-focused chats where the AI deliberately weaves your saved words back
  into the dialogue for practice.
- AI-generated stories featuring your saved words.
- Post-chat practice on the words you struggled with.

That is the dessert story, the due-queue-seeded conversation, and
save-from-context capture. Three things this document previously scored as
nobody-does-it are somebody-does-it, and that somebody is one product.

One distinction is worth keeping, because it is real. Langua generates stories
from your **saved** words. The dessert story generates from the words you **just
failed, in this session** — the loop closes minutes after the failure that
opened it, and the learner can feel it close. That is a better trigger, and you
should describe it exactly that precisely in the product.

It is still not a landing-page headline, because the one-sentence version of
both products is "it makes stories out of your words," and that sentence is
taken. A trigger difference is something a user discovers and likes on day
three. It is not something that wins an argument in a comment thread on day one.

It is not that the category has figured this out. A reviewer who tested five AI
speaking apps rates Langua's review system the deepest of the group, notes that
**Talkpal** has no vocabulary review at all, and that **Praktika** lets you save
words and then gives you no way to review them. Langua is the exception, not the
baseline. But an exception that exists is an exception a Reddit commenter will
name.

**Langua is a closer competitor to the overall Almonium vision than Readlang
is.** Readlang overlaps on the reading surface. Langua overlaps on the *idea* —
that a word met in context should be captured, reviewed, and fed back into
generated content.

What Langua does **not** do, and this is where you survive:

- **Voice-first.** The conversation is the product; text is support material.
- **Podcasts, videos, and transcripts** as content. No books, no full novels, no
  parallel text, no level-adapted editions of real literature.
- **No confusion detection.** Wrong is wrong, same as everyone else.
- **One bridge language.** No multi-fluent triangulation.
- **No receptive/productive split.** Knowledge is still one number.
- **No sharing between friends.**

The framing that survives: Langua is a memory loop wrapped around a
**conversation**. Almonium is a memory loop wrapped around a **text**. Both are
the same machine bolted to a different primary surface, and the surface is the
entire difference. Claim the reading. Do not claim the loop.

*(Sources for the above: Langua's own feature pages at languatalk.com, and
Lingtuitive's five-app comparison of AI speaking apps.)*

---

## Iterum and Lexo

Reviewed 31 December 2026 using public pages and store listings. The product
descriptions below are vendor claims. The suggested tests are proposals.

### Lexo

[Lexo](https://trylexo.co/) sells AI adaptations of classic novels. Readers
can try chapter one without an account, then buy a particular language and
level. Lexo says it prepares many editions on first request, delivers chapter
one while the rest is being made and marks that reader’s copy as a first
edition. Its advertised 80+ languages include some without narration.

**Try first — let readers choose by reading.** [Lexo’s level guide](https://trylexo.co/levels)
shows how the same story changes across A2–C2. On one Almonium book page,
show the same opening scene in two or three published levels in the reader’s
target language. Keep the scene fixed as they switch. Let them continue
directly in the version they picked. Compare the share who finish chapter
one with and without the preview. Watch for readers immediately
switching back, a sign the sample may misrepresent the rest of the book.

[Almonium already opens published levels to guests](ACCESS_MATRIX.md)
where rights permit. Keep that advantage over Lexo’s extra charge per level.
For partial editions, label the available chapters and offer the existing
request for the rest. Our queue gives no delivery date.

**How the covers work.** The [web catalogue](https://trylexo.co/books) uses
four HTML/CSS layouts. A tiled cloth texture takes the book’s colour. One
foil gradient runs across the live EB Garamond lettering, rules and a masked
SVG emblem. That shared highlight makes the whole face look stamped in one
pass. The [Pride and Prejudice](https://trylexo.co/emblems/pride-and-prejudice.svg),
[The Jungle Book](https://trylexo.co/emblems/the-jungle-book.svg) and
[Treasure Island](https://trylexo.co/emblems/treasure-island.svg) files contain
paths without credits. The artist and production method are unverified.

For Almonium, try one original emblem per work with our own typography and
palette. Reuse it across translations so readers can recognise the story
even when the title changes. Check a long translated title at shelf size.

### Iterum

[Iterum](https://iterum.space/?lang=en) is a Ukrainian vocabulary app.
Its [mobile listing](https://play.google.com/store/apps/details?id=com.iterum.android&hl=en)
describes practice from articles, YouTube and books. Smart Review takes
account of direction, accuracy and response time. A learner can recognise
a word, fill a gap and write a sentence with it. Measuring recognition and
production is already part of a competitor’s pitch.

**Borrow the option to organise later.** In the [browser extension](https://addons.mozilla.org/en-US/firefox/addon/iterum/),
save straight to an inbox. Creating a deck for that page later brings earlier
saves along. A saved subtitle can take the learner back to the moment it was
spoken. The useful detail is how little planning the first save requires.

Start with books. [Word history](WORD_HISTORY.md) already records the book,
chapter and sentence when available. At chapter end, offer “Review the 5 words
you saved here” with a way back to each passage. Use the existing items and
their review history. Measure the share of readers who complete a
first review within a day of saving. Keep the Chrome extension’s promise to omit page URLs and
titles. Automatic grouping by web page would need a separate privacy design.

---

## Where the real gaps are

Two distinctions worth testing in the product:

1. **Name the word behind a wrong answer.** Show the learner which other word
   their answer fits and contrast the two meanings.
2. **Let the learner act on “I understand it but cannot say it.”** Iterum
   measures both directions. Anki schedules
   reversed cards separately, and Qrim (github.com/levkz/qrim, open source, no
   study screens as of 2026-12-22) stores separate receptive and productive
   cards for each word. Claim what Almonium does with the split, such as
   bringing a word that keeps failing back in the other direction. Do not
   claim the split.

Show both in the context of a book. A reader who mixes up two words can
revisit the sentence that prompted the save and practise using the right
word. A claim about graded novels alone now describes Lexo too.

---

## Positioning: everyone owns a verb except you

| Product | Self-description | Verb it owns |
|---|---|---|
| Readlang | Learn any language by reading what you love | **read** |
| LingQ | Input-based learning, known-word statistics, community | **input** |
| Beelinguapp | Master languages with bilingual audiobooks, parallel-text method | **listen** |
| Clozemaster | Mass exposure to useful vocabulary in context | **drill** |
| Migaku | Learn from real content: Netflix, YouTube, articles | **mine** |
| Langua | The world's most advanced AI language coach | **speak** |
| Iterum | Collect vocabulary from personal sources and practise it in context | **collect** |
| Lexo | Choose a familiar novel at a comfortable level | **read** |
| Almonium (today) | "Your language learning multitool" | none |

"Multitool" is the worst available position. It asks the visitor to do the
work of figuring out what you are for.

Iterum also follows words from first sight to first use. Show that journey
through a book the learner wants to finish.

Candidate lines:

- **Read anything. Keep every word.**
- Meet a word once. Use it for good.
- Almonium remembers every word you have ever met.

I would test the first. It names both surfaces, implies the loop, and takes
nothing that Readlang already owns.

**30 December 2026:** the first line ran on the landing page and in the footers
until this day and was replaced with *Read a classic at your level. Then in the
author's own words.* Two reasons: "keep" is unclear to a learner (save it, or
remember it for good?), and the matched pair of commands read as
machine-written. The new line leads with the adapted editions and the path up
to the original, which no competitor in the table above offers, and names no
level, because the levels a book reaches differ from book to book.

---

## Margin, since you asked

Software margin is ~100% on everything here. The costs that actually vary:

| Cost | Type | Scale | Notes |
|---|---|---|---|
| Book processing and alignment | One-time per book-language | $0.50–5 | Amortised across every reader forever |
| Level-adapted editions | One-time per book-level | $1–5 | Same amortisation |
| Lexical entry enrichment | One-time per word, globally | ~$0.0003 | Zipf flattens this fast |
| Runtime AI per active user | Recurring | Cents per month | Once the cache is warm |
| **Text-to-speech** | Recurring, per user | **Real money** | Your only genuinely scaling cost |
| Custom EPUB import | Per user, per book | $1–5 | The one thing that must be credit-gated |
| Support and content QA | Your hours | The actual bottleneck | Not modelled by anyone, always underestimated |

Note what Readlang gates: audio storage hours, ten at $6 and two hundred at
$15. That is not arbitrary. Whole-text TTS is the expensive part of a reading
product, and their pricing page tells you they learned that the hard way. Copy
the lesson before you promise unlimited audio.

---

## What the category charges

September 2026 baseline. Iterum and Lexo prices below come from their
public sites on 31 December 2026.

| Product | Monthly | Annual | Notes |
|---|---|---|---|
| [Iterum Advanced](https://iterum.space/?lang=en) | $5.99 | $39.99 | Free includes three sources per month. Advanced includes unlimited sources and Smart Review |
| [Lexo Plus](https://trylexo.co/) | $9.99 | $59.99 | Two book credits per month. US launch prices for individual purchases are $6.99 a book and $2.99 for another level |
| Anki | free | free | One-time purchase on iOS only. The floor everything here is priced against |
| Readlang | $6, or $15 premium | $48, or $120 premium | The headline difference between tiers is which model answers your questions |
| Beelinguapp | ~$8 | ~$49 | Plus perpetual "lifetime" deals through discount marketplaces |
| Clozemaster | $8 | — | Small US LLC |
| Migaku | $10, or $15 early access | $96, or $499 lifetime | Ten-day trial |
| LingQ | $14.99 | $120 ($10/mo), or $8.99/mo on 24 months | Premium Plus is $39.99 and includes human tutor credits |
| **Almonium** | **$12, or $7 in the lower-price countries** | **10× monthly, or $80 founding ($50 in the lower-price countries)** | See `ALMONIUM_FREEMIUM.md` |
| Langua | $19.99, or $29.99 unlimited | $149.99, or $199.99 unlimited | Card-required 5–7 day trial |

**Four things this table says.**

1. **There are two price clusters, and marginal cost draws the line.** Reading
   and SRS products sit at $6–15. Voice-AI products sit at $20–30. Nobody
   charges $20 for text; nobody charges $8 for real-time speech. You are
   text-shaped with a TTS line item, so $12 is the correct side of that line —
   the top of the reading cluster rather than the bottom of the voice one.
2. **Your annual discount is the shallowest in the category.** Everyone else
   takes a third to a half off for a year up front: Readlang $48 against $72,
   LingQ $120 against $180, Langua $150 against $240 and $200 against $360. Ten
   times monthly is 17% off. If annual is genuinely the default and monthly is
   the option someone has to hunt for, that is defensible — but you are asking
   for more commitment than the category in exchange for less discount than the
   category, and that tension is worth naming before launch rather than after.
3. **Lifetime pricing is a distress signal, not a strategy.** Migaku sells $499
   lifetime; Beelinguapp runs endless lifetime deals through discount
   marketplaces. Both trade all future revenue for cash today, and the
   marketplace version usually means paid acquisition that needs feeding. You
   have a per-user TTS cost that never stops. Never sell lifetime.
4. **Langua clearing $20 raises your ceiling.** Readlang's $6 is one solo
   founder's 2012 instinct, never revisited, and this document previously
   treated it as the category anchor. It is not. Learners in 2026 pay $20 a
   month for a language product when they can feel what the money buys.

---

## What competitors make

Treat all of these as models rather than facts. None of these companies
publish revenue.

**Readlang.** Solo founder Steve Ridout, formerly a Duolingo engineer,
unfunded, running since 2012, based in Madrid. Over 700,000 learners have
registered. Tiers are $6/month or $48/year, and $15/month or $120/year. If
somewhere between two and six thousand of those registrations are active
subscribers at a blended $7, that puts him between roughly $170k and $500k a
year, run by one person. Even the bottom of that range is several times your
stated goal.

**LingQ.** Founded 2007, over 3.5 million registered members as of 2022, and
third-party trackers estimate around $3.1M annual revenue with roughly 27
employees. Note the ratio: fifteen years and a co-founder with a million
YouTube subscribers produced a company with two dozen staff, not a unicorn.
That is the ceiling of this category.

**Langua.** Built by LanguaTalk. Twenty-three languages, some in beta, priced
as in the table above. Three to five times Readlang's entry tier, for a product
whose marginal cost — real-time voice — is genuinely expensive, and the market
is paying it anyway.

**Clozemaster.** $8/month, run by a small US LLC.

**Beelinguapp.** Four million-plus downloads and sixty thousand ratings, with a
subscription and ad-supported free tier. Downloads are not subscribers, and
app-store reviews mention aggressive trial prompts, which usually signals
paid acquisition and thin margins.

**The two conclusions that matter for you:**

1. Readlang proves one person can run a reading-plus-vocabulary product
   profitably for over a decade. Your target of a few thousand a month sits
   comfortably inside what a solo operator in this exact niche has achieved.
2. Readlang's premium tier charges $15/month and the headline difference from
   the $6 tier is which model answers your questions. If a better model
   justifies $15, your intelligence layer justifies at least that — and Langua
   clearing $20 for a thinner memory model says the same thing louder.

---

## What you actually do better

Ranked by how defensible each one is:

1. **You model the word.** Show how senses, intents and confusions affect
   the next exercise. Iterum already links words to sources and measures recall.
2. **You are building for multilingual learners.** Show how a second fluent
   language can clarify an ambiguous translation.
3. **Readers can try another published level freely.** Lexo sells each
   additional level separately.
4. **Native apps with push.** The single strongest retention lever, and
   Readlang cannot pull it.
5. **Design.** Your product looks like a book. Readlang looks like 2014, LingQ
   looks like a dashboard, Clozemaster looks like a form. Taste is not a moat,
   and it converts anyway.

## What they do better

1. **Language coverage.** Readlang claims 100+ languages, Langua 23, LingQ 11
   fully supported, Beelinguapp 14–23. You have two you can do well.
2. **Content volume.** LingQ's library is enormous and community-fed.
3. **Distribution.** LingQ has Steve Kaufmann's million subscribers. That is
   worth more than every feature in your backlog combined.
4. **Time in market.** Fourteen years of SEO and word of mouth for Readlang.
5. **They have shipped.** Yours does not yet close the loop. Langua's does,
   around a microphone instead of a book.

Point 3 is the whole game and you know it.
