# English: entries to check (3 of 6)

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

### 21. news

**Lexeme 1: news**, NOUN
- grammar: countability Mass; number Sing
- said: /ˈnuːz/ (en-US), /ˈnjuːz/ (en-GB)
  1. [A1] information about something that has happened or that someone has just learned
     - example: We finally got some news about our missing cat.
     - frames: news about sb/sth; news of sb/sth; news from sb; news that ...; be news to sb
     - collocations: a piece of news; break the news; good news; bad news; hear the news; spread the news
  2. [A2] reports about recent events that people can read, watch or listen to
     - example: The floods have been in the news all week.
     - collocations: in the news; breaking news; follow the news; local news; international news; news coverage; a news story
  3. [A2] a programme that tells people about recent events
     - example: We watched the evening news while we ate dinner.
     - collocations: on the news; watch the news; listen to the news; the evening news; the six o'clock news
     - grammar: note usually used with the
  4. [B2] someone or something interesting enough for the media to report on
     - example: Around here, a change in the bus timetable is big news.
     - collocations: big news; make news; front-page news

### 22. used

**Lexeme 1: used**, ADJ
- grammar: position Pred; comparable True
- said: /ˈjuːst/ (en-US), /ˈjuːst/ (en-GB)
  1. [B1] familiar with something because you have often done or experienced it
     - example: I'm not used to getting up so early.
     - frames: used to sth; used to doing sth; used to sb
     - collocations: get used to it
- relations: derived_from use (VERB); confusable used to (AUX): be used to doing sth means to be familiar with it; used to do sth is about a past habit or state
**Lexeme 2: used**, ADJ
- grammar: comparable False
- said: /ˈjuːzd/ (en-US), /ˈjuːzd/ (en-GB)
  1. [B1] not new, having belonged to someone else before
     - example: We bought a used car because new ones cost too much.
     - collocations: used car; used books; used clothes; used furniture
     - grammar: position Attr, mainly
     - opposites: new
  2. [B2] dirty or no longer in good condition after serving its purpose
     - example: Please put your used towels in the basket by the door.
     - collocations: used towel; used tissue; used needle
     - opposites: unused
- relations: derived_from use (VERB)

### 23. tear

**Lexeme 1: tear**, NOUN
- grammar: countability Count
- said: /ˈtɪɹ/ (en-US), /ˈtɪə/ (en-GB)
  1. [B1] a drop of liquid that comes from your eye
     - example: A tear rolled down my cheek during the final scene.
     - collocations: burst into tears; fight back tears; hold back tears; shed tears; in tears; wipe away a tear; tears of joy
**Lexeme 2: tear**, VERB
- grammar: valency Both; irregular True
- said: /ˈtɛɹ/ (en-US), /ˈteə/ (en-GB)
- forms: tore [Tense=Past, VerbForm=Fin] /ˈtɔːɹ/ /ˈtɔː/; torn [Tense=Past, VerbForm=Part] /ˈtɔːɹn/ /ˈtɔːn/
  1. [B1] to pull something so that it splits, or to split this way
     - example: I tore my sleeve on a nail by the door.
     - collocations: tear in half; tear to shreds; tear into strips; tear a hole
  2. [B2] to pull someone or something away from somewhere by force
     - example: She tore the notice from the wall and walked away.
     - frames: tear sb/sth from sb/sth; tear sth off sth; tear sth out of sth
     - grammar: valency Tr
  3. [B2] to injure a muscle or similar body part by splitting it
     - example: He tore a ligament in his knee during training.
     - collocations: tear a ligament; tear a muscle; tear a tendon
     - grammar: valency Tr
  4. [B2] to feel unable to choose between things you want or value
     - example: I'm torn between taking the job and staying here.
     - frames: be torn between sth and sth; be torn between doing sth and doing sth
     - labels: figurative True
     - grammar: valency Tr; note used in the passive
  5. [C1] to move somewhere at a very high speed
     - example: A motorbike tore along the narrow road behind us.
     - frames: tear along sth; tear through sth; tear across sth; tear past sb/sth
     - grammar: valency Intr
**Lexeme 3: tear**, NOUN
- grammar: countability Count
- said: /ˈtɛɹ/ (en-US), /ˈteə/ (en-GB)
  1. [B2] a split or hole where something has been pulled apart
     - example: I found a tear in the lining of my coat.
     - frames: tear in sth
     - collocations: mend a tear; a muscle tear; a ligament tear
- relations: derived_from tear (VERB)
**Lexeme 4: tear**, VERB
- grammar: valency Intr; irregular False
- said: /ˈtɪɹ/ (en-US), /ˈtɪə/ (en-GB)
  1. [C1] to produce drops of liquid in the eyes
     - example: My eyes tear whenever I chop onions for dinner.
     - regions: en-021 mainly

### 24. biscuit

**Lexeme 1: biscuit**, NOUN
- grammar: countability Count
- said: /ˈbɪs.kɪt/ (en-US), /ˈbɪs.kət/ (en-US), /ˈbɪs.kɪt/ (en-GB)
  1. [A2] a small flat dry cake, usually sweet, baked until crisp
     - example: Would you like a chocolate biscuit with your cup of tea?
     - collocations: a packet of biscuits; biscuit tin; chocolate biscuit; sweet biscuit; dunk a biscuit; dog biscuit
     - regions: en-GB mainly, en-009 mainly
  2. [B1] a small soft round bread roll made without yeast, usually eaten warm
     - example: I baked fresh buttermilk biscuits to serve warm with the soup.
     - collocations: buttermilk biscuit; biscuits and gravy
     - regions: en-021 mainly

### 25. bloody

**Lexeme 1: bloody**, ADJ
- grammar: comparable True
- said: /ˈblʌd.i/ (en-US), /ˈblʌd.i/ (en-GB)
  1. [B2] covered with or losing the red liquid from inside the body
     - example: She pressed a clean towel against her bloody nose.
     - collocations: bloody nose; bloody lip; bloody hands
  2. [B2] involving a great deal of violence, serious injury and killing
     - example: Both countries suffered terribly during that long and bloody war.
     - collocations: bloody war; bloody battle; bloody conflict; bloody struggle
     - opposites: bloodless
  3. [B2] used to express anger, annoyance or strong emphasis
     - example: That bloody car won't start again this morning.
     - collocations: bloody hell; bloody shame; bloody nuisance; bloody fool
     - labels: formality informal, attitude vulgar
     - regions: en-GB mainly, en-009 mainly, en-IE mainly
     - grammar: position Attr; comparable False
- relations: derived_from blood (NOUN)
**Lexeme 2: bloody**, ADV
- said: /ˈblʌd.i/ (en-US), /ˈblʌd.i/ (en-GB)
  1. [B2] very, used to add strong emphasis or express annoyance
     - example: It is bloody freezing out here without a coat.
     - frames: bloody + adj; bloody + adv
     - collocations: bloody well; bloody good; bloody freezing; not bloody likely
     - labels: formality informal, attitude vulgar
     - regions: en-GB mainly, en-009 mainly, en-IE mainly
- relations: derived_from bloody (ADJ)
**Lexeme 3: bloody**, VERB
- grammar: valency Tr; irregular False
- said: /ˈblʌd.i/ (en-US), /ˈblʌd.i/ (en-GB)
  1. [C1] to cover or stain with the red liquid that flows inside the body
     - example: Try not to bloody your shirt while fixing the fence.
     - frames: bloody sth
- relations: derived_from bloody (ADJ)

### 26. the

**Lexeme 1: the**, DET
- said: /ˈðiː/ (en-US: alone or stressed), /ðə/ (en-US: weak form, usual in running speech, before a consonant sound), /ði/ (en-US: weak form, usual in running speech, before a vowel sound), /ˈðiː/ (en-GB: alone or stressed), /ðə/ (en-GB: weak form, usual in running speech, before a consonant sound), /ði/ (en-GB: weak form, usual in running speech, before a vowel sound)
  1. [A1] used before a noun to show which particular person or thing you mean
     - example: Could you pass me the salt, please?
     - grammar: note also used before superlatives and some names, for example of rivers and seas
  2. [A1] used before a noun when there is only one of something
     - example: The sun rises much earlier in summer.
     - collocations: the sun; the world; the sky; the moon
  3. [B1] used before a singular noun to talk about a whole type of thing
     - example: The computer has changed the way people work.
  4. [B1] used before an adjective to mean all people of that kind
     - example: The government has promised more help for the poor.
     - frames: the + adj
     - collocations: the rich; the poor; the young; the elderly
  5. [B2] used to say that someone or something is the best or most famous of its kind
     - example: This is the place to eat fresh fish in town.
     - labels: formality informal
     - grammar: note always stressed and said /ðiː/
  6. [B2] used to show the amount that a price or rate is measured in
     - example: Most of the workers here are paid by the hour.
     - collocations: by the hour; by the day; to the gallon
**Lexeme 2: the**, ADV
- said: /ˈðiː/ (en-US: alone or stressed), /ðə/ (en-US: weak form, usual in running speech, before a consonant sound), /ði/ (en-US: weak form, usual in running speech, before a vowel sound), /ˈðiː/ (en-GB: alone or stressed), /ðə/ (en-GB: weak form, usual in running speech, before a consonant sound), /ði/ (en-GB: weak form, usual in running speech, before a vowel sound)
  1. [B1] used before two comparatives to show that one thing changes with another
     - example: The more you practise, the easier it gets.
     - frames: the + comparative, the + comparative
     - collocations: the sooner the better; the more the merrier
  2. [C1] used before a comparative to mean by that much or for that reason
     - example: She felt all the better for her long holiday.
     - frames: the + comparative
     - collocations: all the better; none the wiser; none the worse; so much the better

### 27. pants

**Lexeme 1: pants**, NOUN
- grammar: number Plur
- said: /ˈpænts/ (en-US), /ˈpænts/ (en-GB)
  1. [A1] a piece of clothing covering the lower body with a separate part for each leg
     - example: I bought some wool pants to wear to work.
     - collocations: a pair of pants; dress pants; cargo pants; khaki pants; a pants leg
     - regions: en-021 mainly, en-009 mainly, en-IN mainly
  2. [A1] a piece of underwear worn around the hips and between the legs
     - example: Pack a spare pair of pants to wear under your shorts.
     - collocations: a pair of pants; clean pants
     - regions: en-GB mainly
**Lexeme 2: pants**, ADJ
- grammar: position Pred, mainly
- said: /ˈpænts/ (en-US), /ˈpænts/ (en-GB)
  1. [C1] very bad or of very poor quality
     - example: That new comedy series is absolutely pants.
     - collocations: absolutely pants
     - labels: formality slang
     - regions: en-GB mainly

### 28. left

**Lexeme 1: left**, ADJ
- grammar: comparable False
- said: /ˈlɛft/ (en-US), /ˈleft/ (en-GB)
  1. [A1] on or belonging to the side that is west when you face north
     - example: She writes with her left hand and throws with her right.
     - collocations: left hand; left side; left foot; left eye; left turn; left lane
     - grammar: position Attr
     - opposites: right
  2. [A2] still remaining after the rest has been used, taken or gone
     - example: Do we have any milk left for breakfast tomorrow?
     - frames: have sth left; left to do sth
     - collocations: nothing left; time left; money left
     - grammar: position Pred; note used after a verb or a noun, not before a noun
- relations: derived_from leave (VERB), for sense 2 only
**Lexeme 2: left**, ADV
- said: /ˈlɛft/ (en-US), /ˈleft/ (en-GB)
  1. [A1] towards the side that is west when you face north
     - example: Turn left at the traffic lights and walk two blocks.
     - collocations: turn left; look left; go left; keep left; bear left; left and right
     - opposites: right
**Lexeme 3: left**, NOUN
- grammar: number Sing, mainly
- said: /ˈlɛft/ (en-US), /ˈleft/ (en-GB)
  1. [A1] the side or direction that is west when you face north
     - example: Our house is the second building on the left.
     - frames: to the left of sth; on the left of sth
     - collocations: on the left; to the left; on your left; take a left; make a left
     - grammar: note usually used with the or a possessive
     - opposites: right
  2. [B2] political groups and people who support socialism or progressive social change
     - example: Many young voters moved towards the political left during the election.
     - collocations: the far left; the political left; on the left; shift to the left
     - grammar: number Sing; note used with the; often capitalized
     - opposites: right

### 29. lead

**Lexeme 1: lead**, VERB
- grammar: valency Both; irregular True
- said: /ˈliːd/ (en-US), /ˈliːd/ (en-GB)
- forms: led [Tense=Past, VerbForm=Fin,Part] /ˈlɛd/ /ˈled/
  1. [B1] to cause something to happen or develop
     - example: A single missed payment can lead to extra charges.
     - frames: lead to sth
     - collocations: lead directly to trouble; one thing leads to another
     - grammar: valency Intr
  2. [B1] to be in charge of a group or direct an activity
     - example: Two local teachers volunteered to lead the discussion.
     - frames: lead sb/sth; lead sb in doing sth
     - collocations: lead a team; lead a discussion; lead an investigation; lead a campaign; lead by example
  3. [A2] to guide a person or animal by showing the way
     - example: She took my hand and led me through the crowd.
     - frames: lead sb to sth; lead sb through sth; lead sb into sth; lead sb by sth
     - collocations: lead the way; lead by the hand
     - opposites: follow
  4. [B1] to go in a particular direction or provide a way to reach somewhere
     - example: The steps behind the house lead down to the beach.
     - frames: lead to sth; lead from sth to sth; lead into sth; lead through sth
     - collocations: lead nowhere; lead straight home
     - grammar: valency Intr
  5. [B2] to influence someone to do something or think something is true
     - example: What led you to believe the tickets were free?
     - frames: lead sb to do sth; lead sb to sth; lead sb into doing sth
     - collocations: be led to believe
     - grammar: valency Tr
  6. [B1] to be ahead of others in a competition or activity
     - example: Our team leads by two points with a minute to play.
     - frames: lead by sth; lead sb by sth; lead in sth
     - collocations: lead the race; lead the field; lead the league; lead the world
     - opposites: trail
  7. [B2] to live or spend your life in a particular way
     - example: They lead a quiet life above the shop.
     - collocations: lead a quiet life; lead a normal life; lead a double life; lead a life of luxury
     - grammar: valency Tr
  8. [C1] to begin by presenting a particular story, subject or argument
     - example: The evening news led with the rescue of the missing hikers.
     - frames: lead with sth
     - grammar: valency Intr
  9. [C2] to play the first card in a round
     - example: You won the last trick, so you lead this time.
     - frames: lead sth; lead with sth
     - collocations: lead a trump; lead an ace
**Lexeme 2: lead**, NOUN
- grammar: countability Count
- said: /ˈliːd/ (en-US), /ˈliːd/ (en-GB)
- spellings: lead; lede (en-US)
  1. [B1] the position ahead of everyone else in a race or competition
     - example: Our runner took the lead on the final bend.
     - collocations: take the lead; in the lead; hold the lead; lose the lead; regain the lead
     - grammar: number Sing; note usually used with the
  2. [B2] the amount by which someone is ahead of a competitor
     - example: We had a five-point lead at the start of the second half.
     - frames: lead over sb/sth; lead of sth
     - collocations: a narrow lead; a commanding lead; extend a lead; cut the lead; surrender a lead
  3. [B2] a piece of information that may help someone find what they are seeking
     - example: A neighbour gave the police their first real lead.
     - frames: lead on sb/sth
     - collocations: follow up a lead; pursue a lead; a promising lead; a false lead
  4. [B2] the main part in a play or film, or the person playing it
     - example: Both leads stayed on stage after the final song.
     - frames: the lead in sth
     - collocations: play the lead; land the lead; the romantic lead; the male lead; the female lead
  5. [B2] an example or direction someone gives for others to follow
     - example: The smaller shops followed the supermarket's lead and opened on Sundays.
     - frames: follow sb's lead; take the lead in doing sth
     - collocations: take the lead; give a lead
     - grammar: number Sing
  6. [B1] a strap or chain used to hold or guide an animal
     - example: Please keep your dog on a lead near the sheep.
     - collocations: on a lead; off the lead; a dog lead; pull on the lead
     - regions: en-GB mainly, en-AU mainly
  7. [B2] a wire that connects electrical equipment to a power supply or another device
     - example: The power lead barely reaches the socket behind the desk.
     - collocations: a power lead; an extension lead; a connecting lead
     - regions: en-GB mainly, en-AU mainly
  8. [C1] a person or business that might buy a product or service
     - example: We contacted several promising leads after the trade fair.
     - collocations: a sales lead; generate leads; qualify leads
  9. [C1] the person in charge of a particular team or project
     - example: Our team lead approves requests for new equipment.
     - frames: lead on sth; lead for sth
     - collocations: team lead; project lead; technical lead
  10. [C1] the opening words of a news story that draw the reader in
     - example: Her editor suggested a shorter lead to catch the reader's attention.
     - collocations: bury the lead; write a lead
  11. [C1] the story given the most attention in a newspaper or news broadcast
     - example: The rail strike was the lead on the evening news.
     - collocations: the front-page lead
**Lexeme 3: lead**, ADJ
- grammar: position Attr; comparable False
- said: /ˈliːd/ (en-US), /ˈliːd/ (en-GB)
  1. [B2] having the main part or the greatest responsibility in a group or activity
     - example: The lead singer stepped back so we could hear the crowd.
     - collocations: lead singer; lead role; lead actor; lead guitar; lead investigator; lead author; lead story
  2. [B2] travelling at the front of a group
     - example: The lead vehicle slowed down as the convoy reached the bridge.
     - collocations: lead vehicle; lead car; lead runner
**Lexeme 4: lead**, NOUN
- said: /ˈlɛd/ (en-US), /ˈled/ (en-GB)
  1. [B2] a soft, heavy, grey metal that is poisonous to people
     - example: The builder found an old pipe made of lead beneath the sink.
     - collocations: lead poisoning; lead paint; a lead pipe; a lead weight; as heavy as lead
     - grammar: countability Mass
  2. [B1] the thin stick inside a pencil that makes marks on paper
     - example: I pressed too hard and broke the lead in my pencil.
     - collocations: pencil lead; replacement leads
     - grammar: countability Both
- relations: confusable lead (VERB): The metal sounds like led, the past tense of the verb meaning to guide.
**Lexeme 5: lead**, VERB
- grammar: valency Tr; irregular False
- said: /ˈlɛd/ (en-US), /ˈled/ (en-GB)
- forms: leaded [Tense=Past, VerbForm=Fin,Part] /ˈlɛd.ɪd/ /ˈled.ɪd/
  1. [C2] to cover or join something with a soft, heavy grey metal
     - example: The craft workers cut the glass and leaded the windows by hand.
     - frames: lead sth
     - labels: rare True
- relations: derived_from lead (NOUN)

### 30. wind

**Lexeme 1: wind**, NOUN
- grammar: countability Both
- said: /ˈwɪnd/ (en-US), /ˈwɪnd/ (en-GB)
  1. [A1] air that moves naturally across the surface of the earth
     - example: Cold winds blow across the coast all winter long.
     - collocations: strong wind; high wind; light wind; gust of wind; the wind blows; the wind drops; against the wind; wind power
  2. [C1] breath needed for physical effort, or lost after a blow
     - example: Give me a minute to get my wind back before we climb.
     - collocations: second wind; short of wind
     - grammar: countability Mass
  3. [C1] gas in the stomach or bowels that causes discomfort
     - example: Babies often cry after feeding when they have trapped wind.
     - collocations: trapped wind
     - regions: en-GB mainly
     - grammar: countability Mass
**Lexeme 2: wind**, VERB
- grammar: irregular True; valency Both
- said: /ˈwaɪnd/ (en-US), /ˈwaɪnd/ (en-GB)
- forms: wound [Tense=Past, VerbForm=Fin,Part] /ˈwaʊnd/ /ˈwaʊnd/
  1. [B2] to follow a curving course with many bends and turns
     - example: The narrow river winds slowly through the green valley.
     - frames: wind through sth; wind along sth; wind around sth
     - grammar: valency Intr, mainly
  2. [B2] to wrap or twist something several times around something else
     - example: He wound a thick bandage tightly around his injured wrist.
     - frames: wind sth around sth; wind sth round sth; wind sth into sth
     - grammar: valency Tr
     - opposites: unwind
  3. [B2] to make a clock or other device work by turning a key or handle
     - example: My grandfather still winds his old wall clock every evening.
     - frames: wind sth
     - collocations: wind a clock; wind a watch
     - grammar: valency Tr
- relations: confusable wound (VERB): its past form wound is spelled the same as the verb wound, to injure
**Lexeme 3: wind**, VERB
- grammar: irregular False; valency Tr
- said: /ˈwɪnd/ (en-US), /ˈwɪnd/ (en-GB)
  1. [C1] to leave someone briefly short of breath after a blow or hard effort
     - example: Falling off the bike completely winded me for a minute.
     - frames: wind sb
     - grammar: note often passive

### 31. NASA

**Lexeme 1: NASA**, PROPN
- grammar: note used without the; an acronym said as a word, not letter by letter
- said: /ˈnæs.ə/ (en-US), /ˈnæs.ə/ (en-GB)
  1. [B2] the United States government organization responsible for space travel and research
     - example: NASA plans to send astronauts back to the moon.
     - collocations: NASA astronaut; NASA scientist; NASA mission
