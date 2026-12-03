# German: entries to check (3 of 4)

These are entries of a learner's dictionary of German, written by a model. Do not correct them and do
not rank them. For each entry say which of the faults below it has, if any. Most entries of a good
dictionary have none: report a fault only when you could show it from a dictionary of German.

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
  sense, or an example is not natural German.
- **collocation**: a collocation that is not said that way in German; or one that does not belong
  among the ten a learner is shown for the sense, because anyone would build it from the meanings
  or because it is rare; or a list that lacks the commonest partner of the sense while it has
  rarer ones. Quote the collocation in "what". A frame with the wrong preposition or case is a
  fact, not this.

Do not report: the order of senses, a CEFR level off by one step, how syllables are divided, a
definition you would have worded differently when the given one is true, or anything about style.

These are this dictionary's own definitions, not faults:

- valency Refl stands for every use with a reflexive pronoun, whatever a grammar of German calls it
  (reflexive, reciprocal, pronominal); Tr means the verb takes a direct object, so a verb whose
  object needs a preposition or the dative is Intr.
- a grammar value (countability, valency, position, number) says how the word is ordinarily used, as
  a learner's dictionary of German prints it: "Mass" is "uncountable" in that sense, although kinds
  of the thing can be counted. Followed by "mainly", the other use is common too. Report a value
  only when a learner's dictionary would not print it for this word or sense.
- position Attr means the adjective is used joined to a noun and not after a verb such as "be",
  wherever German puts it (before the noun in English, mostly after it in French); Pred means only
  after such a verb. Neither says on which side of the noun the adjective stands.
- a lexeme is one word with one way of saying and inflecting it. Two homonyms that are said and
  inflected alike are senses of one lexeme here, although dictionaries of German number them apart.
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

### 21. Respekt

**Lexeme 1: Respekt**, NOUN
- grammar: gender Masc; number Sing; countability Count
- said: /ʁe.ˈspɛkt/ (de-DE), /ʁɛs.ˈpɛkt/ (de-DE, less_common)
- forms: Respekts [Case=Gen, Number=Sing] /ʁe.ˈspɛkts/; Respektes [Case=Gen, Number=Sing] /ʁe.ˈspɛk.təs/
  1. [B1] Achtung und Anerkennung, die man einer Person oder Sache entgegenbringt
     - example: Ich habe großen Respekt vor Menschen, die ehrenamtlich arbeiten.
     - frames: Respekt vor + Dat; Respekt gegenüber + Dat
     - collocations: Respekt zollen; Respekt verdienen; Respekt zeigen; bei allem Respekt; gegenseitiger Respekt; mit Respekt behandeln; großen Respekt haben
  2. [B2] Scheu vor jemandem oder etwas wegen Macht, Stärke oder Gefahr
     - example: Vor dem Meer sollte man beim Schwimmen immer Respekt haben.
     - frames: Respekt vor + Dat
     - collocations: sich Respekt verschaffen; Respekt einflößen; gehörigen Respekt haben

### 22. Nachricht

**Lexeme 1: Nachricht**, NOUN
- grammar: gender Fem; plural_class -en; countability Count
- said: /ˈnaːx.ʁɪçt/ (de-DE)
- forms: Nachricht [Case=Gen, Number=Sing] /ˈnaːx.ʁɪçt/; Nachrichten [Case=Nom, Number=Plur] /ˈnaːx.ʁɪç.tən/
  1. [A1] Mitteilung, die jemandem Informationen über eine Person oder Sache gibt
     - example: Ich habe dir gestern eine Nachricht über den Termin geschickt.
     - frames: Nachricht von + Dat; Nachricht über + Akk
     - collocations: eine Nachricht schicken
  2. [A2] Sendung mit Berichten über die wichtigsten aktuellen Ereignisse
     - example: Um acht Uhr sehen wir fast immer die Nachrichten.
     - grammar: number Plur

### 23. verpflichtet

**Lexeme 1: verpflichtet**, ADJ
- grammar: position Pred; comparable False
- said: /fɛɐ.ˈpflɪç.tət/ (de-DE)
  1. [C1] jemandem für erhaltene Hilfe dankbar und ihm deshalb etwas schuldig
     - example: Nach all der Hilfe fühle ich mich meinen Nachbarn sehr verpflichtet.
     - frames: jmdm. verpflichtet sein; sich jmdm. verpflichtet fühlen
     - collocations: zu Dank verpflichtet sein
     - labels: style elevated
  2. [C1] sich in seinem Handeln fest nach einer Idee oder Tradition richtend
     - example: Unsere Zeitung ist seit ihrer Gründung der Wahrheit verpflichtet.
     - frames: sich einer Sache verpflichtet fühlen
     - collocations: der Tradition verpflichtet; einer Sache verpflichtet sein
- relations: derived_from verpflichten (VERB)

### 24. heiligen

**Lexeme 1: heiligen**, VERB
- grammar: conjugation weak; auxiliary be; valency Tr; irregular False
- said: /ˈhaɪ.lɪ.ɡən/ (de-DE)
- forms: heiligte [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈhaɪ.lɪç.tə/; geheiligt [Tense=Past, VerbForm=Part] /ɡə.ˈhaɪ.lɪçt/
  1. [C1] Gott weihen oder religiös verehren und mit großer Ehrfurcht achten
     - example: Viele gläubige Familien heiligen den Sonntag als Tag der Ruhe.
     - collocations: den Sonntag heiligen; den Feiertag heiligen; geheiligt werde dein Name
     - labels: domain religion, style elevated
  2. [C2] als berechtigt oder moralisch erlaubt erscheinen lassen
     - example: Für ihn heiligt ein gutes Ziel leider fast jedes Mittel.
     - collocations: der Zweck heiligt die Mittel
     - labels: style elevated
- relations: derived_from heilig (ADJ)

### 25. rechten

**Lexeme 1: rechten**, VERB
- grammar: conjugation weak; auxiliary have; valency Intr; irregular False
- said: /ˈʁɛç.tən/ (de-DE)
- forms: rechtete [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈʁɛç.tə.tə/; gerechtet [Tense=Past, VerbForm=Part] /ɡə.ˈʁɛç.tət/
  1. [C2] sich mit jemandem streiten, um zu bekommen, was einem zusteht
     - example: Ich möchte nicht länger mit dir über diese alte Sache rechten.
     - frames: mit jmdm. rechten; rechten über + Akk
     - collocations: mit Gott rechten; mit dem Schicksal rechten
     - labels: style elevated
- relations: derived_from Recht (NOUN)

### 26. Nord

**Lexeme 1: Nord**, NOUN
- grammar: gender Masc; plural_class -e
- said: /ˈnɔʁt/ (de-DE)
- forms: Nords [Case=Gen, Number=Sing] /ˈnɔʁts/; Norde [Case=Nom, Number=Plur] /ˈnɔʁ.də/
  1. [B1] Himmelsrichtung, in die die Nadel eines Kompasses zeigt
     - example: Ein eisiger Nord fegte über die kahlen Felder am Meer.
     - collocations: von Nord nach Süd; Nord und Süd; aus Nord
     - grammar: number Sing; countability Mass; note usually without article and uninflected; common in weather reports, navigation and after place names
     - opposites: Süd
  2. [C2] Wind, der aus der Richtung weht, in die ein Kompass zeigt
     - example: Der Wind kommt heute aus Nord und wird am Abend stärker.
     - labels: style poetic
     - grammar: countability Count

### 27. Silber

**Lexeme 1: Silber**, NOUN
- grammar: gender Neut; number Sing; countability Mass
- said: /ˈsɪl.bɐ/ (de-DE)
- forms: Silbers [Case=Gen, Number=Sing] /ˈzɪl.bɐs/
  1. [B1] weiß glänzendes, wertvolles Edelmetall, das sich gut formen lässt
     - example: Meine Großmutter hat mir eine Kette aus reinem Silber geschenkt.
     - collocations: reines Silber; echtes Silber; Gold und Silber; aus Silber
  2. [B2] Besteck und Geschirr aus Edelmetall, besonders für festliche Anlässe
     - example: Zu Weihnachten holen wir das gute Silber aus dem Schrank.
     - collocations: das Silber putzen
  3. [B1] Medaille für den zweiten Platz in einem sportlichen Wettkampf
     - example: Die Staffel hat bei der Weltmeisterschaft überraschend Silber gewonnen.
     - collocations: Silber gewinnen; Silber holen

### 28. viel

**Lexeme 1: viel**, DET
- grammar: irregular True; comparable True; note Usually uninflected before a singular noun without article (viel Geld); inflected in the plural (viele Leute).
- said: /ˈfiːl/ (de-DE)
- forms: mehr [Degree=Cmp] /ˈmeːɐ/; meiste [Degree=Sup] /ˈmaɪs.tə/
  1. [A1] eine große Menge oder große Anzahl von etwas
     - example: Wir haben heute leider nicht viel Zeit für das Mittagessen.
     - collocations: vielen Dank; viel Spaß; viel Glück; viel Erfolg; viele Grüße; viel Geld; viel Zeit; viele Leute
     - opposites: wenig
- relations: confusable fallen (VERB): sounds the same as fiel, the past tense of fallen
**Lexeme 2: viel**, ADV
- grammar: irregular True
- said: /ˈfiːl/ (de-DE)
- forms: mehr [Degree=Cmp] /ˈmeːɐ/; am meisten [Degree=Sup] /am ˈmaɪs.tən/
  1. [A1] oft, lange oder in großem Umfang
     - example: Seit dem neuen Job arbeitet sie viel und schläft zu wenig.
     - collocations: viel arbeiten; viel lesen; viel reisen; viel unterwegs sein
     - opposites: wenig
  2. [A2] in deutlich höherem Maß, sehr
     - example: Mit dem Zug kommst du viel schneller ans Ziel.
     - collocations: viel zu viel; viel zu spät; viel besser; viel mehr; viel lieber
     - grammar: note Before a comparative or before zu + adjective.

### 29. Main

**Lexeme 1: Main**, PROPN
- grammar: gender Masc; number Sing; note used with the article: der Main, am Main
- said: /ˈmaɪn/ (de-DE)
- forms: Mains [Case=Gen, Number=Sing] /ˈmaɪns/
  1. [B1] Fluss in der Mitte und im Süden Deutschlands, der in den Rhein fließt
     - example: Am Abend spazieren wir gern am Ufer vom Main entlang.

### 30. perfekt

**Lexeme 1: perfekt**, ADJ
- said: /pɛʁ.ˈfɛkt/ (de-DE)
  1. [A2] ohne Fehler und in jeder Hinsicht so gut wie möglich
     - example: Nach mehreren Versuchen ist ihr Kuchen diesmal wirklich perfekt geworden.
     - opposites: fehlerhaft
  2. [B2] endgültig vereinbart und abgeschlossen, sodass nichts mehr geklärt werden muss
     - example: Nach langen Verhandlungen ist der Wechsel des Spielers jetzt perfekt.
     - frames: etw. ist perfekt; etw. perfekt machen
     - grammar: position Pred
**Lexeme 2: Perfekt**, NOUN
- grammar: gender Neut; plural_class -e; countability Count
- said: /ˈpɛʁ.fɛkt/ (de-DE)
- forms: Perfekts [Case=Gen, Number=Sing] /ˈpɛʁ.fɛkts/; Perfekte [Case=Nom, Number=Plur] /ˈpɛʁ.fɛk.tə/
  1. [A2] Zeitform, meist mit Hilfsverb im Präsens und Partizip II für vergangene Ereignisse
     - example: Im Gespräch benutzen die meisten Leute eher das Perfekt als das Präteritum.
     - labels: domain grammar
