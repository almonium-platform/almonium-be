# Spanish: entries to check (3 of 3)

These are entries of a learner's dictionary of Spanish, written by a model. Do not correct them and do
not rank them. For each entry say which of the faults below it has, if any. Most entries of a good
dictionary have none: report a fault only when you could show it from a dictionary of Spanish.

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
  sense, or an example is not natural Spanish.
- **collocation**: a collocation that is not said that way in Spanish; or one that does not belong
  among the ten a learner is shown for the sense, because anyone would build it from the meanings
  or because it is rare; or a list that lacks the commonest partner of the sense while it has
  rarer ones. Quote the collocation in "what". A frame with the wrong preposition or case is a
  fact, not this.

Do not report: the order of senses, a CEFR level off by one step, how syllables are divided, a
definition you would have worded differently when the given one is true, or anything about style.

These are this dictionary's own definitions, not faults:

- valency Refl stands for every use with a reflexive pronoun, whatever a grammar of Spanish calls it
  (reflexive, reciprocal, pronominal); Tr means the verb takes a direct object, so a verb whose
  object needs a preposition or the dative is Intr.
- a grammar value (countability, valency, position, number) says how the word is ordinarily used, as
  a learner's dictionary of Spanish prints it: "Mass" is "uncountable" in that sense, although kinds
  of the thing can be counted. Followed by "mainly", the other use is common too. Report a value
  only when a learner's dictionary would not print it for this word or sense.
- position Attr means the adjective is used joined to a noun and not after a verb such as "be",
  wherever Spanish puts it (before the noun in English, mostly after it in French); Pred means only
  after such a verb. Neither says on which side of the noun the adjective stands.
- a lexeme is one word with one way of saying and inflecting it. Two homonyms that are said and
  inflected alike are senses of one lexeme here, although dictionaries of Spanish number them apart.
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

### 21. horror

**Lexeme 1: horror**, NOUN
- grammar: gender Masc
- said: /o.ˈror/ (es-ES), /o.ˈror/ (es-MX)
  1. [B1] miedo muy intenso o rechazo fuerte ante algo terrible o desagradable
     - example: Siempre he sentido horror a las arañas y a las serpientes.
     - frames: horror a algo; horror a + inf
     - collocations: ¡qué horror!; tener horror a; causar horror; con horror; película de horror; sentir horror
     - grammar: countability Mass
  2. [B2] cosa o hecho muy malo, cruel o feo, que produce miedo o disgusto
     - example: Los horrores de la guerra quedaron grabados en su memoria.
     - collocations: los horrores de la guerra; ser un horror
     - grammar: countability Count; note often in the plural for acts of cruelty
  3. [C1] gran cantidad o mucho
     - example: Esta ciudad me gusta horrores, quiero volver pronto.
     - frames: un horror de algo
     - collocations: gustar horrores; costar horrores
     - labels: formality informal
     - grammar: note as un horror de + noun, or horrores used like an adverb

### 22. tuyo

**Lexeme 1: tuyo**, DET
- grammar: note feminine tuya, plural tuyos, tuyas; after the noun or after ser; before a noun use tu
- said: /ˈtu.ʝo/ (es-ES), /ˈtu.ʝo/ (es-MX)
  1. [A2] que pertenece a la persona con quien se habla o tiene relación con ella
     - example: Creo que estas llaves son tuyas, estaban encima de la mesa.
     - collocations: un amigo tuyo; ser tuyo; culpa tuya
     - labels: politeness familiar
- relations: confusable tu (DET): tu goes before the noun (tu casa), tuyo after it or after ser (una casa tuya, es tuya)
**Lexeme 2: tuyo**, PRON
- grammar: note feminine tuya, plural tuyos, tuyas; usually with the article: el tuyo, la tuya
- said: /ˈtu.ʝo/ (es-ES), /ˈtu.ʝo/ (es-MX)
  1. [A2] la cosa o persona ya nombrada que pertenece a quien se habla
     - example: Mi coche es bastante más viejo que el tuyo.
     - collocations: el tuyo; la tuya
     - labels: politeness familiar
  2. [B1] lo que mejor sabe hacer o más le gusta a quien se habla
     - example: Está claro que lo tuyo es la música y no las matemáticas.
     - collocations: lo tuyo
     - labels: politeness familiar
     - grammar: note neuter, always with lo: lo tuyo
  3. [B2] la familia, los amigos o el grupo de la persona con quien se habla
     - example: Deberías pasar más tiempo con los tuyos este verano.
     - collocations: los tuyos
     - labels: politeness familiar
     - grammar: number Plur; note always with los: los tuyos
- relations: confusable tu (DET): tu goes before a noun; the pronoun is el tuyo, la tuya

### 23. dale

**Lexeme 1: dale**, INTJ
- grammar: invariable True
- said: /ˈda.le/ (es-ES), /ˈda.le/ (es-MX)
  1. [A2] se usa para expresar acuerdo o aceptar lo que alguien propone
     - example: Dale, nos vemos mañana a las ocho en la plaza.
     - labels: formality informal
     - regions: es-419 only
  2. [B1] se usa para animar a alguien a hacer algo o a darse prisa
     - example: ¡Dale, corre un poco más, que ya casi llegas!
     - labels: formality informal
  3. [B2] se usa para expresar fastidio cuando alguien insiste demasiado en algo
     - example: Y dale, otra vez me cuentas la misma historia de siempre.
     - collocations: y dale; dale que dale; dale que te pego
     - labels: formality informal
- relations: derived_from dar (VERB)
