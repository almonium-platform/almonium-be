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

### 1. interactive

**Lexeme 1: interactive**, ADJ
- grammar: comparable True
- said: /ˌɪn.tɚ.ˈæk.tɪv/ (en-US), /ˌɪn.tə.ˈæk.tɪv/ (en-GB)
  1. [B2] responding to what a user does, so that information passes both ways
     - example: The museum has interactive displays that children can touch and explore.
     - collocations: interactive map; interactive game; interactive whiteboard; interactive website; interactive display; interactive features; fully interactive
  2. [C1] involving people talking and working together, with everyone taking part
     - example: Our teacher prefers interactive lessons to long lectures.
     - collocations: interactive learning; interactive session; interactive workshop; highly interactive
- relations: derived_from interact (VERB)

### 2. enemy

**Lexeme 1: enemy**, NOUN
- grammar: countability Count
- said: /ˈɛn.ə.mi/ (en-US), /ˈen.ə.mi/ (en-GB)
  1. [B1] a person who hates another person or tries to harm them
     - example: He made a lot of enemies during his years in politics.
     - collocations: make enemies; bitter enemy; sworn enemy; mortal enemy; old enemy; political enemy; worst enemy
     - opposites: friend
  2. [B1] the soldiers or country that your country is fighting in a war
     - example: The soldiers spent three days hiding behind enemy lines.
     - collocations: behind enemy lines; enemy forces; enemy territory; enemy fire; attack the enemy; defeat the enemy
     - grammar: number Sing; note usually the enemy; takes a singular or plural verb
     - opposites: ally
  3. [B2] something that harms something else or stops it from developing
     - example: Fear is often the greatest enemy of clear thinking.
     - frames: enemy of sth
     - labels: figurative True

### 3. automatically

**Lexeme 1: automatically**, ADV
- said: /ˌɔː.tə.ˈmæt.ɪ.kli/ (en-US), /ˌɑː.tə.ˈmæt.ɪ.kli/ (en-US), /ˌɔː.tə.ˈmæt.ɪ.kli/ (en-GB)
  1. [B1] by a machine or system working by itself, without anyone controlling it
     - example: The lights switch off automatically when everyone leaves the room.
     - collocations: happen automatically; switch off automatically; update automatically; open automatically
  2. [B2] without thinking about what you are doing, from habit
     - example: I automatically reached for my phone as soon as I woke up.
     - collocations: react automatically; respond automatically
  3. [B2] as a necessary result of something, without any further action being needed
     - example: If you miss three exams, you automatically fail the course.
     - collocations: qualify automatically; automatically entitled
- relations: adverb_of automatic (ADJ)

### 4. outdoor

**Lexeme 1: outdoor**, ADJ
- grammar: position Attr; comparable False
- said: /ˈaʊt.dɔːɹ/ (en-US), /ˈaʊt.dɔː/ (en-GB)
  1. [A2] happening, used or found outside and not in a building
     - example: The hotel has an outdoor pool that stays open all summer.
     - collocations: outdoor activities; outdoor pool; outdoor sports; outdoor concert; outdoor seating; outdoor clothing; outdoor market; outdoor space
     - opposites: indoor
  2. [B2] enjoying spending time in the open air and the countryside
     - example: My brother has always been more of an outdoor type.
     - collocations: outdoor type; outdoor person
- relations: confusable outdoors (ADV): outdoors is the adverb used after a verb (play outdoors); outdoor only stands before a noun

### 5. tight

**Lexeme 1: tight**, ADJ
- grammar: comparable True
- said: /ˈtaɪt/ (en-US), /ˈtaɪt/ (en-GB)
  1. [B1] fitting the body very closely, often too closely to be comfortable
     - example: These jeans are too tight since I came back from holiday.
     - collocations: tight jeans; tight dress; skin-tight; too tight
     - opposites: loose
  2. [B1] held, closed or fixed firmly so that it is hard to move or open
     - example: Make sure the lid is tight before you shake the bottle.
     - collocations: a tight knot; a tight grip; a tight seal
     - opposites: loose
  3. [B2] pulled or stretched as far as possible, so that it is straight
     - example: Keep the rope tight while I tie the other end.
     - opposites: slack
  4. [B2] controlled very strictly and carefully
     - example: Security was very tight at the airport during the summit.
     - collocations: tight security; tight control; tight rules; keep a tight rein on
  5. [B2] with only just enough money, time or space
     - example: Money is tight this month, so we're eating at home.
     - frames: tight for sth
     - collocations: a tight budget; a tight schedule; a tight deadline; money is tight; a tight squeeze; tight for time
  6. [C1] with the people or teams in it almost equal
     - example: It was a tight game until the very last minute.
     - collocations: a tight race; a tight finish; a tight contest
  7. [C1] having a very close friendship or relationship
     - example: The two families have always been really tight.
     - frames: tight with sb
     - collocations: a tight group; tight-knit
     - labels: formality informal
     - grammar: position Pred, mainly
  8. [C1] not willing to spend or give money
     - example: He's so tight he never buys anyone a drink.
     - labels: formality informal, attitude disapproving
     - grammar: position Pred, mainly
     - opposites: generous
**Lexeme 2: tight**, ADV
- grammar: comparable True
- said: /ˈtaɪt/ (en-US), /ˈtaɪt/ (en-GB)
  1. [B1] firmly or closely, so that something does not move or open
     - example: Hold on tight when the bus goes round the corner.
     - collocations: hold tight; hold on tight; shut tight; sleep tight; sit tight; squeeze tight
     - grammar: note used after a verb

### 6. behave

**Lexeme 1: behave**, VERB
- grammar: valency Intr; irregular False
- said: /bɪ.ˈheɪv/ (en-US), /bɪ.ˈheɪv/ (en-GB)
  1. [B1] to act or do things in a particular way
     - example: He behaved very strangely at the party last night.
     - frames: behave + adv; behave like sb/sth; behave towards sb; behave as if ...
     - collocations: behave badly; behave well; behave responsibly; behave strangely; behave differently
  2. [B1] to act in a polite and acceptable way, without causing trouble
     - example: If you behave, we can stop for ice cream later.
     - collocations: behave yourself
     - grammar: note often with yourself, himself, etc.
     - opposites: misbehave
  3. [C1] to react or work in a particular way under certain conditions
     - example: Scientists are studying how the metal behaves at very low temperatures.
     - frames: behave + adv; behave like sth
     - grammar: note used of substances, machines, markets and other things

### 7. angry

**Lexeme 1: angry**, ADJ
- grammar: comparable True
- said: /ˈæŋ.ɡɹi/ (en-US), /ˈæŋ.ɡɹi/ (en-GB)
  1. [A1] having a strong feeling against someone or something that has upset you
     - example: My parents were really angry with me for coming home late.
     - frames: angry with sb; angry at sb; angry about sth; angry at sth; angry that ...
     - collocations: get angry; become angry; grow angry; an angry crowd; angry words; an angry exchange; an angry protest; angry voices
  2. [C1] red, swollen and painful to look at
     - example: There was an angry red mark on his arm after the sting.
     - collocations: an angry rash; an angry wound
     - grammar: position Attr, mainly
  3. [C2] dark and stormy, as if threatening violence
     - example: Dark angry clouds were gathering over the hills.
     - collocations: an angry sky; an angry sea; angry clouds
     - labels: style literary, figurative True
- relations: adjective_of anger (NOUN)

### 8. sponsor

**Lexeme 1: sponsor**, NOUN
- grammar: countability Count
- said: /ˈspɑːn.sɚ/ (en-US), /ˈspɒn.sə/ (en-GB)
  1. [B2] a person or company that pays for an event, team or programme in return for advertising
     - example: The team is looking for a new shirt sponsor next season.
     - frames: sponsor of sth
     - collocations: main sponsor; official sponsor; corporate sponsor; shirt sponsor; attract sponsors; find a sponsor
  2. [B2] a person who promises to give money to a charity if someone completes an activity
     - example: I need to find more sponsors before the charity run.
     - regions: en-GB mainly
  3. [C1] a person who officially supports a proposal or takes responsibility for someone
     - example: Every visa application must name a sponsor living in the country.
     - frames: sponsor of sth
     - collocations: sponsor of a bill
**Lexeme 2: sponsor**, VERB
- grammar: valency Tr; irregular False
- said: /ˈspɑːn.sɚ/ (en-US), /ˈspɒn.sə/ (en-GB)
  1. [B2] to pay for an event, team or programme, usually in return for advertising
     - example: A local bank sponsors the annual music festival.
     - frames: sponsor sth
     - collocations: sponsor an event; sponsor a team; corporate-sponsored
  2. [B2] to promise money to a charity if someone completes an activity
     - example: Will you sponsor me for the swim next weekend?
     - frames: sponsor sb
     - collocations: sponsored walk; sponsored run
     - regions: en-GB mainly
  3. [C1] to officially support or propose a plan, law or meeting
     - example: Two senators sponsored the bill when it was introduced.
     - frames: sponsor sth
     - collocations: sponsor a bill; sponsor a resolution; sponsor talks; state-sponsored

### 9. mate

**Lexeme 1: mate**, NOUN
- grammar: countability Count
- said: /ˈmeɪt/ (en-US), /ˈmeɪt/ (en-GB)
  1. [B1] a friend, or someone you work or spend time with
     - example: I'm going to the match with a few mates tonight.
     - collocations: best mate; old mate; a mate of mine; go out with your mates
     - labels: formality informal
     - regions: en-GB mainly, en-AU mainly
  2. [B1] used as a friendly way of speaking to a man
     - example: Thanks for your help, mate, I really owe you.
     - labels: formality informal
     - regions: en-GB mainly, en-AU mainly
  3. [B2] the animal that another animal has sex with to produce young
     - example: Many birds sing loudly in spring to attract a mate.
     - collocations: find a mate; attract a mate; choose a mate; a mate for life
  4. [C1] an officer on a ship who ranks below the captain
     - example: The first mate took control of the ship during the storm.
     - collocations: first mate; second mate
     - labels: domain nautical
  5. [C1] a person who helps a skilled worker do their job
     - example: He started work at sixteen as a plumber's mate.
     - collocations: plumber's mate; builder's mate
     - regions: en-GB mainly
  6. [C1] one of a pair of things that belong together
     - example: I've found one glove, but where is its mate?
     - frames: mate to sth; mate of sth
     - labels: formality informal
**Lexeme 2: mate**, VERB
- grammar: valency Both; irregular False
- said: /ˈmeɪt/ (en-US), /ˈmeɪt/ (en-GB)
  1. [B2] of animals, to have sex in order to produce young
     - example: These frogs only mate once a year, after heavy rain.
     - frames: mate with sth
     - collocations: mate for life; mating season
     - grammar: valency Intr
  2. [C1] to put animals together so that they will produce young
     - example: Farmers often mate their best cows with a prize bull.
     - frames: mate sth with sth
     - grammar: valency Tr
  3. [C2] to win a game of chess by trapping the other player's king
     - example: She mated her opponent in just twelve moves.
     - frames: mate sb
     - grammar: valency Tr; note in chess
**Lexeme 3: mate**, NOUN
- grammar: countability Mass
- said: /ˈmɑː.teɪ/ (en-US), /ˈmæt.eɪ/ (en-GB), /ˈmɑː.teɪ/ (en-GB)
- spellings: mate; maté
  1. [C1] a hot drink made from the dried leaves of a South American plant
     - example: In the morning they share a gourd of hot mate.
     - collocations: drink mate; yerba mate

### 10. sake

**Lexeme 1: sake**, NOUN
- grammar: countability Count; note used almost only in phrases with for
- said: /ˈseɪk/ (en-US), /ˈseɪk/ (en-GB)
  1. [B2] the good or benefit of a person or thing
     - example: Please stay calm, for the children's sake.
     - frames: for sb's sake; for the sake of sb/sth
     - collocations: for your own sake; for both our sakes
  2. [C1] the purpose of getting or keeping something
     - example: They stayed together for the sake of peace in the family.
     - frames: for the sake of sth; for the sake of doing sth
     - collocations: for the sake of argument; for its own sake; for the sake of it
**Lexeme 2: sake**, NOUN
- grammar: countability Mass
- said: /ˈsɑː.ki/ (en-US), /ˈsɑː.keɪ/ (en-US), /ˈsɑː.ki/ (en-GB), /ˈsæk.i/ (en-GB, less_common)
- spellings: sake; saké
  1. [C1] a Japanese alcoholic drink made from rice
     - example: We drank warm sake with our dinner.
     - collocations: warm sake; a cup of sake
