# Discover coverage of the Studio Lexicon Tour

Run `python3 scripts/lexicon-tour/run.py` from the backend. See [setup and scope](LEXICON.md#tour-verification).

Studio reproduced the tour from 33 entries in seven languages. The API column checks fields after publication to a scratch dictionary and lookup through MockMvc. Web checks Chromium. Mobile checks the React Native lookup screen with simulated native controls. Both replay the API responses in the English UI.

The tour marks *gosse* as plural only, but its grammar qualifies that as usually plural. We check that qualifier on *gosse* and use a 34th lookup, *scissors*, for the strict rule.

| # | Lookup | Studio feature | API | Web | Mobile |
|---:|---|---|---|---|---|
| 1 | awful | a link to the word it comes from or is mixed up with: a derived word | Pass | Pass | Pass |
| 2 | awful | a note on one sense's grammar | Pass | Pass | Pass |
| 3 | awful | a pattern read into its parts for a program | Pass | Pass | Pass |
| 4 | awful | a pattern that opens a verb | Pass | Pass | Pass |
| 5 | awful | a sense marked archaic | Pass | Pass | Pass |
| 6 | awful | a sense marked informal | Pass | Pass | Pass |
| 7 | awful | a sense marked literary | Pass | Pass | Pass |
| 8 | awful | a sense marked nonstandard | Pass | Pass | Pass |
| 9 | awful | a sense used mainly in one part of the language | Pass | Pass | Pass |
| 10 | awful | a sense with company and no pattern | Pass | Pass | Pass |
| 11 | awful | a sense with six collocations or more, the less guessable first | Pass | Pass | Pass |
| 12 | awful | a word or sense used only joined to a noun, or only after a verb like be | Pass | Pass | Pass |
| 13 | awful | an opposite | Pass | Pass | Pass |
| 14 | awful | one spelling, two parts of speech | Pass | Pass | Pass |
| 15 | awful | said differently in two varieties | Pass | Pass | Pass |
| 16 | awful | the patterns a sense is used in | Pass | Pass | Pass |
| 17 | awful | the standard word given for a proscribed one | Pass | Pass | Pass |
| 18 | awful | the words a sense usually goes with | Pass | Pass | Pass |
| 19 | awful | two pronunciations in one variety, neither marked | Pass | Pass | Pass |
| 20 | awful | two ways of saying it in one variety, neither marked | Pass | Pass | Pass |
| 21 | au-dessus de | a figurative sense | Pass | Pass | Pass |
| 22 | au-dessus de | a link that belongs to some senses only | Pass | Pass | Pass |
| 23 | au-dessus de | a link to the word it comes from or is mixed up with: a word it is confused with | Pass | Pass | Pass |
| 24 | au-dessus de | a note on the word's grammar | Pass | Pass | Pass |
| 25 | au-dessus de | a phrase with its parts | Pass | Pass | Pass |
| 26 | au-dessus de | a pronunciation that belongs to one spelling | Pass | Pass | Pass |
| 27 | au-dessus de | a pronunciation with when it is said | Pass | Pass | Pass |
| 28 | au-dessus de | a second pronunciation, with a note on who says it | Pass | Pass | Pass |
| 29 | au-dessus de | a word that never changes its form | Pass | Pass | Pass |
| 30 | au-dessus de | an open place for a person or a thing | Pass | Pass | Pass |
| 31 | au-dessus de | two spellings of one word, used everywhere | Pass | Pass | Pass |
| 32 | Kraft | a German plural with an umlaut | Pass | Pass | Pass |
| 33 | Kraft | a capital letter makes it another word | Pass | Pass | Pass |
| 34 | Kraft | a pattern whose open place has a case | Pass | Pass | Pass |
| 35 | Kraft | a sense marked formal | Pass | Pass | Pass |
| 36 | Kraft | a sense marked official | Pass | Pass | Pass |
| 37 | Kraft | a sense of a special field | Pass | Pass | Pass |
| 38 | Kraft | a sense the word has only in the plural | Pass | Pass | Pass |
| 39 | Kraft | an irregular form | Pass | Pass | Pass |
| 40 | Kraft | countable in one sense, uncountable in another | Pass | Pass | Pass |
| 41 | gosse | a grammar value that holds mainly, not always | Pass | Pass | Pass |
| 42 | gosse | a noun of either gender | Pass | Pass | Pass |
| 43 | gosse | a sense marked slang | Pass | Pass | Pass |
| 44 | gosse | a sense marked vulgar | Pass | Pass | Pass |
| 45 | gosse | a sense used mainly in one part of the language, a whole area | Pass | Pass | Pass |
| 46 | gosse | a sense used only in one part of the language | Pass | Pass | Pass |
| 47 | gosse | one spelling, two genders, two words | Pass | Pass | Pass |
| 48 | Ross | a form that belongs to one sense | Pass | Pass | Pass |
| 49 | Ross | a form used in one variety | Pass | Pass | Pass |
| 50 | Ross | a form with a note on when it is used | Pass | Pass | Pass |
| 51 | Ross | a sense marked elevated | Pass | Pass | Pass |
| 52 | Ross | a spelling only older books use | Pass | Pass | Pass |
| 53 | Ross | grammar that differs in one variety | Pass | Pass | Pass |
| 54 | scalawag | a sense marked dated | Pass | Pass | Pass |
| 55 | scalawag | a sense marked derogatory | Pass | Pass | Pass |
| 56 | scalawag | a sense marked historical | Pass | Pass | Pass |
| 57 | scalawag | a sense marked humorous | Pass | Pass | Pass |
| 58 | scalawag | a spelling for each variety | Pass | Pass | Pass |
| 59 | scalawag | a spelling that belongs to one sense | Pass | Pass | Pass |
| 60 | übergeben | a rare sense | Pass | Pass | Pass |
| 61 | übergeben | a reflexive sense of a verb | Pass | Pass | Pass |
| 62 | übergeben | a separable verb | Pass | Pass | Pass |
| 63 | übergeben | two words of one spelling, said differently | Pass | Pass | Pass |
| 64 | circolare | a link to the word it comes from or is mixed up with: an adjective of a noun | Pass | Pass | Pass |
| 65 | circolare | a pattern that opens a clause | Pass | Pass | Pass |
| 66 | circolare | a verb with both auxiliaries | Pass | Pass | Pass |
| 67 | circolare | the stress and the open or close vowel marked on the word | Pass | Pass | Pass |
| 68 | amiguita | a link to the word it comes from or is mixed up with: a diminutive | Pass | Pass | Pass |
| 69 | amiguita | a link to the word it comes from or is mixed up with: a feminine | Pass | Pass | Pass |
| 70 | amiguita | a sense marked endearing | Pass | Pass | Pass |
| 71 | amiguita | a sense marked euphemistic | Pass | Pass | Pass |
| 72 | amiguita | a sense marked ironic | Pass | Pass | Pass |
| 73 | vos | a sense marked familiar | Pass | Pass | Pass |
| 74 | vos | a sense marked polite | Pass | Pass | Pass |
| 75 | vos | a sense used only in one part of the language, a whole area | Pass | Pass | Pass |
| 76 | вид | a form with its own stress | Pass | Pass | Pass |
| 77 | вид | a partitive | Pass | Pass | Pass |
| 78 | вид | a second locative | Pass | Pass | Pass |
| 79 | вид | the stress marked on the word | Pass | Pass | Pass |
| 80 | really | a link to the word it comes from or is mixed up with: an adverb of an adjective | Pass | Pass | Pass |
| 81 | really | a sense marked disapproving | Pass | Pass | Pass |
| 82 | you're | a contraction with the words it stands for | Pass | Pass | Pass |
| 83 | you're | a weak form, without a stress mark | Pass | Pass | Pass |
| 84 | corruption | a link to the word it comes from or is mixed up with: a verbal noun | Pass | Pass | Pass |
| 85 | corruption | a link to the word it comes from or is mixed up with: an abstract noun | Pass | Pass | Pass |
| 86 | Arschloch | a compound with its parts | Pass | Pass | Pass |
| 87 | Arschloch | a sense marked offensive | Pass | Pass | Pass |
| 88 | is | a headword that is an inflected form: the reader is sent to its word | Pass | Pass | Pass |
| 89 | be to | a phrase other words can come between | Pass | Pass | Pass |
| 90 | de | a headword that is no word (an abbreviation, a name): nothing invented | Pass | Pass | Pass |
| 91 | player | a link to the word it comes from or is mixed up with: an agent noun | Pass | Pass | Pass |
| 92 | all right | a headword that is another word's spelling: the reader is sent to that word | Pass | Pass | Pass |
| 93 | mid | a sense marked poetic | Pass | Pass | Pass |
| 94 | daddy | a link to the word it comes from or is mixed up with: an endearing form | Pass | Pass | Pass |
| 95 | un | a word the one before neither elides nor links to | Pass | Pass | Pass |
| 96 | homme | a word in h, y, w or ou that the one before elides and links to | Pass | Pass | Pass |
| 97 | en termes de | a sense marked proscribed | Pass | Pass | Pass |
| 98 | salón | a link to the word it comes from or is mixed up with: an augmentative | Pass | Pass | Pass |
| 99 | guruji | a sense marked honorific | Pass | Pass | Pass |
| 100 | брать | a link to the word it comes from or is mixed up with: an aspect partner | Pass | Pass | Pass |
| 101 | глаз | a form used after numbers | Pass | Pass | Pass |
| 102 | hyène | a word the one before may elide and link to, or not | Pass | Pass | Pass |
| 103 | 行く | a Japanese word given as a reading in kana, not a transcription | Pass | Pass | Pass |
| 104 | 行く | a use of the word as a suffix, a prefix or an auxiliary | Pass | Pass | Pass |
| 105 | 行く | one word written in two scripts | Pass | Pass | Pass |
| 106 | 行く | the class of a Japanese verb or adjective | Pass | Pass | Pass |
| 107 | 行く | two readings of one Japanese word, one meaning | Pass | Pass | Pass |
| 108 | 電話 | a noun that makes a verb with する | Pass | Pass | Pass |
| 109 | 電話 | the counter a Japanese noun is counted with | Pass | Pass | Pass |
| 110 | 電話 | the pitch accent of a Japanese word | Pass | Pass | Pass |
| 111 | 参る | a sense marked humble | Pass | Pass | Pass |
| 112 | scissors | a noun used only in the plural | Pass | Pass | Pass |
