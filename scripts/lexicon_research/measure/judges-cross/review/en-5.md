# English: entries to check (5 of 6)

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

### 42. wind

**Lexeme 1: wind**, NOUN
- grammar: countability Both
- said: /ˈwɪnd/ (en-US), /ˈwɪnd/ (en-GB)
  1. [A2] air that moves quickly across the ground, especially outdoors
     - example: A cold wind was blowing from the north all day.
     - collocations: strong wind; high winds; the wind blows; gust of wind; the wind picks up; the wind drops; against the wind; light wind; cold wind
  2. [C1] air or gas in the stomach or bowels that causes discomfort
     - example: The baby is crying because she has wind.
     - collocations: have wind; break wind
     - regions: en-GB mainly
     - grammar: countability Mass
  3. [C1] the breath you need to run or do hard exercise
     - example: Give me a minute to get my wind back.
     - collocations: get your wind back; second wind
     - grammar: countability Mass
- relations: confusable wind (VERB): the verb wind /waɪnd/, to turn or twist something, is spelled the same
**Lexeme 2: wind**, VERB
- grammar: valency Tr; irregular False
- said: /ˈwɪnd/ (en-US), /ˈwɪnd/ (en-GB)
  1. [C1] to make someone unable to breathe for a short time, usually by a hit
     - example: He was winded by a kick in the stomach.
     - frames: wind sb
     - grammar: note often passive: be winded
  2. [C2] to help a baby let air out of its stomach after feeding
     - example: You should wind the baby after each feed.
     - frames: wind sb
     - regions: en-GB mainly
- relations: derived_from wind (NOUN)
**Lexeme 3: wind**, VERB
- grammar: valency Both; irregular True
- said: /ˈwaɪnd/ (en-US), /ˈwaɪnd/ (en-GB)
- forms: wound [Tense=Past, VerbForm=Fin,Part] /ˈwaʊnd/ /ˈwaʊnd/
  1. [B2] to follow a course with many turns and bends
     - example: A narrow path winds through the forest to the lake.
     - frames: wind through sth; wind along sth; wind up sth; wind down sth
     - collocations: wind its way; river winds; road winds
     - grammar: valency Intr
  2. [B2] to wrap something long around itself or another thing many times
     - example: She wound the wool into a neat ball.
     - frames: wind sth around sth; wind sth round sth; wind sth into sth
     - grammar: valency Tr
  3. [B2] to make a clock or machine work by turning a key or handle
     - example: My grandfather winds his old watch every morning.
     - frames: wind sth
     - collocations: wind a clock; wind a watch
     - grammar: valency Tr
- relations: confusable wound (NOUN): the past form wound /waʊnd/ is spelled like wound /wuːnd/, an injury

### 43. tear

**Lexeme 1: tear**, NOUN
- grammar: countability Count
- said: /ˈtɪɹ/ (en-US), /ˈtɪə/ (en-GB)
  1. [B1] a drop of salty liquid that comes from the eye
     - example: Warm tears rolled down his cheeks as he read the letter.
     - collocations: burst into tears; in tears; shed a tear; fight back tears; close to tears; wipe away tears; tears of joy
- relations: confusable tier (NOUN): sounds the same as tier, one of several levels or rows
**Lexeme 2: tear**, VERB
- grammar: valency Both; irregular True
- said: /ˈtɛɹ/ (en-US), /ˈteə/ (en-GB)
- forms: tore [Tense=Past, VerbForm=Fin] /ˈtɔːɹ/ /ˈtɔː/; torn [Tense=Past, VerbForm=Part] /ˈtɔːɹn/ /ˈtɔːn/
  1. [B1] to damage something by pulling it apart, or to become damaged like this
     - example: Be careful not to tear your jacket on that nail.
     - frames: tear sth; tear sth into sth
     - collocations: tear in half; tear to pieces; tear to shreds; tear a hole
  2. [B2] to pull something away from a place quickly and with force
     - example: She tore a sheet of paper from her notebook.
     - frames: tear sth from sth; tear sth off sth; tear sth out of sth
     - collocations: tear open
     - grammar: valency Tr
  3. [B2] to injure a muscle or similar body part by stretching it too far
     - example: I tore a muscle in my shoulder while lifting weights.
     - frames: tear sth
     - collocations: tear a muscle; tear a ligament; tear a tendon; tear cartilage
     - grammar: valency Tr
  4. [C1] to move or run somewhere very quickly and often carelessly
     - example: The kids tore across the garden to meet us.
     - frames: tear + adv
     - grammar: valency Intr
**Lexeme 3: tear**, NOUN
- grammar: countability Count
- said: /ˈtɛɹ/ (en-US), /ˈteə/ (en-GB)
  1. [B2] a hole or split in cloth, paper or another material
     - example: There is a long tear along the seam of this coat.
     - frames: tear in sth
     - collocations: mend a tear; repair a tear
- relations: derived_from tear (VERB)
**Lexeme 4: tear**, VERB
- grammar: valency Intr; irregular False
- said: /ˈtɪɹ/ (en-US), /ˈtɪə/ (en-GB)
  1. [C1] to fill with or produce drops of salty liquid
     - example: My eyes always tear when I chop raw onions.
     - grammar: note used of eyes
- relations: derived_from tear (NOUN)

### 44. bloody

**Lexeme 1: bloody**, ADJ
- grammar: comparable True
- said: /ˈblʌd.i/ (en-US), /ˈblʌd.i/ (en-GB)
  1. [B2] covered with the red liquid that flows inside the body, or losing it
     - example: He came home from the match with a bloody nose.
     - collocations: a bloody nose; bloody hands
  2. [B2] involving a lot of violence and killing
     - example: The country suffered a long and bloody civil war.
     - collocations: a bloody battle; a bloody war; a bloody conflict; a bloody coup; bloody fighting
     - opposites: bloodless
  3. [B2] used to show anger or to add force to what you say
     - example: I can't get this bloody computer to work again.
     - collocations: bloody hell; bloody fool
     - labels: formality informal, attitude vulgar
     - regions: en-GB mainly, en-IE mainly, en-009 mainly
     - grammar: position Attr; comparable False
- relations: adjective_of blood (NOUN), for sense 1, 2 only
**Lexeme 2: bloody**, ADV
- grammar: comparable False
- said: /ˈblʌd.i/ (en-US), /ˈblʌd.i/ (en-GB)
  1. [B2] used to add force to what you say, often in anger
     - example: It's bloody cold outside, so wear your thick coat.
     - collocations: bloody well; bloody good; bloody awful; bloody marvellous
     - labels: formality informal, attitude vulgar
     - regions: en-GB mainly, en-IE mainly, en-009 mainly
- relations: derived_from bloody (ADJ)
**Lexeme 3: bloody**, VERB
- grammar: valency Tr; irregular False
- said: /ˈblʌd.i/ (en-US), /ˈblʌd.i/ (en-GB)
  1. [C2] to injure someone so that red liquid flows from their body
     - example: A hard punch bloodied his nose in the first round.
     - frames: bloody sth; bloody sb
- relations: derived_from bloody (ADJ)

### 45. used

**Lexeme 1: used**, ADJ
- grammar: position Pred; comparable False
- said: /ˈjuːst/ (en-US), /ˈjuːst/ (en-GB)
  1. [B1] familiar with someone or something through repeated or continued experience
     - example: I'm used to waking up before sunrise now.
     - frames: used to sb/sth; used to doing sth
**Lexeme 2: used**, ADJ
- grammar: position Attr, mainly; comparable False
- said: /ˈjuːzd/ (en-US), /ˈjuːzd/ (en-GB)
  1. [A2] previously owned or already put to its intended purpose
     - example: You can save money by buying a used bike.
     - collocations: gently used; used car; used books; used clothing; used furniture
     - opposites: new
- relations: derived_from use (VERB)

### 46. the

**Lexeme 1: the**, DET
- said: /ˈðiː/ (en-US: when stressed or said alone), /ðə/ (en-US: weak form, usual in running speech before a consonant sound), /ði/ (en-US: weak form, usual in running speech before a vowel sound), /ˈðiː/ (en-GB: when stressed or said alone), /ðə/ (en-GB: weak form, usual in running speech before a consonant sound), /ði/ (en-GB: weak form, usual in running speech before a vowel sound)
  1. [A1] used to show that a listener or reader can tell exactly who or what is meant
     - example: I bought two books, but the shop only charged me for one.
  2. [A2] used to refer to a whole kind of thing
     - example: The blue whale is larger than any other animal.
     - grammar: note used with a singular noun
  3. [A2] used to refer to a familiar service or activity in general
     - example: We often go to the cinema on rainy afternoons.
     - collocations: go to the cinema; listen to the radio; take the bus
  4. [B1] used to refer to people who share a particular quality
     - example: This tax cut will mainly benefit the rich.
     - frames: the + adj
     - collocations: the rich; the poor; the unemployed
     - grammar: note the group normally takes a plural verb
  5. [B1] used to refer to a part of someone’s body when its owner is clear
     - example: A falling branch hit me on the shoulder.
  6. [B2] used to name a unit by which something is measured, sold or paid for
     - example: You can rent a bicycle by the hour.
     - collocations: by the hour; by the kilo; by the dozen
  7. [B2] used to mark someone or something as especially important or desirable
     - example: For live music, this little club is the place to go.
     - grammar: note usually stressed in speech
**Lexeme 2: the**, ADV
- grammar: comparable False
- said: /ˈðiː/ (en-US: when said alone), /ðə/ (en-US: weak form, usual in running speech before a consonant sound), /ði/ (en-US: weak form, usual in running speech before a vowel sound), /ˈðiː/ (en-GB: when said alone), /ðə/ (en-GB: weak form, usual in running speech before a consonant sound), /ði/ (en-GB: weak form, usual in running speech before a vowel sound)
  1. [B1] used to show that two things change together
     - example: The longer we waited, the colder we felt.
     - collocations: the sooner the better; the more the merrier
     - grammar: note used before each of two comparatives
  2. [B2] used to show how much difference something makes
     - example: We enjoyed our meal all the more after that long walk.
     - collocations: all the more; all the better; none the wiser; none the worse
     - grammar: note used before a comparative, often after all or none

### 47. news

**Lexeme 1: news**, NOUN
- grammar: countability Mass; note takes a singular verb
- said: /ˈnuːz/ (en-US), /ˈnjuːz/ (en-US, less_common), /ˈnjuːz/ (en-GB)
  1. [A1] information about recent events or things that were not known before
     - example: Have you heard any news about the missing climbers yet?
     - frames: news about sb/sth; news of sb/sth; news on sb/sth; news that ...
     - collocations: a piece of news; a bit of news; break the news; breaking news; the latest news; in the news
  2. [A1] a regular broadcast on television, radio or the internet that reports recent events
     - example: We always watch the evening news while we eat dinner.
     - collocations: on the news; watch the news; the evening news; the local news; the national news
     - grammar: note usually with the

### 48. left

**Lexeme 1: left**, ADJ
- grammar: comparable False; position Attr
- said: /ˈlɛft/ (en-US), /ˈleft/ (en-GB)
  1. [A1] on the side that is towards the west when you face north
     - example: She writes with her left hand but throws with her right.
     - collocations: left hand; left side; left foot; left arm; left turn; left bank
     - opposites: right
- relations: confusable leave (VERB): left is also the past tense and past participle of leave
**Lexeme 2: left**, ADV
- grammar: comparable False
- said: /ˈlɛft/ (en-US), /ˈleft/ (en-GB)
  1. [A1] on or to the side that is towards the west when you face north
     - example: Turn left at the traffic lights and keep walking.
     - collocations: turn left; bear left; keep left; look left; go left
     - opposites: right
**Lexeme 3: left**, NOUN
- said: /ˈlɛft/ (en-US), /ˈleft/ (en-GB)
  1. [A1] the side or direction that is towards the west when you face north
     - example: My office is the second door on the left.
     - frames: to the left of sb/sth; on the left of sb/sth
     - collocations: on the left; to the left; on your left; from left to right; keep to the left
     - grammar: number Sing; note usually with the or a possessive: the left, my left
     - opposites: right
  2. [B1] a turn or a road towards the side opposite the right
     - example: Take the next left and then go straight on.
     - collocations: take a left; make a left; the first left; the next left
     - grammar: countability Count
     - opposites: right
  3. [B2] political parties and people who want wealth and power shared more equally
     - example: Voters on the left were unhappy with the new law.
     - collocations: the far left; on the left; the hard left
     - grammar: number Sing; note with the; often written the Left; takes a singular or plural verb
     - opposites: right

### 49. lead

**Lexeme 1: lead**, VERB
- grammar: irregular True; valency Both
- said: /ˈliːd/ (en-US), /ˈliːd/ (en-GB)
- forms: led [Tense=Past, VerbForm=Fin,Part] /ˈlɛd/ /ˈled/
  1. [A2] to show someone the way by going in front of them
     - example: Follow me and I will lead you to the exit.
     - frames: lead sb to sth; lead sb into sth
     - collocations: lead the way
     - grammar: valency Tr
  2. [B1] to be in charge of a group of people or an organization
     - example: She has led the research team for ten years.
     - collocations: lead a team; lead a discussion; lead a campaign
     - grammar: valency Tr
  3. [B1] to cause something to happen or make someone do or think something
     - example: Poor sleep can lead to serious mistakes at work.
     - frames: lead to sth; lead sb to do sth
  4. [B1] to go in a particular direction or connect one place to another
     - example: Narrow stone steps lead into a cool dark cellar.
     - frames: lead to sth; lead into sth
     - grammar: valency Intr
  5. [B2] to be in first place in a race, game or competition
     - example: We were leading by two goals at half-time.
     - frames: lead by sth
     - collocations: lead the race; lead the field
     - grammar: valency Intr, mainly
     - opposites: trail
  6. [B2] to have or live a particular kind of life
     - example: My grandparents lead a quiet life near the sea.
     - collocations: lead a quiet life; lead a normal life; lead a busy life; lead a double life
     - grammar: valency Tr
**Lexeme 2: lead**, NOUN
- grammar: countability Count
- said: /ˈliːd/ (en-US), /ˈliːd/ (en-GB)
  1. [B2] the first position in a race, game or competition
     - example: Our runner took the lead in the final lap.
     - collocations: take the lead; in the lead; hold the lead; lose the lead; a narrow lead; a comfortable lead
  2. [B2] an action or example that other people copy or follow
     - example: Other shops soon followed our lead and lowered their prices.
     - collocations: take the lead; give a lead
  3. [B2] the main part in a play or film, or the actor playing it
     - example: Who is playing the lead in the school musical?
     - collocations: play the lead; the female lead; the male lead
  4. [B2] a piece of information that may help solve a crime or problem
     - example: Detectives are checking several promising leads from local witnesses.
     - collocations: follow up a lead; a promising lead
  5. [B2] a long strap or chain fixed to a dog's collar
     - example: Please keep your dog on a lead near the road.
     - collocations: on a lead; off the lead
     - regions: en-GB only, en-AU only
**Lexeme 3: lead**, ADJ
- grammar: position Attr; comparable False
- said: /ˈliːd/ (en-US), /ˈliːd/ (en-GB)
  1. [B1] most important or coming first in a group, performance or race
     - example: Their daughter is the lead singer in a local band.
     - collocations: lead singer; lead guitarist; lead role; lead author; lead story
**Lexeme 4: lead**, NOUN
- grammar: countability Both
- said: /ˈlɛd/ (en-US), /ˈled/ (en-GB)
  1. [B2] a soft heavy grey metal, once used for water pipes
     - example: Old houses sometimes still have pipes made of lead.
     - collocations: lead pipe; lead poisoning; lead paint
     - grammar: countability Mass
  2. [B2] the thin dark stick inside a pencil that makes marks on paper
     - example: Pressing too hard on the paper broke my pencil lead.
     - collocations: pencil lead
- relations: confusable lead (VERB): sounds like led, the past of the verb lead

### 50. biscuit

**Lexeme 1: biscuit**, NOUN
- grammar: countability Count
- said: /ˈbɪs.kɪt/ (en-US), /ˈbɪs.kɪt/ (en-GB)
  1. [A2] a small flat dry cake, usually sweet, baked until it is crisp
     - example: Would you like a cup of tea and a biscuit?
     - collocations: a packet of biscuits; chocolate biscuit; dunk a biscuit; biscuit tin; dog biscuit; cheese and biscuits
     - regions: en-GB mainly, en-AU mainly, en-IN mainly
  2. [B2] a small soft round bread, often eaten warm with butter or gravy
     - example: My grandmother bakes fresh biscuits for breakfast every Sunday.
     - collocations: biscuits and gravy; buttermilk biscuits
     - regions: en-US mainly

### 51. pants

**Lexeme 1: pants**, NOUN
- grammar: number Plur
- said: /ˈpænts/ (en-US), /ˈpænts/ (en-GB)
  1. [A1] a piece of clothing that covers the lower body and each leg separately
     - example: He bought a new pair of dark blue pants for work.
     - collocations: a pair of pants; dress pants; cargo pants; baggy pants; tight pants
     - regions: en-021 mainly, en-009 mainly
  2. [A2] a piece of underwear worn under other clothes on the lower body
     - example: Pack enough clean socks and pants for the whole week.
     - collocations: a pair of pants
     - regions: en-GB mainly
**Lexeme 2: pants**, ADJ
- grammar: position Pred; comparable False
- said: /ˈpænts/ (en-US), /ˈpænts/ (en-GB)
  1. [C1] very bad or of very poor quality
     - example: Honestly, that new show was completely pants from start to finish.
     - labels: formality informal
     - regions: en-GB mainly
