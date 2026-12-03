# German: entries to check (3 of 6)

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

### 23. Bank

**Lexeme 1: Bank**, NOUN
- grammar: gender Fem; plural_class -en; countability Count
- said: /ˈbaŋk/ (de-DE)
- forms: Bank [Case=Gen, Number=Sing] /ˈbaŋk/; Banken [Case=Nom, Number=Plur] /ˈbaŋ.kən/
  1. [A1] Unternehmen, das Geld für seine Kunden verwaltet und Kredite vergibt
     - example: Bei welcher Bank hast du dein Konto eröffnet?
     - collocations: ein Konto bei einer Bank eröffnen; Geld auf die Bank bringen; bei einer Bank einen Kredit aufnehmen; die Bank wechseln
  2. [A1] Geschäftsräume, in denen Kunden persönlich ihre Geldgeschäfte erledigen können
     - example: Die Bank am Marktplatz öffnet heute erst um zehn Uhr.
     - collocations: zur Bank gehen; eine Bank überfallen
  3. [C1] Person oder Sache, auf die man sich sicher verlassen kann
     - example: Bei Elfmetern ist unsere Torhüterin eine Bank.
     - frames: jmd./etw. ist eine Bank
     - collocations: eine sichere Bank
     - labels: figurative True
  4. [C1] Stelle, die beim Glücksspiel die Einsätze annimmt und Gewinne auszahlt
     - example: Beim Roulette hat die Bank auf Dauer einen Vorteil.
     - collocations: gegen die Bank spielen; die Bank sprengen
**Lexeme 2: Bank**, NOUN
- grammar: gender Fem; plural_class -¨e; countability Count
- said: /ˈbaŋk/ (de-DE)
- forms: Bank [Case=Gen, Number=Sing] /ˈbaŋk/; Bänke [Case=Nom, Number=Plur] /ˈbɛŋ.kə/
  1. [A1] langes Sitzmöbel, auf dem mehrere Personen nebeneinander Platz haben
     - example: Wir setzten uns auf eine Bank unter den Bäumen.
     - collocations: sich auf eine Bank setzen; auf einer Bank sitzen; eine Bank aus Holz
  2. [B2] Platz am Spielfeldrand für die Spieler einer Mannschaft, die gerade nicht mitspielen
     - example: Nach der Pause brachte die Trainerin zwei Spielerinnen von der Bank.
     - collocations: auf der Bank sitzen; auf der Bank bleiben; von der Bank kommen; auf der Bank Platz nehmen

### 24. geil

**Lexeme 1: geil**, ADJ
- grammar: comparable True
- said: /ˈɡaɪl/ (de-DE)
  1. [B1] außergewöhnlich gut und für jemanden sehr schön und begeisternd
     - example: Das Konzert gestern Abend war echt geil, die Band war super.
     - frames: etw. geil finden
     - collocations: voll geil; echt geil; total geil; einfach geil
     - labels: formality slang
     - opposites: scheiße
  2. [B2] sexuell erregt und mit starkem Verlangen nach körperlicher Liebe
     - example: Nach dem langen Kuss waren beide ziemlich geil aufeinander.
     - frames: geil auf + Akk; jmdn. geil machen
     - collocations: geil werden
     - labels: formality informal, attitude vulgar
  3. [C1] mit großem, oft übertriebenem Verlangen nach einer bestimmten Sache
     - example: Er ist leider nur geil auf Geld und schnelle Autos.
     - frames: geil auf + Akk
     - labels: formality informal, attitude disapproving

### 25. Joghurt

**Lexeme 1: Joghurt**, NOUN
- grammar: gender Masc; plural_class -s; countability Both; by_variety {"de-AT": {"gender": "Neut"}, "de-CH": {"gender": "Neut"}}
- said: /ˈjoː.ɡʊʁt/ (de-DE)
- spellings: Joghurt (de-DE, de-AT, de-CH); Jogurt (de-DE, de-AT, de-CH)
- forms: Joghurts [Case=Gen, Number=Sing] /ˈjoː.ɡʊʁts/; Joghurts [Case=Nom, Number=Plur] /ˈjoː.ɡʊʁts/
  1. [A2] dickflüssiges, leicht säuerliches Lebensmittel, das mit Bakterien aus Milch hergestellt wird
     - example: Zum Frühstück esse ich gern Joghurt mit frischem Obst und Haferflocken.
     - collocations: ein Becher Joghurt; fettarmer Joghurt; cremiger Joghurt; stichfester Joghurt

### 26. doch

**Lexeme 1: doch**, PART
- grammar: invariable True; note unstressed; stands in the middle of the clause, after the finite verb
- said: /ˈdɔx/ (de-DE)
  1. [A2] verwendet, um an etwas Bekanntes zu erinnern oder einer Aussage Nachdruck zu geben
     - example: Das habe ich dir doch gestern schon am Telefon erzählt.
     - collocations: das gibt es doch nicht; das ist doch klar
  2. [A2] verwendet, um eine Aufforderung freundlicher oder dringender zu machen
     - example: Setzen Sie sich doch bitte einen Moment zu uns.
     - collocations: doch mal; doch bitte; doch endlich
  3. [B1] verwendet in Fragen, wenn man auf Zustimmung hofft oder sie erwartet
     - example: Du hast doch den Schlüssel dabei, oder?
  4. [B2] verwendet, um einen starken Wunsch auszudrücken, der sich kaum erfüllen lässt
     - example: Wenn er doch nur endlich anrufen würde!
     - collocations: wenn doch nur; doch bloß
     - grammar: note in wish clauses with the Konjunktiv II
**Lexeme 2: doch**, ADV
- grammar: invariable True; note stressed
- said: /ˈdɔx/ (de-DE)
  1. [A2] entgegen dem, was man erwartet oder vorher gesagt hat
     - example: Wir sind am Ende doch noch pünktlich am Bahnhof angekommen.
     - collocations: also doch; und doch; dann doch; doch noch
  2. [A2] verwendet als Antwort, um einer verneinten Frage oder Aussage zu widersprechen
     - example: Auf die Frage, ob er nicht mitkomme, antwortete er: „Doch, gern.“
     - collocations: oh doch
     - grammar: note stands alone or at the start of the answer, set off by a comma
**Lexeme 3: doch**, CONJ
- grammar: invariable True; note joins two main clauses; usually followed by normal main-clause word order
- said: /ˈdɔx/ (de-DE)
  1. [B1] verwendet, um einen Gegensatz zum vorher Gesagten anzuschließen
     - example: Wir wollten spazieren gehen, doch es begann plötzlich zu regnen.

### 27. See

**Lexeme 1: See**, NOUN
- grammar: gender Masc; plural_class -n; countability Count
- said: /ˈzeː/ (de-DE)
- forms: Sees [Case=Gen, Number=Sing] /ˈzeːs/; Seen [Case=Nom, Number=Plur] /ˈzeː.ən/
  1. [A1] größeres Gewässer, das vollständig von Land umgeben ist
     - example: Nach der Wanderung sind wir noch im See geschwommen.
     - collocations: ein künstlicher See; einen See umrunden; in einem See baden; ein See friert zu; ein See trocknet aus
**Lexeme 2: See**, NOUN
- grammar: gender Fem; number Sing; countability Mass
- said: /ˈzeː/ (de-DE)
- forms: See [Case=Gen, Number=Sing] /ˈzeː/
  1. [B1] große zusammenhängende Fläche aus Salzwasser, die weite Teile der Erde bedeckt
     - example: Seit drei Tagen ist das Schiff auf hoher See unterwegs.
     - collocations: in See stechen; auf hoher See; zur See fahren; an die See fahren; auf offener See; raue See; schwere See

### 28. erinnern

**Lexeme 1: erinnern**, VERB
- grammar: conjugation weak; auxiliary have; irregular False; separable False
- said: /ɛɐ.ˈɪ.nɐn/ (de-DE)
- forms: erinnerte [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ɛɐ.ˈɪ.nɐ.tə/; erinnert [Tense=Past, VerbForm=Part] /ɛɐ.ˈɪ.nɐt/
  1. [A2] jemanden oder etwas von früher wieder im Gedächtnis haben
     - example: Ich erinnere mich noch sehr genau an unseren ersten Tag in der Schule.
     - frames: sich erinnern an + Akk; sich erinnern, dass ...
     - collocations: sich dunkel erinnern; sich schwach erinnern; sich genau erinnern; sich lebhaft erinnern; sich kaum erinnern; sich gern erinnern
     - grammar: valency Refl; note in northern Germany also used transitively without sich
     - opposites: vergessen
  2. [B1] jemanden auf etwas hinweisen, damit es nicht vergessen wird
     - example: Kannst du mich morgen früh bitte an den Arzttermin erinnern?
     - frames: jmdn. erinnern an + Akk; jmdn. daran erinnern, etw. zu tun; jmdn. daran erinnern, dass ...
     - collocations: an einen Termin erinnern; an ein Versprechen erinnern; an eine Verabredung erinnern; rechtzeitig erinnern
     - grammar: valency Tr
  3. [B1] bewirken, dass man an jemanden oder etwas anderes denkt
     - example: Dieser warme Duft nach Zimt erinnert mich sofort an den Winter.
     - frames: jmd./etw. erinnert an + Akk; jmd./etw. erinnert jmdn. an + Akk
     - collocations: stark erinnern; entfernt erinnern; vage erinnern; unweigerlich erinnern
     - grammar: valency Both

### 29. Wort

**Lexeme 1: Wort**, NOUN
- grammar: gender Neut; plural_class -¨er; countability Count; note two plurals: Wörter for single words, Worte for what someone says as a whole
- said: /ˈvɔʁt/ (de-DE)
- forms: Wortes [Case=Gen, Number=Sing] /ˈvɔʁ.təs/; Worts [Case=Gen, Number=Sing] /ˈvɔʁts/; Wörter [Case=Nom, Number=Plur] /ˈvœʁ.tɐ/ (single words, counted one by one); Worte [Case=Nom, Number=Plur] /ˈvɔʁ.tə/ (connected speech, what someone says)
  1. [A1] sprachliche Einheit aus Lauten oder Buchstaben, die eine eigene Bedeutung hat
     - example: Im Wörterbuch kannst du jedes unbekannte Wort schnell nachschlagen.
     - frames: Wort für + Akk
     - collocations: ein Wort nachschlagen; ein Wort buchstabieren; ein Wort aussprechen; Wort für Wort; ein zusammengesetztes Wort; im wahrsten Sinne des Wortes
     - grammar: note plural Wörter
  2. [A2] das, was jemand sagt oder schreibt, um etwas mitzuteilen
     - example: Mit freundlichen Worten bedankte sie sich bei allen Gästen.
     - collocations: mit anderen Worten; in Worte fassen; die richtigen Worte finden; nach Worten suchen; kein Wort sagen; kein Wort verstehen; tröstende Worte; mit einem Wort
     - grammar: note plural Worte
  3. [B2] feste Zusage, auf die sich andere verlassen können
     - example: Ich gebe dir mein Wort, dass ich morgen pünktlich komme.
     - frames: jmdm. sein Wort geben; jmdn. beim Wort nehmen
     - collocations: sein Wort halten; sein Wort brechen; sein Wort geben; zu seinem Wort stehen
     - grammar: number Sing
  4. [B2] Recht oder Gelegenheit, in einem Gespräch oder einer Versammlung zu sprechen
     - example: Nach der Begrüßung ergriff die Direktorin das Wort.
     - frames: jmdm. das Wort erteilen; jmdm. das Wort entziehen; jmdm. ins Wort fallen
     - collocations: das Wort ergreifen; das Wort haben; zu Wort kommen; sich zu Wort melden; ums Wort bitten
     - grammar: number Sing

### 30. umfahren

**Lexeme 1: umfahren**, VERB
- grammar: conjugation strong; auxiliary have; valency Tr; irregular True; separable True; separable_prefix um
- said: /ˈʊm.faː.ʁən/ (de-DE)
- forms: fährt um [Tense=Pres, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈfɛːɐt ˈʊm/; fuhr um [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈfuːɐ ˈʊm/; umgefahren [Tense=Past, VerbForm=Part] /ˈʊm.ɡə.faː.ʁən/
  1. [B1] jemanden oder etwas mit einem Verkehrsmittel treffen und dadurch zu Fall bringen
     - example: Beim Einparken habe ich leider das kleine Schild am Straßenrand umgefahren.
     - collocations: ein Schild umfahren; einen Pfosten umfahren; einen Fußgänger umfahren; einen Radfahrer umfahren
- relations: derived_from fahren (VERB)
**Lexeme 2: umfahren**, VERB
- grammar: conjugation strong; auxiliary have; valency Tr; irregular True; separable False
- said: /ʊm.ˈfaː.ʁən/ (de-DE)
- forms: umfährt [Tense=Pres, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ʊm.ˈfɛːɐt/; umfuhr [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ʊm.ˈfuːɐ/; umfahren [Tense=Past, VerbForm=Part] /ʊm.ˈfaː.ʁən/
  1. [B1] einem Hindernis oder Gebiet mit einem Verkehrsmittel im Bogen ausweichen
     - example: Wegen des langen Staus auf der Autobahn umfahren wir heute die ganze Stadt.
     - collocations: weiträumig umfahren; einen Stau umfahren; eine Baustelle umfahren; ein Hindernis umfahren; das Stadtzentrum umfahren
  2. [B2] mit einem Verkehrsmittel eine Strecke außen an einem Gebiet oder Ort entlang zurücklegen
     - example: Bei gutem Wetter umfährt das Ausflugsboot einmal am Tag die kleine Insel.
     - collocations: eine Insel umfahren; ein Kap umfahren
- relations: derived_from fahren (VERB)

### 31. modern

**Lexeme 1: modern**, ADJ
- grammar: comparable True
- said: /mo.ˈdɛʁn/ (de-DE)
  1. [A2] der heutigen Zeit und dem neuesten Stand der Entwicklung entsprechend
     - example: In dieser Stadt stehen viele moderne Gebäude neben alten Häusern.
     - collocations: moderne Technik; moderne Kunst; moderne Gesellschaft; moderne Architektur; moderne Medizin
     - opposites: veraltet
  2. [A2] der aktuellen Mode oder dem gegenwärtigen Geschmack entsprechend
     - example: Mir gefällt dieser einfache Stil, auch wenn er gerade nicht modern ist.
     - collocations: moderne Kleidung; modern gekleidet; sich modern kleiden
     - opposites: altmodisch, unmodern
**Lexeme 2: modern**, VERB
- grammar: conjugation weak; auxiliary have; valency Intr; irregular False
- said: /ˈmoː.dɐn/ (de-DE)
- forms: moderte [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈmoː.dɐ.tə/; gemodert [Tense=Past, VerbForm=Part] /ɡə.ˈmoː.dɐt/
  1. [C1] durch Feuchtigkeit langsam faulen und allmählich zerfallen
     - example: Nach dem langen Regen moderte das alte Holz im Garten.
- relations: derived_from Moder (NOUN); confusable modern (ADJ): same spelling as the adjective modern, which is stressed on the second syllable

### 32. E-Mail

**Lexeme 1: E-Mail**, NOUN
- grammar: gender Fem; plural_class -s; countability Both; by_variety {"de-AT": {"gender": "Neut"}, "de-CH": {"gender": "Neut"}}
- said: /ˈiː.meːl/ (de-DE)
- forms: E-Mail [Case=Gen, Number=Sing, Gender=Fem] /ˈiː.meːl/; E-Mails [Case=Gen, Number=Sing, Gender=Neut] /ˈiː.meːls/ (de-AT, de-CH); E-Mails [Case=Nom, Number=Plur] /ˈiː.meːls/
  1. [A1] Nachricht, die über ein Computernetz an ein digitales Postfach geschickt wird
     - example: Ich habe gestern eine E-Mail an meine Vermieterin geschickt.
     - frames: E-Mail an + Akk; E-Mail von + Dat
     - collocations: eine E-Mail mit Anhang; eine E-Mail weiterleiten; eine E-Mail beantworten; eine E-Mail schreiben; eine E-Mail verschicken
     - grammar: countability Count
  2. [A2] System, mit dem man Nachrichten über digitale Postfächer versendet und empfängt
     - example: Bitte schick uns die unterschriebenen Unterlagen bis morgen per E-Mail.
     - collocations: per E-Mail; per E-Mail erreichbar
     - grammar: countability Mass; number Sing

### 33. Band

**Lexeme 1: Band**, Fem
- grammar: gender Fem; plural_class -s; countability Count
- said: /ˈbɛnt/ (de-DE)
- forms: Band [Case=Gen, Number=Sing] /ˈbɛnt/; Bands [Case=Nom, Number=Plur] /ˈbɛnts/
  1. [A1] Gruppe von Musikern, die gemeinsam spielen, besonders in der Rockmusik, Popmusik oder im Jazz
     - example: In unserer Band spiele ich seit einem Jahr Schlagzeug.
     - collocations: eine Band gründen; in einer Band spielen; mit der Band proben; der Auftritt einer Band
**Lexeme 2: Band**, NOUN
- grammar: gender Masc; plural_class -¨e; countability Count
- said: /ˈbant/ (de-DE)
- forms: Bandes [Case=Gen, Number=Sing] /ˈban.dəs/; Bands [Case=Gen, Number=Sing] /ˈbants/; Bände [Case=Nom, Number=Plur] /ˈbɛn.də/
  1. [B1] einzelnes Buch, besonders als Teil eines größeren Werks oder einer Reihe
     - example: Der dritte Band der Reihe erscheint im Herbst.
     - collocations: der erste Band; der nächste Band; ein Werk in drei Bänden; ein schmaler Band
**Lexeme 3: Band**, NOUN
- grammar: gender Neut; plural_class -¨er; countability Count
- said: /ˈbant/ (de-DE)
- forms: Bandes [Case=Gen, Number=Sing] /ˈban.dəs/; Bands [Case=Gen, Number=Sing] /ˈbants/; Bänder [Case=Nom, Number=Plur] /ˈbɛn.dɐ/
  1. [A2] langer, schmaler Streifen aus biegsamem Material, oft zum Befestigen oder Schmücken
     - example: Sie wickelt ein rotes Band um das Geschenk.
     - collocations: ein Band knoten; ein Band zur Schleife binden; ein Band im Haar tragen; das rote Band durchschneiden
  2. [B1] breiter Streifen, der sich im Kreis bewegt und dabei Gegenstände befördert
     - example: An der Kasse lege ich die Einkäufe aufs Band.
     - collocations: am Band arbeiten; vom Band laufen; die Waren aufs Band legen
  3. [B2] schmaler magnetischer Streifen, auf dem sich Töne, Bilder oder Daten speichern lassen
     - example: Die Stimme meiner Großmutter ist noch auf Band zu hören.
     - collocations: auf Band aufnehmen; ein Band abspielen; ein Band zurückspulen; eine Ansage vom Band
  4. [B2] fester Streifen aus Gewebe, der besonders an Gelenken Knochen zusammenhält
     - example: Beim Sturz ist ein Band im rechten Knie gerissen.
     - collocations: sich ein Band reißen; die Bänder überdehnen; gerissene Bänder
     - labels: domain anatomy
**Lexeme 4: Band**, NOUN
- grammar: gender Neut; plural_class -e; countability Count
- said: /ˈbant/ (de-DE)
- forms: Bandes [Case=Gen, Number=Sing] /ˈban.dəs/; Bands [Case=Gen, Number=Sing] /ˈbants/; Bande [Case=Nom, Number=Plur] /ˈban.də/
  1. [B2] enge Beziehung, die Menschen oder Gruppen zusammenhält
     - example: Auch nach dem Umzug blieben die familiären Bande eng.
     - frames: ein Band zwischen + Dat
     - collocations: Bande knüpfen; familiäre Bande; das Band der Freundschaft; ein unsichtbares Band
     - labels: figurative True
