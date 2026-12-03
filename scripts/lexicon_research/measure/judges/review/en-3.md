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

### 21. aside

**Lexeme 1: aside**, ADV
- said: /ə.ˈsaɪd/ (en-US), /ə.ˈsaɪd/ (en-GB)
  1. [B2] to one side, or out of the way
     - example: Please step aside and let the ambulance through.
     - frames: take sb aside; pull sb aside; push sth aside; brush sth aside
     - collocations: step aside; move aside; stand aside
  2. [B2] away from other things, so as to keep it for later or for a purpose
     - example: I try to put a little money aside every month.
     - frames: put sth aside; set sth aside; lay sth aside
     - collocations: put money aside; set time aside
  3. [C1] used to show that you are not thinking about something for the moment
     - example: Joking aside, we really need to finish this report today.
     - frames: sth aside
     - collocations: joking aside; all that aside
     - grammar: note follows the noun it refers to
**Lexeme 2: aside**, NOUN
- grammar: countability Count
- said: /ə.ˈsaɪd/ (en-US), /ə.ˈsaɪd/ (en-GB)
  1. [C1] a remark that is not about the main subject being discussed
     - example: As an aside, the hotel also has an excellent restaurant.
     - collocations: as an aside; a brief aside
  2. [C2] words an actor says to the audience that other characters cannot hear
     - example: In this scene the villain reveals his plan in an aside.
     - labels: domain theatre

### 22. childhood

**Lexeme 1: childhood**, NOUN
- grammar: countability Both
- said: /tʃaɪld.ˈhʊd/ (en-US), /tʃaɪld.ˈhʊd/ (en-GB)
  1. [B1] the period of a person's life when they are a child
     - example: My grandparents' farm is full of happy childhood memories for me.
     - collocations: happy childhood; unhappy childhood; early childhood; in childhood; since childhood; from childhood; childhood memories; childhood friend; spend your childhood
- relations: derived_from child (NOUN)

### 23. relevant

**Lexeme 1: relevant**, ADJ
- grammar: comparable True
- said: /ˈɹɛl.ə.vənt/ (en-US), /ˈɹel.ə.vənt/ (en-GB)
  1. [B2] closely connected with the subject or situation being considered
     - example: Please send us any relevant documents before the meeting.
     - frames: relevant to sb/sth; relevant for sb/sth
     - collocations: remain relevant; still relevant; stay relevant
     - opposites: irrelevant
  2. [C1] important and useful to people in their lives today
     - example: His ideas are still relevant to young people now.
     - frames: relevant to sb
     - collocations: highly relevant; directly relevant; relevant information; relevant experience; the relevant authorities; particularly relevant
     - opposites: irrelevant

### 24. info

**Lexeme 1: info**, NOUN
- grammar: countability Count
- said: /ˈɪn.foʊ/ (en-US), /ˈɪn.fəʊ/ (en-GB)
  1. [A2] facts or details about someone or something
     - example: Check the website for more info about opening times.
     - frames: info on sth; info about sth
     - collocations: for more info; contact info; get info; further info; useful info
     - labels: formality informal
- relations: derived_from information (NOUN)

### 25. breakfast

**Lexeme 1: breakfast**, NOUN
- grammar: countability Both
- said: /ˈbɹɛk.fəzt/ (en-US), /ˈbɹek.fəzt/ (en-GB)
- parts: break (break) + fast (fast)
  1. [A1] the first meal of the day, eaten in the morning
     - example: I usually have toast and coffee for breakfast.
     - collocations: have breakfast; eat breakfast; skip breakfast; make breakfast; for breakfast; at breakfast; a cooked breakfast; a light breakfast; breakfast in bed; bed and breakfast
**Lexeme 2: breakfast**, VERB
- grammar: valency Intr; irregular False
- said: /ˈbɹɛk.fəst/ (en-US), /ˈbɹek.fəst/ (en-GB)
- parts: break (break) + fast (fast)
  1. [C1] to eat the first meal of the day
     - example: Each morning they breakfasted on fresh fruit and yoghurt.
     - frames: breakfast on sth
     - labels: formality formal
- relations: derived_from breakfast (NOUN)

### 26. afford

**Lexeme 1: afford**, VERB
- grammar: valency Tr; irregular False
- said: /ə.ˈfɔːɹd/ (en-US), /ə.ˈfɔːd/ (en-GB)
  1. [B1] to have enough money or time to buy or do something
     - example: We can't afford a new car this year.
     - frames: can afford sth; can afford to do sth
  2. [B2] to be able to do something without causing problems for yourself
     - example: You can't afford to miss any more classes before the exam.
     - frames: can't afford to do sth; can't afford sth
  3. [C1] to provide someone with something useful or pleasant
     - example: The top floor affords a wonderful view of the sea.
     - frames: afford sth; afford sb sth
     - labels: formality formal

### 27. crash

**Lexeme 1: crash**, VERB
- grammar: valency Both; irregular False
- said: /ˈkɹæʃ/ (en-US), /ˈkɹæʃ/ (en-GB)
  1. [B1] to hit something hard while moving, causing damage, or make a vehicle do this
     - example: The bus crashed into a wall after the driver fell asleep.
     - frames: crash into sth; crash sth
     - collocations: crash a car; crash head-on; crash to the ground
  2. [B1] of a computer or program, to suddenly stop working
     - example: My laptop keeps crashing whenever I open this file.
     - collocations: the system crashed; the computer crashed
     - labels: domain computing
     - grammar: valency Intr
  3. [B2] to fall or hit something suddenly with a loud noise
     - example: Huge waves were crashing against the rocks all night.
     - frames: crash against sth; crash to sth
     - collocations: come crashing down; crash to the floor
     - grammar: valency Intr
  4. [C1] of prices or a business, to suddenly lose much of its value
     - example: Share prices crashed after the bank announced huge losses.
     - collocations: prices crashed; the market crashed
     - grammar: valency Intr
  5. [C1] to sleep somewhere for the night, especially somewhere unplanned
     - example: You can crash on our sofa if you miss the last train.
     - frames: crash at sb's place; crash on sth
     - labels: formality formal
     - grammar: valency Intr
  6. [C1] to go to a party or event without being invited
     - example: A group of strangers crashed our wedding reception.
     - frames: crash sth
     - collocations: crash a party
     - labels: formality informal
     - grammar: valency Tr
**Lexeme 2: crash**, NOUN
- grammar: countability Count
- said: /ˈkɹæʃ/ (en-US), /ˈkɹæʃ/ (en-GB)
  1. [B1] an accident in which a vehicle hits something hard
     - example: Nobody was badly hurt in the crash on the motorway.
     - collocations: car crash; plane crash; fatal crash; be killed in a crash; survive a crash; crash site
  2. [B2] a sudden loud noise of something falling or breaking
     - example: We heard a crash from the kitchen and ran to look.
     - collocations: a loud crash; with a crash
  3. [C1] a sudden large fall in prices or in the value of businesses
     - example: Many families lost their savings in the stock market crash.
     - collocations: stock market crash; financial crash
  4. [B2] a sudden failure of a computer or program
     - example: I lost two hours of work after a crash this morning.
     - collocations: system crash
     - labels: domain computing
**Lexeme 3: crash**, ADJ
- grammar: position Attr; comparable False
- said: /ˈkɹæʃ/ (en-US), /ˈkɹæʃ/ (en-GB)
  1. [B2] done with great effort in a short time to get quick results
     - example: She took a crash course in Spanish before her trip.
     - collocations: crash course; crash diet

### 28. lake

**Lexeme 1: lake**, NOUN
- grammar: countability Count
- said: /ˈleɪk/ (en-US), /ˈleɪk/ (en-GB)
  1. [A1] a large area of water with land all around it
     - example: We went swimming in the lake every summer morning.
     - collocations: on the lake; in the lake

### 29. facility

**Lexeme 1: facility**, NOUN
- grammar: countability Count
- said: /fə.ˈsɪl.ə.ti/ (en-US), /fə.ˈsɪl.ə.ti/ (en-GB), /fə.ˈsɪl.ɪ.ti/ (en-GB)
- forms: facilitys [Number=Plur]
  1. [B1] buildings, equipment or services provided for a particular use
     - example: The hotel has excellent sports facilities and a heated pool.
     - collocations: sports facilities; leisure facilities; cooking facilities; parking facilities; toilet facilities; provide facilities; modern facilities; use the facilities
     - grammar: number Plur, mainly
  2. [B2] a building or place used for a particular purpose or activity
     - example: The company is building a new manufacturing facility outside the city.
     - collocations: research facility; storage facility; medical facility; manufacturing facility; detention facility; nuclear facility; treatment facility; training facility
  3. [C1] a special feature of a machine, system or service that lets you do something
     - example: This phone has a facility for recording your calls.
     - frames: facility for sth; facility to do sth; facility for doing sth
     - collocations: overdraft facility; loan facility; search facility; credit facility
     - regions: en-GB mainly
  4. [C1] a natural ability to do or learn something easily
     - example: She has always had a remarkable facility for languages.
     - frames: facility for sth; facility with sth
     - labels: formality formal
     - grammar: note usually singular
- relations: confusable faculty (NOUN): faculty is a mental or physical power, or a university department
