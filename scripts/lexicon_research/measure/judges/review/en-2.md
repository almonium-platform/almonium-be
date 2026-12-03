# English: entries to check (2 of 3)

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

### 11. fantasy

**Lexeme 1: fantasy**, NOUN
- grammar: countability Both
- said: /ˈfæn.tə.si/ (en-US), /ˈfæn.tə.si/ (en-GB)
- forms: fantasys [Number=Plur]
  1. [B2] a pleasant or exciting situation that you imagine but that is unlikely to happen
     - example: He has a fantasy about living alone on a small island.
     - frames: fantasy about sth; fantasy of doing sth
     - collocations: have a fantasy; live out a fantasy; fulfil a fantasy; childhood fantasy; sexual fantasy
     - grammar: countability Count
  2. [B2] the power of imagining things, or things imagined that are not real
     - example: Young children sometimes find it hard to tell fantasy from reality.
     - collocations: pure fantasy; fact and fantasy; fantasy and reality; a fantasy world; live in a fantasy world
     - grammar: countability Mass
  3. [B1] stories, films or games about magic and imaginary worlds
     - example: My brother reads nothing but fantasy and science fiction.
     - collocations: fantasy novel; fantasy fiction; epic fantasy; fantasy writer
     - grammar: countability Mass; note often used before another noun

### 12. coverage

**Lexeme 1: coverage**, NOUN
- grammar: countability Mass
- said: /ˈkʌv.ɚ.ɪdʒ/ (en-US), /ˈkʌv.ɹɪdʒ/ (en-US), /ˈkʌv.ə.ɹɪdʒ/ (en-GB), /ˈkʌv.ɹɪdʒ/ (en-GB)
  1. [B2] the reporting of news and events on television, radio, in newspapers or online
     - example: The election received far more media coverage than anyone expected.
     - frames: coverage of sth
     - collocations: media coverage; press coverage; news coverage; live coverage; extensive coverage; television coverage; receive coverage; get coverage
  2. [C1] how much of a subject, place or group something deals with or reaches
     - example: Mobile phone coverage is still poor in the mountains.
     - frames: coverage of sth
     - collocations: network coverage; mobile coverage; full coverage; wide coverage; comprehensive coverage
  3. [C1] protection that an insurance agreement gives against loss, illness or damage
     - example: Does your plan include coverage for dental treatment?
     - frames: coverage for sth; coverage against sth
     - collocations: insurance coverage; health coverage; full coverage; medical coverage
     - regions: en-GB mainly
- relations: derived_from cover (VERB)

### 13. prefer

**Lexeme 1: prefer**, VERB
- grammar: valency Tr; irregular False
- said: /pɹɪ.ˈfɝ/ (en-US), /pɹɪ.ˈfɜː/ (en-GB)
- forms: preferred [Tense=Past, VerbForm=Fin,Part] /pɹɪ.ˈfɝd/ /pɹɪ.ˈfɜːd/; preferring [VerbForm=Ger] /pɹɪ.ˈfɝ.ɪŋ/ /pɹɪ.ˈfɜː.ɹɪŋ/
  1. [A2] to like or want one person or thing more than another
     - example: I prefer tea to coffee, especially in the morning.
     - frames: prefer sth to sth; prefer to do sth; prefer doing sth; prefer sb to do sth; prefer that ...
     - collocations: would prefer; much prefer; prefer not to; personally prefer; would rather prefer
  2. [C2] to make an official accusation against someone in a court
     - example: The police decided not to prefer charges against the driver.
     - frames: prefer charges against sb
     - collocations: prefer charges
     - labels: formality formal, domain law

### 14. kitchen

**Lexeme 1: kitchen**, NOUN
- grammar: countability Count
- said: /ˈkɪtʃ.ən/ (en-US), /ˈkɪtʃ.ɪn/ (en-GB), /ˈkɪtʃ.ən/ (en-GB)
  1. [A1] a room where food is prepared and cooked
     - example: Dinner is ready, so come into the kitchen and sit down.
     - collocations: kitchen table; kitchen sink; kitchen floor; kitchen knife; kitchen cupboard; open-plan kitchen; restaurant kitchen
  2. [B1] the set of cupboards, surfaces and equipment fitted in a cooking room
     - example: They are saving up to put in a new kitchen.
     - collocations: fitted kitchen; install a kitchen; new kitchen
     - regions: en-GB mainly

### 15. aware

**Lexeme 1: aware**, ADJ
- grammar: comparable True
- said: /ə.ˈwɛɹ/ (en-US), /ə.ˈweə/ (en-GB)
  1. [B1] knowing that something exists, is true or is happening
     - example: Were you aware that the shop closes early today?
     - frames: aware of sth; aware that ...
     - grammar: position Pred
     - opposites: unaware
  2. [B2] knowing a lot about a subject and caring about it
     - example: Young people today are very environmentally aware.
     - collocations: politically aware; socially aware; environmentally aware
     - grammar: note usually modified by an adverb

### 16. transfer

**Lexeme 1: transfer**, VERB
- grammar: valency Both; irregular False
- said: /tɹæns.ˈfɝ/ (en-US), /ˈtɹæns.fɚ/ (en-US), /tɹæns.ˈfɜː/ (en-GB)
- forms: transferred [Tense=Past, VerbForm=Fin,Part] /tɹæns.ˈfɝd/ /tɹæns.ˈfɜːd/; transferring [Tense=Pres, VerbForm=Part] /tɹæns.ˈfɝ.ɪŋ/ /tɹæns.ˈfɜː.ɹɪŋ/
  1. [B1] to send money from one bank account to another
     - example: I'll transfer the rent to your account tomorrow morning.
     - frames: transfer sth to sth; transfer sth into sth
     - collocations: transfer money; transfer funds; transfer cash
     - grammar: valency Tr
  2. [B2] to move, or make someone move, to a different job, school, team or place of work
     - example: She transferred to a university closer to home after her first year.
     - frames: transfer to sth; transfer from sth to sth; transfer sb to sth
     - collocations: be transferred abroad
  3. [C1] to officially give property, power or rights to another person or group
     - example: The farm was transferred to his eldest son.
     - frames: transfer sth to sb
     - collocations: transfer ownership; transfer power; transfer control; transfer responsibility
     - grammar: valency Tr
  4. [B2] to change from one plane, train or bus to another during a journey
     - example: You have to transfer at the next station for the airport.
     - frames: transfer to sth; transfer at sth
     - grammar: valency Intr
  5. [B2] to connect a phone caller to another person or number
     - example: Please hold while I transfer you to the sales department.
     - frames: transfer sb to sb/sth
     - collocations: transfer a call
     - grammar: valency Tr
**Lexeme 2: transfer**, NOUN
- said: /ˈtɹæns.fɚ/ (en-US), /ˈtɹæns.fɜː/ (en-GB)
  1. [B2] the moving of someone or something from one place, person or group to another
     - example: Fast internet makes the transfer of large files much easier.
     - frames: transfer of sth; transfer from sth to sth
     - collocations: transfer of power; peaceful transfer; data transfer; technology transfer; transfer of ownership
     - grammar: countability Both
  2. [B1] an amount of money sent from one bank account to another
     - example: Payment by bank transfer usually takes two working days.
     - collocations: bank transfer; make a transfer; money transfer; wire transfer
     - grammar: countability Count
  3. [B2] a move of a worker, student or player to a different job, school or team
     - example: He asked for a transfer to the company's London office.
     - frames: transfer to sth
     - collocations: ask for a transfer; request a transfer; transfer fee; transfer window; transfer market
     - grammar: countability Count
  4. [B1] a short journey arranged between an airport and a hotel
     - example: The price of the holiday includes a free airport transfer.
     - collocations: airport transfer; hotel transfer
     - grammar: countability Count
  5. [C2] a picture or design that can be pressed onto a surface from paper
     - example: The children decorated their notebooks with colourful transfers.
     - regions: en-GB mainly
     - grammar: countability Count

### 17. championship

**Lexeme 1: championship**, NOUN
- said: /ˈtʃæm.pi.ən.ʃɪp/ (en-US), /ˈtʃæm.pi.ən.ʃɪp/ (en-GB)
  1. [B2] the title or position of being the winner of a competition
     - example: She has held the championship for three years in a row.
     - collocations: hold the championship; defend the championship; lose the championship; retain the championship
     - grammar: countability Count
  2. [C2] strong public support given to a person, cause or idea
     - example: His championship of workers' rights made him popular with voters.
     - frames: championship of sth
     - labels: formality formal
     - grammar: countability Mass
- relations: derived_from champion (NOUN)

### 18. mode

**Lexeme 1: mode**, NOUN
- grammar: countability Mass
- said: /ˈmoʊd/ (en-US), /ˈməʊd/ (en-GB)
  1. [B2] a particular way or type of doing or using something
     - example: For many commuters, the bicycle is the cheapest mode of transport.
     - frames: mode of sth
     - collocations: mode of transport; mode of payment; mode of communication; mode of operation; mode of production; mode of thinking
     - labels: formality formal
  2. [B1] a setting in which a machine or device works in a particular way
     - example: Please switch your phones to silent mode during the film.
     - frames: in + adj mode
     - collocations: sleep mode; flight mode; airplane mode; silent mode; manual mode; automatic mode; switch modes
  3. [B2] a particular way of feeling or behaving at a certain time
     - example: I'm already in holiday mode and can't focus on work.
     - collocations: in holiday mode; work mode; survival mode; panic mode
     - labels: formality informal
  4. [C1] the value that appears most often in a set of numbers
     - example: In this list of test scores, the mode is seventy.
     - labels: domain mathematics
  5. [C2] a set of musical notes forming a scale, with a fixed pattern of steps
     - example: The song moves from a major mode into a darker minor one.
     - collocations: major mode; minor mode
     - labels: domain music

### 19. incredible

**Lexeme 1: incredible**, ADJ
- said: /iːn.ˈkɹɛd.ə.bəl/ (en-US), /iːn.ˈkɹed.ə.bəl/ (en-GB)
  1. [A2] extremely good, impressive or enjoyable
     - example: We had an incredible time at the festival last weekend.
     - collocations: absolutely incredible; truly incredible; an incredible experience; an incredible view; an incredible journey
  2. [B1] very difficult or impossible to believe
     - example: It seems incredible that nobody noticed the mistake for years.
     - frames: it is incredible that ...; incredible to do sth; find sth incredible
     - collocations: an incredible story
     - opposites: credible
  3. [B1] much greater in amount or degree than usual
     - example: Building the bridge took an incredible amount of work.
     - collocations: an incredible amount; incredible speed; incredible pressure; an incredible number
     - grammar: position Attr, mainly
- relations: confusable incredulous (ADJ): incredulous describes a person who cannot believe something, not the thing itself

### 20. paint

**Lexeme 1: paint**, NOUN
- grammar: countability Mass, mainly
- said: /ˈpeɪnt/ (en-US), /ˈpeɪnt/ (en-GB)
  1. [A2] a coloured liquid that you put on a surface to colour or protect it
     - example: Be careful, the paint on that bench is still wet.
     - collocations: a coat of paint; a lick of paint; wet paint; fresh paint; peeling paint; gloss paint; a tin of paint; a can of paint
  2. [B1] tubes or small blocks of colour that artists use to make pictures
     - example: My daughter got a new box of paints for her birthday.
     - collocations: a box of paints; oil paints; watercolour paints
     - grammar: number Plur
