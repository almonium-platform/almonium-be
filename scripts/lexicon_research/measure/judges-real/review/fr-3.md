# French: entries to check (3 of 3)

These are entries of a learner's dictionary of French, written by a model. Do not correct them and do
not rank them. For each entry say which of the faults below it has, if any. Most entries of a good
dictionary have none: report a fault only when you could show it from a dictionary of French.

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
  sense, or an example is not natural French.
- **collocation**: a collocation that is not said that way in French; or one that does not belong
  among the ten a learner is shown for the sense, because anyone would build it from the meanings
  or because it is rare; or a list that lacks the commonest partner of the sense while it has
  rarer ones. Quote the collocation in "what". A frame with the wrong preposition or case is a
  fact, not this.

Do not report: the order of senses, a CEFR level off by one step, how syllables are divided, a
definition you would have worded differently when the given one is true, or anything about style.

These are this dictionary's own definitions, not faults:

- valency Refl stands for every use with a reflexive pronoun, whatever a grammar of French calls it
  (reflexive, reciprocal, pronominal); Tr means the verb takes a direct object, so a verb whose
  object needs a preposition or the dative is Intr.
- a grammar value (countability, valency, position, number) says how the word is ordinarily used, as
  a learner's dictionary of French prints it: "Mass" is "uncountable" in that sense, although kinds
  of the thing can be counted. Followed by "mainly", the other use is common too. Report a value
  only when a learner's dictionary would not print it for this word or sense.
- position Attr means the adjective is used joined to a noun and not after a verb such as "be",
  wherever French puts it (before the noun in English, mostly after it in French); Pred means only
  after such a verb. Neither says on which side of the noun the adjective stands.
- a lexeme is one word with one way of saying and inflecting it. Two homonyms that are said and
  inflected alike are senses of one lexeme here, although dictionaries of French number them apart.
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

### 21. septième

**Lexeme 1: septième**, ADJ
- grammar: comparable False
- said: /sɛ.ˈtjɛm/ (fr-FR)
  1. [A2] qui occupe dans une série le rang suivant immédiatement le sixième
     - example: Elle habite au septième étage d'un immeuble sans ascenseur.
     - collocations: le septième art; le septième jour; arriver septième
- relations: derived_from sept (NUM)
**Lexeme 2: septième**, NOUN
- grammar: gender Masc; countability Count
- said: /sɛ.ˈtjɛm/ (fr-FR)
  1. [B1] chacune des parts égales d'un tout divisé par le nombre qui suit six
     - example: Chaque héritier recevra un septième de la somme totale.
     - frames: un septième de qqch
- relations: derived_from septième (ADJ)
**Lexeme 3: septième**, NOUN
- grammar: gender Fem; countability Count
- said: /sɛ.ˈtjɛm/ (fr-FR)
  1. [C1] intervalle entre une note et celle qui se trouve six degrés plus haut
     - example: Le guitariste ajoute une septième pour enrichir son accord.
     - collocations: accord de septième; septième majeure; septième mineure; septième de dominante
     - labels: domain music
- relations: derived_from septième (ADJ)

### 22. traité

**Lexeme 1: traité**, NOUN
- grammar: gender Masc; countability Count
- said: /tʁe.ˈte/ (fr-FR)
  1. [B1] accord écrit et officiel conclu entre deux ou plusieurs États
     - example: Les deux pays doivent signer un traité de paix la semaine prochaine.
     - frames: traité entre qqch et qqch; traité sur qqch
     - collocations: signer un traité; ratifier un traité; conclure un traité; traité de paix; violer un traité; aux termes du traité; traité international
  2. [C1] ouvrage qui expose de façon méthodique et complète un sujet de savoir
     - example: Ce philosophe a écrit un long traité sur la nature humaine.
     - frames: traité de qqch; traité sur qqch
     - collocations: rédiger un traité
- relations: derived_from traiter (VERB)

### 23. financer

**Lexeme 1: financer**, VERB
- grammar: conjugation 1; valency Tr; auxiliary have; note c becomes ç before a and o: nous finançons, il finançait
- said: /fi.na.ˈse/ (fr-FR)
  1. [B1] donner ou procurer l'argent nécessaire pour réaliser quelque chose
     - example: La région finance en partie la rénovation de notre école.
     - frames: financer qqch; financer qqn
     - collocations: financer un projet; financer ses études; financer une campagne; financer en partie; être financé par l'État; financer entièrement
- relations: derived_from finance (NOUN)
