# German: entries to check (4 of 4)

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

### 31. Mut

**Lexeme 1: Mut**, NOUN
- grammar: gender Masc; number Sing; countability Count
- said: /ˈmuːt/ (de-DE)
- forms: Mutes [Case=Gen, Number=Sing] /ˈmuː.təs/; Muts [Case=Gen, Number=Sing] /ˈmuːts/
  1. [B1] Fähigkeit, trotz Angst oder Gefahr etwas Schwieriges zu tun oder zu wagen
     - example: Mir fehlt einfach der Mut, vor so vielen Leuten zu sprechen.
     - frames: den Mut haben, etw. zu tun; Mut zu + Dat; jmdm. Mut machen; jmdm. Mut zusprechen
     - collocations: Mut haben; den Mut verlieren; Mut fassen; Mut zeigen; Mut beweisen; allen Mut zusammennehmen; nur Mut
     - opposites: Feigheit
  2. [C1] innere Stimmung, in der sich jemand gerade befindet
     - example: Trotz des schlechten Wetters machten wir uns frohen Mutes auf den Weg.
     - collocations: guten Mutes sein; frohen Mutes
     - labels: time dated, style elevated
     - grammar: note mostly in the genitive phrases guten Mutes and frohen Mutes

### 32. antworten

**Lexeme 1: antworten**, VERB
- grammar: conjugation weak; auxiliary have; valency Intr, mainly; irregular False
- said: /ant.ˈvɔʁ.tən/ (de-DE)
- forms: antwortete [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈant.vɔʁ.tə.tə/; geantwortet [Tense=Past, VerbForm=Part] /ɡə.ˈant.vɔʁ.tət/
  1. [A1] auf eine Frage, einen Brief oder eine Bitte etwas sagen oder schreiben
     - example: Leider hat mir mein Vermieter noch immer nicht auf die E-Mail geantwortet.
     - frames: jmdm. antworten; antworten auf + Akk; etw. antworten; antworten, dass ...
     - collocations: auf eine Frage antworten; auf einen Brief antworten; schnell antworten; kurz antworten; ausweichend antworten; höflich antworten
     - opposites: fragen
  2. [B2] auf etwas mit einer bestimmten Handlung oder Reaktion eingehen
     - example: Die Regierung antwortet auf die Proteste mit neuen Gesetzen.
     - frames: antworten auf + Akk; antworten mit + Dat
- relations: derived_from Antwort (NOUN); confusable beantworten (VERB): antworten takes auf + Akk (auf eine Frage antworten), beantworten a direct object (eine Frage beantworten)
