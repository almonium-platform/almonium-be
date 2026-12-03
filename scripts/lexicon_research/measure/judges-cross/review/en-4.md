# English: entries to check (4 of 6)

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

### 32. the

**Lexeme 1: the**, DET
- grammar: note the definite article; the same before singular and plural nouns
- said: /ˈðiː/ (en-US: strong form, said alone or for emphasis), /ðə/ (en-US: weak form before a consonant sound, usual in running speech), /ði/ (en-US: weak form before a vowel sound, usual in running speech), /ˈðiː/ (en-GB: strong form, said alone or for emphasis), /ðə/ (en-GB: weak form before a consonant sound, usual in running speech), /ði/ (en-GB: weak form before a vowel sound, usual in running speech)
  1. [A1] used to show that it is clear which person or thing is meant
     - example: Please put the keys back on the kitchen table.
     - frames: the + noun
  2. [A1] used to refer to something of which only one exists
     - example: We sat on the beach and watched the sun go down.
     - collocations: the sun; the moon; the world; the sky
  3. [A1] used with words that say what rank or place in order something has
     - example: This is the best pizza I have ever eaten.
     - frames: the + superlative; the + ordinal
  4. [A2] used to speak about all things of one kind in general
     - example: The computer has changed how we work and study.
     - collocations: play the piano; play the guitar
     - grammar: note with a singular countable noun
  5. [A2] used to refer to a particular period of ten or a hundred years
     - example: My parents met in the seventies at a music festival.
  6. [B1] used to refer to all people of a named type or nation
     - example: This charity gives hot meals to the homeless in winter.
     - frames: the + adj
     - collocations: the rich; the poor; the elderly; the young; the unemployed
     - grammar: note the phrase takes a plural verb
  7. [B1] used to name an amount by which something is measured, sold or paid
     - example: Workers here are paid by the hour, not by the week.
     - collocations: by the hour; by the dozen; by the kilo; to the gallon
  8. [B2] used to say that someone or something is famous or best of its kind
     - example: Right now this café is the place to eat in town.
     - grammar: note always said in its strong form
**Lexeme 2: the**, ADV
- said: /ˈðiː/ (en-US: strong form, said alone or for emphasis), /ðə/ (en-US: weak form before a consonant sound, usual in running speech), /ði/ (en-US: weak form before a vowel sound, usual in running speech), /ˈðiː/ (en-GB: strong form, said alone or for emphasis), /ðə/ (en-GB: weak form before a consonant sound, usual in running speech), /ði/ (en-GB: weak form before a vowel sound, usual in running speech)
  1. [B1] used to show that two things change or increase together
     - example: The more you practise, the easier it becomes.
     - frames: the + comparative
     - collocations: the sooner the better; the more the merrier
     - grammar: note used twice, before each of two comparatives
  2. [B2] used to say that a quality is greater or smaller as a result
     - example: I feel all the better for a long walk.
     - frames: the + comparative
     - collocations: all the better; none the worse; none the wiser; all the more; so much the better
     - grammar: note usually after all, none or so much

### 33. tear

**Lexeme 1: tear**, VERB
- grammar: irregular True; valency Both
- said: /ˈtɛɹ/ (en-US), /ˈteə/ (en-GB)
- forms: tore [Tense=Past, VerbForm=Fin] /ˈtɔːɹ/ /ˈtɔː/; torn [Tense=Past, VerbForm=Part] /ˈtɔːɹn/ /ˈtɔːn/
  1. [B1] to pull something apart or into pieces, or to come apart when pulled
     - example: Do not pull too hard or you will tear the thin paper.
     - frames: tear sth; tear sth into sth; tear sth on sth
     - collocations: tear in half; tear into pieces; tear a muscle; tear easily
  2. [B2] to pull someone or something roughly away from a place or person
     - example: Strong winds tore several tiles off the roof last night.
     - frames: tear sb/sth from sth; tear sth off sth; tear sth out of sth
     - grammar: valency Tr
  3. [C1] to move somewhere very quickly in a hurried or careless way
     - example: Look at that dog tearing across the field after a rabbit.
     - grammar: valency Intr; note used with an adverb or preposition of direction
**Lexeme 2: tear**, NOUN
- grammar: countability Count
- said: /ˈtɛɹ/ (en-US), /ˈteə/ (en-GB)
  1. [B2] a hole or split where something has been pulled apart
     - example: Can you mend this small tear in the sleeve of my coat?
     - frames: tear in sth
     - collocations: mend a tear; repair a tear; a muscle tear
**Lexeme 3: tear**, NOUN
- grammar: countability Count
- said: /ˈtɪɹ/ (en-US), /ˈtɪə/ (en-GB)
  1. [B1] a drop of clear salty liquid that comes from the eye
     - example: I wiped a tear from my cheek as the train pulled away.
     - collocations: in tears; burst into tears; shed tears; hold back tears; fight back tears; wipe away tears; tears of joy
- relations: confusable tier (NOUN): sounds the same as tier, one of several rows or levels

### 34. left

**Lexeme 1: left**, ADJ
- grammar: comparable False
- said: /ˈlɛft/ (en-US), /ˈleft/ (en-GB)
  1. [A1] on or of the side of the body where the heart is
     - example: She broke her left arm when she fell off her bike.
     - collocations: left hand; left side; left foot; left eye; left lane
     - grammar: position Attr
     - opposites: right
  2. [A2] still there or still available after the rest has gone
     - example: There's only a little milk left in the fridge.
     - frames: sth left; have sth left
     - collocations: nothing left; there is no time left; be left over
     - grammar: position Pred; note after a verb or after the noun it describes
**Lexeme 2: left**, ADV
- said: /ˈlɛft/ (en-US), /ˈleft/ (en-GB)
  1. [A1] towards the side of the body where the heart is
     - example: Turn left at the traffic lights and park behind the bank.
     - collocations: turn left; go left; look left; bear left
     - opposites: right
**Lexeme 3: left**, NOUN
- grammar: countability Count
- said: /ˈlɛft/ (en-US), /ˈleft/ (en-GB)
  1. [A1] the side or direction that is on your left hand
     - example: In this photo, my grandmother is the one on the left.
     - collocations: on the left; to the left; on your left; keep to the left; from left to right
     - grammar: number Sing; note usually the left
     - opposites: right
  2. [B2] political parties and people who support socialist ideas and social equality
     - example: The new law was strongly criticized by the left.
     - collocations: the far left; the political left; on the left; the centre left
     - grammar: number Sing; note the left, often written with a capital L
     - opposites: right
  3. [B1] a turn towards the left side when driving or walking
     - example: Take the next left and the station is straight ahead.
     - collocations: take a left; make a left; the next left; the first left
     - labels: formality informal

### 35. pants

**Lexeme 1: pants**, NOUN
- grammar: number Plur
- said: /ˈpænts/ (en-US), /ˈpænts/ (en-GB)
  1. [A1] outer clothing that covers each leg separately from the waist to the ankles
     - example: I spilled coffee on my clean black pants right before the meeting.
     - collocations: a pair of pants; baggy pants; tight pants; dress pants; cargo pants
     - regions: en-021 mainly, en-009 mainly
  2. [A2] underwear that covers the body from the waist to the tops of the legs
     - example: Pack plenty of clean socks and pants for the school trip.
     - collocations: a pair of pants; clean pants
     - regions: en-GB mainly
**Lexeme 2: pants**, ADJ
- grammar: comparable False; position Pred, mainly
- said: /ˈpænts/ (en-US), /ˈpænts/ (en-GB)
  1. [C2] very bad, useless or of poor quality
     - example: Everyone agreed that the second half of the film was pants.
     - labels: formality informal
     - regions: en-GB mainly

### 36. wind

**Lexeme 1: wind**, NOUN
- grammar: countability Both
- said: /ˈwɪnd/ (en-US), /ˈwɪnd/ (en-GB)
  1. [A1] a natural current of air moving across the earth
     - example: Strong winds damaged several roofs along the coast last night.
     - collocations: strong wind; high winds; light wind; cold wind; gust of wind; against the wind; in the wind
  2. [C1] the air that you breathe in and out of your lungs
     - example: Wait a moment while I get my wind back after running.
     - grammar: countability Mass
  3. [C1] gas in the stomach or intestines that causes discomfort
     - example: Eating too quickly often gives me painful wind after meals.
     - collocations: break wind
     - regions: en-GB mainly
     - grammar: countability Mass
- relations: confusable wind (VERB): spelled the same as the verb wind meaning to turn or twist, which is pronounced differently
**Lexeme 2: wind**, VERB
- grammar: valency Both; irregular True
- said: /ˈwaɪnd/ (en-US), /ˈwaɪnd/ (en-GB)
- forms: wound [Tense=Past, VerbForm=Fin,Part] /ˈwaʊnd/ /ˈwaʊnd/
  1. [B2] to wrap or twist something long several times around an object
     - example: She wound a warm wool scarf tightly around her neck.
     - frames: wind sth around sth; wind sth round sth
     - grammar: valency Tr
  2. [B2] to move or go along in a curving and twisting line
     - example: A narrow stone path winds slowly through the mountain valley.
     - frames: wind through sth; wind around sth; wind along sth
     - grammar: valency Intr
  3. [B2] to turn a handle or key to make a mechanism work
     - example: Remember to wind the old clock every evening before bed.
     - frames: wind sth
     - collocations: wind a clock; wind a watch
     - grammar: valency Tr
  4. [B2] to move tape, film or thread onto or off a reel
     - example: Can you wind the tape back to the beginning for me?
     - frames: wind sth
     - grammar: valency Tr
- relations: confusable wound (NOUN): its past tense wound is spelled like the noun wound, an injury, but pronounced differently
**Lexeme 3: wind**, VERB
- grammar: valency Tr; irregular False
- said: /ˈwɪnd/ (en-US), /ˈwɪnd/ (en-GB)
  1. [C1] to make someone unable to breathe easily for a short time
     - example: The steep climb up the hill completely winded all of us.
     - frames: wind sb
     - grammar: note often passive
  2. [C1] to help a baby bring up air from its stomach after feeding
     - example: Always wind the baby gently over your shoulder after a feed.
     - frames: wind sb
     - regions: en-GB mainly
**Lexeme 4: wind**, NOUN
- grammar: countability Count
- said: /ˈwaɪnd/ (en-US), /ˈwaɪnd/ (en-GB)
  1. [C2] a single turn of a handle, key or spring mechanism
     - example: Give the old clock a quick wind before going to bed.

### 37. lead

**Lexeme 1: lead**, VERB
- grammar: irregular True; valency Both
- said: /ˈliːd/ (en-US), /ˈliːd/ (en-GB)
- forms: led [Tense=Past, VerbForm=Fin,Part] /ˈlɛd/ /ˈled/
  1. [B2] to cause something to happen or develop
     - example: A lack of sleep can lead to serious health problems.
     - frames: lead to sth
     - collocations: lead to confusion; lead to delays; lead to disaster
     - grammar: valency Intr
  2. [B1] to be in charge of a group, activity or organization
     - example: She will lead the research team starting next month.
     - frames: lead sb/sth
     - collocations: lead a team; lead a discussion; lead an investigation; lead a campaign; lead a delegation; lead by example
     - grammar: valency Tr
  3. [A2] to guide someone or something to a place or along a route
     - example: I took her hand and led her through the crowd.
     - frames: lead sb/sth to sth; lead sb/sth into sth; lead sb/sth through sth
     - collocations: lead the way; lead a horse by the reins
     - grammar: valency Tr
  4. [B2] to cause someone to do, think or experience something
     - example: What led you to believe the door was unlocked?
     - frames: lead sb to do sth; lead sb into sth
     - grammar: valency Tr
  5. [B2] to be ahead of others in a race, contest or other activity
     - example: We're leading by two points with a minute to go.
     - frames: lead by sth; lead sb/sth by sth
     - collocations: lead the race; lead the field; lead the league; lead the market
     - grammar: valency Intr, mainly
     - opposites: trail
  6. [B1] to go in a particular direction or reach a place
     - example: These stairs lead down to the old wine cellar.
     - frames: lead to sth; lead into sth; lead through sth; lead from sth to sth; lead + adv
     - grammar: valency Intr
  7. [B2] to live in a particular way
     - example: They lead a quiet life in a small village.
     - collocations: lead a normal life; lead a double life; lead a quiet life; lead a sheltered life
     - grammar: valency Tr; note usually used with life
**Lexeme 2: lead**, NOUN
- grammar: countability Count
- said: /ˈliːd/ (en-US), /ˈliːd/ (en-GB)
- spellings: lead (en-US, en-GB, en-AU, en-IN); lede (en-US)
  1. [B2] the first position in a race or a competition
     - example: Our runner took the lead in the last lap.
     - collocations: take the lead; in the lead; hold the lead; lose the lead; regain the lead
     - grammar: number Sing; note usually with the
  2. [B2] the amount by which someone is ahead in a competition
     - example: We lost a ten-point lead in the final quarter.
     - frames: lead over sb/sth; lead of sth
     - collocations: build a lead; extend a lead; a narrow lead; a comfortable lead
  3. [B2] the position of guiding others or being first to act
     - example: Local schools took the lead in reducing food waste.
     - frames: take the lead in sth; take the lead in doing sth
     - collocations: take the lead
     - grammar: number Sing; note usually with the
  4. [C1] a piece of information that may help solve a problem or find someone
     - example: Police are following up a promising lead in the case.
     - collocations: follow up a lead; pursue a lead; a promising lead; a false lead
  5. [B2] the main part in a performance or the person who plays it
     - example: She landed the lead in the school play last term.
     - frames: the lead in sth
     - collocations: play the lead; land the lead; audition for the lead; the male lead; the female lead
  6. [C1] an example that shows other people how to act
     - example: When the music starts, just follow my lead.
     - frames: follow sb's lead
     - grammar: number Sing
  7. [C1] a person in charge of a team or an area of work
     - example: Ask the project lead before you change the schedule.
     - collocations: project lead; team lead; technical lead
  8. [B2] a strap, rope or chain used to hold and control an animal
     - example: Please keep your dog on a lead near the road.
     - collocations: on a lead; off the lead; clip on a lead
     - regions: en-GB mainly, en-AU mainly
  9. [C1] a wire that carries electricity to or from a piece of equipment
     - example: Unplug the power lead before you move the printer.
     - collocations: power lead; mains lead; extension lead
     - regions: en-GB mainly, en-AU mainly
  10. [C1] a person or organization that might buy a product or service
     - example: We called every lead from last week's trade show.
     - collocations: generate leads; qualify a lead; a sales lead
  11. [C1] the opening of a news story that presents its main information
     - example: The editor asked me to rewrite the lead before publication.
     - collocations: write the lead; bury the lead
  12. [C1] the most important story in a news broadcast or publication
     - example: The election results were the lead on the evening news.
**Lexeme 3: lead**, NOUN
- grammar: countability Both
- said: /ˈlɛd/ (en-US), /ˈled/ (en-GB)
  1. [B2] a soft, heavy grey metal that is poisonous to people
     - example: Tests found lead in the paint around the windows.
     - collocations: lead poisoning; lead paint; lead pipe; lead exposure; lead contamination
     - grammar: countability Mass
  2. [B2] the dark material in a pencil that makes marks, or a stick of it
     - example: I snapped the lead by pressing too hard on the paper.
     - collocations: pencil lead; soft lead
- relations: confusable lead (VERB): sounds like led, the past of the verb meaning to guide
**Lexeme 4: lead**, ADJ
- grammar: position Attr; comparable False
- said: /ˈliːd/ (en-US), /ˈliːd/ (en-GB)
  1. [B2] most important or having the main responsibility in a group or activity
     - example: The lead singer thanked the crowd before the final song.
     - collocations: lead singer; lead guitarist; lead role; lead actor; lead author; lead investigator; lead developer; lead story
  2. [C1] first in a line or group that is moving
     - example: The lead car slowed as we approached the bridge.
     - collocations: lead car; lead vehicle; lead runner
**Lexeme 5: lead**, VERB
- grammar: irregular False; valency Tr
- said: /ˈlɛd/ (en-US), /ˈled/ (en-GB)
  1. [C2] to cover or fit something with a soft, heavy grey metal
     - example: The builders leaded the roof to keep out rain.
     - labels: rare True

### 38. biscuit

**Lexeme 1: biscuit**, NOUN
- grammar: countability Count
- said: /ˈbɪs.kɪt/ (en-US), /ˈbɪs.kɪt/ (en-GB)
  1. [A1] a small flat dry baked food, usually sweet and crisp
     - example: Would you like a chocolate biscuit with your tea?
     - collocations: chocolate biscuit; digestive biscuit; dog biscuit; dunk a biscuit; packet of biscuits; biscuit tin
     - regions: en-GB mainly
  2. [B1] a small soft round bread, light inside and usually eaten warm
     - example: They served warm biscuits alongside the fried chicken and soup.
     - collocations: buttermilk biscuit; bake biscuits; biscuits and gravy
     - regions: en-021 mainly

### 39. bloody

**Lexeme 1: bloody**, ADJ
- grammar: comparable True
- said: /ˈblʌd.i/ (en-US), /ˈblʌd.i/ (en-GB)
  1. [B2] covered in blood or losing blood
     - example: He came home from the match with a bloody nose.
     - collocations: bloody nose; bloody hands; bloody bandage
  2. [B2] involving a lot of violence, with many people hurt or killed
     - example: The country is still recovering from a long and bloody civil war.
     - collocations: bloody battle; bloody war; bloody conflict; bloody revolution
     - opposites: bloodless
  3. [B2] used to add force to what you say, especially when angry
     - example: I can't find my bloody keys anywhere!
     - collocations: bloody idiot; bloody hell; bloody nuisance
     - labels: formality informal
     - regions: en-GB mainly, en-AU mainly
     - grammar: position Attr; comparable False; note a mild swear word that some people find rude
- relations: adjective_of blood (NOUN)
**Lexeme 2: bloody**, ADV
- said: /ˈblʌd.i/ (en-US), /ˈblʌd.i/ (en-GB)
  1. [B2] used to make what you say stronger, especially when angry
     - example: That was a bloody good film, wasn't it?
     - frames: bloody + adj; bloody + adv
     - collocations: bloody well; bloody good; bloody awful
     - labels: formality informal
     - regions: en-GB mainly, en-AU mainly
     - grammar: note a mild swear word that some people find rude
- relations: derived_from bloody (ADJ)
**Lexeme 3: bloody**, VERB
- grammar: valency Tr; irregular False
- said: /ˈblʌd.i/ (en-US), /ˈblʌd.i/ (en-GB)
  1. [C1] to cover something with blood, usually by injuring it
     - example: A stray punch bloodied his lip during the fight.
     - frames: bloody sth; bloody sb's nose
     - collocations: bloodied but unbowed
- relations: derived_from bloody (ADJ)

### 40. used

**Lexeme 1: used**, ADJ
- grammar: position Pred; comparable True
- said: /ˈjuːst/ (en-US), /ˈjuːst/ (en-GB)
  1. [B1] familiar with something because you have experienced it before
     - example: I'm finally getting used to sleeping during the day.
     - frames: be used to sb/sth; be used to doing sth; get used to sb/sth; get used to doing sth
     - opposites: unaccustomed
**Lexeme 2: used**, ADJ
- said: /ˈjuːzd/ (en-US), /ˈjuːzd/ (en-GB)
  1. [A2] having belonged to someone else before coming to you or going on sale
     - example: I bought a used bike from my neighbour.
     - collocations: a used car; used books; used furniture; used goods
     - grammar: comparable False
     - opposites: new
  2. [B1] having already served its purpose at least once
     - example: Please put used towels in the basket by the door.
     - collocations: a used tissue; a used stamp; used cooking oil
     - grammar: comparable False
     - opposites: unused
  3. [B2] treated unfairly by someone who only cares about what you can give them
     - example: When my friends only call to borrow money, I feel used.
     - collocations: feel used
     - grammar: position Pred
- relations: derived_from use (VERB)

### 41. news

**Lexeme 1: news**, NOUN
- grammar: number Sing; countability Mass
- said: /ˈnuːz/ (en-US), /ˈnjuːz/ (en-US, less_common), /ˈnjuːz/ (en-GB)
  1. [A2] information about something that has happened or has just been learned
     - example: I finally got some news about my job application.
     - frames: news about sb/sth; news of sth; news from sb/sth; news that ...
     - collocations: break the news; a piece of news; good news; bad news; hear the news; pass on the news
  2. [A2] reports for the public about recent events and developments
     - example: I usually read the news on my phone over breakfast.
     - collocations: breaking news; in the news; a news story; a news report; local news; read the news; follow the news
  3. [A2] a regular programme on television or radio that reports recent events
     - example: We turned off the radio as soon as the news ended.
     - collocations: the evening news; watch the news; listen to the news; the late news
     - grammar: note usually used with the definite article
  4. [B2] someone or something interesting enough to be reported to the public
     - example: In this village, even a new shop is news.
     - collocations: make news; be big news; be front-page news
