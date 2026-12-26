# Almonium freemium model

**Date:** 2026-07-28
**Principle:** free where cost is amortised, paid where cost scales per user.

> This file explains *why* things are free or paid. The tier tables below are
> the July 2026 plan. What each kind of visitor (signed out, Free, Premium) can
> actually do today, and where the code differs from this plan, is in
> [ACCESS_MATRIX.md](ACCESS_MATRIX.md). Treat the matrix as the source of truth.

---

## The rule that decides everything

Sort every feature by how its cost behaves:

| Cost shape | Example | Should be |
|---|---|---|
| One-time, shared by everyone forever | A processed book, a cached lexical entry | **Free** |
| Zero marginal | Your intelligence layer, confusion detection, paraphrase rotation | **Free at low volume, unlimited when paid** |
| Linear per user | TTS audio, custom book import, AI story generation | **Paid, metered** |
| Storage that grows forever | Uploaded books, generated audio | **Paid, capped** |

Your books cost the same whether ten people or ten thousand read them. Making
them free costs you nothing and buys you your only compounding acquisition
channel. Your TTS costs you every time somebody presses play.

Note what Readlang does, because they learned it the expensive way: unlimited
single-word translations on the free tier, but phrase translations and context
explanations capped at ten per day, and audio storage gated at ten hours on the
$6 tier versus two hundred on the $15 tier. Generous where cheap, tight where
it costs money.

---

## The tiers

### Free — "a real reading tool"

| Feature | Limit |
|---|---|
| Read any book, any language pair | **Unlimited** |
| Public parallel-text pages | **Unlimited, no account** |
| Word lookup in Discover | **Unlimited** (cached, costs you nothing) |
| Saved learning items | **100** |
| Review sessions | **Unlimited** |
| Confusion detection, paraphrase rotation, hints | **Included** |
| Target languages | **1** |
| Fluent/bridge languages | **1** |
| Level-adapted editions | Preview one chapter |
| AI dessert stories | **3 / week** |
| Audio | ✗ |
| Custom book import | ✗ |
| Cross-device sync | ✗ |
| Shared packs | Receive and import; cannot create |

### Premium — $12/month or $120/year

Everything above, unlimited, plus:

- Unlimited saved items
- Unlimited target and fluent languages
- All level-adapted editions
- Cross-device sync
- Unlimited dessert stories, fair use
- **10 hours** of book audio
- **10** custom book imports on the shelf at a time
- Create and share packs
- Encounter history and statistics

### Founding member — $80/year, annual only, first 20 subscribers, locked while subscribed

Same as Premium. Say the number publicly and count down. This is not a fake
countdown; it is a real, honest scarcity that converts the exact people you
want, and it lets you launch at the right price without punishing the people
who took a chance first. A founder who cancels moves to the current public
price if they return.

There is no monthly founder price. At $8 a month Paddle's fixed $0.50 is 6.25%
of the charge, so the deepest discount is where the fee structure hurts most —
a German founder would net $5.82. Annual fixes the shape rather than the price:
one $80 charge nets $62.73 in the same country, in one transaction, today.

It also selects better. Someone who prepays a year is someone who will answer
your emails, and that is what this tier is for. Twenty founders is roughly
$1,250 up front — a customer-development budget, not a revenue line. It was
never going to matter financially, so optimize it for the quality of the twenty
people rather than the total. Twenty is also the number one person can actually
talk to.

The $80 offer is a distinct Paddle recurring Price that grants the same
`PREMIUM` entitlement as the public offer. The application reserves one of the
twenty durable founding-member slots before opening checkout, then confirms it
from Paddle's subscription webhook. This is a launch requirement; keep those
records permanently as the evidence for the promise, not disposable launch data.

### Regional pricing

Two amounts, not one global price and not three (decided 26 December 2026):
$12 monthly in the United States, the EU, the UK and anywhere unlisted, and $7
in the 26 lower-price countries of Eastern Europe, Latin America and
South-East Asia (the list is in `PADDLE_BILLING.md`, "Regional bands"). Annual
is ten times the monthly in each: $120 and $70. Delivered through Paddle
country prices on a single price per billing cycle, and every client shows the
visitor the amount their own country is charged.

No price ends in .99, and the EU pays what the United States pays. Prices
include tax, so the same $12 nets less in a VAT country; an earlier plan
answered that with $14 in the EU and was dropped for one number that can be
said everywhere. The lower amount is priced to what those markets bear, because
the alternative to $7 there is not $12, it is nothing.

Note that Ukrainians living in Germany pay the base amount, so your wedge
audience splits across both.

The founder price follows the same two amounts: $80, and $50 in the lower-price
countries. A single $80 would have cost a founder in Ukraine more than the
public $70 a year.

### Lead with annual

Annual is the default on the pricing page; monthly is the option someone has to
look for. Eleven fewer fixed fees, the cash now, and materially lower churn,
because an annual subscriber never faces a monthly cancel decision. You are not
offering one cohort two payment schedules — you are selecting a more committed
cohort.

---

## Where to draw the line, precisely

**The 100-item free cap is the load-bearing limit.** It is the number that
converts. Someone who has saved a hundred words from a book has already had the
experience and built something they do not want to lose. That is the moment to
ask for money, and it arrives on its own.

LingQ's most common free-tier complaint is that the saved-word cap bites before
users understand the system. Do not repeat that. A hundred words takes a
serious learner two or three sessions to reach, which is exactly right: long
enough to see value, short enough to matter.

**Never gate:** reading, word lookup, or the confusion feature. Reading is your
SEO engine. Lookup is cached and free to you. Confusion detection is the thing
people will tell their friends about, and it costs nothing to give away.

**Always gate:** audio, custom import, and anything that generates fresh tokens
per user per use.

---

## Your instinct about "borderline usable"

You said the free tier should be uncomfortable enough to convert but generous
enough to taste. That is right in spirit and slightly wrong in method.

Do not make the free tier *annoying*. Make it *finite*. There is a real
difference:

- **Annoying:** ads, artificial delays, three-second lockouts, nagging modals.
  These make people leave and say bad things about you.
- **Finite:** you have saved 100 words and the 101st needs Premium. Nothing is
  degraded. You simply reached the end of a real, generous allocation.

Finite converts better and costs you no goodwill. Every limit should feel like
a natural boundary rather than a punishment.

---

## One edition, paid once

Decided 26 December 2026. A reader who wants one book in one language, and no
subscription, may pay once to have that missing translation made now: $5 in
the United States, the European Union, the United Kingdom and anywhere
unlisted, $3 in the discount band (`PADDLE_BILLING.md`, "One edition,
made on request").

It follows the rule at the top. The cost of making an edition is paid once and
shared by everyone, so the edition stays free for every reader once it exists.
What is sold is that it gets made today: the payment starts the job with no
operator and outside the month's translation budget. Nothing that exists is
put behind the payment, and reading is still never gated.

- The account's first payment comes with a month of Premium, once per account.
  It is the only trial the product gives, and it goes to somebody who has
  already paid.
- The money goes back in full when the edition is not made.
- Translations only for now. Levels come second: they are made from originals
  only, and a level that is not reached has to be refunded.
- A book over 120,000 words is not sold; its cost needs the owner's yes.
- Web only. The store builds of the mobile app sell nothing.

## Trial period: no

Not at first. Reasons:

1. A generous free tier already does the job of a trial, and does it
   indefinitely rather than for fourteen days.
2. Trials add Paddle webhook complexity, trial-abuse handling, and a churn
   spike at day fifteen that will make your early retention numbers unreadable.
3. With fewer than a few hundred users you need clean signal, not a funnel with
   an extra stage.

Revisit once you have a working paid funnel and want to test conversion lift.

---

## Enforcement

You need three things in the backend, and you need them before launch because
retrofitting them is miserable:

1. **A limits table**, not scattered `if premium` checks. One place that answers
   "may this user do X, and how many have they done this period."
2. **The cost ledger** from the backlog: per-user, per-feature, per-model token
   accounting with a daily rollup.
3. **A soft ceiling above the stated limit.** If Premium says "fair use", pick
   an actual number (say 5× the p95 user), alert yourself when someone crosses
   it, and handle it as a conversation rather than a silent cutoff.

The pricing page must describe only limits the backend actually enforces. Right
now it promises five things that do not exist, which is the one thing on this
list that can genuinely hurt you.

### Internal access and support operations

Internal and QA accounts use an audited access grant (`FREE`, `PREMIUM`, or
`UNLIMITED`) rather than a fake Paddle subscription. The grant overrides the
effective entitlement only; it never changes a customer's billing record.
Operator actions require an authenticated admin and a reason. For support
resets, use a quota-adjustment ledger so imported books remain part of the
user's history.

---

## What not to charge for

- **Skins, avatars, cosmetics.** Wrong signal entirely for a serious
  instrument.
- **Streak repairs.** Readlang sells these. It is a small revenue line and a
  large statement about what your product values. You have positioned against
  streak-driven learning; do not sell absolution for breaking one.
- **Removing artificial friction.** Never introduce inconvenience in order to
  sell its removal.
