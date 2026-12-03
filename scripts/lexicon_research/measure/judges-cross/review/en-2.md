# English: entries to check (2 of 6)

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

### 11. lead

**Lexeme 1: lead**, VERB
- grammar: irregular True; valency Both
- said: /ˈliːd/ (en-US), /ˈliːd/ (en-GB)
- forms: led [Tense=Past, VerbForm=Fin,Part] /ˈlɛd/ /ˈled/
  1. [B1] to cause something to happen or exist as a result
     - example: Eating too much sugar can lead to serious health problems.
     - frames: lead to sth
     - grammar: valency Intr
  2. [B1] to be in charge of a group of people or an organization
     - example: She has led the research team for ten years.
     - frames: lead sb/sth
     - collocations: lead a team; lead a discussion; lead an expedition; lead an investigation; lead by example
     - grammar: valency Tr
  3. [B1] to show someone the way by going in front of them
     - example: Follow me and I'll lead you to the exit.
     - frames: lead sb to sth; lead sb into sth; lead sb through sth
     - collocations: lead the way
     - grammar: valency Tr
     - opposites: follow
  4. [B1] to be a way of reaching a particular place
     - example: This path leads to a small beach behind the hotel.
     - frames: lead to sth; lead into sth; lead from sth
     - grammar: valency Intr
  5. [B2] to have a particular kind of life
     - example: My grandparents led a quiet life in a small village.
     - collocations: lead a normal life; lead a quiet life; lead a busy life; lead a double life
     - grammar: valency Tr
  6. [B2] to be ahead of others in a race or a competition
     - example: We were leading by two goals at half-time.
     - frames: lead by sth; lead sb by sth
     - collocations: lead the race; lead the field; lead the world
     - grammar: valency Both
     - opposites: trail
  7. [B2] to be the reason why someone does or thinks something
     - example: What led you to choose this career in the first place?
     - frames: lead sb to do sth; lead sb to sth
     - grammar: valency Tr
**Lexeme 2: lead**, NOUN
- grammar: countability Count
- said: /ˈliːd/ (en-US), /ˈliːd/ (en-GB)
  1. [B2] the position ahead of everyone else in a race or competition
     - example: Our runner took the lead in the last lap.
     - collocations: take the lead; in the lead; hold the lead; lose the lead; go into the lead; regain the lead
     - grammar: number Sing; note usually the lead
  2. [B2] the amount or distance by which someone is ahead of others
     - example: They have a lead of three points over their closest rivals.
     - frames: lead over sb; lead of sth
     - collocations: a narrow lead; a comfortable lead; a commanding lead; extend the lead; increase the lead; build a lead
  3. [C1] an example or action for other people to copy
     - example: Other schools are expected to follow our lead on uniforms.
     - frames: follow sb's lead
     - collocations: take the lead; give a lead
     - grammar: number Sing
  4. [C1] a piece of information that may help to solve a crime or problem
     - example: The police are following up several new leads.
     - collocations: follow up a lead; pursue a lead; a promising lead; a new lead
  5. [B2] the main part in a play or film, or the person playing it
     - example: He plays the lead in a new film about the war.
     - collocations: play the lead; the male lead; the female lead; the romantic lead
  6. [B2] a long strap or chain fixed to a dog's collar
     - example: Please keep your dog on a lead near the road.
     - collocations: on a lead; off the lead
     - regions: en-GB only, en-AU only
  7. [C1] a wire that carries electricity to a piece of equipment
     - example: Plug the lead into the back of the speaker first.
     - collocations: an extension lead
     - regions: en-GB mainly
- relations: derived_from lead (VERB)
**Lexeme 3: lead**, ADJ
- grammar: position Attr; comparable False
- said: /ˈliːd/ (en-US), /ˈliːd/ (en-GB)
  1. [B2] first or most important among a group of people or things
     - example: The lead singer forgot the words halfway through the song.
     - collocations: lead singer; lead guitarist; lead role; lead story; lead author; lead vocals
**Lexeme 4: lead**, NOUN
- said: /ˈlɛd/ (en-US), /ˈled/ (en-GB)
  1. [B2] a soft heavy grey metal, once widely used for water pipes
     - example: Old houses sometimes still have pipes made of lead.
     - collocations: lead pipe; lead poisoning; lead paint
     - grammar: countability Mass
  2. [C1] the thin grey or black part inside a pencil that makes marks
     - example: My pencil keeps breaking because the lead is too soft.
     - collocations: pencil lead
     - grammar: countability Both
- relations: confusable lead (VERB): sounds like led, the past of the verb lead

### 12. the

**Lexeme 1: the**, DET
- said: /ˈðiː/ (en-US: strong form, when stressed or alone), /ðə/ (en-US: weak form, usual in running speech before a consonant sound), /ði/ (en-US: weak form, usual in running speech before a vowel sound), /ˈðiː/ (en-GB: strong form, when stressed or alone), /ðə/ (en-GB: weak form, usual in running speech before a consonant sound), /ði/ (en-GB: weak form, usual in running speech before a vowel sound)
  1. [A1] used to refer to a particular person or thing already known or mentioned
     - example: Please close the window before you leave this room.
  2. [A1] used to refer to something when only one of its kind exists
     - example: We watched the sun rise slowly over green hills.
  3. [A2] used to refer to a whole class or type of living thing or object
     - example: The blue whale is larger than any other animal alive.
     - grammar: note used with a singular countable noun
  4. [B1] used to refer to all people who share a particular quality or condition
     - example: This new charity helps the elderly live safely at home.
     - frames: the + adj
     - grammar: note takes a plural verb
  5. [B1] used to show how something is measured, sold or paid for by unit
     - example: Workers at this factory are paid by the hour.
     - collocations: by the hour; by the day; by the kilo; by the dozen
  6. [B2] used to show that someone or something is most famous, important or suitable
     - example: This small cafe is the place to visit for fresh bread.
     - grammar: note always stressed and pronounced /ˈðiː/
**Lexeme 2: the**, ADV
- said: /ˈðiː/ (en-US: strong form, when stressed or alone), /ðə/ (en-US: weak form, usual in running speech before a consonant sound), /ði/ (en-US: weak form, usual in running speech before a vowel sound), /ˈðiː/ (en-GB: strong form, when stressed or alone), /ðə/ (en-GB: weak form, usual in running speech before a consonant sound), /ði/ (en-GB: weak form, usual in running speech before a vowel sound)
  1. [B1] used to show that one change causes or depends on another change
     - example: The earlier we leave tomorrow, the less traffic we will face.
     - frames: the + adj; the + adv
     - collocations: the more the merrier; the sooner the better
     - grammar: note used in pairs before comparative adjectives or adverbs
  2. [C1] used to show by how much or for what reason something is more
     - example: She rested for two days and felt all the better for it.
     - frames: the + adj; the + adv
     - collocations: all the better; all the more; none the wiser; none the worse
     - grammar: note used before a comparative adjective or adverb, often after all or none

### 13. left

**Lexeme 1: left**, ADJ
- grammar: comparable False
- said: /ˈlɛft/ (en-US), /ˈleft/ (en-GB)
  1. [A1] on or towards the side that is west when you are facing north
     - example: I write with my left hand, though I throw with my right.
     - collocations: left hand; left side; left turn; left lane
     - grammar: position Attr
     - opposites: right
  2. [A2] remaining after the rest has gone, been used or been dealt with
     - example: Do we have enough milk left for breakfast tomorrow morning?
     - frames: have sth left; left of sth
     - collocations: nothing left; none left; time left; no choice left
     - grammar: note never before a noun
- relations: derived_from leave (VERB), for sense 2 only
**Lexeme 2: left**, NOUN
- grammar: countability Count
- said: /ˈlɛft/ (en-US), /ˈleft/ (en-GB)
  1. [A1] the side or direction that is west when you are facing north
     - example: You will see the museum on your left just past the bridge.
     - frames: to the left of sb/sth; on sb's left
     - collocations: on the left; to the left; from the left; keep to the left
     - grammar: number Sing; note used with the or a possessive
     - opposites: right
  2. [B2] people and political groups that support greater social equality and fairer sharing of wealth
     - example: Voters on the left demanded higher taxes on large companies and banks.
     - collocations: on the left; the political left; the far left; shift to the left
     - grammar: number Sing; note used with the, sometimes capitalized
     - opposites: right
  3. [B1] a turn towards the side that is west when you are facing north
     - example: She missed the sign and took a sharp left into a narrow lane.
     - collocations: take a left; make a left
     - opposites: right
**Lexeme 3: left**, ADV
- said: /ˈlɛft/ (en-US), /ˈleft/ (en-GB)
  1. [A1] to or towards the side that is west when you are facing north
     - example: Walk to the end of the street and turn left at the corner.
     - collocations: turn left; go left; look left; keep left; bear left
     - opposites: right

### 14. biscuit

**Lexeme 1: biscuit**, NOUN
- grammar: countability Count
- said: /ˈbɪs.kɪt/ (en-US), /ˈbɪs.kət/ (en-US), /ˈbɪs.kɪt/ (en-GB)
  1. [A2] a small, flat baked snack that is usually crisp and sweet
     - example: I dunked a chocolate biscuit in my tea.
     - collocations: a packet of biscuits; dunk a biscuit; a tin of biscuits; chocolate biscuit; digestive biscuit
     - regions: en-GB mainly, en-IE mainly, en-009 mainly, en-142 mainly, en-002 mainly
  2. [B1] a small, soft bread usually made with baking powder
     - example: I split a warm biscuit and spread butter on it.
     - collocations: biscuits and gravy; buttermilk biscuit; flaky biscuit; biscuit dough
     - regions: en-021 mainly

### 15. bloody

**Lexeme 1: bloody**, ADJ
- grammar: comparable True
- said: /ˈblʌd.i/ (en-US), /ˈblʌd.i/ (en-GB)
  1. [B1] covered in or marked with the red liquid that flows inside the body
     - example: I got a bloody nose when the ball hit my face.
     - collocations: bloody nose; bloody hands; bloody wound; bloody clothes
  2. [B2] involving a lot of violence and serious injury or killing
     - example: Peace talks finally ended ten years of bloody civil war.
     - collocations: bloody battle; bloody war; bloody civil war; bloody conflict; bloody attack
     - opposites: bloodless
  3. [B2] used to emphasize anger, annoyance or other strong feeling
     - example: Where have I put my bloody keys this time?
     - collocations: bloody idiot; bloody fool; bloody mess; bloody lie
     - labels: formality informal
     - regions: en-GB mainly, en-IE mainly, en-009 mainly
     - grammar: position Attr; comparable False
- relations: derived_from blood (NOUN)
**Lexeme 2: bloody**, ADV
- said: /ˈblʌd.i/ (en-US), /ˈblʌd.i/ (en-GB)
  1. [B2] used to add strong emphasis, especially out of anger or annoyance
     - example: Put a coat on, because it is bloody cold outside.
     - collocations: bloody well; not bloody likely; bloody awful; bloody brilliant; bloody freezing
     - labels: formality informal
     - regions: en-GB mainly, en-IE mainly, en-009 mainly
- relations: derived_from bloody (ADJ)
**Lexeme 3: bloody**, VERB
- grammar: valency Tr; irregular False
- said: /ˈblʌd.i/ (en-US), /ˈblʌd.i/ (en-GB)
  1. [C1] to cover or mark someone or something with red liquid from the body
     - example: She fell on the rough stones and bloodied both knees.
     - frames: bloody sb/sth
- relations: derived_from bloody (ADJ)

### 16. news

**Lexeme 1: news**, NOUN
- grammar: countability Mass; note takes a singular verb; one item is a piece of news, never a news
- said: /ˈnuːz/ (en-US), /ˈnjuːz/ (en-US, less_common), /ˈnjuːz/ (en-GB)
  1. [A2] information about something that has happened recently
     - example: We are still waiting for news of the missing climbers.
     - frames: news of sth; news about sth; news that ...; news from sb/sth
     - collocations: a piece of news; break the news; good news; bad news; hear the news; the latest news; spread the news; news travels fast
  2. [A2] reports of recent events in newspapers or on television, radio or the internet
     - example: She reads the local news online every morning before work.
     - collocations: in the news; make the news; breaking news; front-page news; local news; national news; news story; news report; news item
  3. [A2] a regular television or radio programme that reports recent events
     - example: I saw the fire on the news last night.
     - collocations: on the news; watch the news; listen to the news; the evening news
     - grammar: note always with the: the news

### 17. pants

**Lexeme 1: pants**, NOUN
- grammar: number Plur
- said: /ˈpænts/ (en-US), /ˈpænts/ (en-GB)
  1. [A1] an outer garment covering each leg separately from the waist, usually to the ankles
     - example: These pants fit around the waist but need shorter legs.
     - collocations: a pair of pants; dress pants; cargo pants; wide-leg pants
     - regions: en-021 mainly, en-009 mainly
  2. [A2] a piece of underwear that covers the area between the waist and upper thighs
     - example: I packed a clean pair of pants for each day.
     - collocations: a pair of pants; clean pants
     - regions: en-GB mainly
  3. [C1] something that you think is very bad or worthless
     - example: The first film was brilliant, but the sequel was absolute pants.
     - collocations: absolute pants; a load of pants
     - labels: formality slang
     - regions: en-GB mainly
- relations: derived_from pantaloons (NOUN)
**Lexeme 2: pants**, ADJ
- said: /ˈpænts/ (en-US), /ˈpænts/ (en-GB)
  1. [C1] very poor in quality or lacking skill at something
     - example: I'm pants at drawing, so you can sketch the map.
     - frames: pants at sth; pants at doing sth
     - labels: formality slang
     - regions: en-GB mainly
- relations: derived_from pants (NOUN)
**Lexeme 3: pants**, VERB
- grammar: valency Tr; irregular False
- said: /ˈpænts/ (en-US), /ˈpænts/ (en-GB)
- forms: pantsed [Tense=Past, VerbForm=Fin,Part] /ˈpæntst/ /ˈpæntst/
  1. [C1] to pull someone's trousers down suddenly to embarrass them
     - example: Someone tried to pants me in the locker room.
     - frames: pants sb
     - labels: formality slang
     - regions: en-021 mainly
- relations: derived_from pants (NOUN)
**Lexeme 4: pants**, INTJ
- said: /ˈpænts/ (en-US), /ˈpænts/ (en-GB)
  1. [C1] used to show that you feel annoyed or disappointed
     - example: Pants, I've left my keys at work again!
     - labels: formality slang
     - regions: en-GB mainly

### 18. used

**Lexeme 1: used**, ADJ
- grammar: comparable False; position Attr, mainly
- said: /ˈjuːzd/ (en-US), /ˈjuːzd/ (en-GB)
  1. [B1] owned by someone else before, and not new when bought
     - example: We're looking for a cheap used car for our son.
     - collocations: used car; used cars; used clothes; used books
     - opposites: new
  2. [B2] already put to use once, and so dirty or not fit to use again
     - example: Please throw used tissues in the bin straight away.
     - collocations: used needles; used tissues; used batteries; used tea bags
     - opposites: unused
- relations: derived_from use (VERB)
**Lexeme 2: used**, ADJ
- grammar: position Pred
- said: /ˈjuːst/ (en-US), /ˈjuːst/ (en-GB)
  1. [B1] familiar with something because you have done or met it often
     - example: I'm not used to getting up so early in the morning.
     - frames: used to sth; used to doing sth; get used to sth; get used to doing sth
     - collocations: get used to it; become used to; be used to
     - opposites: unused
- relations: confusable used to (AUX): used to do sth speaks of past habits; be used to doing sth means be familiar with it

### 19. tear

**Lexeme 1: tear**, NOUN
- grammar: countability Count
- said: /ˈtɪɹ/ (en-US), /ˈtɪə/ (en-GB)
- forms: tears [Number=Plur] /ˈtɪɹz/ /ˈtɪəz/
  1. [B1] a drop of the salty liquid that comes from the eye
     - example: A tear rolled down her cheek as she read the letter.
     - collocations: shed a tear; hold back tears; blink back tears; wipe away tears; tears of joy
  2. [B1] crying because of pain or strong emotion
     - example: He burst into tears when he saw his sister again.
     - collocations: burst into tears; in tears; close to tears; on the verge of tears; moved to tears; reduced to tears
     - grammar: number Plur
**Lexeme 2: tear**, VERB
- grammar: valency Both; irregular True
- said: /ˈtɛɹ/ (en-US), /ˈteə/ (en-GB)
- forms: tore [Tense=Past, VerbForm=Fin] /ˈtɔːɹ/ /ˈtɔː/; torn [Tense=Past, VerbForm=Part] /ˈtɔːɹn/ /ˈtɔːn/
  1. [B1] to split or make something split by pulling it or catching it on something
     - example: I tore my sleeve on a nail in the fence.
     - frames: tear sth; tear sth on sth; tear sth in half; tear sth into pieces
     - collocations: tear easily; tear a hole; tear open an envelope
  2. [B2] to remove something from where it is by pulling it with force
     - example: She tore a page from her notebook and handed it to me.
     - frames: tear sth from sth; tear sth out of sth; tear sth from sb
     - grammar: valency Tr
  3. [B2] to suffer or cause a split in a muscle or similar body part
     - example: I tore a muscle in my leg during the race.
     - collocations: tear a muscle; tear a ligament; tear a tendon
  4. [B2] to move somewhere very fast, often with little care
     - example: The children tore down the stairs when the doorbell rang.
     - frames: tear down sth; tear through sth; tear across sth
     - labels: formality informal
     - grammar: valency Intr; note usually followed by a word or phrase giving the direction
**Lexeme 3: tear**, NOUN
- grammar: countability Count
- said: /ˈtɛɹ/ (en-US), /ˈteə/ (en-GB)
- forms: tears [Number=Plur] /ˈtɛɹz/ /ˈteəz/
  1. [B2] a hole or split where material or body tissue has come apart
     - example: Can you mend the tear in my coat sleeve?
     - frames: tear in sth
     - collocations: mend a tear; a muscle tear; a ligament tear
- relations: derived_from tear (VERB)
**Lexeme 4: tear**, VERB
- grammar: valency Intr; irregular False
- said: /ˈtɪɹ/ (en-US), /ˈtɪə/ (en-GB)
- forms: teared [Tense=Past, VerbForm=Fin,Part] /ˈtɪɹd/ /ˈtɪəd/
  1. [C1] to produce drops of liquid from the eyes
     - example: The smoke from the fire made my eyes tear.
     - grammar: note the subject is usually a person's eyes
- relations: derived_from tear (NOUN)

### 20. wind

**Lexeme 1: wind**, NOUN
- said: /ˈwɪnd/ (en-US), /ˈwɪnd/ (en-GB)
  1. [A1] air moving naturally from one place to another outdoors
     - example: A sudden gust of wind blew my hat into the road.
     - collocations: a gust of wind; the wind picks up; the wind dies down; a strong wind; a light wind; a biting wind; shelter from the wind
     - grammar: countability Both
  2. [B2] gas in the stomach or bowels that can cause discomfort
     - example: Eating too quickly can give you wind.
     - collocations: break wind; pass wind; trapped wind
     - regions: en-GB mainly, en-AU mainly
     - grammar: countability Mass
  3. [B2] the breath you need to keep going during physical effort
     - example: I stopped at the top to get my wind back.
     - collocations: get your wind back
     - grammar: countability Mass
  4. [C1] forces or trends that influence how a situation develops
     - example: The political winds shifted after months of rising food prices.
     - collocations: the winds of change; political winds
     - labels: figurative True
     - grammar: countability Count; note often used in the plural
  5. [C1] instruments played by blowing, or the musicians who play them
     - example: The winds come in just after the strings fall silent.
     - collocations: the wind section
     - labels: domain music
     - grammar: note often used in the plural
**Lexeme 2: wind**, VERB
- grammar: valency Both; irregular True
- said: /ˈwaɪnd/ (en-US), /ˈwaɪnd/ (en-GB)
- forms: wound [Tense=Past, VerbForm=Fin,Part] /ˈwaʊnd/ /ˈwaʊnd/
  1. [B2] to wrap something around another thing or gather it into a ball or coil
     - example: Wind the loose end of the string around your fingers.
     - frames: wind sth around sth; wind sth round sth; wind sth into sth; wind sth onto sth
     - collocations: wind wool into a ball; wind thread onto a spool
     - grammar: valency Tr
     - opposites: unwind
  2. [B2] to go along a route with a series of bends or curves
     - example: From here, the road winds through fields and small villages.
     - frames: wind through sth; wind around sth; wind along sth
     - grammar: valency Intr
  3. [B2] to make a device ready to work by turning a key or knob
     - example: I wind the old clock every Sunday before breakfast.
     - collocations: wind a clock; wind a watch; wind a music box
     - grammar: valency Tr
  4. [B2] to move tape or film in a machine by turning a spool
     - example: Could you wind the tape back to the beginning?
     - frames: wind sth + adv
     - collocations: wind the tape back; wind the film forward
     - grammar: valency Tr
**Lexeme 3: wind**, VERB
- grammar: valency Tr; irregular False
- said: /ˈwɪnd/ (en-US), /ˈwɪnd/ (en-GB)
  1. [C1] to make someone lose their breath for a short time
     - example: That steep climb always winds me before I reach the top.
     - frames: wind sb
  2. [C1] to help a baby bring up air it has swallowed
     - example: I usually wind the baby halfway through a feed.
     - collocations: wind a baby
     - regions: en-GB mainly
- relations: derived_from wind (NOUN)
**Lexeme 4: wind**, NOUN
- grammar: countability Count
- said: /ˈwaɪnd/ (en-US), /ˈwaɪnd/ (en-GB)
  1. [C2] a single turn made by twisting something around a fixed point
     - example: Give the handle one more wind to tighten the rope.
- relations: derived_from wind (VERB)
