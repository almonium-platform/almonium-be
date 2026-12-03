# English: entries to check (1 of 6)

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

### 1. tear

**Lexeme 1: tear**, VERB
- grammar: irregular True; valency Both
- said: /ˈtɛɹ/ (en-US), /ˈteə/ (en-GB)
- forms: tore [Tense=Past, VerbForm=Fin] /ˈtɔːɹ/ /ˈtɔː/; torn [Tense=Past, VerbForm=Part] /ˈtɔːɹn/ /ˈtɔːn/
  1. [B1] to pull something into pieces or make a hole in it
     - example: Be careful not to tear the paper when you open it.
     - frames: tear sth; tear sth on sth; tear sth into sth
     - collocations: tear in half; tear to pieces; tear to shreds; tear open; tear a hole; tear easily
     - grammar: valency Tr, mainly
  2. [B2] to remove something by pulling it quickly and with force
     - example: He tore a page out of his notebook and handed it over.
     - frames: tear sth from sth; tear sth out of sth; tear sth off sth
     - grammar: valency Tr
  3. [C1] to move somewhere very quickly, often in a careless way
     - example: The children were tearing around the garden all afternoon.
     - frames: tear + adv; tear along sth
     - grammar: valency Intr
  4. [C1] to injure a muscle or similar body part by stretching it too far
     - example: I tore a muscle in my leg while playing football.
     - frames: tear sth
     - collocations: tear a muscle; tear a ligament
     - grammar: valency Tr
**Lexeme 2: tear**, NOUN
- grammar: countability Count; number Plur, mainly
- said: /ˈtɪɹ/ (en-US), /ˈtɪə/ (en-GB)
  1. [B1] a drop of salty liquid that comes from the eye, especially when crying
     - example: Tears ran down her face as she read the letter.
     - collocations: burst into tears; in tears; shed tears; close to tears; fight back tears; reduce to tears; wipe away tears; tears of joy; tears run down; tears well up
- relations: confusable tier (NOUN): sounds the same as tier, one of several rows or levels
**Lexeme 3: tear**, NOUN
- grammar: countability Count
- said: /ˈtɛɹ/ (en-US), /ˈteə/ (en-GB)
  1. [B2] a hole or split in something where it has been pulled apart
     - example: There's a small tear in the sleeve of this jacket.
     - frames: tear in sth
- relations: derived_from tear (VERB)

### 2. bloody

**Lexeme 1: bloody**, ADJ
- said: /ˈblʌd.i/ (en-US), /ˈblʌd.i/ (en-GB)
  1. [B2] used to give extra force to what someone is saying
     - example: I spent an hour looking for the bloody keys.
     - collocations: bloody hell; a bloody nuisance; a bloody fool; a bloody shame
     - labels: formality informal, attitude offensive
     - regions: en-GB mainly, en-IE mainly, en-009 mainly, en-IN mainly
     - grammar: position Attr; comparable False
  2. [B2] violent and involving serious injuries or deaths
     - example: A bloody civil war forced thousands to flee their homes.
     - collocations: a bloody battle; a bloody war; bloody fighting; a bloody conflict
     - grammar: comparable True
     - opposites: bloodless
  3. [B2] covered or stained with the red liquid that flows through the body
     - example: She held a tissue against her bloody nose.
     - collocations: a bloody nose; a bloody lip; bloody footprints; bloody hands
     - grammar: comparable True
- relations: adjective_of blood (NOUN), for sense 2, 3 only
**Lexeme 2: bloody**, ADV
- said: /ˈblʌd.i/ (en-US), /ˈblʌd.i/ (en-GB)
  1. [B2] used to make a description or statement sound much stronger
     - example: It was bloody freezing in that room last night.
     - frames: bloody + adj; bloody + adv; bloody do sth
     - collocations: bloody well; bloody freezing; bloody awful; bloody ridiculous
     - labels: formality informal, attitude offensive
     - regions: en-GB mainly, en-IE mainly, en-009 mainly, en-IN mainly
- relations: adverb_of bloody (ADJ)
**Lexeme 3: bloody**, VERB
- grammar: valency Tr; irregular False
- said: /ˈblʌd.i/ (en-US), /ˈblʌd.i/ (en-GB)
  1. [C1] to stain someone or something with red liquid from the body
     - example: The fall bloodied his nose and tore his jacket.
     - frames: bloody sb/sth
- relations: derived_from bloody (ADJ)

### 3. news

**Lexeme 1: news**, NOUN
- grammar: countability Mass; note takes a singular verb; one item is "a piece of news", not "a news"
- said: /ˈnuːz/ (en-US), /ˈnjuːz/ (en-US, less_common), /ˈnjuːz/ (en-GB)
  1. [A1] new information about something that has happened recently
     - example: I've got some good news: we're having a baby!
     - frames: news of sth; news about sth; news that ...; be news to sb
     - collocations: good news; bad news; a piece of news; break the news; hear the news; have news; great news; news travels fast
  2. [A2] reports of recent events in newspapers, on television or online
     - example: The story was in the news for weeks.
     - collocations: in the news; make the news; hit the news; news story; news report; local news; international news; latest news; breaking news; fake news
  3. [A1] a regular television or radio programme that reports recent events
     - example: Let's watch the news before we go to bed.
     - collocations: watch the news; on the news; the evening news; the six o'clock news; listen to the news
     - grammar: note used with "the"

### 4. lead

**Lexeme 1: lead**, VERB
- grammar: irregular True; valency Both
- said: /ˈliːd/ (en-US), /ˈliːd/ (en-GB)
- forms: led [Tense=Past, VerbForm=Fin,Part] /ˈlɛd/ /ˈled/
  1. [A2] to show someone the way by going in front of them
     - example: Follow me and I'll lead you to the exit.
     - frames: lead sb to sth; lead sb into sth; lead sb through sth
     - collocations: lead the way
     - grammar: valency Tr
  2. [B1] to cause something to happen or cause someone to do something
     - example: Eating too much sugar can lead to serious health problems.
     - frames: lead to sth; lead sb to do sth
     - collocations: lead to problems; lead to an increase; inevitably lead to; eventually lead to; lead to the conclusion
     - grammar: valency Both
  3. [B1] to be in charge of a group of people, an activity or an organization
     - example: She has led the research team for ten years.
     - collocations: lead a team; lead a campaign; lead the country; lead an attack; lead a discussion
     - grammar: valency Tr
  4. [B1] to go towards a particular place or connect with it
     - example: This narrow path leads down to the beach.
     - frames: lead to sth; lead into sth; lead from sth
     - grammar: valency Intr; note said of a road, path, door or passage
  5. [B2] to live a particular kind of life
     - example: After the accident he still leads a perfectly normal life.
     - collocations: lead a normal life; lead a quiet life; lead a busy life; lead a double life
     - grammar: valency Tr
  6. [B2] to be ahead of others in a race, competition or activity
     - example: We were leading by two goals at half-time.
     - frames: lead by sth
     - collocations: lead the race; lead the league; lead the world; lead the field
     - grammar: valency Both
     - opposites: trail
**Lexeme 2: lead**, NOUN
- grammar: countability Count
- said: /ˈliːd/ (en-US), /ˈliːd/ (en-GB)
  1. [B2] a position ahead of others in a race or competition, or the distance ahead
     - example: Our team now has a lead of three points.
     - frames: lead over sb
     - collocations: take the lead; in the lead; hold the lead; lose the lead; extend the lead; a narrow lead; a comfortable lead
  2. [B2] an action or example that other people can copy
     - example: Other companies quickly followed their lead and cut prices.
     - frames: follow sb's lead
     - collocations: take the lead; give a lead
     - grammar: number Sing
  3. [B2] the main part in a play, film or show, or the performer who has it
     - example: She got the lead in the school musical this year.
     - collocations: play the lead; the lead role; lead singer; lead actor
  4. [C1] a piece of information that may help to discover the truth
     - example: Police are following up several new leads in the case.
     - collocations: follow up a lead; a promising lead; a new lead
  5. [B2] a long strap or chain fixed to a dog's collar
     - example: Please keep your dog on a lead near the road.
     - collocations: on a lead; off the lead
     - regions: en-GB only, en-AU only
  6. [B2] a wire that connects a piece of electrical equipment to the power supply
     - example: I can't charge my laptop because I forgot the lead.
     - collocations: extension lead; plug in the lead
     - regions: en-GB mainly, en-AU mainly
- relations: derived_from lead (VERB)
**Lexeme 3: lead**, NOUN
- said: /ˈlɛd/ (en-US), /ˈled/ (en-GB)
  1. [B2] a soft heavy grey metal, once used for water pipes
     - example: Old houses sometimes still have pipes made of lead.
     - collocations: lead pipe; lead poisoning; lead paint
     - grammar: countability Mass
  2. [B2] the thin grey part inside a pencil that makes marks
     - example: The lead in my pencil keeps breaking.
     - collocations: pencil lead
     - grammar: countability Both
- relations: confusable lead (VERB): sounds like led, the past of the verb lead

### 5. biscuit

**Lexeme 1: biscuit**, NOUN
- grammar: countability Both
- said: /ˈbɪs.kɪt/ (en-US), /ˈbɪs.kət/ (en-US), /ˈbɪs.kɪt/ (en-GB)
- forms: biscuits [Number=Plur] /ˈbɪs.kɪts/ /ˈbɪs.kɪts/
  1. [A1] a small, flat baked food made from flour, usually crisp and sweet
     - example: I dunked my biscuit in my tea and it broke in half.
     - collocations: dunk a biscuit; a packet of biscuits; biscuit tin; chocolate biscuit; digestive biscuit; cheese and biscuits
     - regions: en-GB mainly, en-IE mainly, en-009 mainly, en-IN mainly, en-ZA mainly
     - grammar: countability Count
  2. [B1] a small, soft, usually round bread made without yeast
     - example: She split a warm biscuit and spread butter on both halves.
     - collocations: biscuits and gravy; buttermilk biscuit
     - regions: en-021 mainly
     - grammar: countability Count
  3. [B1] a small piece of hard baked food for a pet
     - example: The dog sat by the cupboard waiting for a biscuit.
     - collocations: dog biscuit; cat biscuits
     - grammar: countability Count
  4. [C2] a pale brown colour with a little yellow in it
     - example: The fabric comes in three colours, cream, biscuit and grey.
     - grammar: countability Mass
**Lexeme 2: biscuit**, ADJ
- grammar: comparable False
- said: /ˈbɪs.kɪt/ (en-US), /ˈbɪs.kət/ (en-US), /ˈbɪs.kɪt/ (en-GB)
  1. [C2] pale brown with a slight yellow colour
     - example: She chose a biscuit shade for the walls.
- relations: derived_from biscuit (NOUN)

### 6. left

**Lexeme 1: left**, ADJ
- said: /ˈlɛft/ (en-US), /ˈleft/ (en-GB)
  1. [A1] on or towards the side that is west when you face north
     - example: Hold the bowl steady with your left hand.
     - collocations: left hand; left foot; left side; left turn; left lane; left hook
     - grammar: position Attr; comparable False
     - opposites: right
  2. [A2] still present, available or unfinished at a particular time
     - example: We have enough paint left for the kitchen walls.
     - frames: have sth left
     - grammar: comparable False; note used after a noun or pronoun or after be
  3. [B2] supporting political ideas that favour greater social and economic equality
     - example: Several left parties formed a coalition after the election.
     - collocations: left parties; left politics
     - opposites: right
- relations: derived_from leave (VERB), for sense 2 only
**Lexeme 2: left**, ADV
- said: /ˈlɛft/ (en-US), /ˈleft/ (en-GB)
  1. [A1] on or towards the side that is west when you face north
     - example: The path runs just left of the old stone wall.
     - frames: left of sth
     - collocations: turn left; keep left; bear left; look left
     - opposites: right
  2. [B2] towards or on the side of politics that favours greater equality
     - example: The party now stands well left of the political centre.
     - frames: left of sth
     - collocations: lean left; shift left; move left
     - opposites: right
**Lexeme 3: left**, NOUN
- said: /ˈlɛft/ (en-US), /ˈleft/ (en-GB)
- spellings: left (en-US, en-GB, en-AU, en-IN); Left (en-US, en-GB, en-AU, en-IN)
  1. [A1] the side or direction that is west when you face north
     - example: The lift is to the left of the stairs.
     - frames: to the left of sb/sth; on the left of sb/sth
     - collocations: on the left; to the left; on your left
     - grammar: number Sing
     - opposites: right
  2. [B2] political views that favour greater equality and the people who hold them
     - example: Voters on the left broadly welcomed the new housing policy.
     - collocations: the far left; the radical left; the political left; on the left
     - grammar: number Sing; note usually used with the
     - opposites: right
  3. [A2] a turn towards the side that is west when you face north
     - example: Take the second left after you cross the bridge.
     - collocations: take a left; make a left; take the next left
     - grammar: countability Count
     - opposites: right
  4. [C1] a punch thrown with the hand opposite the right one
     - example: She landed a straight left just before the bell.
     - collocations: a straight left; throw a left; land a left
     - labels: domain sport
     - grammar: countability Count
     - opposites: right

### 7. pants

**Lexeme 1: pants**, NOUN
- grammar: number Plur; note takes a plural verb; counted with 'a pair of'
- said: /ˈpænts/ (en-US), /ˈpænts/ (en-GB)
  1. [A1] a piece of clothing covering the body from the waist down, with two legs
     - example: He bought a new pair of pants for the interview.
     - collocations: a pair of pants; wear pants; pants pocket; pants leg; dress pants; baggy pants
     - regions: en-021 mainly, en-009 mainly
  2. [B1] a piece of underwear covering the lower body between the waist and the legs
     - example: Pack enough clean pants and socks for the whole week.
     - collocations: a pair of pants; clean pants
     - regions: en-GB only, en-IE only
**Lexeme 2: pants**, ADJ
- grammar: position Pred; comparable False
- said: /ˈpænts/ (en-GB), /ˈpænts/ (en-US)
  1. [C2] of very bad quality
     - example: I thought the second film was absolutely pants.
     - collocations: absolutely pants; a bit pants
     - labels: formality slang
     - regions: en-GB only

### 8. wind

**Lexeme 1: wind**, NOUN
- said: /ˈwɪnd/ (en-US), /ˈwaɪnd/ (en-US: in older poetry, especially in rhyme), /ˈwɪnd/ (en-GB), /ˈwaɪnd/ (en-GB: in older poetry, especially in rhyme)
  1. [A2] air moving naturally across the surface of the earth
     - example: A sudden gust of wind blew my hat into the river.
     - collocations: a gust of wind; high winds; a strong wind; a biting wind; the prevailing wind; the wind picks up; the wind dies down; against the wind
     - grammar: countability Both
  2. [B2] gas in the stomach or bowels, sometimes passed out of the body
     - example: The baby couldn't sleep because she had trapped wind.
     - collocations: break wind; pass wind; trapped wind
     - regions: en-GB mainly
     - grammar: countability Mass
  3. [B2] the ability to breathe easily, especially during physical activity
     - example: The fall knocked the wind out of me.
     - frames: knock the wind out of sb
     - collocations: get a second wind; get your wind back
     - grammar: countability Mass
  4. [B2] instruments played by blowing air into them, or the musicians who play them
     - example: The strings fall silent just before the winds come in.
     - collocations: wind instrument; wind section; wind ensemble
     - labels: domain music
     - grammar: note often used before a noun or in the plural
  5. [C1] forces that influence how events develop or how people think
     - example: Even in our small town, the political winds were shifting.
     - collocations: the winds of change; political winds
     - labels: figurative True
     - grammar: number Plur, mainly
**Lexeme 2: wind**, VERB
- grammar: valency Both; irregular True
- said: /ˈwaɪnd/ (en-US), /ˈwaɪnd/ (en-GB)
- forms: wound [Tense=Past, VerbForm=Fin,Part] /ˈwaʊnd/ /ˈwaʊnd/
  1. [B2] to follow a route that turns repeatedly in different directions
     - example: The narrow road winds through the hills to the coast.
     - frames: wind through sth; wind around sth; wind along sth; wind sb's way through sth
     - grammar: valency Intr, mainly
  2. [B2] to wrap something long in a series of turns, or form such turns
     - example: I wound the loose thread around a piece of card.
     - frames: wind sth around sth; wind sth onto sth; wind sth into sth; wind around sth
     - collocations: wind wool into a ball; wind thread onto a spool
     - opposites: unwind
  3. [B2] to turn part of a clock or other device to tighten its spring
     - example: My grandfather still winds his watch every morning.
     - frames: wind sth
     - collocations: wind a clock; wind a watch
     - grammar: valency Tr
  4. [B2] to turn a handle repeatedly or move something by turning a handle
     - example: We took turns winding the handle to raise the bucket.
     - frames: wind sth
     - collocations: wind the handle
     - grammar: valency Tr
  5. [C1] to move film or tape forward or back between reels
     - example: She wound the tape back to hear the last line again.
     - collocations: wind the film on; wind the tape back
     - grammar: valency Tr
**Lexeme 3: wind**, VERB
- grammar: valency Tr; irregular False
- said: /ˈwɪnd/ (en-US), /ˈwɪnd/ (en-GB)
- forms: winded [Tense=Past, VerbForm=Fin,Part] /ˈwɪn.dɪd/ /ˈwɪn.dɪd/
  1. [C1] to make someone unable to breathe easily for a short time
     - example: The steep climb winded us both before we reached the top.
     - frames: wind sb
     - grammar: note often used in the passive
  2. [C1] to help a baby bring up air swallowed during feeding
     - example: I gently rub the baby's back to wind her after a feed.
     - frames: wind sb
     - collocations: wind the baby
     - regions: en-GB mainly
- relations: derived_from wind (NOUN)
**Lexeme 4: wind**, NOUN
- grammar: countability Count
- said: /ˈwaɪnd/ (en-US), /ˈwaɪnd/ (en-GB)
  1. [C1] a turn of a handle or key to operate a device
     - example: Give the clock a wind before you go to bed.
     - frames: give sth a wind
- relations: derived_from wind (VERB)
**Lexeme 5: wind**, VERB
- grammar: valency Tr; irregular True
- said: /ˈwaɪnd/ (en-US), /ˈwaɪnd/ (en-GB)
- forms: wound [Tense=Past, VerbForm=Fin,Part] /ˈwaʊnd/ /ˈwaʊnd/; winded [Tense=Past, VerbForm=Fin,Part] /ˈwaɪn.dɪd/ /ˈwaɪn.dɪd/
  1. [C2] to make a horn sound by blowing into it
     - example: At the forest gate the rider wound his horn.
     - collocations: wind a horn
     - labels: style literary, rare True

### 9. the

**Lexeme 1: the**, DET
- said: /ˈðiː/ (en-US: strong form, alone or under stress), /ðə/ (en-US: weak form, usual in running speech before a consonant sound), /ði/ (en-US: weak form, usual in running speech before a vowel sound), /ˈðiː/ (en-GB: strong form, alone or under stress), /ðə/ (en-GB: weak form, usual in running speech before a consonant sound), /ði/ (en-GB: weak form, usual in running speech before a vowel sound)
  1. [A1] used to refer to someone or something already mentioned, known or unique
     - example: Please close the kitchen window before it starts raining outside.
  2. [B1] used to refer to a whole type or group of people or things
     - example: My sister has played the violin since she was seven.
     - collocations: play the piano; play the guitar
     - grammar: note often with a singular noun, a musical instrument or an adjective
  3. [B2] used to mean each unit when talking about a price, payment or rate
     - example: Temporary staff at our warehouse are paid by the hour.
     - collocations: by the hour; by the day; by the dozen
**Lexeme 2: the**, ADV
- said: /ˈðiː/ (en-US: strong form, alone or under stress), /ðə/ (en-US: weak form, usual in running speech before a consonant sound), /ði/ (en-US: weak form, usual in running speech before a vowel sound), /ˈðiː/ (en-GB: strong form, alone or under stress), /ðə/ (en-GB: weak form, usual in running speech before a consonant sound), /ði/ (en-GB: weak form, usual in running speech before a vowel sound)
  1. [B1] used to show how one change in degree depends on another
     - example: The sooner we pack our bags, the earlier we can set off.
     - collocations: the sooner the better; the more the merrier
     - grammar: note used before each of two comparatives
  2. [B2] used to show degree or extent as a result of something
     - example: You will feel all the better after a hot meal and some rest.
     - collocations: all the better; all the more; none the wiser; none the worse
     - grammar: note used before a comparative, often after all or none

### 10. used

**Lexeme 1: used**, ADJ
- grammar: position Attr, mainly; comparable False
- said: /ˈjuːzd/ (en-US), /ˈjuːzd/ (en-GB)
  1. [B1] no longer new after already belonging to someone or serving its purpose
     - example: You can find cheap used books at the market on Saturday.
     - collocations: used car; used books; used clothes; used furniture; gently used
     - opposites: new, unused
- relations: derived_from use (VERB)
**Lexeme 2: used**, ADJ
- grammar: position Pred; comparable True
- said: /ˈjuːst/ (en-US), /ˈjuːst/ (en-GB)
  1. [B1] familiar with something because you have experienced or done it often
     - example: It took me months to get used to waking up so early.
     - frames: used to sb/sth; used to doing sth; get used to sb/sth; get used to doing sth
     - opposites: unaccustomed
- relations: confusable used to (AUX): used to before a base verb describes a past habit, not being familiar with something
