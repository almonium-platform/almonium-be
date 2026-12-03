# German: entries to check (6 of 6)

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

### 56. Joghurt

**Lexeme 1: Joghurt**, NOUN
- grammar: gender Masc; plural_class -s; countability Mass, mainly; by_variety {"de-AT": {"gender": "Neut"}, "de-CH": {"gender": "Neut"}}; note the plural is used for portions or kinds; in eastern Austria colloquially also feminine (die Joghurt)
- said: /ˈjoː.ɡʊʁt/ (de-DE)
- forms: Joghurts [Case=Gen, Number=Sing] /ˈjoː.ɡʊʁts/; Joghurts [Case=Nom, Number=Plur] /ˈjoː.ɡʊʁts/
  1. [A1] cremiges, leicht saures Lebensmittel, das mit Bakterien aus Milch hergestellt wird
     - example: Zum Frühstück esse ich gern Joghurt mit frischem Obst und Nüssen.
     - collocations: ein Becher Joghurt; fettarmer Joghurt; griechischer Joghurt; Joghurt löffeln

### 57. erinnern

**Lexeme 1: erinnern**, VERB
- grammar: conjugation weak; auxiliary have; irregular False; separable False
- said: /ɛɐ.ˈɪ.nɐn/ (de-DE)
- forms: erinnerte [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ɛɐ.ˈɪ.nɐ.tə/; erinnert [Tense=Past, VerbForm=Part] /ɛɐ.ˈɪ.nɐt/
  1. [A2] jemanden oder etwas von früher wieder im Gedächtnis haben
     - example: An meinen ersten Schultag kann ich mich noch genau erinnern.
     - frames: sich erinnern an + Akk; sich daran erinnern, dass ...
     - collocations: sich noch gut erinnern; sich genau erinnern; sich lebhaft erinnern; sich nur dunkel erinnern
     - grammar: valency Refl; note The accusative reflexive pronoun marks the person who remembers.
     - opposites: vergessen
  2. [A2] jemanden dazu bringen, wieder an eine Person oder Sache zu denken
     - example: Erinnere mich bitte morgen daran, die Bücher zurückzugeben.
     - frames: jmdn. erinnern an + Akk; jmdn. daran erinnern, etw. zu tun; jmdn. daran erinnern, dass ...; erinnern an + Akk
     - collocations: an einen Termin erinnern; an ein Versprechen erinnern; an die Opfer erinnern
     - grammar: valency Both
  3. [B1] einer Person oder Sache so ähnlich sein, dass man an sie denkt
     - example: Mit ihrem Lachen erinnert sie mich an meine Schwester.
     - frames: jmd./etw. erinnert an + Akk; jmd./etw. erinnert jmdn. an + Akk
     - collocations: entfernt an einen Walzer erinnern
     - grammar: valency Both

### 58. Band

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

### 59. E-Mail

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

### 60. Bank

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

### 61. See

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

### 62. modern

**Lexeme 1: modern**, ADJ
- grammar: comparable True
- said: /mo.ˈdɛʁn/ (de-DE)
  1. [A2] auf dem neuesten Stand des Wissens oder der Entwicklung
     - example: Mit modernen Geräten lässt sich die Krankheit früher erkennen.
     - collocations: moderne Technik; moderne Geräte; moderne Medizin; moderne Methoden
     - opposites: veraltet
  2. [A2] dem Geschmack entsprechend, der zu einer bestimmten Zeit besonders beliebt ist
     - example: Als meine Mutter jung war, waren weite Hosen modern.
     - collocations: wieder modern werden; moderne Kleidung; eine moderne Frisur; sich modern kleiden
     - opposites: unmodern
  3. [B1] zur Gegenwart oder zu einer neueren Epoche gehörend
     - example: Im oberen Stockwerk hängt moderne Kunst neben Gemälden aus dem Mittelalter.
     - collocations: die moderne Gesellschaft; die moderne Welt; der moderne Mensch; moderne Kunst; moderne Literatur
     - grammar: comparable False
**Lexeme 2: modern**, VERB
- grammar: conjugation weak; auxiliary have; valency Intr; irregular False
- said: /ˈmoː.dɐn/ (de-DE)
- forms: moderte [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈmoː.dɐ.tə/; gemodert [Tense=Past, VerbForm=Part] /ɡə.ˈmoː.dɐt/
  1. [C1] durch Feuchtigkeit langsam faulen und dabei zerfallen
     - example: Unter der feuchten Erde modern die alten Holzbalken.
     - collocations: vor sich hin modern; moderndes Holz; moderndes Laub
- relations: derived_from Moder (NOUN)

### 63. doch

**Lexeme 1: doch**, PART
- said: /ˈdɔx/ (de-DE)
  1. [A2] verwendet, um an etwas Bekanntes zu erinnern, Zustimmung zu erwarten oder leicht zu widersprechen
     - example: Ich habe dir doch gestern schon gesagt, dass ich heute länger arbeiten muss.
     - grammar: note unstressed inside a statement
  2. [A2] verwendet, um eine Bitte, einen Vorschlag oder eine Aufforderung freundlicher oder dringender zu machen
     - example: Setz dich doch kurz zu uns und trink in Ruhe eine Tasse Kaffee.
     - grammar: note unstressed inside an imperative or suggestion
  3. [A1] verwendet, um auf eine negative Frage oder Aussage positiv zu antworten
     - example: Doch, ich habe sehr wohl gemerkt, dass heute etwas nicht in Ordnung ist.
     - grammar: note always stressed
  4. [B2] verwendet, um einen starken Wunsch, Überraschung oder Ärger deutlich auszudrücken
     - example: Wäre unser Zug heute Morgen doch bloß pünktlich am Bahnhof abgefahren!
     - grammar: note unstressed inside a wish or exclamation
**Lexeme 2: doch**, ADV
- grammar: note usually stressed
- said: /ˈdɔx/ (de-DE)
  1. [A2] trotz eines Hindernisses, eines Zweifels oder einer anderen Erwartung
     - example: Am Anfang regnete es stark, aber später schien dann doch noch die Sonne.
     - collocations: doch noch; dann doch; also doch
**Lexeme 3: doch**, CONJ
- said: /ˈdɔx/ (de-DE)
  1. [B1] verwendet, um einen Gegensatz oder eine Einschränkung zu etwas vorher Gesagtem auszudrücken
     - example: Ihr sucht schon seit einer Stunde nach dem Schlüssel, doch er bleibt verschwunden.

### 64. Wort

**Lexeme 1: Wort**, NOUN
- grammar: gender Neut; plural_class -¨er; countability Count
- said: /ˈvɔʁt/ (de-DE)
- forms: Wortes [Case=Gen, Number=Sing] /ˈvɔʁ.təs/; Worts [Case=Gen, Number=Sing] /ˈvɔʁts/; Wörter [Case=Nom, Number=Plur] /ˈvœʁ.tɐ/
  1. [A1] kleinste selbstständige Einheit einer Sprache, die eine eigene Bedeutung oder Funktion hat
     - example: Im Unterricht lernen wir jede Woche zwanzig neue Wörter für den Alltag.
     - frames: Wort für + Akk
     - collocations: Wort für Wort; ein Wort nachschlagen; ein Wort buchstabieren; ein Wort aussprechen; Wörter lernen
**Lexeme 2: Wort**, NOUN
- grammar: gender Neut; plural_class -e; countability Count
- said: /ˈvɔʁt/ (de-DE)
- forms: Wortes [Case=Gen, Number=Sing] /ˈvɔʁ.təs/; Worts [Case=Gen, Number=Sing] /ˈvɔʁts/; Worte [Case=Nom, Number=Plur] /ˈvɔʁ.tə/
  1. [B1] gesprochene oder geschriebene Äußerung, mit der jemand einen Gedanken oder ein Gefühl ausdrückt
     - example: Ich danke dir herzlich für deine offenen und ehrlichen Worte.
     - collocations: mit anderen Worten; in Worte fassen; in eigenen Worten; mit einem Wort; die richtigen Worte finden; tröstende Worte; offene Worte
  2. [B2] Gelegenheit oder Recht, sich in einer Runde oder Diskussion zu äußern
     - example: Nach der Pause ergriff die Vorsitzende sofort das Wort und eröffnete die Debatte.
     - collocations: zu Wort kommen; sich zu Wort melden; das Wort ergreifen; ums Wort bitten; das Wort führen
     - grammar: number Sing
  3. [B2] feste persönliche Zusicherung oder verbindliches Versprechen gegenüber einer anderen Person
     - example: Wenn du jemandem dein Wort gibst, musst du es auch unbedingt halten.
     - collocations: sein Wort halten; sein Wort brechen; sein Wort geben; aufs Wort glauben; beim Wort nehmen
     - grammar: number Sing

### 65. geil

**Lexeme 1: geil**, ADJ
- grammar: comparable True
- said: /ˈɡaɪl/ (de-DE)
  1. [B1] besonders gut und geeignet, Begeisterung oder große Freude auszulösen
     - example: Auf dem Konzert gestern war die Stimmung richtig geil.
     - collocations: eine geile Zeit; eine geile Party; ein geiles Gefühl; ein geiler Sound; eine geile Idee
     - labels: formality informal
     - opposites: ungeil
  2. [B2] von einem starken sexuellen Verlangen erfüllt
     - example: Ich werde schon geil, wenn ich nur an dich denke.
     - frames: jmdn. geil machen
     - collocations: geil werden
     - labels: formality informal
  3. [B2] sexuell anziehend und geeignet, bei jemandem Lust zu wecken
     - example: Ich finde dich in diesem engen Kleid ziemlich geil.
     - collocations: ein geiler Körper; ein geiler Hintern
     - labels: formality informal
  4. [B2] stark darauf aus, etwas zu bekommen oder zu erleben
     - example: Nach dem Sieg sind wir alle geil auf das Finale.
     - frames: geil auf + Akk
     - collocations: geil auf Macht sein
     - labels: formality informal, figurative True
**Lexeme 2: geil**, ADV
- said: /ˈɡaɪl/ (de-DE)
  1. [B1] auf eine besonders gute und beeindruckende Weise
     - example: Ihr habt den letzten Song gestern richtig geil gespielt.
     - collocations: geil klingen
     - labels: formality informal
- relations: adverb_of geil (ADJ)
**Lexeme 3: geil**, INTJ
- said: /ˈɡaɪl/ (de-DE)
  1. [B1] Ausruf, mit dem man Freude oder Begeisterung über etwas ausdrückt
     - example: Du hast noch zwei Karten für Samstag bekommen, geil!
     - labels: formality informal

### 66. umfahren

**Lexeme 1: umfahren**, VERB
- grammar: conjugation strong; auxiliary have; valency Tr; irregular True; separable True; separable_prefix um; note stressed on um- and separable, unlike umfahren 'to drive around'
- said: /ˈʊm.faː.ʁən/ (de-DE)
- forms: fährt um [Tense=Pres, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈfɛːɐt ˈʊm/; fuhr um [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈfuːɐ ˈʊm/; umgefahren [Tense=Past, VerbForm=Part] /ˈʊm.ɡə.faː.ʁən/
  1. [B2] jemanden oder etwas mit einem Fahrzeug anstoßen und zu Boden werfen
     - example: Der betrunkene Mann hat gestern Nacht ein Verkehrsschild umgefahren.
     - frames: jmdn./etw. umfahren
     - collocations: einen Fußgänger umfahren; ein Verkehrsschild umfahren
- relations: derived_from fahren (VERB)
**Lexeme 2: umfahren**, VERB
- grammar: conjugation strong; auxiliary have; valency Tr; irregular True; separable False; note stressed on -fah- and inseparable, unlike umfahren 'to knock down'
- said: /ʊm.ˈfaː.ʁən/ (de-DE)
- forms: umfährt [Tense=Pres, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ʊm.ˈfɛːɐt/; umfuhr [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ʊm.ˈfuːɐ/; umfahren [Tense=Past, VerbForm=Part] /ʊm.ˈfaː.ʁən/
  1. [B2] sich mit einem Fahrzeug in einem Bogen um etwas herumbewegen
     - example: Wegen der Baustelle umfahren wir die Innenstadt lieber weiträumig.
     - frames: etw. umfahren
     - collocations: ein Hindernis umfahren; einen Stau umfahren; etwas weiträumig umfahren; eine Baustelle umfahren
- relations: derived_from fahren (VERB)
