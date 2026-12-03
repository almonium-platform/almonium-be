# English: entries to check (3 of 3)

These are entries of a learner's dictionary of English, written by a model. Do not correct them and do
not rank them. For each entry say which of the faults below it has, if any. Most entries of a good
dictionary have none: report a fault only when you could show it from a dictionary of English.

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
  sense, or an example is not natural English.
- **collocation**: a collocation that is not said that way in English; or one that does not belong
  among the ten a learner is shown for the sense, because anyone would build it from the meanings
  or because it is rare; or a list that lacks the commonest partner of the sense while it has
  rarer ones. Quote the collocation in "what". A frame with the wrong preposition or case is a
  fact, not this.

Do not report: the order of senses, a CEFR level off by one step, how syllables are divided, a
definition you would have worded differently when the given one is true, or anything about style.

These are this dictionary's own definitions, not faults:

- valency Refl stands for every use with a reflexive pronoun, whatever a grammar of English calls it
  (reflexive, reciprocal, pronominal); Tr means the verb takes a direct object, so a verb whose
  object needs a preposition or the dative is Intr.
- a grammar value (countability, valency, position, number) says how the word is ordinarily used, as
  a learner's dictionary of English prints it: "Mass" is "uncountable" in that sense, although kinds
  of the thing can be counted. Followed by "mainly", the other use is common too. Report a value
  only when a learner's dictionary would not print it for this word or sense.
- position Attr means the adjective is used joined to a noun and not after a verb such as "be",
  wherever English puts it (before the noun in English, mostly after it in French); Pred means only
  after such a verb. Neither says on which side of the noun the adjective stands.
- a lexeme is one word with one way of saying and inflecting it. Two homonyms that are said and
  inflected alike are senses of one lexeme here, although dictionaries of English number them apart.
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

### 21. constantly

**Lexeme 1: constantly**, ADV
- said: /ˈkɑːn.stənt.li/ (en-US), /ˈkɒn.stənt.li/ (en-GB)
  1. [B1] very often, again and again, in a way that can be annoying
     - example: My little brother is constantly asking me for money.
     - collocations: constantly complain; constantly worry; constantly remind
  2. [B2] all the time, without stopping
     - example: Prices are constantly changing, so check the website before you book.
     - collocations: constantly changing; constantly evolving; constantly growing; constantly moving
- relations: adverb_of constant (ADJ)

### 22. comparison

**Lexeme 1: comparison**, NOUN
- grammar: countability Both
- said: /kəm.ˈpɛɹ.ə.sən/ (en-US), /kəm.ˈpæɹ.ə.sən/ (en-US), /kəm.ˈpæɹ.ɪ.sən/ (en-GB)
  1. [B1] the process of considering how two or more things are similar or different
     - example: In comparison with last year, sales have risen sharply.
     - frames: comparison between sth and sth; comparison with sth; comparison of sth; in comparison with sth; in comparison to sth
     - collocations: by comparison; make a comparison; for comparison; bear comparison; a direct comparison; a fair comparison
  2. [B2] a statement or idea that one thing is like another
     - example: Critics have drawn a comparison between her novels and old fairy tales.
     - frames: comparison to sth; comparison between sth and sth
     - collocations: draw a comparison; invite comparison; there is no comparison; an unfavourable comparison
     - grammar: countability Count
- relations: verbal_noun_of compare (VERB)

### 23. candidate

**Lexeme 1: candidate**, NOUN
- grammar: countability Count
- said: /ˈkæn.də.deɪt/ (en-US), /ˈkæn.dɪ.deɪt/ (en-US), /ˈkæn.də.dət/ (en-US), /ˈkæn.dɪ.deɪt/ (en-GB), /ˈkæn.dɪ.dət/ (en-GB)
  1. [B1] a person who is trying to be chosen for a job or elected
     - example: Three candidates are standing for mayor in this year's election.
     - frames: candidate for sth
     - collocations: stand as a candidate; run as a candidate; presidential candidate; suitable candidate; successful candidate; shortlist candidates; interview a candidate; field a candidate
  2. [B2] a person who is taking an exam
     - example: Candidates must write their answers in black ink.
     - collocations: exam candidate; PhD candidate
     - regions: en-GB mainly
  3. [C1] a person or thing likely to get, suffer or be chosen for something
     - example: This old building is an obvious candidate for demolition.
     - frames: candidate for sth
     - collocations: prime candidate; likely candidate; obvious candidate; strong candidate
