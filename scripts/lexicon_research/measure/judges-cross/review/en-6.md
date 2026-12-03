# English: entries to check (6 of 6)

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

### 52. wind

**Lexeme 1: wind**, NOUN
- grammar: countability Both
- said: /ˈwɪnd/ (en-US), /ˈwɪnd/ (en-GB)
  1. [A2] air moving across the earth's surface that you can feel outside
     - example: A cold wind was blowing from the north all day.
     - collocations: the wind blows; a strong wind; high winds; a gust of wind; in the wind; a light wind; the wind drops; wind speed; a cold wind
     - grammar: countability Both
  2. [C1] gas in the stomach or bowels that makes you feel uncomfortable
     - example: Beans always give me terrible wind in the evening.
     - collocations: break wind; trapped wind; suffer from wind
     - regions: en-GB mainly
     - grammar: countability Mass
  3. [C1] the ability to breathe easily, especially during or after hard exercise
     - example: I stopped at the top to get my wind back.
     - collocations: get your wind back; have the wind knocked out of you
     - grammar: countability Mass
  4. [C1] the group of musical instruments that players blow into, or their players
     - example: She plays in the wind section of the school orchestra.
     - collocations: wind instrument; wind section; wind band
     - labels: domain music
     - grammar: countability Mass; note usually the wind, or before another noun
- relations: confusable wind (VERB): spelled the same as the verb wind, said /waɪnd/, to turn or twist
**Lexeme 2: wind**, VERB
- grammar: valency Both; irregular True
- said: /ˈwaɪnd/ (en-US), /ˈwaɪnd/ (en-GB)
- forms: wound [Tense=Past, VerbForm=Fin,Part] /ˈwaʊnd/ /ˈwaʊnd/
  1. [B2] to go in a line with many bends and turns
     - example: The path winds through the forest down to the beach.
     - frames: wind through sth; wind along sth; wind around sth; wind round sth
     - collocations: wind its way
     - grammar: valency Intr; note usually with an adverb or preposition of direction
  2. [B2] to wrap something long and thin around something else several times
     - example: Wind the bandage tightly around your ankle.
     - frames: wind sth around sth; wind sth round sth; wind sth into sth
     - grammar: valency Tr
     - opposites: unwind
  3. [B2] to turn a key or handle several times to make something work
     - example: My grandfather winds the old clock every Sunday evening.
     - frames: wind sth
     - collocations: wind a clock; wind a watch; wind a handle
     - grammar: valency Tr
  4. [C1] to make a tape or film move forwards or backwards in a machine
     - example: He wound the film on before taking the next photo.
     - frames: wind sth back; wind sth forward; wind sth on
     - grammar: valency Tr, mainly
- relations: confusable wound (NOUN): the past form wound /waʊnd/ is spelled like wound /wuːnd/, an injury
**Lexeme 3: wind**, VERB
- grammar: valency Tr; irregular False
- said: /ˈwɪnd/ (en-US), /ˈwɪnd/ (en-GB)
  1. [C1] to make someone unable to breathe properly for a short time
     - example: The fall winded me, and I lay still for a minute.
     - frames: wind sb
     - grammar: note often passive
  2. [C2] to help a baby bring up air from its stomach after feeding
     - example: Remember to wind the baby after every feed.
     - frames: wind sb
     - regions: en-GB mainly
- relations: derived_from wind (NOUN)

### 53. pants

**Lexeme 1: pants**, NOUN
- grammar: number Plur; note takes a plural verb; counted with "a pair of"
- said: /ˈpænts/ (en-US), /ˈpænts/ (en-GB)
  1. [A1] a piece of clothing covering the body from the waist to the ankles, with a part for each leg
     - example: I need to buy some new pants for work.
     - collocations: a pair of pants; wear pants; put on pants; take off pants; long pants; sweat pants
     - regions: en-021 mainly, en-AU mainly
  2. [A2] a piece of underwear covering the bottom and the area between the legs
     - example: Don't forget to pack clean pants and socks for the trip.
     - collocations: a pair of pants; clean pants
     - regions: en-GB mainly
  3. [C2] something that is silly or untrue
     - example: Honestly, everything he said about the project was a load of pants.
     - collocations: a load of pants
     - labels: formality slang
     - regions: en-GB only
     - grammar: countability Mass; note usually in "a load of pants"
**Lexeme 2: pants**, ADJ
- grammar: position Pred, mainly; invariable True
- said: /ˈpænts/ (en-US), /ˈpænts/ (en-GB)
  1. [C2] very bad or of very low quality
     - example: The weather has been absolutely pants all week.
     - collocations: absolutely pants; really pants
     - labels: formality slang
     - regions: en-GB only

### 54. used

**Lexeme 1: used**, ADJ
- grammar: position Pred; comparable True
- said: /ˈjuːst/ (en-US), /ˈjuːst/ (en-GB)
  1. [B1] familiar with something because you do or experience it often
     - example: You will soon get used to waking up early in winter.
     - frames: used to sb/sth; used to doing sth
**Lexeme 2: used**, ADJ
- grammar: position Attr, mainly; comparable False
- said: /ˈjuːzd/ (en-US), /ˈjuːzd/ (en-GB)
  1. [B1] already owned by someone else and no longer new
     - example: Buying a used car can save you a lot of money.
     - collocations: used car; used book; used clothes; used furniture
     - opposites: new
- relations: derived_from use (VERB)

### 55. bloody

**Lexeme 1: bloody**, ADJ
- said: /ˈblʌd.i/ (en-US), /ˈblʌd.i/ (en-GB)
- forms: bloodier [Degree=Cmp] /ˈblʌd.i.ɚ/ /ˈblʌd.i.ə/; bloodiest [Degree=Sup] /ˈblʌd.i.ɪst/ /ˈblʌd.i.ɪst/
  1. [B2] used to add emphasis, often when someone is annoyed
     - example: I missed the bloody bus again this morning.
     - collocations: bloody hell; a bloody nuisance; a bloody idiot
     - labels: formality informal, attitude vulgar
     - regions: en-GB mainly, en-IE mainly, en-009 mainly
     - grammar: position Attr; comparable False
  2. [B1] covered in or containing the red liquid that flows through the body
     - example: He pressed a clean towel against his bloody nose.
     - collocations: a bloody nose; bloody hands; a bloody bandage
     - grammar: comparable True
  3. [B2] involving violence in which people are killed or badly hurt
     - example: Both sides suffered heavy losses in the bloody battle.
     - collocations: a bloody battle; a bloody conflict; a bloody civil war; a bloody crackdown
     - grammar: comparable True
     - opposites: bloodless
- relations: adjective_of blood (NOUN)
**Lexeme 2: bloody**, ADV
- grammar: comparable False
- said: /ˈblʌd.i/ (en-US), /ˈblʌd.i/ (en-GB)
  1. [B2] used to make what someone says stronger, often to express annoyance
     - example: Those tickets were bloody expensive, even with the discount.
     - frames: bloody + adj; bloody + adv
     - collocations: bloody well; bloody good; bloody awful
     - labels: formality informal, attitude vulgar
     - regions: en-GB mainly, en-IE mainly, en-009 mainly
- relations: adverb_of bloody (ADJ)
**Lexeme 3: bloody**, VERB
- grammar: valency Tr; irregular False
- said: /ˈblʌd.i/ (en-US), /ˈblʌd.i/ (en-GB)
- forms: bloodied [Tense=Past, VerbForm=Fin,Part] /ˈblʌd.id/ /ˈblʌd.id/
  1. [C1] to stain someone or something with the red liquid from a wound
     - example: I bloodied my knees when I fell on the gravel.
     - frames: bloody sb/sth; bloody sb's nose
- relations: derived_from bloody (ADJ)

### 56. biscuit

**Lexeme 1: biscuit**, NOUN
- grammar: countability Count
- said: /ˈbɪs.kɪt/ (en-US), /ˈbɪs.kɪt/ (en-GB)
  1. [A2] a small flat piece of baked food that is dry and usually sweet
     - example: Would you like a biscuit with your cup of tea?
     - collocations: a packet of biscuits; chocolate biscuit; digestive biscuit; biscuit tin; tea and biscuits; cheese and biscuits; dog biscuit
     - regions: en-GB only, en-AU only, en-IN only
  2. [B2] a small soft round bread, often eaten warm with a meal
     - example: We had warm biscuits with butter and honey for breakfast.
     - collocations: biscuits and gravy; buttermilk biscuit
     - regions: en-021 only

### 57. the

**Lexeme 1: the**, DET
- grammar: note definite article used with singular, plural and uncountable nouns
- said: /ˈðiː/ (en-US: when stressed or said on its own), /ðə/ (en-US: weak form, usual in running speech before a consonant sound), /ði/ (en-US: weak form, usual in running speech before a vowel sound), /ˈðiː/ (en-GB: when stressed or said on its own), /ðə/ (en-GB: weak form, usual in running speech before a consonant sound), /ði/ (en-GB: weak form, usual in running speech before a vowel sound)
- spellings: the (en-US, en-GB, en-AU, en-IN); ye [older books only]
  1. [A1] used to pick out people or things already known or clear from context
     - example: I left my keys on the table by your desk.
  2. [A1] used to refer to someone or something understood to be unique
     - example: We watched the sun rise over a quiet sea.
  3. [A1] used to identify someone or something by rank or order
     - example: Your bag is on the second shelf from the bottom.
     - grammar: note used with superlatives and words that give a place in an order
  4. [A1] used to refer generally to a familiar service, place or means of transport
     - example: We usually take the bus when it rains.
     - collocations: take the bus; go to the doctor; go to the cinema; listen to the radio
  5. [A2] used to refer to a whole kind of person, animal or thing
     - example: The bicycle changed how people got around crowded cities.
     - grammar: note used with a singular noun
  6. [A2] used to refer to a body part or clothing belonging to someone mentioned
     - example: A stray ball hit me on the shoulder.
     - collocations: a blow to the head; a slap in the face
  7. [B1] used to name a unit for measuring, counting or setting a price
     - example: At this market you buy strawberries by the kilo.
     - collocations: by the hour; by the dozen; by the kilo; by the pound; to the gallon
  8. [B1] used to refer to everyone or everything with a particular quality
     - example: The clinic offers free eye tests for the elderly.
     - frames: the + adj
     - collocations: the elderly; the unemployed; the rich; the poor; the unknown
     - grammar: note also used with plural family names to refer to a whole family
  9. [B2] used to single out someone or something as especially important or impressive
     - example: For fresh bread, the corner bakery is THE place to go.
     - grammar: note stressed in speech and often emphasized in writing
**Lexeme 2: the**, ADV
- said: /ˈðiː/ (en-US: when stressed or said on its own), /ðə/ (en-US: weak form, usual in running speech before a consonant sound), /ði/ (en-US: weak form, usual in running speech before a vowel sound), /ˈðiː/ (en-GB: when stressed or said on its own), /ðə/ (en-GB: weak form, usual in running speech before a consonant sound), /ði/ (en-GB: weak form, usual in running speech before a vowel sound)
  1. [B1] used to show how one thing changes as another changes
     - example: The longer we wait, the harder it will be to leave.
     - frames: the + comparative, the + comparative
     - collocations: the sooner the better; the more the merrier
  2. [B2] used to show how much difference a particular fact or action makes
     - example: Her advice was all the more welcome because we were struggling.
     - frames: all the + comparative
     - collocations: all the better; none the wiser; none the worse; so much the better

### 58. news

**Lexeme 1: news**, NOUN
- grammar: countability Mass; note takes a singular verb
- said: /ˈnuːz/ (en-US), /ˈnjuːz/ (en-US, less_common), /ˈnjuːz/ (en-GB)
  1. [A1] information about recent events or about something that has happened
     - example: She called to share the good news about her promotion.
     - frames: news of sth; news about sth; news that ...
     - collocations: a piece of news; break the news; spread the news; breaking news; latest news; bad news; fake news; hear the news
  2. [A2] a regular television or radio broadcast giving reports of recent events
     - example: We always watch the evening news together after dinner.
     - collocations: watch the news; listen to the news; on the news; the evening news; the local news
     - grammar: note usually used with the
  3. [B2] an event or topic considered interesting enough to be reported widely
     - example: A minor traffic delay rarely makes front-page news.
     - collocations: make news; in the news; front-page news; old news

### 59. left

**Lexeme 1: left**, ADJ
- said: /ˈlɛft/ (en-US), /ˈleft/ (en-GB)
  1. [A1] on or toward the side opposite your right hand
     - example: She wears her watch on her left wrist.
     - collocations: left hand; left side; left foot; left turn; top left corner
     - grammar: position Attr; comparable False
     - opposites: right
  2. [A2] still present or available after others have gone or been used
     - example: There are only two seats left on the bus.
     - frames: sth left to do; sth left of sth
     - collocations: nothing left; time left
     - grammar: comparable False; note usually follows the noun or pronoun it describes
  3. [B2] supporting policies that aim for greater social and economic equality
     - example: The two candidates appeal to different groups of left voters.
     - collocations: left politics; left parties
     - opposites: right
**Lexeme 2: left**, ADV
- said: /ˈlɛft/ (en-US), /ˈleft/ (en-GB)
  1. [A1] toward the side opposite your right hand
     - example: Turn left at the lights and cross the bridge.
     - collocations: turn left; bear left; keep left; look left
     - opposites: right
  2. [C1] toward a political position that places more importance on social and economic equality
     - example: The party moved left after losing the election.
     - collocations: move left; shift left; lean left
     - opposites: right
- relations: adverb_of left (ADJ)
**Lexeme 3: left**, NOUN
- said: /ˈlɛft/ (en-US), /ˈleft/ (en-GB)
- spellings: left; Left
- forms: lefts [Number=Plur] /ˈlɛfts/ /ˈlefts/
  1. [A1] the side or direction opposite your right hand
     - example: The ticket office is on your left as you enter.
     - frames: to the left of sb/sth; on sb's left
     - collocations: on the left; from left to right; drive on the left
     - grammar: number Sing
     - opposites: right
  2. [B2] political groups or people who support greater social and economic equality
     - example: The proposal won support from the left of the party.
     - collocations: the far left; the political left; the radical left; on the left
     - grammar: number Sing; note usually used with the
     - opposites: right
  3. [A2] a turn in the direction opposite your right hand
     - example: Take the second left after the railway bridge.
     - collocations: take a left; make a left; hang a left
     - grammar: countability Count
     - opposites: right
  4. [C1] a punch with the hand opposite the right hand
     - example: The boxer landed a left to the chin.
     - frames: a left to sth
     - collocations: land a left; throw a left
     - grammar: countability Count

### 60. lead

**Lexeme 1: lead**, VERB
- grammar: valency Both; irregular True
- said: /ˈliːd/ (en-US), /ˈliːd/ (en-GB)
- forms: led [Tense=Past, VerbForm=Fin,Part] /ˈlɛd/ /ˈled/
  1. [A2] to show someone the way by going in front of them
     - example: Follow me and I will lead you back to the main entrance.
     - frames: lead sb to sth; lead sb into sth
     - collocations: lead the way
     - grammar: valency Tr
  2. [B1] to cause a particular result or make a situation happen
     - example: Too much stress at work can lead to serious health problems.
     - frames: lead to sth; lead sb to do sth
  3. [B1] to be in charge of a group, organization or activity
     - example: She has led the research department for nearly ten years.
     - frames: lead sth
     - collocations: lead a team; lead a discussion; lead a campaign; lead the country
     - grammar: valency Tr
  4. [B1] to go in a particular direction or reach a certain place
     - example: This narrow path leads directly down to the rocky beach.
     - frames: lead to sth; lead into sth; lead from sth
     - grammar: valency Intr
  5. [B2] to be in first place during a race or competition
     - example: Our team was leading by two goals before the break.
     - frames: lead by sth; lead sth
     - collocations: lead the race; lead the field
     - grammar: valency Intr, mainly
     - opposites: trail
  6. [B2] to live a particular type of life or have certain experiences
     - example: They lead a quiet life in a small mountain village.
     - frames: lead sth
     - collocations: lead a life; lead a normal life; lead a quiet life; lead a double life
     - grammar: valency Tr
**Lexeme 2: lead**, NOUN
- grammar: countability Count
- said: /ˈliːd/ (en-US), /ˈliːd/ (en-GB)
  1. [B2] the first position in a race, game or competition
     - example: Our runner took the lead on the final lap.
     - collocations: take the lead; in the lead; hold the lead; lose the lead; a narrow lead; a comfortable lead
  2. [B2] a piece of information that helps solve a mystery or find business
     - example: Police are following a promising new lead in the robbery.
     - collocations: follow a lead; follow up a lead; a promising lead; a hot lead; generate leads
  3. [B2] the main acting role in a film, play or performance
     - example: She won the lead in a major drama this spring.
     - collocations: play the lead; the romantic lead; the male lead; the female lead
  4. [B2] a long strap or chain attached to a dog's collar
     - example: Please keep your dog on a lead near the busy road.
     - collocations: on a lead; off the lead
     - regions: en-GB only, en-AU only
  5. [C1] a piece of covered wire connecting electrical equipment to power
     - example: Check whether the power lead is plugged into the wall.
     - collocations: power lead; extension lead; charging lead
     - regions: en-GB mainly
**Lexeme 3: lead**, ADJ
- grammar: position Attr; comparable False
- said: /ˈliːd/ (en-US), /ˈliːd/ (en-GB)
  1. [B2] most important or in first position within a group or event
     - example: The lead singer thanked everyone after the final song.
     - collocations: lead singer; lead role; lead guitar; lead story; lead actor
**Lexeme 4: lead**, NOUN
- said: /ˈlɛd/ (en-US), /ˈled/ (en-GB)
  1. [B2] a soft heavy grey metal formerly used in pipes and paint
     - example: Older buildings sometimes still contain water pipes made of lead.
     - collocations: lead pipe; lead poisoning; lead paint
     - grammar: countability Mass
  2. [B2] the thin dark substance inside a wooden pencil used for writing
     - example: The lead in my pencil snapped while I was drawing.
     - collocations: pencil lead
     - grammar: countability Both
- relations: confusable lead (VERB): sounds like led, the past tense of the verb lead

### 61. tear

**Lexeme 1: tear**, NOUN
- grammar: countability Count
- said: /ˈtɪɹ/ (en-US), /ˈtɪə/ (en-GB)
  1. [A2] a drop of salty liquid that comes from your eye when you cry
     - example: Tears ran down her face as she read the letter.
     - frames: bring tears to sb's eyes
     - collocations: in tears; burst into tears; shed tears; fight back tears; close to tears; tears of joy; be moved to tears
     - grammar: number Plur, mainly
- relations: confusable tear (VERB): spelled the same as the verb tear /teə/, to pull apart
**Lexeme 2: tear**, VERB
- grammar: valency Both; irregular True
- said: /ˈtɛɹ/ (en-US), /ˈteə/ (en-GB)
- forms: tore [Tense=Past, VerbForm=Fin] /ˈtɔːɹ/ /ˈtɔː/; torn [Tense=Past, VerbForm=Part] /ˈtɔːɹn/ /ˈtɔːn/
  1. [B1] to pull paper or cloth apart, or make a hole in it, by force
     - example: Be careful not to tear the pages when you turn them.
     - frames: tear sth; tear sth in half; tear sth on sth; tear sth to pieces; tear sth open
     - collocations: tear a hole; tear a muscle; tear easily
  2. [B2] to remove something from somewhere by pulling it roughly
     - example: The wind tore the roof off the old shed.
     - frames: tear sth off sth; tear sth from sth; tear sth out of sth
     - grammar: valency Tr
  3. [C1] to move somewhere very fast, often in a careless way
     - example: Two boys came tearing down the street on bikes.
     - frames: tear + adv; tear along sth; tear around sth
     - labels: formality informal
     - grammar: valency Intr
  4. [C1] to badly divide a country or group of people through conflict
     - example: The country has been torn apart by years of civil war.
     - frames: be torn by sth; tear sth apart
     - collocations: torn apart
     - labels: figurative True
     - grammar: valency Tr; note usually passive
  5. [C1] to make someone unable to choose between two wishes or loyalties
     - example: I was torn between staying at home and travelling abroad.
     - frames: be torn between sth and sth
     - labels: figurative True
     - grammar: valency Tr; note only in the passive
**Lexeme 3: tear**, NOUN
- grammar: countability Count
- said: /ˈtɛɹ/ (en-US), /ˈteə/ (en-GB)
  1. [B2] a hole or split in something where it has been pulled apart
     - example: There's a small tear in the sleeve of my jacket.
     - frames: tear in sth
     - collocations: wear and tear; a muscle tear
**Lexeme 4: tear**, VERB
- grammar: valency Intr; irregular False
- said: /ˈtɪɹ/ (en-US), /ˈtɪə/ (en-GB)
  1. [C1] of the eyes, to fill with drops of liquid
     - example: My eyes always tear when I cut onions.
     - collocations: eyes tear
