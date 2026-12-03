# Portuguese: entries to check (3 of 3)

These are entries of a learner's dictionary of Portuguese, written by a model. Do not correct them and do
not rank them. For each entry say which of the faults below it has, if any. Most entries of a good
dictionary have none: report a fault only when you could show it from a dictionary of Portuguese.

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
  sense, or an example is not natural Portuguese.
- **collocation**: a collocation that is not said that way in Portuguese; or one that does not belong
  among the ten a learner is shown for the sense, because anyone would build it from the meanings
  or because it is rare; or a list that lacks the commonest partner of the sense while it has
  rarer ones. Quote the collocation in "what". A frame with the wrong preposition or case is a
  fact, not this.

Do not report: the order of senses, a CEFR level off by one step, how syllables are divided, a
definition you would have worded differently when the given one is true, or anything about style.

These are this dictionary's own definitions, not faults:

- valency Refl stands for every use with a reflexive pronoun, whatever a grammar of Portuguese calls it
  (reflexive, reciprocal, pronominal); Tr means the verb takes a direct object, so a verb whose
  object needs a preposition or the dative is Intr.
- a grammar value (countability, valency, position, number) says how the word is ordinarily used, as
  a learner's dictionary of Portuguese prints it: "Mass" is "uncountable" in that sense, although kinds
  of the thing can be counted. Followed by "mainly", the other use is common too. Report a value
  only when a learner's dictionary would not print it for this word or sense.
- position Attr means the adjective is used joined to a noun and not after a verb such as "be",
  wherever Portuguese puts it (before the noun in English, mostly after it in French); Pred means only
  after such a verb. Neither says on which side of the noun the adjective stands.
- a lexeme is one word with one way of saying and inflecting it. Two homonyms that are said and
  inflected alike are senses of one lexeme here, although dictionaries of Portuguese number them apart.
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

### 21. porque

**Lexeme 1: porque**, SCONJ
- said: /ˈpuɾ.ki/ (pt-BR), /ˈpuɾ.kɨ/ (pt-PT)
  1. [A1] usado para introduzir a causa ou o motivo do que se diz
     - example: Não fomos à praia porque o dia estava muito frio.
     - frames: porque + ind
     - collocations: só porque; justamente porque; talvez porque; não porque
- relations: confusable porquê (NOUN): porquê with an accent is the noun 'reason' and the form used at the end of a question
**Lexeme 2: porque**, ADV
- grammar: note interrogative; at the end of a sentence it is written porquê in both varieties
- said: /ˈpuɾ.kɨ/ (pt-PT, porque), /ˈpuɾ.ki/ (pt-BR, por que)
- spellings: porque (pt-PT); por que (pt-BR)
  1. [A1] usado para perguntar a causa ou o motivo de algo
     - example: Porque é que não me telefonaste ontem à noite?
     - frames: porque é que + ind
     - collocations: porque não
- relations: confusable porquê (NOUN): porquê with an accent is the noun 'reason' and the form used at the end of a question

### 22. atuação

**Lexeme 1: atuação**, NOUN
- grammar: gender Fem; countability Both
- said: /a.tu.a.ˈsɐ̃w/ (pt-BR), /a.tu.ɐ.ˈsɐ̃w/ (pt-PT)
- spellings: atuação (pt-BR, pt-PT); actuação (pt-PT) [older books only]
  1. [B1] modo de agir ou intervir de uma pessoa ou instituição numa situação
     - example: A atuação rápida dos bombeiros salvou várias casas do incêndio.
     - frames: atuação de alguém; atuação em algo
     - collocations: área de atuação; campo de atuação; atuação policial; atuação do governo
     - grammar: countability Mass, mainly
  2. [B1] desempenho de um artista ou atleta num espetáculo ou numa competição
     - example: Os críticos elogiaram a atuação da atriz no novo filme.
     - frames: atuação de alguém
     - collocations: boa atuação; atuação brilhante; atuação ao vivo; elogiar a atuação
     - grammar: countability Count
- relations: verbal_noun_of atuar (VERB)

### 23. cima

**Lexeme 1: cima**, NOUN
- grammar: gender Fem; number Sing; note almost always in phrases with a preposition: em cima, por cima, de cima, para cima
- said: /ˈsi.mɐ/ (pt-BR), /ˈsi.mɐ/ (pt-PT)
  1. [A2] a parte mais alta ou superior de alguma coisa
     - example: Deixei as chaves em cima da mesa da cozinha.
     - frames: em cima de algo/alguém; por cima de algo/alguém; para cima de algo/alguém; de cima de algo
     - collocations: em cima; lá em cima; por cima; para cima; de cima; de cima a baixo; olhar para cima
