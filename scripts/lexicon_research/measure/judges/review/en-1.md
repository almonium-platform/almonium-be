# English: entries to check (1 of 3)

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

### 1. sub

**Lexeme 1: sub**, NOUN
- grammar: countability Count
- said: /ˈsʌb/ (en-US), /ˈsʌb/ (en-GB)
  1. [B2] a person who takes another person's place for a time, especially in a team
     - example: The coach brought on two subs in the second half.
     - collocations: come on as a sub; bring on a sub; on the subs' bench
     - labels: formality informal
     - grammar: note in American English also a substitute teacher
  2. [B2] a ship that can travel under the water
     - example: The sub stayed deep under the ice for weeks.
     - collocations: nuclear sub
     - labels: formality informal
  3. [B2] a long bread roll filled with meat, cheese, salad and other things
     - example: I'll grab a turkey sub for lunch on the way.
     - collocations: sub sandwich; meatball sub; sub shop
     - labels: formality informal
     - regions: en-021 mainly
  4. [C1] money paid regularly to belong to a club or receive a service
     - example: Members have to pay their subs before the season starts.
     - collocations: pay your subs; annual subs
     - labels: formality informal
     - regions: en-US mainly
     - grammar: number Plur, mainly
  5. [C1] words on a screen that show what people in a film are saying
     - example: We watched the Korean series with English subs.
     - collocations: with subs
     - labels: formality informal
     - grammar: number Plur
- relations: derived_from substitute (NOUN), for sense 1 only; derived_from submarine (NOUN), for sense 2, 3 only; derived_from subscription (NOUN), for sense 4 only; derived_from subtitle (NOUN), for sense 5 only
**Lexeme 2: sub**, VERB
- grammar: valency Both; irregular False
- said: /ˈsʌb/ (en-US), /ˈsʌb/ (en-GB)
- forms: subbed [Tense=Past, VerbForm=Fin,Part] /ˈsʌbd/ /ˈsʌbd/; subbing [VerbForm=Ger] /ˈsʌb.ɪŋ/ /ˈsʌb.ɪŋ/
  1. [B2] to take another person's place, or to put one person in another's place
     - example: Our usual teacher was ill, so someone else subbed for her.
     - frames: sub for sb; sub sb off; sub sb on; sub sth for sth
     - labels: formality informal
  2. [C1] to lend someone a small amount of money for a short time
     - example: Could you sub me twenty quid until Friday?
     - frames: sub sb sth
     - labels: formality informal
     - regions: en-GB mainly
     - grammar: valency Tr
- relations: derived_from substitute (VERB), for sense 1 only

### 2. roof

**Lexeme 1: roof**, NOUN
- grammar: countability Count
- said: /ˈɹuːf/ (en-US), /ˈɹʊf/ (en-US, regional), /ˈɹuːf/ (en-GB)
  1. [A2] the structure that covers the top of a building or vehicle
     - example: Heavy snow made the old barn roof collapse last winter.
     - frames: roof of sth
     - collocations: the roof of the mouth; the roof of the cave
  2. [B2] the top inside surface of the mouth, a cave or a tunnel
     - example: The peanut butter stuck to the roof of my mouth.
     - frames: roof of sth
     - collocations: flat roof; tiled roof; thatched roof; leaking roof; the roof leaks; fix the roof; under one roof; a roof over your head
**Lexeme 2: roof**, VERB
- grammar: valency Tr; irregular False
- said: /ˈɹuːf/ (en-US), /ˈɹʊf/ (en-US, regional), /ˈɹuːf/ (en-GB)
  1. [C1] to put a covering over the top of a building
     - example: The cottages were roofed with local slate.
     - frames: roof sth; roof sth with sth; roof sth in sth
     - grammar: note often passive
- relations: derived_from roof (NOUN)

### 3. quit

**Lexeme 1: quit**, VERB
- grammar: valency Both; irregular True
- said: /ˈkwɪt/ (en-US), /ˈkwɪt/ (en-GB)
- forms: quit [Tense=Past, VerbForm=Fin,Part] /ˈkwɪt/ /ˈkwɪt/; quitted [Tense=Past, VerbForm=Fin,Part] /ˈkwɪt.ɪd/ /ˈkwɪt.ɪd/ (en-GB) (less common than quit)
  1. [B1] to leave a job, school or course for good
     - example: My sister quit her job to start her own business.
     - frames: quit sth; quit as sth
     - collocations: quit a job; quit school; quit university; threaten to quit
     - labels: formality informal
     - grammar: valency Both
  2. [B1] to stop doing something, especially a bad habit
     - example: He's been trying to quit smoking for years.
     - frames: quit doing sth; quit sth
     - collocations: quit smoking; quit drinking; quit a habit; quit cold turkey
     - labels: formality informal
     - grammar: valency Tr, mainly
  3. [B2] to close a computer program and stop it from running
     - example: Save your work before you quit the application.
     - frames: quit sth
     - collocations: quit the program; quit the game
     - labels: domain computing
     - grammar: valency Both
  4. [C1] to leave a place and not come back
     - example: The tenants were ordered to quit the premises by Friday.
     - frames: quit sth
     - collocations: notice to quit; quit the premises
     - labels: formality formal
     - grammar: valency Tr
- relations: confusable quite (ADV): quite, meaning fairly or completely, differs by one letter; confusable quiet (ADJ): quiet, meaning making little noise, has a similar spelling

### 4. load

**Lexeme 1: load**, NOUN
- grammar: countability Count
- said: /ˈloʊd/ (en-US), /ˈləʊd/ (en-GB)
  1. [B1] something heavy that is carried by a person, animal or vehicle
     - example: The truck was carrying a load of bricks to the building site.
     - frames: a load of sth
     - collocations: a heavy load; carry a load; a full load; a load of washing; a load of laundry
  2. [B1] a large amount or number of something
     - example: Don't worry, we've got loads of time before the train leaves.
     - frames: loads of sth; a load of sth
     - collocations: a load of rubbish; a load of nonsense
     - labels: formality formal
     - grammar: note usually in loads of or a load of
  3. [B2] an amount of work, responsibility or worry that someone has to deal with
     - example: Sharing the housework helps to lighten the load for everyone.
     - collocations: lighten the load; a heavy load; a load off my mind; share the load
**Lexeme 2: load**, VERB
- grammar: irregular False
- said: /ˈloʊd/ (en-US), /ˈləʊd/ (en-GB)
  1. [B1] to put a lot of things into or onto a vehicle, container or machine
     - example: Can you help me load the suitcases into the car?
     - frames: load sth into sth; load sth onto sth; load sth with sth
     - collocations: load a truck; load the dishwasher; load the washing machine; fully loaded
     - grammar: valency Tr
     - opposites: unload
  2. [B1] to put a program or information into a computer, or to appear on a screen
     - example: The page is taking ages to load on my phone.
     - frames: load sth onto sth
     - collocations: load a page; load software; load slowly
     - grammar: valency Both
  3. [B2] to put bullets into a gun or film into a camera
     - example: The soldier loaded his rifle and waited.
     - collocations: load a gun; load a camera; loaded gun
     - grammar: valency Tr

### 5. hall

**Lexeme 1: hall**, NOUN
- grammar: countability Count
- said: /ˈhɑːl/ (en-US), /ˈhɔːl/ (en-US), /ˈhɔːl/ (en-GB)
  1. [A2] the space inside a building entrance that leads to other rooms
     - example: You can leave your wet boots in the hall.
     - regions: en-GB mainly
  2. [A2] a passage inside a building with rooms opening onto it
     - example: Our classroom is at the far end of the hall.
     - regions: en-021 mainly
  3. [A2] a large room or building used for public events or shared activities
     - example: Hundreds of people filled the concert hall last night.
  4. [B2] a building where university or college students live
     - example: Most first-year students live in halls near the campus.
     - collocations: in hall; in halls
     - grammar: note bare hall(s) is especially British
  5. [C1] a large house in the countryside
     - example: They live in an old hall surrounded by fields.
     - regions: en-GB mainly
     - grammar: note often part of a house name
- relations: confusable haul (VERB): sounds the same as haul, to pull something heavy

### 6. behavior

**Lexeme 1: behavior**, NOUN
- grammar: countability Mass, mainly
- said: /bɪ.ˈheɪ.vjɚ/ (en-US), /bə.ˈheɪ.vjɚ/ (en-US), /bɪ.ˈheɪ.vjə/ (en-GB)
- spellings: behavior (en-US); behaviour (en-GB, en-AU, en-IN)
  1. [B1] the way a person or animal acts, especially towards other people
     - example: Scientists are studying the behavior of the virus in cold weather.
     - frames: behavior toward sb; behavior towards sb
     - collocations: good behavior; bad behavior; on your best behavior; antisocial behavior; aggressive behavior; criminal behavior; change your behavior; behavior problems
     - grammar: note plural behaviors is used mainly in psychology and science
  2. [B2] the way a thing, such as a machine or substance, works or reacts
     - example: The teacher praised the class for their excellent behavior on the trip.
     - frames: the behavior of sth
- relations: derived_from behave (VERB)

### 7. golf

**Lexeme 1: golf**, NOUN
- grammar: countability Count
- said: /ˈɡɑːlf/ (en-US), /ˈɡɔːlf/ (en-US), /ˈɡɒlf/ (en-GB)
  1. [A1] a game in which players hit a small ball into a series of holes using long sticks
     - example: My grandfather plays golf every Sunday with his friends.
     - collocations: play golf; a round of golf; golf course; golf club; golf ball; crazy golf; mini golf
**Lexeme 2: golf**, VERB
- grammar: valency Intr; irregular False; note usually in the -ing form, especially in go golfing
- said: /ˈɡɑːlf/ (en-US), /ˈɡɔːlf/ (en-US), /ˈɡɒlf/ (en-GB)
  1. [B1] to play the game of hitting a small ball into holes with long sticks
     - example: They often go golfing together on summer weekends.
     - collocations: go golfing
- relations: derived_from golf (NOUN)

### 8. institute

**Lexeme 1: institute**, NOUN
- grammar: countability Count
- said: /ˈɪn.stə.tuːt/ (en-US), /ˈɪn.stɪ.tuːt/ (en-US), /ˈɪn.stɪ.tʃuːt/ (en-GB), /ˈɪn.stɪ.tjuːt/ (en-GB)
  1. [B2] an organization for specialist study, professional work or research, or its buildings
     - example: She works at a research institute for marine biology.
- relations: confusable institution (NOUN): institution is a wider word for any large organization or long-established custom
**Lexeme 2: institute**, VERB
- grammar: valency Tr; irregular False
- said: /ˈɪn.stə.tuːt/ (en-US), /ˈɪn.stɪ.tuːt/ (en-US), /ˈɪn.stɪ.tʃuːt/ (en-GB), /ˈɪn.stɪ.tjuːt/ (en-GB)
  1. [C1] to officially start or introduce a rule, system or legal action
     - example: The company will institute a new policy on working from home.
     - frames: institute sth
     - collocations: institute proceedings
     - labels: formality formal

### 9. express

**Lexeme 1: express**, VERB
- grammar: valency Tr; irregular False
- said: /ɪk.ˈspɹɛs/ (en-US), /ɪk.ˈspɹes/ (en-GB)
  1. [B1] to show a feeling, opinion or idea in words, actions or art
     - example: Many residents have expressed concern about the new road.
     - frames: express sth; express sth to sb; express yourself
     - collocations: express concern; express an opinion; express interest; express gratitude; express support; express regret; express doubt; express yourself
  2. [C1] to show a quantity or value in a particular form
     - example: The result is expressed as a percentage of the total.
     - frames: express sth as sth; express sth in sth
     - collocations: expressed as a percentage; expressed in terms of
**Lexeme 2: express**, NOUN
- grammar: countability Count
- said: /ɪk.ˈspɹɛs/ (en-US), /ɪk.ˈspɹes/ (en-GB)
  1. [B1] a fast train or bus that stops at only a few places
     - example: If we catch the express, we'll be home by six.
     - collocations: take the express; catch the express; the night express
**Lexeme 3: express**, ADV
- said: /ɪk.ˈspɹɛs/ (en-US), /ɪk.ˈspɹes/ (en-GB)
  1. [C1] by a fast delivery service
     - example: I'll send the documents express so they arrive tomorrow.
     - frames: send sth express
     - regions: en-GB mainly

### 10. hang

**Lexeme 1: hang**, VERB
- grammar: irregular True; valency Both
- said: /ˈhæŋ/ (en-US), /ˈhæŋ/ (en-GB)
- forms: hung [Tense=Past, VerbForm=Fin,Part] /ˈhʌŋ/ /ˈhʌŋ/
  1. [B1] to fix something at the top so that the lower part is free, or to be fixed like this
     - example: Hang your coat on the hook by the door.
     - frames: hang sth on sth; hang from sth; hang sth from sth
     - collocations: hang a picture; hang curtains; hang wallpaper; hang loose; hang down; hang upside down; hang the washing out
  2. [B2] to stay in the air over a place, or to be present as a threat or worry
     - example: A thick fog hung over the valley all morning.
     - frames: hang over sth; hang over sb
     - collocations: hang in the air; hang heavy
     - grammar: valency Intr
  3. [B2] to suddenly stop working and not react to anything
     - example: My laptop keeps hanging whenever I open that program.
     - labels: domain computing
     - grammar: valency Intr; note said of a computer or program
**Lexeme 2: hang**, VERB
- grammar: irregular False; valency Tr, mainly
- said: /ˈhæŋ/ (en-US), /ˈhæŋ/ (en-GB)
- forms: hanged [Tense=Past, VerbForm=Fin,Part] /ˈhæŋd/ /ˈhæŋd/
  1. [B2] to kill someone by dropping them with a rope tied around their neck
     - example: In the past, criminals were often hanged for stealing.
     - frames: hang sb; hang yourself; hang for sth
     - collocations: be hanged for murder; hang himself
     - grammar: note hung is often heard for the past in this sense but is considered wrong by many
**Lexeme 3: hang**, NOUN
- grammar: number Sing
- said: /ˈhæŋ/ (en-US), /ˈhæŋ/ (en-GB)
  1. [C2] the way that a piece of cloth or clothing falls and lies
     - example: I love the hang of this silk dress.
