# Public book summary audit · 24 December 2026

**Restore two edited pages first. Then edit Jekyll and Hyde.** We already
have enough plot material to start 41 more pages without buying generation
or translation. Each new page still needs a 60–100 word overview, edited
chapter recaps and a check against the reader. No new raw page was approved
for automatic publication.

[Open the worksheet for all 118 originals](BOOK_SUMMARY_AUDIT.csv).
These are mutually exclusive next steps for this snapshot.

| Next step | Works | What we have |
| --- | ---: | --- |
| Live | 1 | The Great Gatsby is in the public directory and book sitemap. |
| Restore | 2 | Edited copy exists. The chapter links moved. |
| Edit | 37 | Every live chapter matches the source text of a stored recap. |
| Edit (difference reviewed) | 4 | The only differences found concern a credit, title or performance direction. See below. |
| Compare | 67 | Inspect the specific sequences in the worksheet before using older recaps. |
| Stale | 6 | The public chapter API marks at least one chapter stale. Check these in Studio first. |
| Inspect in Studio | 1 | The Shadow-Line has public chapter descriptions but no local copy to audit. |

The 41 new candidates include 30 in English, eight in French and one each
in Spanish, Finnish and Portuguese. Publish in the language of the existing
recaps. For a first French or Spanish test, try *Le Tour du Monde en Quatre-Vingts
Jours* or *Marianela*. The order here reflects editorial effort. Search Console
demand was outside this audit.

## Recover the pilot

[The edited copy](../src/main/resources/book-summaries.json) pins the edition
slug, source hash and chapter count. [BookSummaries](../src/main/java/com/almonium/learning/book/service/BookSummaries.java)
hides a page if any of them changes. Both missing pages returned 404 from
the public summaries API. All three source hashes still match. The reader
numbers below are URL sequences, which can start at zero.

| Work | Stored → live count | Stored → live recap links | Check |
| --- | --- | --- | --- |
| A Christmas Carol | 8 → 6 | 3–7 → [1](https://almonium.com/books/a-christmas-carol-en-original/1)–[5](https://almonium.com/books/a-christmas-carol-en-original/5) | Skip preface 0. The five staves still cover the five edited recaps. The reader dropped captions and restored text including part of a carol. |
| The Call of the Wild | 8 → 7 | 1–7 → [0](https://almonium.com/books/the-call-of-the-wild-en-original/0)–[6](https://almonium.com/books/the-call-of-the-wild-en-original/6) | All seven chapter texts match after renumbering. The first chapter opens with Buck in California. |
| The Great Gatsby | 10 → 10 | 1–9 unchanged | Keep live. In [chapter 4](https://almonium.com/books/the-great-gatsby-en-original/4) the reader spells the name “Wolfshiem” while the recap uses “Wolfsheim”. Align the spelling in the next edit. |

Update the counts **and** all 12 links together in a future publication.
Keep the existing availability, withdrawal and country checks. Verify each
link in the reader and check the public directory and sitemap after release.
For future revisions, compare the ordered chapter identities and text at
publication. The same source file can yield different cuts or spelling.

## First editing pass

| Work | Live reader sequences | Editorial work |
| --- | --- | --- |
| [Strange Case of Dr Jekyll and Mr Hyde](https://almonium.com/books/strange-case-of-dr-jekyll-and-mr-hyde-en-original/0) | 0–9 | Use all ten chapters. Merge the two sections in each of [The Last Night](https://almonium.com/books/strange-case-of-dr-jekyll-and-mr-hyde-en-original/7) and [Jekyll’s statement](https://almonium.com/books/strange-case-of-dr-jekyll-and-mr-hyde-en-original/9). Cut the repeated murder in the latter. The discarded local title page was tagged as body. |
| [The Invisible Man](https://almonium.com/books/the-invisible-man-en-original/0) | 0–28 | One recap per chapter. Keep the epilogue about Marvel and the notebooks. |
| [The Time Machine](https://almonium.com/books/the-time-machine-en-original/2) | 2–18 | Include the epilogue. Merge the two sections at 9. Skip the publication note, dedication and closing editorial note at 0, 1 and 19. |
| [The Turn of the Screw](https://almonium.com/books/the-turn-of-the-screw-en-original/0) | 0–24 | Keep Douglas’s opening frame despite its front matter label. Attribute the final sighting to the governess to preserve the story’s ambiguity. |

Four additional English works passed a manual comparison of the differing
text. All other chapters in these works matched.

- [The Fall of the House of Usher](https://almonium.com/books/the-fall-of-the-house-of-usher-en-original/0) lost a cover credit. Combine the two sections into a single story recap and delete the sentence about where the processing window ends.
- [The Legend of Sleepy Hollow](https://almonium.com/books/the-legend-of-sleepy-hollow-en-original/0) lost the title and byline at the start of 0. Use descriptive headings for its four reader sections and preserve the uncertainty about Brom.
- [Alice’s Adventures in Wonderland](https://almonium.com/books/alices-adventures-in-wonderland-en-original/6) gained a chorus direction in “Pig and Pepper”. Use 1–12, skipping the opening poem at 0.
- [Heart of Darkness](https://almonium.com/books/heart-of-darkness-en-original/2) lost a cover credit at the end of 2. Condense ten sections into three recaps and keep the outer narrator distinct from Marlow.

## Evidence and limits

- The [public catalogue](https://api.almonium.com/v1/public/books) and
  [published Studio editions](https://studio.almonium.com/api/v1/public/editions/)
  listed 593 editions. Each of the 118 works had an original. Adaptations,
  machine translations and the French human translation of *Frankenstein*
  add no distinct works. Translated spoiler-free descriptions do not establish
  that a translated plot recap exists.
- Local Studio stopped synchronizing on 22 December. A read-only query found
  117 shared published originals with **3,309** chapters labelled body and
  **4,342** nonempty recap sections. Of these chapters, 877 had multiple
  sections and 91 lacked an exact local chapter hash match. All 117 edition
  hashes matched the public metadata, yet **99** chapter counts differed.
  The older backlog count was a different snapshot.
- Checked all 3,359 live original chapters against the public chapter lists,
  rendered reader text and [sitemap](https://almonium.com/sitemap-books.xml).
  Every chapter URL was present. Public endpoints expose spoiler-free
  descriptions and analysis status. The private production recaps were
  unavailable for this audit. The prose reviewed here comes from local
  Studio and the edited pilot. A stale flag or text difference alone does
  not imply a new paid run is necessary.
- For each local chapter, prefer the newest complete chapter-summary-v1
  artifact matching Studio’s recomputed chapter hash, including retained
  results. Compare nonblank block text to the live reader, normalizing
  Unicode and ignoring whitespace and separately rendered headings.
  Verify chapter identity and count matches once per live sequence.
  This matched 2,467 chapters. Editorial review sampled prose, checked
  chapter order and spot-checked plot details. It did not fact-check every
  recap. Availability was checked from a single location.

### Worksheet key

The worksheet records both local and live counts. `body` and `body_recaps`
count local body chapters and their recap sections, including older copies.
`local_hash_misses` counts body chapters without a matching complete recap.
`stale` counts live chapters marked stale. `aligned` counts live chapters with
matching source text and a matching local recap hash, including front and
back matter. `aligned_sections` counts their recap sections.
`aligned_other_roles` and `shifted` count aligned chapters labelled front
or back and those whose reader number changed, respectively.

`check_sequences` lists the live numbers outside the automatic match, even
for manually reviewed differences and edited pilots. `english_flags` counts
aligned chapters containing possible process language such as “partial
chapter window”, “the supplied” or “reading level”. It flagged 21 of the
27 fully aligned English works, including one pilot. Zero hits cannot certify
quality. Blank numeric cells indicate an unavailable or inapplicable check.
