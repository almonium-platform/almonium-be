# German: entries to check (1 of 4)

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

### 1. Mühe

**Lexeme 1: Mühe**, NOUN
- grammar: gender Fem; plural_class -n; countability Mass, mainly; note plural Mühen mostly in elevated style: die Mühen des Alltags
- said: /ˈmyː.ə/ (de-DE)
- forms: Mühe [Case=Gen, Number=Sing] /ˈmyː.ə/; Muhen [Case=Nom, Number=Plur]
  1. [B1] Anstrengung und Arbeit, die man für etwas aufwenden muss
     - example: Gib dir bitte etwas mehr Mühe mit deinen Hausaufgaben.
     - frames: sich Mühe geben mit + Dat; sich Mühe geben, etw. zu tun; sich die Mühe machen, etw. zu tun; Mühe haben mit + Dat; Mühe haben, etw. zu tun
     - collocations: sich Mühe geben; sich die Mühe machen; keine Mühe scheuen; mit Mühe und Not; die Mühe lohnt sich; der Mühe wert; große Mühe; vergebliche Mühe; ohne Mühe

### 2. verlangen

**Lexeme 1: verlangen**, VERB
- grammar: conjugation weak; auxiliary have; irregular False
- said: /fɛɐ.ˈlaŋ.ən/ (de-DE)
- forms: verlangte [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /fɛɐ.ˈlaŋ.tə/; verlangt [Tense=Past, VerbForm=Part] /fɛɐ.ˈlaŋt/
  1. [B2] nötig machen, um etwas gut zu schaffen
     - example: Diese Arbeit verlangt viel Geduld und eine ruhige Hand.
     - frames: etw. verlangt etw.
     - collocations: Geduld verlangen; Konzentration verlangen; Mut verlangen
     - grammar: valency Tr
  2. [B2] mit einer bestimmten Person sprechen wollen
     - example: Herr Müller, Sie werden am Telefon verlangt.
     - frames: jmdn. verlangen
     - collocations: am Telefon verlangt werden
     - grammar: valency Tr
  3. [C1] sich sehr stark nach jemandem oder etwas sehnen
     - example: Nach dem langen Winter verlangte sie nach Sonne und Wärme.
     - frames: nach + Dat verlangen
     - labels: style elevated
     - grammar: valency Intr
- relations: confusable verlängern (VERB): sounds similar, but verlängern means to make longer
**Lexeme 2: Verlangen**, NOUN
- grammar: gender Neut; number Sing; countability Mass
- said: /fɛɐ.ˈlaŋ.ən/ (de-DE)
- forms: Verlangens [Case=Gen, Number=Sing] /fɛɐ.ˈlaŋ.əns/
  1. [B2] sehr starker Wunsch, etwas zu haben oder zu tun
     - example: Nach der langen Wanderung hatte ich ein großes Verlangen nach Wasser.
     - frames: Verlangen nach + Dat
     - collocations: ein starkes Verlangen; Verlangen verspüren; ein heftiges Verlangen; das Verlangen haben
  2. [C1] ausdrücklicher Wunsch, dass jemand etwas tut oder zeigt
     - example: Auf Verlangen müssen Sie an der Grenze Ihren Ausweis zeigen.
     - collocations: auf Verlangen
- relations: derived_from verlangen (VERB)

### 3. beobachten

**Lexeme 1: beobachten**, VERB
- grammar: conjugation weak; auxiliary be; valency Tr; irregular False; separable False
- said: /bə.ˈoː.bax.tən/ (de-DE)
- forms: beobachtete [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /bə.ˈoː.bax.tə.tə/; beobachtet [Tense=Past, VerbForm=Part] /bə.ˈoː.bax.tət/
  1. [B1] eine Person oder Sache längere Zeit aufmerksam und genau ansehen
     - example: Vom Balkon aus beobachten wir gern die Vögel im Garten.
     - frames: jmdn. beobachten; etw. beobachten; jmdn. bei etw. beobachten
     - collocations: genau beobachten; aufmerksam beobachten; heimlich beobachten; die Lage beobachten; die Entwicklung beobachten
  2. [B2] eine Person über längere Zeit heimlich kontrollieren, um Informationen zu sammeln
     - example: Der Verdächtige wird seit Wochen von der Polizei beobachtet.
     - frames: jmdn. beobachten lassen
     - collocations: polizeilich beobachten; vom Verfassungsschutz beobachtet werden
  3. [B2] etwas bemerken oder feststellen, oft als Ergebnis von Aufmerksamkeit
     - example: In letzter Zeit beobachte ich bei mir eine große Müdigkeit.
     - frames: etw. an jmdm. beobachten; etw. bei jmdm. beobachten; beobachten, dass ...

### 4. nötig

**Lexeme 1: nötig**, ADJ
- grammar: comparable True
- said: /ˈnøː.tɪç/ (de-DE)
  1. [A2] unbedingt gebraucht, damit etwas gelingt oder funktioniert
     - example: Für diese Reise ist ein gültiger Reisepass unbedingt nötig.
     - frames: etw. ist nötig für + Akk; es ist nötig, etw. zu tun; etw. nötig haben
     - opposites: unnötig
- relations: derived_from Not (NOUN)

### 5. abgeschlossen

**Lexeme 1: abgeschlossen**, ADJ
- said: /ˈap.ɡə.ʃlɔ.sən/ (de-DE)
  1. [B1] zu Ende gebracht und ganz fertig, sodass nichts mehr fehlt
     - example: Für diese Stelle braucht man eine abgeschlossene Ausbildung als Koch.
     - collocations: abgeschlossenes Studium; abgeschlossene Ausbildung; ein abgeschlossenes Kapitel
     - grammar: comparable False
  2. [B2] räumlich für sich, von anderen Teilen getrennt und mit eigenem Zugang
     - example: Wir suchen eine kleine abgeschlossene Wohnung in der Nähe der Uni.
     - collocations: abgeschlossene Wohnung; in sich abgeschlossen
     - grammar: comparable False; position Attr, mainly
  3. [C1] ohne viel Kontakt zu anderen Menschen, von der übrigen Welt getrennt
     - example: Seit dem Tod seiner Frau lebt er ganz abgeschlossen auf dem Land.
     - collocations: abgeschlossen leben
- relations: derived_from abschließen (VERB)

### 6. Zugang

**Lexeme 1: Zugang**, NOUN
- grammar: gender Masc; plural_class -e
- said: /ˈtsuː.ɡaŋ/ (de-DE)
- forms: Zugangs [Case=Gen, Number=Sing] /ˈtsuː.ɡaŋs/; Zuganges [Case=Gen, Number=Sing] /ˈtsuː.ɡa.ŋəs/; Zugange [Case=Nom, Number=Plur]
  1. [B1] Weg oder Stelle, durch die man an einen Ort hineinkommt
     - example: Der Zugang zum Gebäude befindet sich auf der Rückseite.
     - frames: Zugang zu + Dat
     - collocations: der Zugang zum Meer; den Zugang versperren; ein direkter Zugang
     - grammar: countability Count
  2. [B1] Recht oder Möglichkeit, einen Ort zu betreten oder etwas zu benutzen
     - example: Nur wenige Mitarbeiter haben Zugang zu diesen vertraulichen Daten.
     - frames: Zugang zu + Dat
     - collocations: Zugang haben; sich Zugang verschaffen; Zugang gewähren; Zugang erhalten; freier Zugang; Zugang zum Internet
     - grammar: countability Mass, mainly
  3. [C1] Fähigkeit, etwas zu verstehen und eine innere Beziehung dazu zu finden
     - example: Zu moderner Kunst habe ich nie einen richtigen Zugang gefunden.
     - frames: Zugang zu + Dat
     - collocations: einen Zugang finden; keinen Zugang haben
     - labels: figurative True
     - grammar: countability Count
  4. [C1] Person oder Sache, die neu zu einer Gruppe oder einem Bestand hinzukommt
     - example: Die Bibliothek verzeichnet in diesem Jahr besonders viele Zugänge.
     - grammar: countability Count; number Plur, mainly

### 7. Hamburger

**Lexeme 1: Hamburger**, ADJ
- grammar: invariable True; position Attr; comparable False; note always capitalised and never declined
- said: /ˈham.bʊʁ.ɡɐ/ (de-DE)
  1. [A2] zur Stadt Hamburg gehörend oder aus ihr kommend
     - example: Der Hamburger Hafen gehört zu den größten Häfen Europas.
     - collocations: der Hamburger Hafen
- relations: adjective_of Hamburg (PROPN)
**Lexeme 2: Hamburger**, NOUN
- grammar: gender Masc; plural_class -; countability Count
- said: /ˈham.bʊʁ.ɡɐ/ (de-DE)
- forms: Hamburgers [Case=Gen, Number=Sing] /ˈham.bʊʁ.ɡɐs/; Hamburger [Case=Nom, Number=Plur] /ˈham.bʊʁ.ɡɐ/
  1. [B1] Person, die in Hamburg wohnt oder aus Hamburg kommt
     - example: Mein Nachbar ist gebürtiger Hamburger und liebt den Hafen.
     - collocations: gebürtiger Hamburger
- relations: derived_from Hamburg (PROPN)

### 8. fällen

**Lexeme 1: fällen**, VERB
- grammar: conjugation weak; auxiliary have; valency Tr; irregular False
- said: /ˈfɛ.lən/ (de-DE)
- forms: fällte [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈfɛl.tə/; gefällt [Tense=Past, VerbForm=Part] /ɡə.ˈfɛlt/
  1. [B2] einen Baum am Stamm absägen oder mit einer Axt umschlagen
     - example: Im Winter werden im Wald viele alte Bäume gefällt.
     - collocations: einen Baum fällen
  2. [B2] nach einer Prüfung oder Überlegung eine verbindliche Entscheidung treffen
     - example: Bis Freitag müssen wir endlich eine Entscheidung fällen.
     - collocations: eine Entscheidung fällen; ein Urteil fällen
- relations: derived_from fallen (VERB); confusable gefallen (VERB): the participle gefällt looks like gefällt 'pleases', present tense of gefallen

### 9. Parlament

**Lexeme 1: Parlament**, NOUN
- grammar: gender Neut; plural_class -e; countability Mass
- said: /paʁ.la.ˈmɛnt/ (de-DE)
- forms: Parlaments [Case=Gen, Number=Sing] /paʁ.la.ˈmɛnts/; Parlamente [Case=Nom, Number=Plur] /paʁ.la.ˈmɛn.tə/
  1. [B1] gewählte Versammlung von Vertretern des Volkes, die Gesetze beschließt
     - example: Nächste Woche stimmt das Parlament über das neue Gesetz ab.
     - collocations: ins Parlament einziehen; im Parlament sitzen; das Parlament auflösen; das Parlament wählen; die Mehrheit im Parlament; das Europäische Parlament
  2. [B2] Gebäude, in dem die gewählten Vertreter des Volkes zusammenkommen
     - example: Vor dem Parlament demonstrieren heute viele Studenten gegen die Reform.

### 10. Bund

**Lexeme 1: Bund**, NOUN
- grammar: gender Masc; plural_class -¨e; countability Count
- said: /ˈbʊnt/ (de-DE)
- forms: Bundes [Case=Gen, Number=Sing] /ˈbʊn.dəs/; Bünde [Case=Nom, Number=Plur] /ˈbʏn.də/
  1. [B1] Gesamtstaat eines föderalen Staates im Unterschied zu seinen einzelnen Ländern
     - example: Die Kosten für die neuen Schulen teilen sich Bund und Länder.
     - collocations: Bund und Länder; Bund, Länder und Gemeinden
     - grammar: number Sing
  2. [B2] Vereinigung von Personen, Gruppen oder Staaten mit einem gemeinsamen Ziel
     - example: Die beiden Länder schlossen damals einen Bund gegen den gemeinsamen Feind.
     - frames: ein Bund mit + Dat; ein Bund gegen + Akk
     - collocations: einen Bund schließen; den Bund der Ehe eingehen; der Bund fürs Leben; im Bunde sein
  3. [B2] fest angenähter Stoffstreifen am oberen Rand einer Hose oder eines Rocks
     - example: Nach dem Urlaub ist mir die Hose am Bund zu eng.
  4. [B2] die deutschen Streitkräfte, besonders als Ort des Wehrdienstes
     - example: Mein Vater war nach der Schule zwei Jahre beim Bund.
     - collocations: beim Bund sein; zum Bund gehen
     - labels: formality informal
     - regions: de-AT only
     - grammar: number Sing
- relations: derived_from binden (VERB)
**Lexeme 2: Bund**, NOUN
- grammar: gender Neut; plural_class -e; countability Count; note after a number usually unchanged: drei Bund Möhren
- said: /ˈbʊnt/ (de-DE)
- forms: Bundes [Case=Gen, Number=Sing] /ˈbʊn.dəs/; Bunde [Case=Nom, Number=Plur] /ˈbʊn.də/
  1. [B1] mehrere gleichartige Dinge, die mit einer Schnur oder einem Band zusammengehalten werden
     - example: Auf dem Markt kaufe ich heute ein Bund Radieschen.
     - collocations: ein Bund Radieschen; ein Bund Petersilie; ein Bund Möhren; ein Bund Stroh
- relations: derived_from binden (VERB)
