# French: entries to check (4 of 4)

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

### 31. bilan

**Lexeme 1: bilan**, NOUN
- grammar: gender Masc; countability Count
- said: /bi.ˈlɑ̃/ (fr-FR)
  1. [B2] nombre de morts et de blessés après un accident ou une catastrophe
     - example: Le bilan de l'incendie s'élève à trois morts et dix blessés.
     - frames: bilan de qqch
     - collocations: bilan provisoire; bilan humain; bilan lourd; le bilan s'alourdit; le bilan s'élève à
  2. [B2] examen médical complet pour connaître l'état de santé d'une personne
     - example: Mon médecin m'a conseillé de faire un bilan de santé.
     - collocations: bilan de santé; bilan sanguin; faire un bilan
  3. [C1] document qui présente les biens et les dettes d'une entreprise à une date donnée
     - example: L'entreprise publie chaque année son bilan pour informer ses actionnaires.
     - collocations: déposer le bilan; bilan comptable; bilan annuel; établir le bilan
     - labels: domain finance

### 32. numérique

**Lexeme 1: numérique**, ADJ
- grammar: comparable False
- said: /ny.me.ˈʁik/ (fr-FR)
  1. [B1] qui enregistre, traite ou transmet des informations sous forme de nombres, en informatique
     - example: Mes parents ont enfin acheté un appareil photo numérique.
     - collocations: appareil photo numérique; télévision numérique; l'ère numérique; la fracture numérique; version numérique; format numérique; outils numériques; transition numérique
     - opposites: analogique
  2. [B2] qui concerne les nombres ou qui s'exprime par des nombres
     - example: Tapez votre code secret sur le clavier numérique de la porte.
     - collocations: clavier numérique; valeur numérique; supériorité numérique; calcul numérique; données numériques
