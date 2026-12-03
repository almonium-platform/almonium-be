# German: entries to check (3 of 3)

These are entries of a learner's dictionary of German, written by a model. Do not correct them and do
not rank them. For each entry say which of the faults below it has, if any. Most entries of a good
dictionary have none: report a fault only when you could show it from a dictionary of German.

## The faults

- **fact**: something the entry states is false. A gender, a plural or another form, a part of
  speech, an auxiliary, a transcription that gives the wrong sound (not a matter of notation), a
  definition that gives a meaning the word does not have.
- **claim**: a restriction stated too strongly or wrongly. A region ("only" where the sense is used
  elsewhere too), a label (formal, dated, offensive) the sense does not deserve, a grammar value
  that is wrong for the word's ordinary use. A grammar value is not a claim because an exception
  to it exists: see below what it states.
- **missing-core**: the entry lacks one of the two or three commonest meanings or parts of speech of
  the word, one a learner at B1 or B2 meets in ordinary text.
- **missing-minor**: it lacks a meaning that a learner's dictionary lists but that is rarer than
  those the entry has. Not technical, dialectal or obsolete meanings: those are left out on purpose.
- **split**: two numbered senses are one meaning, or a mere construction or an idiom is numbered as
  a sense.
- **wording**: a definition is narrower or wider than its sense, an example does not show its
  sense, or an example is not natural German.
- **collocation**: a collocation that is not said that way in German; or one that does not belong
  among the ten a learner is shown for the sense, because anyone would build it from the meanings
  or because it is rare; or a list that lacks the commonest partner of the sense while it has
  rarer ones. Quote the collocation in "what". A frame with the wrong preposition or case is a
  fact, not this.

Do not report: the order of senses, a CEFR level off by one step, how syllables are divided, a
definition you would have worded differently when the given one is true, or anything about style.

These are this dictionary's own definitions, not faults:

- valency Refl stands for every use with a reflexive pronoun, whatever a grammar of German calls it
  (reflexive, reciprocal, pronominal); Tr means the verb takes a direct object, so a verb whose
  object needs a preposition or the dative is Intr.
- a grammar value (countability, valency, position, number) says how the word is ordinarily used, as
  a learner's dictionary of German prints it: "Mass" is "uncountable" in that sense, although kinds
  of the thing can be counted. Followed by "mainly", the other use is common too. Report a value
  only when a learner's dictionary would not print it for this word or sense.
- position Attr means the adjective is used joined to a noun and not after a verb such as "be",
  wherever German puts it (before the noun in English, mostly after it in French); Pred means only
  after such a verb. Neither says on which side of the noun the adjective stands.
- a lexeme is one word with one way of saying and inflecting it. Two homonyms that are said and
  inflected alike are senses of one lexeme here, although dictionaries of German number them apart.
- a headword that is also an inflected form of another word (given, ladies), an abbreviation or a
  name has only the lexemes it is the lemma of. The reader reaches the other word by a link that
  is not shown here.
- a frame is the word with what it governs, every open place marked (depend on sth); a collocation
  is the word with a particular word it usually goes with, or a set phrase, with no open place
  (heavy rain, in the lead). A sense holds at most five frames and ten collocations, so a missing one
  is not a fault.

## The answer

One line of JSON for every entry, in the order given, inside a single ```json block. An entry
without a fault has an empty list:

```json
{"id": 1, "findings": []}
{"id": 2, "findings": [{"fault": "claim", "where": "sense 2 regions", "what": "also used in Austria, so not 'only' Germany", "misleads": true}]}
```

"where" names the place (lexeme and sense by number, and the field). "what" is one sentence.
"misleads" is true when a learner would come away believing something false or would not find the
meaning in front of them, false when the fault is a blemish.

## The entries

### 21. welcher

**Lexeme 1: welcher**, DET
- grammar: declension strong; note declined like dieser: welcher, welche, welches
- said: /ˈvɛl.çɐ/ (de-DE)
  1. [A1] verwendet, um nach einer bestimmten Person oder Sache aus einer Menge zu fragen
     - example: Ich weiß nicht, welchen Zug wir morgen nehmen sollen.
     - grammar: note also used alone without a noun: Welcher gefällt dir?
  2. [B2] verwendet in Ausrufen, um Staunen über Art oder Ausmaß von etwas auszudrücken
     - example: Welche Freude, dich nach so langer Zeit wiederzusehen!
     - labels: style elevated
     - grammar: note often uninflected welch before ein or an adjective
**Lexeme 2: welcher**, PRON
- grammar: declension strong; note declined like dieser; no genitive forms in use
- said: /ˈvɛl.çɐ/ (de-DE)
  1. [B2] verwendet, um einen Nebensatz anzuschließen, der ein vorher genanntes Nomen näher beschreibt
     - example: Das Gebäude, welches gestern eröffnet wurde, gehört der Stadt.
     - labels: formality formal
     - grammar: note used instead of der, die, das, mostly in writing
  2. [B1] verwendet für eine nicht genauer bestimmte Menge von etwas schon Genanntem
     - example: Wir haben keine Milch mehr, ich kaufe morgen welche.
     - labels: formality informal
     - grammar: note refers to a plural or an uncountable noun

### 22. Manager

**Lexeme 1: Manager**, NOUN
- grammar: gender Masc; plural_class -; countability Count
- said: /ˈmɛ.nɪ.dʒɐ/ (de-DE)
- forms: Managers [Case=Gen, Number=Sing] /ˈmɛ.nɪ.dʒɐs/; Manager [Case=Nom, Number=Plur] /ˈmɛ.nɪ.dʒɐ/
  1. [B1] Person mit leitender Stellung in einem Unternehmen, die wichtige Entscheidungen trifft
     - example: Viele Manager arbeiten jede Woche deutlich mehr als fünfzig Stunden.
     - collocations: ein leitender Manager; ein erfolgreicher Manager; Manager eines Konzerns
  2. [B2] Person, die für einen Künstler oder Sportler Verträge, Termine und Geschäfte organisiert
     - example: Ihr Manager hat schon alle Konzerte für den Sommer geplant.
     - frames: Manager von + Dat

### 23. Merkur

**Lexeme 1: Merkur**, PROPN
- grammar: gender Masc; number Sing
- said: /ˈmɛʁ.kʊʁ/ (de-DE)
- forms: Merkurs [Case=Gen, Number=Sing] /ˈmɛʁ.kʊʁs/
  1. [B1] kleinster Planet unseres Sonnensystems, der der Sonne am nächsten ist
     - example: Von der Erde aus kann man den Merkur nur selten gut sehen.
     - grammar: note usually with the article: der Merkur
  2. [C1] römischer Gott des Handels und der Reisenden, Bote der Götter
     - example: Auf alten Bildern trägt Merkur oft einen Helm mit Flügeln.
     - labels: domain mythology
     - grammar: note used without an article
