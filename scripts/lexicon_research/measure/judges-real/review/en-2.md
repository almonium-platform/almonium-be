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

### 11. corporate

**Lexeme 1: corporate**, ADJ
- grammar: comparable False; position Attr
- said: /ˈkɔːɹ.pɚ.ət/ (en-US), /ˈkɔːɹ.pɹət/ (en-US), /ˈkɔː.pə.ɹət/ (en-GB), /ˈkɔː.pɹət/ (en-GB)
  1. [B2] belonging to or connected with a large company or business
     - example: Our corporate headquarters are moving to a bigger city next year.
     - collocations: corporate headquarters; corporate culture; corporate tax; corporate identity; corporate hospitality; corporate sponsor; corporate world; corporate lawyer
  2. [C1] shared by or done by all the members of a group together
     - example: The board accepted corporate responsibility for the mistakes.
     - collocations: corporate responsibility; corporate worship
     - labels: formality formal

### 12. neck

**Lexeme 1: neck**, NOUN
- grammar: countability Count
- said: /ˈnɛk/ (en-US), /ˈnek/ (en-GB)
  1. [A2] the part of the body that joins the head to the shoulders
     - example: She wore a thin gold chain around her neck.
     - collocations: stiff neck; break your neck; risk your neck; neck injury; long neck; around your neck; the back of the neck
  2. [B1] the part of a piece of clothing that goes around the throat
     - example: I prefer jumpers with a round neck to ones with a V-neck.
     - collocations: round neck; high neck; V-neck; polo neck
  3. [B2] a long narrow part near the top of a bottle or other container
     - example: Hold the bottle by the neck when you pour.
     - collocations: the neck of a bottle
  4. [C1] the long narrow part of a guitar or violin where the strings run
     - example: His fingers moved quickly up and down the neck of the guitar.
     - labels: domain music
**Lexeme 2: neck**, VERB
- grammar: irregular False
- said: /ˈnɛk/ (en-US), /ˈnek/ (en-GB)
  1. [C2] to kiss and hold each other in a loving or sexual way
     - example: A young couple were necking on the bench by the river.
     - labels: formality informal, time dated
     - grammar: valency Intr
  2. [C2] to drink something quickly, especially alcohol
     - example: He necked his pint and ran for the last train.
     - frames: neck sth
     - labels: formality slang
     - regions: en-GB mainly
     - grammar: valency Tr

### 13. tank

**Lexeme 1: tank**, NOUN
- grammar: countability Count
- said: /ˈtæŋk/ (en-US), /ˈtæŋk/ (en-GB)
  1. [B1] a large container for holding liquid or gas
     - example: Remember to fill the tank before the long drive tomorrow.
     - collocations: fill the tank; a full tank; fuel tank; petrol tank; gas tank; water tank; fish tank; septic tank; oxygen tank
  2. [B1] a heavy military vehicle with a large gun that moves on metal tracks
     - example: Army tanks rolled slowly through the empty streets.
     - collocations: army tanks; tank commander; tank regiment; drive a tank
**Lexeme 2: tank**, VERB
- grammar: valency Intr, mainly; irregular False
- said: /ˈtæŋk/ (en-US), /ˈtæŋk/ (en-GB)
  1. [C1] to fail completely or fall suddenly and sharply in value
     - example: Share prices tanked after the company announced huge losses.
     - collocations: the economy tanked; the market tanked; the film tanked
     - labels: formality informal

### 14. downtown

**Lexeme 1: downtown**, ADV
- said: /ˌdaʊn.ˈtaʊn/ (en-US), /ˌdaʊn.ˈtaʊn/ (en-GB)
- parts: down (down) + town (town)
  1. [B1] to or in the central part of a city, where the shops and offices are
     - example: Let's take the bus downtown and see a movie.
     - collocations: go downtown; head downtown; live downtown; work downtown
     - regions: en-021 mainly
     - opposites: uptown
**Lexeme 2: downtown**, ADJ
- grammar: position Attr; comparable False
- said: /ˌdaʊn.ˈtaʊn/ (en-US), /ˈdaʊn.taʊn/ (en-US), /ˌdaʊn.ˈtaʊn/ (en-GB), /ˈdaʊn.taʊn/ (en-GB)
- parts: down (down) + town (town)
  1. [B1] in or belonging to the central part of a city
     - example: They stayed at a small hotel in the downtown area.
     - collocations: downtown area; downtown office; downtown core
     - regions: en-021 mainly
     - opposites: uptown
**Lexeme 3: downtown**, NOUN
- grammar: countability Count; note usually singular, often with the
- said: /ˈdaʊn.taʊn/ (en-US), /ˌdaʊn.ˈtaʊn/ (en-US), /ˈdaʊn.taʊn/ (en-GB), /ˌdaʊn.ˈtaʊn/ (en-GB)
- parts: down (down) + town (town)
  1. [B2] the central part of a city, where most shops and offices are
     - example: The old downtown has been full of new cafés lately.
     - collocations: revitalize the downtown; the heart of downtown
     - regions: en-021 mainly

### 15. recover

**Lexeme 1: recover**, VERB
- grammar: valency Both; irregular False
- said: /ɹɪ.ˈkʌv.ɚ/ (en-US), /ɹɪ.ˈkʌv.ə/ (en-GB)
  1. [B1] to become healthy again after an illness, injury or shock
     - example: It took him months to recover from the accident.
     - frames: recover from sth
     - collocations: fully recover; recover completely; recover quickly; slowly recover
     - grammar: valency Intr
  2. [B2] to return to a normal or strong state after a difficult period
     - example: The economy is expected to recover slowly next year.
     - frames: recover from sth
     - collocations: the economy recovers; prices recover; markets recover; recover strongly
     - grammar: valency Intr
  3. [B2] to get back something that was lost, stolen or taken away
     - example: Police have recovered most of the stolen jewellery.
     - frames: recover sth; recover sth from sb/sth
     - collocations: recover a body; recover stolen goods; recover data; recover lost files
     - grammar: valency Tr
  4. [C1] to get back the use of your senses or control of your feelings or body
     - example: She quickly recovered her balance and kept walking.
     - frames: recover sth
     - collocations: recover consciousness; recover your balance; recover your composure; recover your strength
     - grammar: valency Tr
     - opposites: lose
  5. [C1] to get back money that you have spent, lent or are owed
     - example: The company hopes to recover its costs within two years.
     - frames: recover sth
     - collocations: recover costs; recover a debt; recover losses; recover damages
     - grammar: valency Tr

### 16. creation

**Lexeme 1: creation**, NOUN
- grammar: countability Both
- said: /kɹi.ˈeɪ.ʃən/ (en-US), /kɹi.ˈeɪ.ʃən/ (en-GB)
  1. [B2] the process of making something new or causing it to exist
     - example: The new factory will lead to the creation of hundreds of jobs.
     - frames: creation of sth
     - collocations: job creation; wealth creation; since its creation
     - grammar: countability Mass
  2. [B2] something new that someone has made using skill or imagination
     - example: The chef proudly served us his latest creation.
     - collocations: latest creation; own creation
     - grammar: countability Count
  3. [C1] the making of the world and everything in it by God
     - example: The story of the Creation is told at the start of the Bible.
     - labels: domain religion
     - grammar: countability Mass; note usually the Creation
  4. [C2] the whole world and all the living things in it
     - example: She felt like the happiest woman in all creation.
     - collocations: all creation
     - labels: style literary
     - grammar: countability Mass
- relations: verbal_noun_of create (VERB)

### 17. retail

**Lexeme 1: retail**, NOUN
- grammar: countability Mass
- said: /ˈɹiː.teɪl/ (en-US), /ˈɹiː.teɪl/ (en-GB)
  1. [B2] the business of selling goods to the public, usually in shops
     - example: She has worked in retail since she left school.
     - collocations: work in retail; jobs in retail; online retail
     - opposites: wholesale
**Lexeme 2: retail**, ADJ
- grammar: position Attr; comparable False
- said: /ˈɹiː.teɪl/ (en-US), /ˈɹiː.teɪl/ (en-GB)
  1. [B2] connected with selling goods to the public, usually in shops
     - example: Retail prices have risen sharply over the past year.
     - collocations: retail price; retail sales; retail outlet; retail chain; retail sector; retail park; retail therapy; retail store
     - opposites: wholesale
**Lexeme 3: retail**, ADV
- said: /ˈɹiː.teɪl/ (en-US), /ˈɹiː.teɪl/ (en-GB)
  1. [C1] from a shop, at the ordinary price that the public pays
     - example: Buying the parts retail would cost us twice as much.
     - collocations: buy retail; sell retail
     - opposites: wholesale
**Lexeme 4: retail**, VERB
- grammar: valency Both; irregular False
- said: /ˈɹiː.teɪl/ (en-US), /ˈɹiː.teɪl/ (en-GB)
  1. [C1] to be sold to the public at a particular price
     - example: The new phone will retail at around five hundred dollars.
     - frames: retail at sth; retail for sth
     - grammar: valency Intr
  2. [C1] to sell goods to the public, usually in shops
     - example: The company designs and retails its own range of clothing.
     - frames: retail sth
     - grammar: valency Tr
**Lexeme 5: retail**, VERB
- grammar: valency Tr; irregular False
- said: /ɹɪ.ˈteɪl/ (en-US), /ɹɪ.ˈteɪl/ (en-GB)
  1. [C2] to tell other people the details of a story or piece of news
     - example: He loved to retail gossip about his neighbours to anyone who listened.
     - frames: retail sth; retail sth to sb
     - labels: formality formal, rare True

### 18. clinical

**Lexeme 1: clinical**, ADJ
- said: /ˈklɪn.ɪ.kəl/ (en-US), /ˈklɪn.ɪ.kəl/ (en-GB)
  1. [B2] involving the direct examination and treatment of patients, not theory or laboratory work
     - example: The new drug is now being tested in clinical trials.
     - collocations: clinical trial; clinical research; clinical practice; clinical psychologist; clinical depression; clinical diagnosis; clinical evidence; clinical experience
     - grammar: position Attr; comparable False
  2. [C1] calm and showing no feelings, in a way that may seem cold
     - example: He described the accident with clinical detachment, as if reading a report.
     - collocations: clinical detachment; clinical efficiency; cold and clinical
     - grammar: comparable True
  3. [C1] very plain and clean, with nothing to make a place feel warm or welcoming
     - example: The white walls make the kitchen look rather clinical.
     - collocations: look clinical; feel clinical
     - labels: attitude disapproving
     - grammar: comparable True
  4. [C1] very skilful and exact, especially in scoring when given a chance
     - example: Their striker was clinical in front of goal all season.
     - collocations: clinical finish; clinical finishing; clinical in front of goal
     - labels: domain sport
     - regions: en-GB mainly
     - grammar: comparable True
- relations: derived_from clinic (NOUN)

### 19. extend

**Lexeme 1: extend**, VERB
- grammar: valency Both; irregular False
- said: /ɪk.ˈstɛnd/ (en-US), /ɪk.ˈstend/ (en-GB)
  1. [B1] to make something last longer than was first planned
     - example: They have agreed to extend the deadline by two weeks.
     - frames: extend sth; extend sth by sth
     - collocations: extend a deadline; extend a visa; extend a contract; extend a stay; extend the season
     - grammar: valency Tr
  2. [B2] to make something bigger or longer in size or area
     - example: We're hoping to extend the kitchen into the garden.
     - frames: extend sth
     - collocations: extend the house; extend a road; extend a railway line
     - grammar: valency Tr
  3. [B2] to continue over a distance, an area or a period of time
     - example: The forest extends for miles along the coast.
     - frames: extend to sth; extend from sth to sth; extend beyond sth; extend over sth
     - collocations: extend for miles; extend far beyond
     - grammar: valency Intr
  4. [B2] to stretch out a part of your body
     - example: Slowly extend your arms above your head and breathe in.
     - frames: extend sth
     - collocations: extend a hand; extend your arm; fully extend
     - grammar: valency Tr
  5. [C1] to make something include or affect more people, things or places
     - example: The new rules will be extended to part-time workers too.
     - frames: extend sth to sb/sth
     - collocations: extend coverage; extend influence; extend rights
     - grammar: valency Tr
  6. [C1] to offer or give something such as help, thanks or a welcome
     - example: I'd like to extend a warm welcome to all our guests.
     - frames: extend sth to sb
     - collocations: extend an invitation; extend a welcome; extend thanks; extend sympathy; extend credit
     - labels: formality formal
     - grammar: valency Tr

### 20. caroline

**Lexeme 1: Caroline**, PROPN
- said: /ˈkæɹ.ə.laɪn/ (en-US), /ˈkɛɹ.ə.laɪn/ (en-US), /ˈkæɹ.ə.laɪn/ (en-GB)
  1. [A1] a name given to girls and women
     - example: My sister has decided to call her new baby Caroline.
**Lexeme 2: Caroline**, ADJ
- grammar: comparable False; position Attr
- said: /ˈkæɹ.ə.laɪn/ (en-US), /ˈkæɹ.ə.laɪn/ (en-GB)
  1. [C2] from the time when Charles I or Charles II ruled England
     - example: The museum has a fine collection of Caroline silver and furniture.
     - collocations: Caroline period; Caroline drama; Caroline era
     - labels: domain history, rare True
