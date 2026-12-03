# Italian: entries to check (3 of 3)

These are entries of a learner's dictionary of Italian, written by a model. Do not correct them and do
not rank them. For each entry say which of the faults below it has, if any. Most entries of a good
dictionary have none: report a fault only when you could show it from a dictionary of Italian.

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
  sense, or an example is not natural Italian.
- **collocation**: a collocation that is not said that way in Italian; or one that does not belong
  among the ten a learner is shown for the sense, because anyone would build it from the meanings
  or because it is rare; or a list that lacks the commonest partner of the sense while it has
  rarer ones. Quote the collocation in "what". A frame with the wrong preposition or case is a
  fact, not this.

Do not report: the order of senses, a CEFR level off by one step, how syllables are divided, a
definition you would have worded differently when the given one is true, or anything about style.

These are this dictionary's own definitions, not faults:

- valency Refl stands for every use with a reflexive pronoun, whatever a grammar of Italian calls it
  (reflexive, reciprocal, pronominal); Tr means the verb takes a direct object, so a verb whose
  object needs a preposition or the dative is Intr.
- a grammar value (countability, valency, position, number) says how the word is ordinarily used, as
  a learner's dictionary of Italian prints it: "Mass" is "uncountable" in that sense, although kinds
  of the thing can be counted. Followed by "mainly", the other use is common too. Report a value
  only when a learner's dictionary would not print it for this word or sense.
- position Attr means the adjective is used joined to a noun and not after a verb such as "be",
  wherever Italian puts it (before the noun in English, mostly after it in French); Pred means only
  after such a verb. Neither says on which side of the noun the adjective stands.
- a lexeme is one word with one way of saying and inflecting it. Two homonyms that are said and
  inflected alike are senses of one lexeme here, although dictionaries of Italian number them apart.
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

### 21. assai

**Lexeme 1: assai**, ADV
- said: /as.ˈsa.i/ assài (it-IT)
  1. [B2] in grande misura, in modo notevole
     - example: Il viaggio di ritorno è stato assai più faticoso del previsto.
     - frames: assai + agg; assai + avv
     - collocations: assai meglio; assai peggio; assai spesso; assai prima; assai bene
     - opposites: poco
  2. [C1] usato con ironia per dire che qualcosa non interessa per niente
     - example: Che arrivi tardi o presto, a me importa assai.
     - collocations: me ne importa assai
     - labels: formality informal, attitude ironic
**Lexeme 2: assai**, ADJ
- grammar: invariable True; position Attr
- said: /as.ˈsa.i/ assài (it-IT)
  1. [C2] in grande numero o in grande quantità
     - example: In quella piazza si radunava assai gente ogni domenica.
     - labels: style literary

### 22. medioevo

**Lexeme 1: medioevo**, NOUN
- grammar: gender Masc; number Sing; note often written with a capital letter for the historical period
- said: /me.djo.ˈɛ.vo/ medioèvo (it-IT)
- spellings: medioevo (it-IT); Medioevo (it-IT); medio evo (it-IT)
- parts: medio (medio) + evo (evo)
  1. [B1] periodo della storia europea tra la fine dell'Impero romano d'Occidente e la fine del Quattrocento
     - example: Nel medioevo molte città italiane erano circondate da alte mura.
     - collocations: alto medioevo; basso medioevo; nel pieno medioevo
     - labels: domain history
  2. [B2] epoca o situazione di arretratezza, ignoranza e chiusura mentale
     - example: Su certi diritti sembra di essere tornati al medioevo.
     - collocations: tornare al medioevo; essere fermi al medioevo
     - labels: figurative True, attitude disapproving

### 23. verifica

**Lexeme 1: verifica**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈve.ri.fi.ka/ vèrifica (it-IT)
  1. [B1] controllo fatto per accertare che qualcosa sia vero, esatto o regolare
     - example: Prima di partire conviene fare una verifica dei freni.
     - frames: verifica di qcs
     - collocations: fare una verifica; sottoporre a verifica; verifica fiscale; verifica dei conti; effettuare una verifica; da una prima verifica
  2. [A2] prova scritta o orale con cui l'insegnante valuta la preparazione degli studenti
     - example: Domani abbiamo la verifica di storia e non ho ancora studiato.
     - collocations: verifica scritta; verifica orale; correggere le verifiche; andare bene nella verifica
- relations: verbal_noun_of verificare (VERB)
