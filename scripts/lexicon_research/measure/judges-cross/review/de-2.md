# German: entries to check (2 of 6)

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

### 12. erinnern

**Lexeme 1: erinnern**, VERB
- grammar: conjugation weak; auxiliary have; irregular False
- said: /ɛʁ.ˈɪ.nɐn/ (de-DE)
- forms: erinnerte [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ɛʁ.ˈɪ.nɐ.tə/; erinnert [Tense=Past, VerbForm=Part] /ɛʁ.ˈɪ.nɐt/
  1. [A2] jemanden oder etwas noch im Gedächtnis haben oder wieder daran denken können
     - example: Nach vielen Jahren habe ich mich plötzlich wieder an die alte Melodie erinnert.
     - frames: sich erinnern an + Akk; sich erinnern, dass ...; sich daran erinnern, dass ...
     - collocations: sich dunkel erinnern; sich lebhaft erinnern; sich schwach erinnern; sich vage erinnern; sich genau erinnern; sich gern erinnern
     - grammar: valency Refl
     - opposites: vergessen
  2. [A2] dafür sorgen, dass jemand an etwas denkt und es nicht vergisst
     - example: Bitte erinnere mich morgen früh rechtzeitig an den Termin beim Zahnarzt.
     - frames: jmdn. erinnern an + Akk; jmdn. daran erinnern, etw. zu tun; jmdn. daran erinnern, dass ...
     - collocations: an einen Termin erinnern; an ein Versprechen erinnern; rechtzeitig erinnern
     - grammar: valency Tr
  3. [B1] durch Ähnlichkeit bewirken, dass man an eine andere Person oder Sache denkt
     - example: Mit seinen hohen Türmen erinnert dieses Gebäude stark an ein altes Schloss.
     - frames: erinnern an + Akk; jmdn. erinnern an + Akk
     - grammar: valency Both

### 13. doch

**Lexeme 1: doch**, CONJ
- grammar: invariable True
- said: /ˈdɔx/ (de-DE)
  1. [B1] verbindet zwei Aussagen und drückt einen Gegensatz zum Vorherigen aus
     - example: Wir wollten heute grillen, doch dann fing es an zu regnen.
     - collocations: doch dann
**Lexeme 2: doch**, ADV
- grammar: invariable True
- said: /ˈdɔx/ (de-DE)
  1. [A2] entgegen der Erwartung oder trotz allem, was dagegen gesprochen hat
     - example: Am Ende haben wir den letzten Zug doch noch erreicht.
     - collocations: doch noch; also doch; dann doch
     - grammar: note usually stressed in this sense
  2. [A1] verwendet, um einer verneinten Frage oder Aussage zu widersprechen
     - example: Doch, ich habe die Hausaufgaben gestern schon gemacht.
     - collocations: oh doch; aber doch
     - grammar: note as an answer, alone or at the start of the reply
**Lexeme 3: doch**, PART
- grammar: invariable True
- said: /ˈdɔx/ (de-DE)
  1. [A2] verwendet, um eine Bitte oder Aufforderung freundlicher oder dringender zu machen
     - example: Komm doch morgen Abend einfach mal bei uns vorbei!
     - collocations: komm doch; setz dich doch
     - grammar: note unstressed, mostly in imperative sentences
  2. [B1] verwendet, um auf etwas Bekanntes hinzuweisen oder einen leichten Vorwurf auszudrücken
     - example: Das habe ich dir gestern schon ganz genau erklärt, weißt du doch.
     - grammar: note unstressed, inside the sentence
  3. [B2] verwendet, um einen Wunsch zu verstärken, der sich wahrscheinlich nicht erfüllt
     - example: Wenn ich doch nur mehr Zeit für meine Familie hätte!
     - collocations: wenn doch nur; wäre doch
     - grammar: note with the subjunctive, often together with nur

### 14. Joghurt

**Lexeme 1: Joghurt**, NOUN
- grammar: gender Masc; plural_class -s; countability Mass, mainly; by_variety {"de-AT": {"gender": "Neut"}, "de-CH": {"gender": "Neut"}}; note The neuter is also used in Germany, and the feminine occurs in parts of Austria.
- said: /ˈjoː.ɡʊʁt/ (de-DE)
- spellings: Joghurt (de-DE, de-AT, de-CH); Jogurt (de-DE, de-AT, de-CH)
- forms: Joghurts [Case=Gen, Number=Sing] /ˈjoː.ɡʊʁts/; Joghurts [Case=Nom, Number=Plur] /ˈjoː.ɡʊʁts/; Joghurte [Case=Nom, Number=Plur] /ˈjoː.ɡʊʁ.tə/
  1. [A1] cremiges Lebensmittel aus Milch, die durch bestimmte Bakterien dick und sauer wird
     - example: Zum Frühstück esse ich Joghurt mit Haferflocken und frischem Obst.
     - collocations: stichfester Joghurt; griechischer Joghurt; fettarmer Joghurt; Joghurt mit Früchten; Joghurt selber machen

### 15. geil

**Lexeme 1: geil**, ADJ
- grammar: comparable True
- said: /ˈɡaɪl/ (de-DE)
  1. [B1] sehr gut, beeindruckend und große Begeisterung auslösend
     - example: Dein neues Fahrrad sieht wirklich richtig geil aus!
     - labels: formality informal
  2. [B2] stark sexuell erregt oder von starkem sexuellem Verlangen erfüllt
     - example: Sie flüsterte ihm ins Ohr, dass sie richtig geil sei.
     - frames: jmdn. geil machen; geil auf + Akk
     - labels: formality informal, attitude vulgar
  3. [B2] übertrieben begierig nach einer Sache oder besessen von ihr
     - example: Wir sind hier nicht geil auf billige Aufmerksamkeit.
     - frames: geil auf + Akk
     - labels: formality informal, attitude disapproving
     - grammar: position Pred

### 16. Bank

**Lexeme 1: Bank**, NOUN
- grammar: gender Fem; plural_class -en; countability Count
- said: /ˈbaŋk/ (de-DE)
- forms: Bank [Case=Gen, Number=Sing] /ˈbaŋk/; Banken [Case=Nom, Number=Plur] /ˈbaŋ.kən/
  1. [A1] Unternehmen, das Geld aufbewahrt, Kredite gibt und Zahlungen ausführt
     - example: Ich muss heute noch zur Bank gehen und Geld abheben.
     - collocations: Geld auf der Bank haben; ein Konto bei der Bank eröffnen; einen Kredit bei der Bank aufnehmen; Geld von der Bank abheben; zur Bank gehen; bei einer Bank arbeiten; eine Bank überfallen
  2. [C1] Kasse bei einem Glücksspiel, gegen die alle anderen Teilnehmer setzen
     - example: Beim Roulette gewinnt am Ende fast immer die Bank.
     - collocations: die Bank halten; die Bank sprengen
     - grammar: number Sing
**Lexeme 2: Bank**, NOUN
- grammar: gender Fem; plural_class -¨e; countability Count
- said: /ˈbaŋk/ (de-DE)
- forms: Bank [Case=Gen, Number=Sing] /ˈbaŋk/; Bänke [Case=Nom, Number=Plur] /ˈbɛŋ.kə/
  1. [A2] langes Möbelstück, auf dem mehrere Personen nebeneinander sitzen können
     - example: Im Park setzten wir uns auf eine Bank in der Sonne.
     - collocations: sich auf eine Bank setzen; auf einer Bank sitzen; eine hölzerne Bank
  2. [B2] Platz am Spielfeldrand für Spieler, die gerade nicht mitspielen
     - example: Der junge Stürmer saß das ganze Spiel über auf der Bank.
     - collocations: auf der Bank sitzen; von der Bank kommen; auf der Bank Platz nehmen
     - grammar: number Sing, mainly

### 17. E-Mail

**Lexeme 1: E-Mail**, NOUN
- grammar: gender Fem; plural_class -s; by_variety {"de-AT": {"gender": "Neut"}, "de-CH": {"gender": "Neut"}}
- said: /ˈiː.meːl/ (de-DE)
- forms: E-Mail [Case=Gen, Number=Sing, Gender=Fem] /ˈiː.meːl/; E-Mails [Case=Gen, Number=Sing, Gender=Neut] /ˈiː.meːls/; E-Mails [Case=Nom, Number=Plur] /ˈiː.meːls/
  1. [A1] Nachricht, die elektronisch an ein Postfach geschickt wird
     - example: Ich habe eine E-Mail an die Vermieterin geschrieben.
     - frames: E-Mail an + Akk; E-Mail von + Dat
     - collocations: eine E-Mail schreiben; eine E-Mail verschicken; eine E-Mail erhalten; eine E-Mail beantworten; eine E-Mail weiterleiten; E-Mails abrufen
     - grammar: countability Count
  2. [A2] System, mit dem man elektronische Post verschickt und empfängt
     - example: Sie erreichen uns am besten per E-Mail.
     - collocations: per E-Mail kommunizieren; per E-Mail erreichbar sein
     - grammar: countability Mass; number Sing
- relations: confusable Email (NOUN): Without the hyphen, Email is the German word for enamel.

### 18. umfahren

**Lexeme 1: umfahren**, VERB
- grammar: conjugation strong; auxiliary have; valency Tr; irregular True; separable False
- said: /ʊm.ˈfaː.ʁən/ (de-DE)
- forms: umfährt [Tense=Pres, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ʊm.ˈfɛːɐt/; umfuhr [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ʊm.ˈfuːɐ/; umfahren [Tense=Past, VerbForm=Part] /ʊm.ˈfaː.ʁən/
  1. [B2] einen Weg um etwas herum nehmen, um daran vorbeizukommen
     - example: Auf dem Radweg musste ich mehrere tiefe Pfützen umfahren.
     - frames: jmdn./etw. umfahren
     - collocations: ein Hindernis umfahren; eine Baustelle umfahren; einen Stau umfahren; die Innenstadt umfahren; ein Schlagloch umfahren
- relations: derived_from fahren (VERB)
**Lexeme 2: umfahren**, VERB
- grammar: conjugation strong; auxiliary have; valency Tr; irregular True; separable True; separable_prefix um
- said: /ˈʊm.ˌfaː.ʁən/ (de-DE)
- forms: fährt um [Tense=Pres, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈfɛːɐt ˈʊm/; fuhr um [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈfuːɐ ˈʊm/; umgefahren [Tense=Past, VerbForm=Part] /ˈʊm.ɡə.ˌfaː.ʁən/
  1. [B2] jemanden oder etwas durch einen Zusammenstoß mit einem Fahrzeug zu Fall bringen
     - example: Beim Ausparken habe ich versehentlich ein Verkehrsschild umgefahren.
     - frames: jmdn./etw. umfahren
     - collocations: einen Fußgänger umfahren; einen Radfahrer umfahren; ein Verkehrsschild umfahren; einen Poller umfahren
- relations: derived_from fahren (VERB)

### 19. See

**Lexeme 1: See**, NOUN
- grammar: gender Masc; plural_class -n; countability Count
- said: /ˈzeː/ (de-DE)
- forms: Sees [Case=Gen, Number=Sing] /ˈzeːs/; Seen [Case=Nom, Number=Plur] /ˈzeː.ən/
  1. [A1] größeres stehendes Gewässer, das ringsum von Land umgeben ist
     - example: Im Sommer schwimmen wir oft im See hinter dem Dorf.
     - collocations: im See baden; ein zugefrorener See; ein tiefer See; einen See überqueren
**Lexeme 2: See**, NOUN
- grammar: gender Fem; number Sing; countability Mass
- said: /ˈzeː/ (de-DE)
- forms: See [Case=Gen, Number=Sing] /ˈzeː/
  1. [A2] das Meer mit seiner weiten Fläche aus Salzwasser
     - example: Nach drei Wochen auf hoher See sahen wir endlich wieder Land.
     - collocations: in See stechen; zur See fahren; auf hoher See; die offene See; auf See bleiben
  2. [B2] Bewegung der Wellen an der Oberfläche des Meeres
     - example: Bei schwerer See schwankte selbst das große Schiff.
     - collocations: schwere See; raue See; ruhige See; die See geht hoch

### 20. modern

**Lexeme 1: modern**, ADJ
- grammar: comparable True
- said: /mo.ˈdɛʁn/ (de-DE)
  1. [A2] der heutigen Zeit entsprechend oder auf dem neuesten Stand der Entwicklung
     - example: Wir arbeiten im Büro jetzt mit moderner Technik und sparen dadurch viel Zeit.
     - collocations: modern eingerichtet; modern denken; moderne Technik; moderne Kunst; moderne Medizin; moderne Architektur
  2. [B1] dem aktuellen Geschmack entsprechend und bei vielen Menschen gerade besonders beliebt
     - example: Breite Hosen aus leichtem Stoff sind in diesem Sommer plötzlich wieder modern.
     - collocations: wieder modern sein; moderne Kleidung
     - opposites: unmodern
**Lexeme 2: modern**, VERB
- grammar: conjugation weak; auxiliary have; valency Intr; irregular False
- said: /ˈmoː.dɐn/ (de-DE)
- forms: moderte [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈmoː.dɐ.tə/; gemodert [Tense=Past, VerbForm=Part] /ɡə.ˈmoː.dɐt/
  1. [C2] langsam faulen, zerfallen und sich mit der Zeit zersetzen
     - example: Unter den dichten Bäumen modert im Herbst das nasse Laub auf dem Waldboden.
- relations: derived_from Moder (NOUN); confusable modern (ADJ): spelled the same as the adjective modern, which is stressed on the second syllable

### 21. Band

**Lexeme 1: Band**, NOUN
- grammar: gender Neut; plural_class -¨er; countability Count
- said: /ˈbant/ (de-DE)
- forms: Bandes [Case=Gen, Number=Sing] /ˈban.dəs/; Bands [Case=Gen, Number=Sing] /ˈbants/; Bänder [Case=Nom, Number=Plur] /ˈbɛn.dɐ/
  1. [B1] schmaler, langer Streifen aus Stoff als Schmuck oder zum Zusammenhalten von etwas
     - example: Sie hat sich ein rotes Band ins Haar gebunden.
     - collocations: ein Band durchschneiden; ein Band im Haar tragen; ein seidenes Band; ein Band knoten
  2. [B1] schmaler Streifen aus Kunststoff, auf dem Töne oder Bilder gespeichert werden
     - example: Bitte sprechen Sie Ihre Nachricht nach dem Ton auf Band.
     - collocations: auf Band sprechen; auf Band aufnehmen; das Band abspielen; das Band zurückspulen
  3. [B2] breiter, laufender Streifen, der in einer Fabrik Waren oder Teile weiterbewegt
     - example: Mein Großvater hat dreißig Jahre lang am Band gearbeitet.
     - collocations: am Band arbeiten; vom Band laufen; am Band stehen
  4. [B2] fester Strang aus Gewebe, der Knochen an einem Gelenk zusammenhält
     - example: Beim Fußball habe ich mir die Bänder am Knöchel gerissen.
     - collocations: sich die Bänder reißen; die Bänder überdehnen; gerissene Bänder
     - grammar: number Plur, mainly
**Lexeme 2: Band**, NOUN
- grammar: gender Masc; plural_class -¨e; countability Count
- said: /ˈbant/ (de-DE)
- forms: Bandes [Case=Gen, Number=Sing] /ˈban.dəs/; Bands [Case=Gen, Number=Sing] /ˈbants/; Bände [Case=Nom, Number=Plur] /ˈbɛn.də/
  1. [B1] einzelnes Buch, besonders als Teil eines größeren Werks oder einer Reihe
     - example: Der zweite Band des Romans erscheint erst im nächsten Frühjahr.
     - collocations: ein Werk in drei Bänden; der erste Band; ein dicker Band; ein schmaler Band; ein Band erscheint
**Lexeme 3: Band**, NOUN
- grammar: gender Fem; plural_class -s; countability Count
- said: /ˈbɛnt/ (de-DE)
- forms: Band [Case=Gen, Number=Sing] /ˈbɛnt/; Bands [Case=Nom, Number=Plur] /ˈbɛnts/
  1. [A2] Gruppe von Musikern, die zusammen Rock, Pop oder Jazz spielt
     - example: Meine Schwester spielt seit zwei Jahren Gitarre in einer Band.
     - collocations: in einer Band spielen; eine Band gründen; die Band tritt auf; die Band löst sich auf
**Lexeme 4: Band**, NOUN
- grammar: gender Neut; plural_class -e; countability Count; number Plur, mainly
- said: /ˈbant/ (de-DE)
- forms: Bandes [Case=Gen, Number=Sing] /ˈban.dəs/; Bands [Case=Gen, Number=Sing] /ˈbants/; Bande [Case=Nom, Number=Plur] /ˈban.də/
  1. [C1] enge innere Beziehung, die Menschen fest zusammenhält
     - example: Zwischen den beiden Familien bestehen seit Jahren enge Bande der Freundschaft.
     - collocations: Bande der Freundschaft; familiäre Bande; zarte Bande knüpfen; enge Bande
     - labels: style elevated

### 22. Wort

**Lexeme 1: Wort**, NOUN
- grammar: gender Neut; plural_class -¨er; countability Count; note plural Wörter for single words, Worte for utterances and statements
- said: /ˈvɔʁt/ (de-DE)
- forms: Wortes [Case=Gen, Number=Sing] /ˈvɔʁ.təs/; Worts [Case=Gen, Number=Sing] /ˈvɔʁts/; Wörter [Case=Nom, Number=Plur] /ˈvœʁ.tɐ/; Worte [Case=Nom, Number=Plur] /ˈvɔʁ.tə/
  1. [A1] kleinste selbstständige Einheit der Sprache mit eigener Bedeutung
     - example: Ich schlage jedes unbekannte Wort sofort im Wörterbuch nach.
     - frames: Wort für + Akk
     - collocations: ein Wort nachschlagen; ein Wort buchstabieren; ein Wort aussprechen; Wort für Wort
  2. [B1] Äußerung, mit der jemand etwas mündlich oder schriftlich ausdrückt
     - example: Mit seinen freundlichen Worten hat er mich sehr getröstet.
     - collocations: mit anderen Worten; kein Wort sagen; ein paar Worte sagen; in Worte fassen; ein offenes Wort; kein Wort verstehen
  3. [B1] feste Zusage, dass man etwas ganz sicher tun wird
     - example: Ich gebe dir mein Wort, dass ich morgen pünktlich komme.
     - frames: jmdm. sein Wort geben; jmdn. beim Wort nehmen
     - collocations: sein Wort geben; sein Wort halten; sein Wort brechen; Wort halten
     - grammar: number Sing
  4. [B2] Recht, in einer Versammlung oder Diskussion zu sprechen
     - example: Nach dem Bürgermeister hat jetzt die Lehrerin das Wort.
     - frames: jmdm. das Wort erteilen; jmdm. ins Wort fallen
     - collocations: das Wort ergreifen; das Wort haben; zu Wort kommen; ums Wort bitten; sich zu Wort melden
     - grammar: number Sing
