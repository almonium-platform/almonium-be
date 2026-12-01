# German: two entries for each word (11 words)

Each word below has two entries of a learner's dictionary of German, A and B, written by two different writers
under the same rules. You are not told which writer wrote which, and the sides change from word to word. Some of
these words are hard on purpose: two words under one spelling, forms that are not words of their own, senses of
one country only, rude words.

For each word say which entry serves a learner better, and name the faults of each. A writer may have refused a
word as no dictionary word of its own ("refused: inflected form of ..."); that is right for an inflected form, an
abbreviation or a name, and wrong for a word a dictionary of German lists.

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

One line of JSON for every word, in the order given, inside a single ```json block:

```json
{"id": 1, "better": "A", "why": "B lacks the metal, the commoner of the two words spelt lead", "A": [], "B": [{"fault": "missing-core", "where": "lexemes", "what": "the metal is missing"}]}
```

"better" is "A", "B" or "same": "same" only when you could not say which you would rather give a learner. "why" is
one sentence. "A" and "B" list each entry's faults as above, empty when it has none.

## The words

### 1. Band

#### Entry A

**Lexeme 1: Band**, NOUN
- grammar: gender Neut; plural_class -¨er; countability Count
- said: /ˈbant/ (de-DE)
- forms: Bandes [Case=Gen, Number=Sing] /ˈban.dəs/; Bands [Case=Gen, Number=Sing] /ˈbants/; Bänder [Case=Nom, Number=Plur] /ˈbɛn.dɐ/; Bande [Case=Nom, Number=Plur] /ˈban.də/
  1. [A2] langer, schmaler, biegsamer Streifen aus festem Material zum Befestigen oder Verzieren
     - example: Sie macht eine Schleife aus einem breiten, blauen Band um das Paket.
     - collocations: ein Band knüpfen; ein Band durchschneiden; ein Band lösen
  2. [B1] sich ständig bewegende Fläche zum Transportieren von Waren, Gepäck oder Bauteilen
     - example: Nach der Landung warten wir lange auf unsere Koffer am Band.
     - collocations: am Band arbeiten; vom Band laufen; auf das Band legen
  3. [B2] schmaler magnetischer Streifen zum Speichern und Wiedergeben von Tönen oder Bildern
     - example: Wir haben das gesamte Interview damals noch auf Band aufgenommen.
     - collocations: auf Band aufnehmen; auf Band sprechen; vom Band abspielen
  4. [B2] fester, elastischer Faserstrang im Körper, der Knochen an einem Gelenk zusammenhält
     - example: Beim Fußballspielen hat er sich ein Band im linken Knöchel gerissen.
     - collocations: sich ein Band reißen; ein Band dehnen; die Bänder überdehnen
     - labels: domain anatomy
  5. [C1] enge gefühlsmäßige Beziehung oder starker Zusammenhalt zwischen Menschen oder Gruppen
     - example: Zwischen den beiden Schwestern besteht seit ihrer Kindheit ein starkes Band.
     - collocations: ein enges Band; ein starkes Band; Bande der Freundschaft; familiäre Bande; Bande knüpfen
     - labels: figurative True, style elevated
- relations: derived_from binden (VERB)
**Lexeme 2: Band**, NOUN
- grammar: gender Masc; plural_class -¨e; countability Count
- said: /ˈbant/ (de-DE)
- forms: Bandes [Case=Gen, Number=Sing] /ˈban.dəs/; Bands [Case=Gen, Number=Sing] /ˈbants/; Bände [Case=Nom, Number=Plur] /ˈbɛn.də/
  1. [B1] einzelnes Buch, das zu einem größeren Werk oder einer Reihe gehört
     - example: Ich habe erst den ersten Band dieser historischen Reihe gelesen.
     - collocations: der erste Band; ein dicker Band; einen Band herausgeben; in mehreren Bänden erscheinen
- relations: derived_from binden (VERB)
**Lexeme 3: Band**, NOUN
- grammar: gender Fem; plural_class -s; countability Count
- said: /ˈbɛnt/ (de-DE)
- forms: Band [Case=Gen, Number=Sing] /ˈbɛnt/; Bands [Case=Nom, Number=Plur] /ˈbɛnts/
  1. [A2] kleinere Gruppe von Musikern, die gemeinsam moderne Musik spielen
     - example: Am Samstag spielt eine bekannte Band in unserem kleinen Club.
     - collocations: in einer Band spielen; eine Band gründen; eine Band auflösen

#### Entry B

**Lexeme 1: Band**, NOUN
- grammar: gender Neut; plural_class -¨er; countability Count
- said: /ˈbant/ (de-DE)
- forms: Bandes [Case=Gen, Number=Sing] /ˈban.dəs/; Bänder [Case=Nom, Number=Plur] /ˈbɛn.dɐ/
  1. [B1] schmaler, langer Streifen aus Stoff oder Kunststoff zum Binden oder Schmücken
     - example: Sie bindet ein rotes Band um das kleine Geschenk.
     - collocations: ein Band binden; das Band durchschneiden; ein Band im Haar tragen
  2. [B2] Anlage mit einem laufenden Streifen, die Dinge in der Fabrik weiterbefördert
     - example: In der Fabrik steht er jeden Tag acht Stunden am Band.
     - collocations: am Band arbeiten; am laufenden Band; das Band läuft
  3. [B2] Streifen, auf dem Töne, Bilder oder Daten gespeichert werden
     - example: Der Anrufbeantworter hat das ganze Gespräch auf Band aufgenommen.
     - collocations: auf Band aufnehmen; auf Band sprechen
  4. [C1] festes Gewebe im Körper, das Knochen in einem Gelenk verbindet
     - example: Beim Fußballspielen hat er sich ein Band im Knie gerissen.
     - collocations: sich ein Band reißen; sich die Bänder dehnen
     - labels: domain anatomy
**Lexeme 2: Band**, NOUN
- grammar: gender Neut; plural_class -e; countability Count; number Plur, mainly
- said: /ˈbant/ (de-DE)
- forms: Bandes [Case=Gen, Number=Sing] /ˈban.dəs/; Bande [Case=Nom, Number=Plur] /ˈban.də/
  1. [C1] enge Beziehung, die Menschen innerlich miteinander verbindet
     - example: Zwischen den beiden Familien bestehen seit vielen Jahren enge Bande.
     - collocations: zarte Bande knüpfen; familiäre Bande; die Bande der Freundschaft; enge Bande
     - labels: style elevated
- relations: confusable Bande (NOUN): the plural Bande looks like die Bande, a gang
**Lexeme 3: Band**, NOUN
- grammar: gender Masc; plural_class -¨e; countability Count
- said: /ˈbant/ (de-DE)
- forms: Bandes [Case=Gen, Number=Sing] /ˈban.dəs/; Bände [Case=Nom, Number=Plur] /ˈbɛn.də/
  1. [B2] einzelnes Buch, das zu einer Reihe oder einem größeren Werk gehört
     - example: Die Bibliothek besitzt alle zwölf Bände dieses alten Lexikons.
     - collocations: Bände sprechen; der erste Band; in drei Bänden erscheinen
**Lexeme 4: Band**, NOUN
- grammar: gender Fem; plural_class -s; countability Count
- said: /ˈbɛnt/ (de-DE)
- forms: Band [Case=Gen, Number=Sing] /ˈbɛnt/; Bands [Case=Nom, Number=Plur] /ˈbɛnts/
  1. [A2] Gruppe von Musikern, die zusammen vor allem Pop, Rock oder Jazz spielen
     - example: Mein Bruder spielt seit zwei Jahren Gitarre in einer Band.
     - collocations: in einer Band spielen; eine Band gründen; die Band tritt auf; eine Band live sehen

### 2. See

#### Entry A

**Lexeme 1: See**, NOUN
- grammar: gender Masc; plural_class -n; countability Count
- said: /ˈzeː/ (de-DE)
- forms: Sees [Case=Gen, Number=Sing] /ˈzeːs/; Seen [Case=Nom, Number=Plur] /ˈzeː.ən/
  1. [A1] größeres stehendes Gewässer, das ganz von Land umgeben ist
     - example: Im Sommer schwimmen wir fast jeden Tag im See.
     - collocations: im See baden; im See schwimmen; ein zugefrorener See; ein künstlicher See; ein tiefer See; auf dem See rudern
**Lexeme 2: See**, NOUN
- grammar: gender Fem; number Sing; countability Mass
- said: /ˈzeː/ (de-DE)
- forms: See [Case=Gen, Number=Sing] /ˈzeː/
  1. [B1] großes Gewässer aus salzigem Wasser, das weite Teile der Erde bedeckt
     - example: Mein Großvater ist viele Jahre lang zur See gefahren.
     - collocations: auf See; auf hoher See; zur See fahren; an die See fahren; in See stechen; raue See; ruhige See

#### Entry B

**Lexeme 1: See**, NOUN
- grammar: gender Masc; plural_class -n; countability Count
- said: /ˈzeː/ (de-DE)
- forms: Sees [Case=Gen, Number=Sing] /ˈzeːs/; Seen [Case=Nom, Number=Plur] /ˈzeː.ən/
  1. [A1] größeres stehendes Gewässer, das vollständig von Land umgeben ist
     - example: Nach der langen Wanderung schwimmen wir gern im kühlen See.
     - collocations: tiefer See; künstlicher See; zugefrorener See; im See schwimmen
**Lexeme 2: See**, NOUN
- grammar: gender Fem; number Sing
- said: /ˈzeː/ (de-DE)
- forms: See [Case=Gen, Number=Sing] /ˈzeː/
  1. [B1] große, zusammenhängende Fläche aus Salzwasser auf der Erde
     - example: Viele Familien verbringen ihren Sommerurlaub am liebsten an der See.
     - collocations: auf hoher See; in See stechen; zur See fahren; raue See; ruhige See; offene See; an die See fahren

### 3. umfahren

#### Entry A

**Lexeme 1: umfahren**, VERB
- grammar: conjugation strong; irregular True; auxiliary have; valency Tr; separable True; separable_prefix um; note stressed on um- and separable; compare inseparable umfáhren, to go around
- said: /ˈʊm.faː.ʁən/ (de-DE)
- forms: fährt um [Tense=Pres, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈfɛːɐt ˈʊm/; fuhr um [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈfuːɐ ˈʊm/; umgefahren [Tense=Past, VerbForm=Part] /ˈʊm.ɡə.faː.ʁən/
  1. [B2] mit einem Auto, Rad oder Ähnlichem jemanden oder etwas anstoßen und umwerfen
     - example: Pass auf, sonst fährst du noch das Schild um!
     - frames: jmdn./etw. umfahren
     - collocations: einen Fußgänger umfahren; ein Verkehrsschild umfahren
- relations: derived_from fahren (VERB)
**Lexeme 2: umfahren**, VERB
- grammar: conjugation strong; irregular True; auxiliary have; valency Tr; separable False; note stressed on -fah- and not separable; compare separable úmfahren, to knock down
- said: /ʊm.ˈfaː.ʁən/ (de-DE)
- forms: umfährt [Tense=Pres, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ʊm.ˈfɛːɐt/; umfuhr [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ʊm.ˈfuːɐ/; umfahren [Tense=Past, VerbForm=Part] /ʊm.ˈfaː.ʁən/
  1. [B2] sich mit einem Auto, Schiff oder Ähnlichem im Bogen um etwas herum bewegen
     - example: Wegen der Baustelle sollten Autofahrer die Innenstadt heute weiträumig umfahren.
     - frames: etw. umfahren
     - collocations: einen Stau umfahren; ein Hindernis umfahren; weiträumig umfahren; die Stadt umfahren
- relations: derived_from fahren (VERB)

#### Entry B

**Lexeme 1: umfahren**, VERB
- grammar: conjugation strong; auxiliary have; valency Tr; irregular True; separable False
- said: /ʊm.ˈfaː.ʁən/ (de-DE)
- forms: umfährt [Tense=Pres, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ʊm.ˈfɛːɐt/; umfuhr [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ʊm.ˈfuːɐ/; umfahren [Tense=Past, VerbForm=Part] /ʊm.ˈfaː.ʁən/
  1. [B2] mit einem Verkehrsmittel einen Bogen um etwas machen, um es zu meiden
     - example: Wegen der Baustelle mussten wir das gesamte Stadtzentrum weiträumig umfahren.
     - frames: etw. umfahren
     - collocations: einen Stau umfahren; eine Baustelle umfahren; ein Hindernis umfahren; eine Stadt umfahren; weiträumig umfahren
  2. [C1] sich mit einem Verkehrsmittel einmal vollständig rund um etwas bewegen
     - example: Mit dem Segelboot haben sie in drei Tagen die ganze Insel umfahren.
     - frames: etw. umfahren
     - collocations: eine Insel umfahren; einen See umfahren; ein Kap umfahren
- relations: derived_from fahren (VERB)
**Lexeme 2: umfahren**, VERB
- grammar: conjugation strong; auxiliary have; valency Tr; irregular True; separable True; separable_prefix um
- said: /ˈʊm.ˌfaː.ʁən/ (de-DE)
- forms: fährt um [Tense=Pres, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˌfɛːɐt ˈʊm/; fuhr um [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˌfuːɐ ˈʊm/; umgefahren [Tense=Past, VerbForm=Part] /ˈʊm.ɡə.ˌfaː.ʁən/
  1. [B2] jemanden oder etwas mit einem Verkehrsmittel anstoßen und dadurch zu Fall bringen
     - example: Pass auf, sonst fährst du beim Einparken noch den kleinen Pfosten um!
     - frames: jmdn./etw. umfahren
     - collocations: einen Fußgänger umfahren; einen Radfahrer umfahren; ein Schild umfahren; einen Pfosten umfahren
- relations: derived_from fahren (VERB)

### 4. modern

#### Entry A

**Lexeme 1: modern**, ADJ
- grammar: comparable True
- said: /mo.ˈdɛʁn/ (de-DE)
  1. [A2] dem neuesten Stand der Technik oder der Entwicklung entsprechend
     - example: Unsere Schule hat endlich moderne Computer für alle Klassen bekommen.
     - collocations: moderne Technik; modern eingerichtet; eine moderne Wohnung; moderne Methoden; die moderne Medizin
     - opposites: veraltet
  2. [A2] so, wie es gerade die Mode oder der Geschmack der Zeit verlangt
     - example: Meine Großmutter kleidet sich überraschend modern und jugendlich.
     - collocations: modern gekleidet; sich modern kleiden; moderne Frisur
     - opposites: altmodisch
  3. [B1] zur Gegenwart oder zur neueren Zeit gehörend, nicht zur Vergangenheit
     - example: Im zweiten Stock zeigt das Museum vor allem moderne Kunst.
     - collocations: moderne Kunst; moderne Literatur; moderne Musik; die moderne Gesellschaft; moderne Architektur
     - grammar: position Attr, mainly
- relations: confusable modern (VERB): same spelling, but the verb is stressed on the first syllable /ˈmoː.dɐn/ and means to rot
**Lexeme 2: modern**, VERB
- grammar: conjugation weak; auxiliary have; valency Intr; irregular False
- said: /ˈmoː.dɐn/ (de-DE)
- forms: moderte [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈmoː.dɐ.tə/; gemodert [Tense=Past, VerbForm=Part] /ɡə.ˈmoː.dɐt/
  1. [C1] durch Feuchtigkeit langsam faulen und dabei muffig riechen
     - example: Im feuchten Keller modert das alte Holz langsam vor sich hin.
     - collocations: vor sich hin modern
     - labels: style literary
- relations: derived_from Moder (NOUN); confusable modern (ADJ): same spelling, but the adjective is stressed on the second syllable /mo.ˈdɛʁn/ and means up to date

#### Entry B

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

### 5. Wort

#### Entry A

**Lexeme 1: Wort**, NOUN
- grammar: gender Neut; plural_class -¨er; countability Count; note plural Wörter for individual words, Worte for connected speech
- said: /ˈvɔʁt/ (de-DE)
- forms: Wortes [Case=Gen, Number=Sing] /ˈvɔʁ.təs/; Worts [Case=Gen, Number=Sing] /ˈvɔʁts/; Wörter [Case=Nom, Number=Plur] /ˈvœʁ.tɐ/; Worte [Case=Nom, Number=Plur] /ˈvɔʁ.tə/
  1. [A1] einzelne selbstständige Einheit einer Sprache beim Sprechen oder Schreiben
     - example: Ich kenne dieses Wort leider nicht und muss es nachschlagen.
     - collocations: ein Wort nachschlagen; ein Wort buchstabieren; ein Wort aussprechen; ein Wort übersetzen; Wort für Wort
  2. [A2] etwas Gesprochenes oder Geschriebenes als Ausdruck eines Gedankens oder Gefühls
     - example: Vielen Dank für deine freundlichen Worte nach dem schwierigen Gespräch.
     - collocations: kein Wort sagen; kein Wort verstehen; mit anderen Worten; ein paar Worte wechseln; die passenden Worte finden; klare Worte finden
  3. [B1] Möglichkeit oder Recht, in einer Runde oder Diskussion zu sprechen
     - example: In dieser lebhaften Runde kommt man nur schwer zu Wort.
     - frames: jmdm. das Wort erteilen; jmdm. ins Wort fallen; jmdm. das Wort entziehen
     - collocations: das Wort ergreifen; zu Wort kommen; ums Wort bitten; das Wort haben
     - grammar: number Sing
  4. [B1] festes Versprechen, auf das sich eine andere Person verlassen kann
     - example: Du kannst dich auf mich verlassen, ich halte mein Wort.
     - frames: jmdm. sein Wort geben; jmdn. beim Wort nehmen
     - collocations: sein Wort halten; sein Wort brechen; zu seinem Wort stehen; auf mein Wort
     - grammar: number Sing

#### Entry B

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

### 6. Bank

#### Entry A

**Lexeme 1: Bank**, NOUN
- grammar: gender Fem; plural_class -en; countability Count
- said: /ˈbaŋk/ (de-DE)
- forms: Bank [Case=Gen, Number=Sing] /ˈbaŋk/; Banken [Case=Nom, Number=Plur] /ˈbaŋ.kən/
  1. [A1] Unternehmen, das Geld verwaltet, Kredite vergibt und Zahlungen für Kunden ausführt
     - example: Ich muss heute noch zur Bank gehen und Bargeld abheben.
     - collocations: zur Bank gehen; Geld auf der Bank haben; Geld auf die Bank bringen; eine Bank überfallen
  2. [C1] Kasse oder Spielleitung beim Glücksspiel, gegen die alle anderen Spieler antreten
     - example: Bei diesem Kartenspiel gewinnt am Ende fast immer die Bank.
     - collocations: gegen die Bank spielen; die Bank sprengen
**Lexeme 2: Bank**, NOUN
- grammar: gender Fem; plural_class -¨e; countability Count
- said: /ˈbaŋk/ (de-DE)
- forms: Bank [Case=Gen, Number=Sing] /ˈbaŋk/; Bänke [Case=Nom, Number=Plur] /ˈbɛŋ.kə/
  1. [A1] lange Sitzgelegenheit, auf der mehrere Personen nebeneinander Platz finden
     - example: Im Park setzen wir uns gern auf eine sonnige Bank.
     - collocations: auf einer Bank sitzen; sich auf eine Bank setzen; eine Bank aufstellen
  2. [B2] Sitzplatz am Spielfeldrand für Spieler, die noch nicht eingesetzt werden
     - example: Nach seiner Verletzung saß der Stürmer das ganze Spiel auf der Bank.
     - collocations: auf der Bank sitzen; von der Bank kommen; auf der Bank bleiben
     - labels: domain sport

#### Entry B

**Lexeme 1: Bank**, NOUN
- grammar: gender Fem; plural_class -¨e; countability Count
- said: /ˈbaŋk/ (de-DE)
- forms: Bank [Case=Gen, Number=Sing] /ˈbaŋk/; Bänke [Case=Nom, Number=Plur] /ˈbɛŋ.kə/
  1. [A2] lange, schmale Sitzgelegenheit, auf der mehrere Personen nebeneinander sitzen können
     - example: Nach dem Spaziergang setzen wir uns auf eine Bank im Park.
     - frames: etw. auf die lange Bank schieben
     - collocations: sich auf eine Bank setzen; auf einer Bank sitzen; eine Bank im Park
  2. [B2] Platz am Rand des Spielfelds, an dem die Ersatzspieler sitzen
     - example: Der junge Stürmer saß das ganze Spiel über nur auf der Bank.
     - collocations: auf der Bank sitzen; von der Bank kommen; auf der Bank Platz nehmen
     - grammar: number Sing, mainly
**Lexeme 2: Bank**, NOUN
- grammar: gender Fem; plural_class -en; countability Count
- said: /ˈbaŋk/ (de-DE)
- forms: Bank [Case=Gen, Number=Sing] /ˈbaŋk/; Banken [Case=Nom, Number=Plur] /ˈbaŋ.kən/
  1. [A1] Unternehmen, das Geld verwahrt, verleiht und Zahlungen abwickelt; auch sein Gebäude
     - example: Morgen muss ich zur Bank, um ein neues Konto zu eröffnen.
     - collocations: zur Bank gehen; Geld auf der Bank haben; ein Konto bei der Bank eröffnen; einen Kredit bei der Bank aufnehmen; bei einer Bank arbeiten; Geld von der Bank abheben

### 7. E-Mail

#### Entry A

**Lexeme 1: E-Mail**, NOUN
- grammar: gender Fem; plural_class -s; by_variety {"de-AT": {"gender": "Neut"}, "de-CH": {"gender": "Neut"}}
- said: /ˈiː.meːl/ (de-DE)
- forms: E-Mail [Case=Gen, Number=Sing] /ˈiː.meːl/; E-Mails [Case=Nom, Number=Plur] /ˈiː.meːls/
  1. [A1] Brief oder Mitteilung, die man über das Internet an jemanden schickt
     - example: Bitte schick mir die Unterlagen morgen früh als E-Mail.
     - frames: E-Mail an + Akk; E-Mail von + Dat
     - collocations: eine E-Mail schreiben; eine E-Mail schicken; eine E-Mail bekommen; eine E-Mail beantworten; eine E-Mail weiterleiten; eine E-Mail löschen; eine E-Mail lesen
     - grammar: countability Count
  2. [A2] System, mit dem man Briefe und Mitteilungen über das Internet verschickt
     - example: Die meisten Kunden erreichen wir heute am schnellsten per E-Mail.
     - collocations: per E-Mail; über E-Mail
     - grammar: countability Mass; number Sing
- relations: confusable Email (NOUN): Email without the hyphen is enamel, a glassy coating, said /e.ˈmaːj/

#### Entry B

**Lexeme 1: E-Mail**, NOUN
- grammar: gender Fem; plural_class -s; countability Both; by_variety {"de-AT": {"gender": "Neut"}, "de-CH": {"gender": "Neut"}}
- said: /ˈiː.meːl/ (de-DE)
- forms: E-Mail [Case=Gen, Number=Sing] /ˈiː.meːl/; E-Mails [Case=Gen, Number=Sing] /ˈiː.meːls/ (de-AT, de-CH); E-Mails [Case=Nom, Number=Plur] /ˈiː.meːls/
  1. [A1] elektronische Nachricht, die über das Internet geschickt und empfangen wird
     - example: Gestern habe ich eine wichtige E-Mail von meiner Chefin bekommen.
     - frames: E-Mail von + Dat; E-Mail an + Akk
     - collocations: eine E-Mail schreiben; eine E-Mail schicken; eine E-Mail bekommen; eine E-Mail beantworten; eine E-Mail weiterleiten; eine E-Mail löschen
     - grammar: countability Count
  2. [A2] System zum elektronischen Versenden und Empfangen von Nachrichten über das Internet
     - example: Bitte schicken Sie uns Ihre Bewerbung einfach per E-Mail.
     - collocations: per E-Mail; per E-Mail schicken
     - grammar: countability Mass

### 8. Joghurt

#### Entry A

**Lexeme 1: Joghurt**, NOUN
- grammar: gender Masc; plural_class -s; countability Both; note often neuter in southern Germany; rarely feminine; by_variety {"de-AT": {"gender": "Neut"}, "de-CH": {"gender": "Neut"}}
- said: /ˈjoː.ɡʊʁt/ (de-DE), /ˈjɔ.ɡʊʁt/ (de-DE)
- spellings: Joghurt (de-DE, de-AT, de-CH); Jogurt (de-DE, de-AT, de-CH)
- forms: Joghurts [Case=Gen, Number=Sing] /ˈjoː.ɡʊʁts/; Joghurts [Case=Nom, Number=Plur] /ˈjoː.ɡʊʁts/
  1. [A1] cremiges, leicht säuerliches Lebensmittel, das aus Milch mit bestimmten Bakterien hergestellt wird
     - example: Zum Frühstück esse ich am liebsten Joghurt mit frischen Beeren und Honig.
     - collocations: ein Becher Joghurt; griechischer Joghurt; fettarmer Joghurt; stichfester Joghurt; cremiger Joghurt; Joghurt löffeln

#### Entry B

**Lexeme 1: Joghurt**, NOUN
- grammar: gender Masc; plural_class -s; countability Mass, mainly; note also neuter in Germany; in Austria also feminine; by_variety {"de-AT": {"gender": "Neut"}, "de-CH": {"gender": "Neut"}}
- said: /ˈjoː.ɡʊʁt/ (de-DE)
- forms: Joghurts [Case=Gen, Number=Sing] /ˈjoː.ɡʊʁts/; Joghurts [Case=Nom, Number=Plur] /ˈjoː.ɡʊʁts/
  1. [A1] dickflüssiges, leicht saures Lebensmittel aus Milch, die mit Bakterien behandelt wurde
     - example: Zum Frühstück esse ich gern Joghurt mit frischem Obst.
     - collocations: ein Becher Joghurt; griechischer Joghurt; fettarmer Joghurt; Joghurt mit Früchten; Joghurt essen

### 9. erinnern

#### Entry A

**Lexeme 1: erinnern**, VERB
- grammar: conjugation weak; auxiliary have; valency Both; irregular False
- said: /ɛɐ.ˈɪ.nɐn/ (de-DE)
- forms: erinnerte [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ɛɐ.ˈɪ.nɐ.tə/; erinnert [Tense=Past, VerbForm=Part] /ɛɐ.ˈɪ.nɐt/
  1. [A2] etwas Vergangenes im Gedächtnis haben oder wieder daran denken
     - example: An seinen Namen kann ich mich leider nicht mehr erinnern.
     - frames: sich erinnern an + Akk; sich erinnern, dass ...; sich erinnern, etw. getan zu haben
     - collocations: sich gut erinnern; sich genau erinnern; sich dunkel erinnern; sich gern erinnern; wenn ich mich recht erinnere; sich nicht mehr erinnern können
     - grammar: valency Refl; reflexive True
     - opposites: vergessen
  2. [B1] dafür sorgen, dass jemand an etwas denkt und es nicht vergisst
     - example: Kannst du mich morgen bitte an den Termin beim Arzt erinnern?
     - frames: jmdn. erinnern an + Akk; jmdn. daran erinnern, etw. zu tun; jmdn. daran erinnern, dass ...
     - collocations: an einen Termin erinnern; an eine Frist erinnern; rechtzeitig erinnern
     - grammar: valency Tr
  3. [B1] jemanden an eine Person oder Sache denken lassen, oft durch Ähnlichkeit
     - example: Dieser Geruch erinnert mich immer an die Ferien bei meiner Oma.
     - frames: an jmdn./etw. erinnern; jmdn. an jmdn./etw. erinnern
     - collocations: stark erinnern; entfernt erinnern; ein Denkmal erinnert
     - grammar: valency Both

#### Entry B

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

### 10. geil

#### Entry A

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

#### Entry B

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

### 11. doch

#### Entry A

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

#### Entry B

**Lexeme 1: doch**, PART
- said: /ˈdɔx/ (de-DE)
  1. [A2] verwendet, um an etwas zu erinnern, das dem Gesprächspartner eigentlich bekannt ist
     - example: Wir haben doch schon gestern genau über diesen Plan gesprochen.
  2. [A2] verwendet, um eine Bitte oder Aufforderung freundlicher oder dringlicher zu machen
     - example: Setz dich doch kurz hin und trink eine Tasse Tee.
  3. [A1] verwendet, um eine verneinte Frage oder Aussage entschieden zu bejahen
     - example: Du meinst, ich schaffe das nicht, aber doch, ich kann es.
  4. [B1] verwendet, um in einem Ausruf Erstaunen, Ärger oder einen Wunsch auszudrücken
     - example: Das darf doch nach all dieser Mühe wirklich nicht wahr sein!
**Lexeme 2: doch**, CONJ
- grammar: note coordinating conjunction; does not change word order in the following clause
- said: /ˈdɔx/ (de-DE)
  1. [A2] verwendet, um zwei Sätze oder Satzteile mit einem Gegensatz zu verbinden
     - example: Sie wollte pünktlich ankommen, doch der Zug hatte leider große Verspätung.
**Lexeme 3: doch**, ADV
- said: /ˈdɔx/ (de-DE)
  1. [B1] trotz eines Hindernisses, einer Schwierigkeit oder entgegen einer früheren Erwartung
     - example: Obwohl das Wetter schlecht war, gingen wir am Nachmittag doch spazieren.
     - collocations: doch noch; dann doch
