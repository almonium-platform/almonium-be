# Discover coverage of the Studio Lexicon Tour

Run `python3 scripts/lexicon-tour/run.py` from the backend. See [setup and scope](LEXICON.md#tour-verification).

Studio reproduced the tour from 54 entries in seven languages. The API column checks fields after publication to a scratch dictionary and lookup through MockMvc. Web checks Chromium. Mobile checks the React Native lookup screen with simulated native controls. Both replay the API responses in the English UI. The Arabic and Swahili supplemental lookups use hand-written test entries.

The tour marks *gosse* as plural only, but its grammar qualifies that as usually plural. We check that qualifier on *gosse* and use an extra lookup, *scissors*, for the strict rule.

| # | Lookup | Studio feature | API | Web | Mobile |
|---:|---|---|---|---|---|
| 1 | awful | a link to the word it comes from or is mixed up with: a derived word | Pass | Pass | Pass |
| 2 | awful | a pattern read into its parts for a program | Pass | Pass | Pass |
| 3 | awful | a pattern that opens a verb | Pass | Pass | Pass |
| 4 | awful | a sense marked archaic | Pass | Pass | Pass |
| 5 | awful | a sense marked informal | Pass | Pass | Pass |
| 6 | awful | a sense marked literary | Pass | Pass | Pass |
| 7 | awful | a sense marked nonstandard | Pass | Pass | Pass |
| 8 | awful | a sense used mainly in one part of the language | Pass | Pass | Pass |
| 9 | awful | a sense with company and no pattern | Pass | Pass | Pass |
| 10 | awful | a sense with six collocations or more, the less guessable first | Pass | Pass | Pass |
| 11 | awful | a word or sense used only joined to a noun, or only after a verb like be | Pass | Pass | Pass |
| 12 | awful | an opposite | Pass | Pass | Pass |
| 13 | awful | one spelling, two parts of speech | Pass | Pass | Pass |
| 14 | awful | said differently in two varieties | Pass | Pass | Pass |
| 15 | awful | the patterns a sense is used in | Pass | Pass | Pass |
| 16 | awful | the standard word given for a proscribed one | Pass | Pass | Pass |
| 17 | awful | the words a sense usually goes with | Pass | Pass | Pass |
| 18 | awful | two pronunciations in one variety, neither marked | Pass | Pass | Pass |
| 19 | awful | two ways of saying it in one variety, neither marked | Pass | Pass | Pass |
| 20 | au-dessus de | a figurative sense | Pass | Pass | Pass |
| 21 | au-dessus de | a link that belongs to some senses only | Pass | Pass | Pass |
| 22 | au-dessus de | a link to the word it comes from or is mixed up with: a word it is confused with | Pass | Pass | Pass |
| 23 | au-dessus de | a note on the word's grammar | Pass | Pass | Pass |
| 24 | au-dessus de | a phrase with its parts | Pass | Pass | Pass |
| 25 | au-dessus de | a pronunciation that belongs to one spelling | Pass | Pass | Pass |
| 26 | au-dessus de | a pronunciation that says in code what follows the word | Pass | Pass | Pass |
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
| 54 | las | a form of a pronoun, determiner or auxiliary that says which form it is | Pass | Pass | Pass |
| 55 | las | a link to the word it comes from or is mixed up with: the word it is a form of | Pass | Pass | Pass |
| 56 | las | a pattern that opens a clause | Pass | Pass | Pass |
| 57 | las | a sense marked proscribed | Pass | Pass | Pass |
| 58 | las | a weak form that says so in code | Pass | Pass | Pass |
| 59 | las | a weak form, without a stress mark | Pass | Pass | Pass |
| 60 | southwest | a compound with its parts | Pass | Pass | Pass |
| 61 | southwest | a noun or a name that says how it stands with an article | Pass | Pass | Pass |
| 62 | southwest | a spelling for each variety | Pass | Pass | Pass |
| 63 | southwest | a spelling met often, beside another | Pass | Pass | Pass |
| 64 | southwest | a spelling that belongs to one sense | Pass | Pass | Pass |
| 65 | пожаловать | a form with its own stress | Pass | Pass | Pass |
| 66 | пожаловать | a link to the word it comes from or is mixed up with: an aspect partner | Pass | Pass | Pass |
| 67 | пожаловать | a sense marked dated | Pass | Pass | Pass |
| 68 | пожаловать | a sense marked historical | Pass | Pass | Pass |
| 69 | пожаловать | a sense marked ironic | Pass | Pass | Pass |
| 70 | пожаловать | the stress marked on the word | Pass | Pass | Pass |
| 71 | maialina | a link to the word it comes from or is mixed up with: a diminutive | Pass | Pass | Pass |
| 72 | maialina | a link to the word it comes from or is mixed up with: a feminine | Pass | Pass | Pass |
| 73 | maialina | a sense marked derogatory | Pass | Pass | Pass |
| 74 | maialina | a sense marked endearing | Pass | Pass | Pass |
| 75 | maialina | a sense marked humorous | Pass | Pass | Pass |
| 76 | maialina | the stress and the open or close vowel marked on the word | Pass | Pass | Pass |
| 77 | übergeben | a rare sense | Pass | Pass | Pass |
| 78 | übergeben | a reflexive sense of a verb | Pass | Pass | Pass |
| 79 | übergeben | a separable verb | Pass | Pass | Pass |
| 80 | übergeben | two words of one spelling, said differently | Pass | Pass | Pass |
| 81 | base on | a grammar value that holds often, not mostly | Pass | Pass | Pass |
| 82 | base on | a phrase other words can come between | Pass | Pass | Pass |
| 83 | base on | the form or the kind of sentence a word is met in | Pass | Pass | Pass |
| 84 | treiben | a link to the word it comes from or is mixed up with: a verbal noun | Pass | Pass | Pass |
| 85 | treiben | a sense marked disapproving | Pass | Pass | Pass |
| 86 | treiben | a verb with both auxiliaries | Pass | Pass | Pass |
| 87 | su | a sense marked polite | Pass | Pass | Pass |
| 88 | su | a word with one form for both genders | Pass | Pass | Pass |
| 89 | su | the side of its noun a modifier stands on | Pass | Pass | Pass |
| 90 | romantic | a link to the word it comes from or is mixed up with: an adjective of a noun | Pass | Pass | Pass |
| 91 | romantic | a spelling that is the usual one | Pass | Pass | Pass |
| 92 | heureusement | a link to the word it comes from or is mixed up with: an adverb of an adjective | Pass | Pass | Pass |
| 93 | heureusement | a word in h, y, w or ou that the one before elides and links to | Pass | Pass | Pass |
| 94 | vos | a sense marked familiar | Pass | Pass | Pass |
| 95 | vos | a sense used only in one part of the language, a whole area | Pass | Pass | Pass |
| 96 | scomparire | a link to the verb a verb is conjugated like | Pass | Pass | Pass |
| 97 | scomparire | a sense marked euphemistic | Pass | Pass | Pass |
| 98 | don't | a contraction with the words it stands for | Pass | Pass | Pass |
| 99 | years | a headword that is an inflected form: the reader is sent to its word | Pass | Pass | Pass |
| 100 | fucking | a sense marked offensive | Pass | Pass | Pass |
| 101 | media | the number of the verb a noun takes | Pass | Pass | Pass |
| 102 | de | a headword that is no word (an abbreviation, a name): nothing invented | Pass | Pass | Pass |
| 103 | security | a link to the word it comes from or is mixed up with: an abstract noun | Pass | Pass | Pass |
| 104 | player | a link to the word it comes from or is mixed up with: an agent noun | Pass | Pass | Pass |
| 105 | all right | a headword that is another word's spelling: the reader is sent to that word | Pass | Pass | Pass |
| 106 | foot | a link to the phrase a word is mostly met in | Pass | Pass | Pass |
| 107 | mid | a sense marked poetic | Pass | Pass | Pass |
| 108 | daddy | a link to the word it comes from or is mixed up with: an endearing form | Pass | Pass | Pass |
| 109 | irre | a link to the phrase a word is met in and nowhere else | Pass | Pass | Pass |
| 110 | un | a word the one before neither elides nor links to | Pass | Pass | Pass |
| 111 | henry | a word the one before may elide and link to, or not | Pass | Pass | Pass |
| 112 | salón | a link to the word it comes from or is mixed up with: an augmentative | Pass | Pass | Pass |
| 113 | home | an Italian word that takes lo or an unelided la against its first sound | Pass | Pass | Pass |
| 114 | вид | a partitive | Pass | Pass | Pass |
| 115 | вид | a second locative | Pass | Pass | Pass |
| 116 | guruji | a sense marked honorific | Pass | Pass | Pass |
| 117 | глаз | a form used after numbers | Pass | Pass | Pass |
| 118 | 行く | a Japanese word given as a reading in kana, not a transcription | Pass | Pass | Pass |
| 119 | 行く | a use of the word as a suffix, a prefix or an auxiliary | Pass | Pass | Pass |
| 120 | 行く | one word written in two scripts | Pass | Pass | Pass |
| 121 | 行く | the class of a Japanese verb or adjective | Pass | Pass | Pass |
| 122 | 行く | two readings of one Japanese word, one meaning | Pass | Pass | Pass |
| 123 | 電話 | a noun that makes a verb with する | Pass | Pass | Pass |
| 124 | 電話 | the counter a Japanese noun is counted with | Pass | Pass | Pass |
| 125 | 電話 | the pitch accent of a Japanese word | Pass | Pass | Pass |
| 126 | 参る | a sense marked humble | Pass | Pass | Pass |
| 127 | app | a grammar value that holds sometimes | Pass | Pass | Pass |
| 128 | app | a word printed in italics | Pass | Pass | Pass |
| 129 | app | a word still felt to be another language's | Pass | Pass | Pass |
| 130 | unfortunately | a word set off by commas | Pass | Pass | Pass |
| 131 | unfortunately | where in its sentence a word stands | Pass | Pass | Pass |
| 132 | spam | a change of spelling its forms make | Pass | Pass | Pass |
| 133 | spam | a trademark, or a word that began as one | Pass | Pass | Pass |
| 134 | Event | a noun also used with a second gender | Pass | Pass | Pass |
| 135 | rico | the verb "be" a Spanish or Portuguese adjective stands after | Pass | Pass | Pass |
| 136 | escapar | a verb used with a reflexive pronoun in some of its uses | Pass | Pass | Pass |
| 137 | has | a link to the shorter word or abbreviation used for a word | Pass | Pass | Pass |
| 138 | has | a note on one sense's grammar | Pass | Pass | Pass |
| 139 | p | a link to the longer word a short one stands for | Pass | Pass | Pass |
| 140 | ce | a form chosen by how the next word begins | Pass | Pass | Pass |
| 141 | août | a spelling a reform introduced beside the traditional one | Pass | Pass | Pass |
| 142 | a | a Spanish feminine noun in stressed a that keeps la | Pass | Pass | Pass |
| 143 | bueno | a form a word takes only before its noun | Pass | Pass | Pass |
| 144 | agua | a Spanish feminine noun that takes el and un | Pass | Pass | Pass |
| 145 | e | an Italian word after which the next consonant is said double | Pass | Pass | Pass |
| 146 | USA | an abbreviation, with how it is read aloud | Pass | Pass | Pass |
| 147 | scissors | a noun used only in the plural | Pass | Pass | Pass |

## Additional field checks

| # | Lookup | Expected text | API | Web | Mobile |
|---:|---|---|---|---|---|
| 148 | awful | awful | Pass | Pass | Pass |
| 149 | awful | very bad or unpleasant → A2 → The food at that hotel was absolutely awful. | Pass | Pass | Pass |
| 150 | awful | from awe noun | Pass | Pass | Pass |
| 151 | southwest | only before a noun → not comparable | Pass | Pass | Pass |
| 152 | пожаловать | perfective | Pass | Pass | Pass |
| 153 | treiben | transitive or intransitive → irregular | Pass | Pass | Pass |
| 154 | treiben | with sein | Pass | Pass | Pass |
| 155 | treiben | trieb → /ˈtʁiːp/ → 3rd person singular indicative past → getrieben → past participle | Pass | Pass | Pass |
| 156 | вид | countable → inanimate → declension 2 | Pass | Pass | Pass |
| 157 | 行く | 行きます → いきます → present polite | Pass | Pass | Pass |
| 158 | waste | often with the indefinite article | Pass | Pass | Pass |
| 159 | waste | usually in the passive | Pass | Pass | Pass |
| 160 | unequal | not comparable | Pass | Pass | Pass |
| 161 | Namib | usually with the definite article | Pass | Pass | Pass |
| 162 | crimefighting | often before another noun | Pass | Pass | Pass |
| 163 | can't be bothered | usually in negative sentences | Pass | Pass | Pass |
| 164 | pragmatics | takes a singular verb | Pass | Pass | Pass |
| 165 | absent | reflexive | Pass | Pass | Pass |
| 166 | enow | often after the noun | Pass | Pass | Pass |
| 167 | push forward | reflexive | Pass | Pass | Pass |
| 168 | Fratz | Austria: → weak declension | Pass | Pass | Pass |
| 169 | Rede und Antwort stehen | Austria: with sein | Pass | Pass | Pass |
| 170 | pompis | Mexico: feminine → plural only | Pass | Pass | Pass |
| 171 | 安心 | makes a verb with する | Pass | Pass | Pass |
| 172 | good | better → comparative → best → superlative | Pass | Pass | Pass |
| 173 | look forward to | often in the progressive | Pass | Pass | Pass |
| 174 | spell | irregular → American: regular | Pass | Pass | Pass |
| 175 | три | трёх → genitive / prepositional → трёх → accusative animate | Pass | Pass | Pass |
| 176 | decimotercero | decimotercer → masculine singular ordinal | Pass | Pass | Pass |
| 177 | tu | tus → 2nd person plural possessive | Pass | Pass | Pass |
| 178 | yourself | yourselves → 2nd person plural reflexive pronoun | Pass | Pass | Pass |
| 179 | كتاب | a root | Pass | Pass | Pass |
| 180 | kitabu | a noun class | Pass | Pass | Pass |
| 181 | siéger | é becomes è before a silent ending: je siège → g becomes ge before a or o: nous siégeons | Pass | Pass | Pass |
| 182 | payer | y can become i before a silent ending: je paie, je paye, je paierai, je payerai | Pass | Pass | Pass |
| 183 | by the way | usually at the start or the end of a sentence, set off by commas | Pass | Pass | Pass |
| 184 | resfriado | usually with estar | Pass | Pass | Pass |
| 185 | atypically | sometimes at the start of a sentence | Pass | Pass | Pass |
| 186 | contralto | also feminine | Pass | Pass | Pass |
| 187 | après | borrowed from French | Pass | Pass | Pass |
| 188 | Tempo | originally a trademark | Pass | Pass | Pass |
| 189 | donner lieu | usually before à, the subject is usually a thing or événement | Pass | Pass | Pass |
| 190 | benché | followed by the subjunctive, sometimes before an adjective or a past participle | Pass | Pass | Pass |
| 191 | übrighaben | not used in the passive, usually with etwas, viel, wenig or nichts, the subject is usually a person | Pass | Pass | Pass |
| 192 | du tout | short for pas du tout, with a negative word or sans, used alone as a sentence | Pass | Pass | Pass |
| 193 | wilayat | wilayats → plural, usually, usually said of districts of Oman | Pass | Pass | Pass |
| 194 | Mademoiselle | usually used to address someone, often used as a title before a name, shortened to Mlle | Pass | Pass | Pass |
| 195 | tannie | often used to address someone, often used as a title before a name | Pass | Pass | Pass |
| 196 | gegenübersitzen | the pronoun means each other, takes a dative object, reflexive pronoun in the dative | Pass | Pass | Pass |
| 197 | wegholen | the pronoun has no meaning of its own, reflexive pronoun in the dative | Pass | Pass | Pass |
| 198 | Zeit ist Geld | proverb, used alone as a sentence | Pass | Pass | Pass |
| 199 | bad news travels fast | proverb, usually used alone as a sentence | Pass | Pass | Pass |
| 200 | dreißigste | ordinal number, sometimes used as a noun | Pass | Pass | Pass |
| 201 | trece | cardinal number | Pass | Pass | Pass |
| 202 | jammervoll | sometimes used as an adverb | Pass | Pass | Pass |
| 203 | caillera | collective noun, same gender for a man or a woman | Pass | Pass | Pass |
| 204 | quincalla | collective noun | Pass | Pass | Pass |
| 205 | Vamp | same gender for a man or a woman | Pass | Pass | Pass |
| 206 | si jamais | followed by the indicative | Pass | Pass | Pass |
| 207 | kund | takes a genitive object | Pass | Pass | Pass |
| 208 | férir | lacks some forms | Pass | Pass | Pass |
| 209 | recollect | not usually used in the progressive | Pass | Pass | Pass |
| 210 | адресовать | short form | Pass | Pass | Pass |
| 211 | вона | without a preposition, after a preposition | Pass | Pass | Pass |
| 212 | алкоголичка | animate, inanimate | Pass | Pass | Pass |
| 213 | бульон | бульо́ну → colloquial partitive singular | Pass | Pass | Pass |
| 214 | тестировать | imperfective → also perfective | Pass | Pass | Pass |
| 215 | моросить | intransitive → often impersonal | Pass | Pass | Pass |
| 216 | пересохнуть | also impersonal | Pass | Pass | Pass |
| 217 | відносність | відно́сности → genitive singular since the spelling reform, sometimes | Pass | Pass | Pass |
| 218 | hectare | singular after a number | Pass | Pass | Pass |
| 219 | dollar | singular after a number | Pass | Pass | Pass |
| 220 | fietsen | with hebben or zijn → zijn when a direction is named | Pass | Pass | Pass |
| 221 | macht | machtje → diminutive, rarely used | Pass | Pass | Pass |
| 222 | huis | het → countable | Pass | Pass | Pass |
| 223 | matras | de → feminine → also het | Pass | Pass | Pass |
| 224 | lekarz | masculine → personal | Pass | Pass | Pass |

## Writer schema fields

Tested fields point to a lookup and API assertion paired with checks on both clients. Unsupported includes missing test examples as well as missing product support. Each reason identifies which applies.

### Tested (223)

| Schema field | Evidence or reason |
|---|---|
| `component.inflects` | au-dessus de / lexemes.0.components.0.inflects |
| `component.lemma` | au-dessus de / lexemes.0.components.0.lemma |
| `component.text` | au-dessus de / lexemes.0.components.0.text |
| `entry.headword` | awful / senses.0.headword |
| `entry.language` | awful / language |
| `entry.lexemes` | awful / lexemes.0.relations.0.type |
| `features.Animacy` | три / lexemes.0.forms.3.features.Animacy |
| `features.Aspect` | look forward to / senses.0.grammar.used_in.0.Aspect |
| `features.Case` | Kraft / lexemes.0.forms.0.features.Case |
| `features.Definite` | las / lexemes.0.relations.0.features.Definite |
| `features.Degree` | good / lexemes.0.forms.0.features.Degree |
| `features.Gender` | las / lexemes.0.relations.0.features.Gender |
| `features.Mood` | treiben / lexemes.0.forms.0.features.Mood |
| `features.NumType` | decimotercero / lexemes.0.forms.0.features.NumType |
| `features.Number` | Kraft / lexemes.0.forms.0.features.Number |
| `features.Person` | las / lexemes.1.relations.0.features.Person |
| `features.Polarity` | can't be bothered / lexemes.0.grammar.used_in.0.Polarity |
| `features.Polite` | 行く / lexemes.0.forms.0.features.Polite |
| `features.Poss` | tu / lexemes.0.forms.0.features.Poss |
| `features.PronType` | las / lexemes.1.relations.0.features.PronType |
| `features.Reflex` | yourself / lexemes.0.forms.0.features.Reflex |
| `features.Tense` | treiben / lexemes.0.forms.0.features.Tense |
| `features.VerbForm` | treiben / lexemes.0.forms.1.features.VerbForm |
| `features.Voice` | base on / lexemes.0.grammar.used_in.0.Voice |
| `form.features` | Kraft / lexemes.0.forms.0.features |
| `form.form` | Kraft / lexemes.0.forms.0.form |
| `form.frequency` | wilayat / lexemes.0.forms.0.frequency |
| `form.ipa` | treiben / lexemes.0.forms.0.ipa |
| `form.notation` | 行く / lexemes.0.forms.0.notation |
| `form.note` | Ross / lexemes.0.forms.2.note |
| `form.reading` | пожаловать / lexemes.0.forms.0.reading |
| `form.senses` | Ross / lexemes.0.forms.2.senses |
| `form.varieties` | Ross / lexemes.0.forms.2.varieties |
| `labels.attitude` | gosse / senses.1.labels.attitude |
| `labels.domain` | Kraft / senses.5.labels.domain |
| `labels.figurative` | au-dessus de / senses.2.labels.figurative |
| `labels.formality` | awful / senses.2.labels.formality |
| `labels.normativity` | awful / senses.4.labels.normativity |
| `labels.politeness` | su / senses.1.labels.politeness |
| `labels.rare` | übergeben / senses.3.labels.rare |
| `labels.style` | awful / senses.3.labels.style |
| `labels.time` | awful / senses.3.labels.time |
| `lexeme.components` | au-dessus de / lexemes.0.components |
| `lexeme.forms` | Kraft / lexemes.0.forms.0.form |
| `lexeme.grammar` | au-dessus de / lexemes.0.grammar.note |
| `lexeme.grammar.address` | Mademoiselle / lexemes.0.grammar.address |
| `lexeme.grammar.agreement` | media / lexemes.0.grammar.agreement |
| `lexeme.grammar.also_as` | dreißigste / lexemes.0.grammar.also_as |
| `lexeme.grammar.animacy` | вид / lexemes.0.grammar.animacy |
| `lexeme.grammar.article` | southwest / lexemes.2.grammar.article |
| `lexeme.grammar.aspect` | пожаловать / lexemes.0.grammar.aspect |
| `lexeme.grammar.auxiliary` | treiben / lexemes.0.grammar.auxiliary |
| `lexeme.grammar.beside` | donner lieu / lexemes.0.grammar.beside |
| `lexeme.grammar.beside.kinds` | benché / lexemes.0.grammar.beside.0.kinds |
| `lexeme.grammar.beside.level` | donner lieu / lexemes.0.grammar.beside.0.level |
| `lexeme.grammar.beside.side` | donner lieu / lexemes.0.grammar.beside.0.side |
| `lexeme.grammar.beside.words` | donner lieu / lexemes.0.grammar.beside.0.words |
| `lexeme.grammar.by_variety` | Ross / lexemes.0.grammar.by_variety |
| `lexeme.grammar.by_variety.auxiliary` | Rede und Antwort stehen / lexemes.0.grammar.by_variety.de-AT.auxiliary |
| `lexeme.grammar.by_variety.declension` | Fratz / lexemes.0.grammar.by_variety.de-AT.declension |
| `lexeme.grammar.by_variety.gender` | pompis / lexemes.0.grammar.by_variety.es-MX.gender |
| `lexeme.grammar.by_variety.irregular` | spell / lexemes.1.grammar.by_variety.en-US.irregular |
| `lexeme.grammar.by_variety.number` | pompis / lexemes.0.grammar.by_variety.es-MX.number |
| `lexeme.grammar.by_variety.plural_class` | Ross / lexemes.0.grammar.by_variety.de-AT.plural_class |
| `lexeme.grammar.classifier` | 電話 / lexemes.0.grammar.classifier |
| `lexeme.grammar.collective` | caillera / lexemes.0.grammar.collective |
| `lexeme.grammar.comparable` | southwest / lexemes.0.grammar.comparable |
| `lexeme.grammar.conjugation` | 行く / lexemes.0.grammar.conjugation |
| `lexeme.grammar.copula` | resfriado / lexemes.0.grammar.copula |
| `lexeme.grammar.countability` | вид / lexemes.0.grammar.countability |
| `lexeme.grammar.declension` | вид / lexemes.0.grammar.declension |
| `lexeme.grammar.defective` | férir / lexemes.0.grammar.defective |
| `lexeme.grammar.gender` | gosse / lexemes.0.grammar.gender |
| `lexeme.grammar.gender_also` | Event / lexemes.0.grammar.gender_also |
| `lexeme.grammar.gender_fixed` | caillera / lexemes.0.grammar.gender_fixed |
| `lexeme.grammar.initial` | heureusement / lexemes.0.grammar.initial |
| `lexeme.grammar.invariable` | au-dessus de / lexemes.0.grammar.invariable |
| `lexeme.grammar.irregular` | treiben / lexemes.0.grammar.irregular |
| `lexeme.grammar.italics` | app / lexemes.0.grammar.italics |
| `lexeme.grammar.loan` | app / lexemes.0.grammar.loan |
| `lexeme.grammar.mainly` | gosse / lexemes.1.grammar.mainly |
| `lexeme.grammar.mood_after` | benché / lexemes.0.grammar.mood_after |
| `lexeme.grammar.not_used_in` | übrighaben / lexemes.0.grammar.not_used_in |
| `lexeme.grammar.note` | au-dessus de / lexemes.0.grammar.note |
| `lexeme.grammar.noun_class` | kitabu / lexemes.0.grammar.noun_class |
| `lexeme.grammar.num_type` | dreißigste / lexemes.0.grammar.num_type |
| `lexeme.grammar.number` | gosse / lexemes.1.grammar.number |
| `lexeme.grammar.object_case` | gegenübersitzen / lexemes.0.grammar.object_case |
| `lexeme.grammar.often` | base on / lexemes.0.grammar.often |
| `lexeme.grammar.parenthetical` | by the way / lexemes.0.grammar.parenthetical |
| `lexeme.grammar.placement` | su / lexemes.0.grammar.placement |
| `lexeme.grammar.plural_class` | Kraft / lexemes.0.grammar.plural_class |
| `lexeme.grammar.position` | southwest / lexemes.0.grammar.position |
| `lexeme.grammar.proverb` | Zeit ist Geld / lexemes.0.grammar.proverb |
| `lexeme.grammar.reflexive` | absent / lexemes.2.grammar.reflexive |
| `lexeme.grammar.reflexive_case` | gegenübersitzen / lexemes.0.grammar.reflexive_case |
| `lexeme.grammar.reflexive_meaning` | gegenübersitzen / lexemes.0.grammar.reflexive_meaning |
| `lexeme.grammar.respelling` | spam / lexemes.1.grammar.respelling |
| `lexeme.grammar.root` | كتاب / lexemes.0.grammar.root |
| `lexeme.grammar.said_of` | donner lieu / lexemes.0.grammar.said_of |
| `lexeme.grammar.said_of.kinds` | donner lieu / lexemes.0.grammar.said_of.0.kinds |
| `lexeme.grammar.said_of.level` | donner lieu / lexemes.0.grammar.said_of.0.level |
| `lexeme.grammar.said_of.role` | donner lieu / lexemes.0.grammar.said_of.0.role |
| `lexeme.grammar.said_of.words` | donner lieu / lexemes.0.grammar.said_of.0.words |
| `lexeme.grammar.sentence_place` | by the way / lexemes.0.grammar.sentence_place |
| `lexeme.grammar.separable` | übergeben / lexemes.1.grammar.separable |
| `lexeme.grammar.separable_prefix` | übergeben / lexemes.1.grammar.separable_prefix |
| `lexeme.grammar.sometimes` | app / lexemes.0.grammar.sometimes |
| `lexeme.grammar.stands_alone` | Zeit ist Geld / lexemes.0.grammar.stands_alone |
| `lexeme.grammar.suru` | 安心 / lexemes.1.grammar.suru |
| `lexeme.grammar.title` | Mademoiselle / lexemes.0.grammar.title |
| `lexeme.grammar.trademark` | spam / lexemes.2.grammar.trademark |
| `lexeme.grammar.used_in` | base on / lexemes.0.grammar.used_in |
| `lexeme.grammar.valency` | treiben / lexemes.0.grammar.valency |
| `lexeme.kind` | don't / lexemes.0.kind |
| `lexeme.lemma` | Kraft / lexemes.1.lemma |
| `lexeme.pos` | awful / lexemes.0.partOfSpeech |
| `lexeme.pronunciations` | awful / pronunciations.0.variety |
| `lexeme.relations` | awful / lexemes.0.relations.0.type |
| `lexeme.senses` | has / senses.0.grammar.note |
| `lexeme.separable` | base on / lexemes.0.separable |
| `lexeme.spellings` | au-dessus de / lexemes.0.spellings |
| `pronunciation.accent` | 電話 / pronunciations.0.details.accent |
| `pronunciation.context` | au-dessus de / pronunciations.0.context |
| `pronunciation.ipa` | awful / pronunciations.0.ipa |
| `pronunciation.notation` | 行く / pronunciations.0.details.notation |
| `pronunciation.note` | au-dessus de / pronunciations.1.details.note |
| `pronunciation.reading` | пожаловать / pronunciations.0.details.reading |
| `pronunciation.spelling` | au-dessus de / pronunciations.0.details.spelling |
| `pronunciation.variety` | awful / pronunciations.0.variety |
| `relation.features` | las / lexemes.0.relations.0.features |
| `relation.lemma` | awful / lexemes.0.relations.0.lemma |
| `relation.pos` | awful / lexemes.0.relations.0.partOfSpeech |
| `relation.senses` | au-dessus de / lexemes.0.relations.1.senses |
| `relation.type` | awful / lexemes.0.relations.0.type |
| `relation.why` | au-dessus de / lexemes.0.relations.0.why |
| `respelling.before` | siéger / lexemes.0.grammar.respelling.1.before |
| `respelling.change` | spam / lexemes.1.grammar.respelling.0.change |
| `respelling.examples` | spam / lexemes.1.grammar.respelling.0.examples |
| `respelling.optional` | payer / lexemes.0.grammar.respelling.0.optional |
| `respelling.to` | spam / lexemes.1.grammar.respelling.0.to |
| `respelling.when` | siéger / lexemes.0.grammar.respelling.0.when |
| `sense.antonyms` | awful / senses.0.antonyms |
| `sense.antonyms.lemma` | awful / senses.0.antonyms.0 |
| `sense.antonyms.pos` | awful / senses.0.antonymPartsOfSpeech.0 |
| `sense.cefr` | awful / senses.0.cefr |
| `sense.collocations` | awful / senses.0.collocations.0 |
| `sense.definition` | awful / senses.0.definition |
| `sense.example` | awful / senses.0.examples.0.text |
| `sense.frames` | awful / senses.1.frames |
| `sense.grammar` | has / senses.0.grammar.note |
| `sense.grammar.address` | tannie / senses.0.grammar.address |
| `sense.grammar.agreement` | pragmatics / senses.0.grammar.agreement |
| `sense.grammar.also_as` | jammervoll / senses.0.grammar.also_as |
| `sense.grammar.article` | waste / senses.2.grammar.article |
| `sense.grammar.auxiliary` | treiben / senses.2.grammar.auxiliary |
| `sense.grammar.beside` | übrighaben / senses.0.grammar.beside |
| `sense.grammar.beside.kinds` | du tout / senses.0.grammar.beside.0.kinds |
| `sense.grammar.beside.level` | übrighaben / senses.0.grammar.beside.0.level |
| `sense.grammar.beside.side` | übrighaben / senses.0.grammar.beside.0.side |
| `sense.grammar.beside.words` | übrighaben / senses.0.grammar.beside.0.words |
| `sense.grammar.collective` | quincalla / senses.0.grammar.collective |
| `sense.grammar.comparable` | unequal / senses.1.grammar.comparable |
| `sense.grammar.copula` | rico / senses.1.grammar.copula |
| `sense.grammar.countability` | Kraft / senses.2.grammar.countability |
| `sense.grammar.gender_also` | contralto / senses.1.grammar.gender_also |
| `sense.grammar.gender_fixed` | Vamp / senses.0.grammar.gender_fixed |
| `sense.grammar.loan` | après / senses.0.grammar.loan |
| `sense.grammar.mainly` | waste / senses.6.grammar.mainly |
| `sense.grammar.mood_after` | si jamais / senses.0.grammar.mood_after |
| `sense.grammar.not_used_in` | recollect / senses.0.grammar.not_used_in |
| `sense.grammar.note` | has / senses.0.grammar.note |
| `sense.grammar.num_type` | trece / senses.1.grammar.num_type |
| `sense.grammar.number` | Kraft / senses.4.grammar.number |
| `sense.grammar.object_case` | kund / senses.1.grammar.object_case |
| `sense.grammar.often` | waste / senses.2.grammar.often |
| `sense.grammar.parenthetical` | unfortunately / senses.0.grammar.parenthetical |
| `sense.grammar.placement` | enow / senses.0.grammar.placement |
| `sense.grammar.position` | awful / senses.1.grammar.position |
| `sense.grammar.proverb` | bad news travels fast / senses.0.grammar.proverb |
| `sense.grammar.reflexive` | push forward / senses.3.grammar.reflexive |
| `sense.grammar.reflexive_case` | wegholen / senses.1.grammar.reflexive_case |
| `sense.grammar.reflexive_meaning` | wegholen / senses.1.grammar.reflexive_meaning |
| `sense.grammar.said_of` | übrighaben / senses.0.grammar.said_of |
| `sense.grammar.said_of.kinds` | übrighaben / senses.0.grammar.said_of.0.kinds |
| `sense.grammar.said_of.level` | übrighaben / senses.0.grammar.said_of.0.level |
| `sense.grammar.said_of.role` | übrighaben / senses.0.grammar.said_of.0.role |
| `sense.grammar.said_of.words` | wilayat / senses.0.grammar.said_of.0.words |
| `sense.grammar.sentence_place` | unfortunately / senses.0.grammar.sentence_place |
| `sense.grammar.sometimes` | atypically / senses.0.grammar.sometimes |
| `sense.grammar.stands_alone` | du tout / senses.1.grammar.stands_alone |
| `sense.grammar.suru` | 電話 / senses.1.grammar.suru |
| `sense.grammar.title` | tannie / senses.0.grammar.title |
| `sense.grammar.trademark` | Tempo / senses.2.grammar.trademark |
| `sense.grammar.used_in` | waste / senses.6.grammar.used_in |
| `sense.grammar.valency` | übergeben / senses.2.grammar.valency |
| `sense.labels` | awful / senses.3.labels.time |
| `sense.regions` | awful / senses.4.regions |
| `sense.regions.extent` | awful / senses.4.regions.0.extent |
| `sense.regions.variety` | awful / senses.4.regions.0.variety |
| `sense.spellings` | southwest / senses.3.spellings |
| `sense.standard_alternative` | awful / senses.4.standardAlternative |
| `spelling.frequency` | southwest / lexemes.2.spellings.2.frequency |
| `spelling.pre_reform` | Ross / lexemes.0.spellings.1.pre_reform |
| `spelling.script` | 行く / lexemes.0.spellings.0.script |
| `spelling.text` | au-dessus de / lexemes.0.spellings.0.text |
| `spelling.varieties` | southwest / lexemes.2.spellings.0.varieties |
| `features.Before` | ce / lexemes.0.forms.0.features.Before |
| `features.Placement` | bueno / lexemes.0.forms.0.features.Placement |
| `lexeme.grammar.next_start` | e / lexemes.0.grammar.next_start |
| `spelling.reformed` | août / lexemes.0.spellings.1.reformed |
| `lexeme.grammar.read` | USA / lexemes.0.grammar.read |
| `features.Variant` | адресовать / lexemes.0.forms.6.features.Variant |
| `features.PrepCase` | вона / lexemes.0.forms.0.features.PrepCase |
| `sense.grammar.animacy` | алкоголичка / senses.0.grammar.animacy |
| `features.Style` | бульон / lexemes.0.forms.1.features.Style |
| `features.Reformed` | відносність / lexemes.0.forms.1.features.Reformed |
| `lexeme.grammar.after_number` | hectare / lexemes.0.grammar.after_number |
| `lexeme.grammar.aspect_also` | тестировать / lexemes.0.grammar.aspect_also |
| `lexeme.grammar.be_with` | fietsen / lexemes.0.grammar.be_with |
| `lexeme.grammar.valency_also` | моросить / lexemes.0.grammar.valency_also |
| `sense.grammar.after_number` | dollar / senses.0.grammar.after_number |
| `sense.grammar.valency_also` | пересохнуть / senses.0.grammar.valency_also |

### Internal (15)

| Schema field | Evidence or reason |
|---|---|
| `entry.reject` | Studio uses the reason for redirects and misses. Discover checks the resulting lookup. |
| `entry.retired_lexemes` | Ingest's record of an identifier an earlier version of the entry had, so what was saved against it can follow. No client shows it. |
| `entry.retired_lexemes.id` | Ingest's record of an identifier an earlier version of the entry had, so what was saved against it can follow. No client shows it. |
| `entry.retired_lexemes.lemma` | Ingest's record of an identifier an earlier version of the entry had, so what was saved against it can follow. No client shows it. |
| `entry.retired_lexemes.pos` | Ingest's record of an identifier an earlier version of the entry had, so what was saved against it can follow. No client shows it. |
| `lexeme.grammar.h_aspire` | Studio converts the legacy French flag to initial before publication. |
| `lexeme.homograph` | Ingest's number that tells two lexemes of one lemma and part of speech apart. The clients order by it and show nothing of it. |
| `lexeme.id` | An identifier ingest sets in the entry's file. The clients use it as a key and show nothing of it. |
| `lexeme.retired` | Ingest's record of an identifier an earlier version of the entry had, so what was saved against it can follow. No client shows it. |
| `lexeme.retired.definition` | Ingest's record of an identifier an earlier version of the entry had, so what was saved against it can follow. No client shows it. |
| `lexeme.retired.id` | Ingest's record of an identifier an earlier version of the entry had, so what was saved against it can follow. No client shows it. |
| `pronunciation.before` | The backend uses this condition to match a reading in context. Discover receives the resulting selection and the text in context. |
| `pronunciation.weak` | The backend uses this flag for contextual selection. The standalone lookup shows the context text. |
| `sense.from` | Studio removes evidence identifiers during ingestion. |
| `sense.id` | An identifier ingest sets in the entry's file. The clients use it as a key and show nothing of it. |

### Unsupported (1)

| Schema field | Evidence or reason |
|---|---|
| `sense.grammar.defective` | No written entry says it of one sense yet. The same key on the word is checked on férir, and both clients show a sense's with the same label. |
