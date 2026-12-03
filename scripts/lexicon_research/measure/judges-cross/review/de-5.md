# German: entries to check (5 of 6)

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

### 45. E-Mail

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

### 46. See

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

### 47. Joghurt

**Lexeme 1: Joghurt**, NOUN
- grammar: gender Masc; plural_class -s; countability Mass, mainly; note also neuter in Germany; in Austria also feminine; by_variety {"de-AT": {"gender": "Neut"}, "de-CH": {"gender": "Neut"}}
- said: /ˈjoː.ɡʊʁt/ (de-DE)
- forms: Joghurts [Case=Gen, Number=Sing] /ˈjoː.ɡʊʁts/; Joghurts [Case=Nom, Number=Plur] /ˈjoː.ɡʊʁts/
  1. [A1] dickflüssiges, leicht saures Lebensmittel aus Milch, die mit Bakterien behandelt wurde
     - example: Zum Frühstück esse ich gern Joghurt mit frischem Obst.
     - collocations: ein Becher Joghurt; griechischer Joghurt; fettarmer Joghurt; Joghurt mit Früchten; Joghurt essen

### 48. modern

**Lexeme 1: modern**, ADJ
- grammar: comparable True
- said: /mo.ˈdɛʁn/ (de-DE)
  1. [A2] dem neuesten Stand der Technik und der Entwicklung entsprechend
     - example: Unsere neue Küche ist hell und sehr modern eingerichtet.
     - collocations: modern eingerichtet; moderne Technik; moderne Medizin; moderne Methoden; die moderne Gesellschaft; ein modernes Gebäude
     - opposites: altmodisch
  2. [B1] dem augenblicklichen Geschmack bei Kleidung und Aussehen entsprechend
     - example: Kurze Haare sind in diesem Sommer wieder modern.
     - collocations: modern gekleidet; wieder modern werden; moderne Kleidung
     - opposites: unmodern
  3. [B1] offen für die Ideen und Lebensweisen der heutigen Zeit
     - example: Meine Großeltern denken in vielen Fragen erstaunlich modern.
     - collocations: modern denken; moderne Ansichten
     - opposites: altmodisch
  4. [B1] zur neuesten Zeit in Kunst, Kultur oder Geschichte gehörend
     - example: Im Museum hängen vor allem Bilder der modernen Kunst.
     - collocations: moderne Kunst; moderne Literatur; moderne Musik; die moderne Architektur
- relations: confusable modern (VERB): spelled the same, but the verb modern 'to rot' is stressed on the first syllable
**Lexeme 2: modern**, VERB
- grammar: conjugation weak; auxiliary both; valency Intr; irregular False; note perfect with haben or sein, with no difference in meaning
- said: /ˈmoː.dɐn/ (de-DE)
- forms: moderte [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈmoː.dɐ.tə/; gemodert [Tense=Past, VerbForm=Part] /ɡə.ˈmoː.dɐt/
  1. [C1] durch Feuchtigkeit langsam faulen und dabei zerfallen
     - example: Im feuchten Keller modern alte Bücher und Kisten vor sich hin.
     - collocations: vor sich hin modern
- relations: derived_from Moder (NOUN); confusable modern (ADJ): spelled the same, but the adjective modern is stressed on the second syllable

### 49. Wort

**Lexeme 1: Wort**, NOUN
- grammar: gender Neut; countability Count; plural_class -¨er
- said: /ˈvɔʁt/ (de-DE)
- forms: Wortes [Case=Gen, Number=Sing] /ˈvɔʁ.təs/; Worts [Case=Gen, Number=Sing] /ˈvɔʁts/; Wörter [Case=Nom, Number=Plur] /ˈvœʁ.tɐ/
  1. [A1] kleinste selbstständige Einheit einer Sprache mit eigener Bedeutung oder grammatischer Funktion
     - example: Das Wort für dieses Tier hat nur eine Silbe.
     - frames: Wort für + Akk
     - collocations: ein Wort nachschlagen; ein Wort buchstabieren; ein Wort falsch schreiben; ein Wort richtig aussprechen; ein unbekanntes Wort; Wort für Wort
**Lexeme 2: Wort**, NOUN
- grammar: gender Neut; plural_class -e
- said: /ˈvɔʁt/ (de-DE)
- forms: Wortes [Case=Gen, Number=Sing] /ˈvɔʁ.təs/; Worts [Case=Gen, Number=Sing] /ˈvɔʁts/; Worte [Case=Nom, Number=Plur] /ˈvɔʁ.tə/
  1. [B1] etwas Gesagtes oder Geschriebenes, das als zusammenhängende Äußerung verstanden wird
     - example: Ihre tröstenden Worte haben mir in dieser Zeit sehr geholfen.
     - collocations: mit anderen Worten; die richtigen Worte finden; ein paar Worte sagen; tröstende Worte; ein klärendes Wort; kein Wort sagen
  2. [B2] Recht, in einer Gesprächsrunde oder Versammlung selbst zu sprechen
     - example: Nach der Pause erteilte die Vorsitzende mir das Wort.
     - frames: jmdm. das Wort erteilen; jmdm. das Wort entziehen
     - collocations: das Wort ergreifen; das Wort haben; um das Wort bitten; zu Wort kommen; sich zu Wort melden
     - grammar: number Sing
  3. [B2] feste Zusage, dass etwas wahr ist oder geschehen wird
     - example: Du hast mir dein Wort gegeben, dass du niemandem davon erzählst.
     - frames: jmdm. sein Wort geben, dass ...
     - collocations: sein Wort halten; sein Wort brechen; auf sein Wort vertrauen
     - grammar: number Sing

### 50. doch

**Lexeme 1: doch**, PART
- said: /ˈdɔx/ (de-DE: when emphasized), /dɔx/ (de-DE: weak form, usual in running speech)
  1. [A2] zur Erinnerung an etwas, das man für bekannt oder offensichtlich hält
     - example: Du weißt doch, dass der Laden montags geschlossen ist.
  2. [A2] um jemanden zu etwas zu ermuntern oder ihn darum zu bitten
     - example: Komm doch morgen etwas früher, dann essen wir zusammen.
  3. [B1] zum Ausdruck von Überraschung, Zweifel oder Ärger über etwas
     - example: Das kann doch nicht wahr sein, schon wieder ein Ausfall!
  4. [B2] zur Angabe eines Grundes für das, was gerade gesagt wurde
     - example: Wir blieben zu Hause, war es doch draußen schon dunkel.
     - grammar: note Usually in a following clause with the finite verb first.
  5. [B1] zum Ausdruck eines starken Wunsches nach etwas, das gerade nicht so ist
     - example: Hätte ich doch bloß früher auf dich gehört!
     - collocations: doch bloß; doch nur
  6. [B1] um nach etwas zu fragen, das einem gerade nicht einfällt
     - example: Wie hieß doch gleich die Straße hinter dem Bahnhof?
     - collocations: doch gleich
**Lexeme 2: doch**, CONJ
- said: /ˈdɔx/ (de-DE)
  1. [B1] zur Verbindung von Aussagen oder Ausdrücken, die einen Gegensatz bilden
     - example: Ich wollte früher losfahren, doch mein Fahrrad hatte einen Platten.
**Lexeme 3: doch**, ADV
- said: /ˈdɔx/ (de-DE)
  1. [A2] entgegen dem, was vorher gesagt wurde oder zu erwarten war
     - example: Sie wollte zu Hause bleiben, kam dann aber doch mit.
     - collocations: dann doch; doch noch; am Ende doch
**Lexeme 4: doch**, INTJ
- said: /ˈdɔx/ (de-DE)
  1. [A1] zur Bejahung einer verneinten Frage oder zum Widerspruch gegen eine verneinte Aussage
     - example: Doch, ich habe gestern bezahlt und sogar den Beleg aufgehoben.

### 51. erinnern

**Lexeme 1: erinnern**, VERB
- grammar: conjugation weak; auxiliary have; valency Both; irregular False
- said: /ɛɐ.ˈɪ.nɐn/ (de-DE)
- forms: erinnerte [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ɛɐ.ˈɪ.nɐ.tə/; erinnert [Tense=Past, VerbForm=Part] /ɛɐ.ˈɪ.nɐt/
  1. [A2] jemanden oder etwas aus der Vergangenheit noch im Gedächtnis haben
     - example: Ich erinnere mich noch gut an meinen ersten Schultag.
     - frames: sich erinnern an + Akk; sich erinnern, dass ...
     - collocations: sich gut erinnern; sich genau erinnern; sich dunkel erinnern; sich kaum erinnern; sich gern erinnern; wenn ich mich recht erinnere; soweit ich mich erinnere
     - grammar: valency Refl; reflexive True; note in elevated style also with the genitive: sich jmds./einer Sache erinnern
     - opposites: vergessen
  2. [A2] jemanden dazu bringen, an etwas zu denken und es nicht zu vergessen
     - example: Erinnere mich bitte morgen daran, die Rechnung zu bezahlen.
     - frames: jmdn. erinnern an + Akk; jmdn. daran erinnern, etw. zu tun; jmdn. daran erinnern, dass ...
     - collocations: an einen Termin erinnern; an ein Versprechen erinnern
     - grammar: valency Tr
  3. [B1] jemanden wegen einer Ähnlichkeit an eine andere Person oder Sache denken lassen
     - example: Der junge Schauspieler erinnert mich stark an seinen Vater.
     - frames: jmdn. erinnern an + Akk; erinnern an + Akk
     - collocations: stark erinnern; entfernt erinnern
     - grammar: valency Tr; note the person is often left out: etw. erinnert an etw.
  4. [B2] dafür sorgen, dass ein vergangenes Ereignis oder ein Mensch nicht vergessen wird
     - example: Eine kleine Tafel am Eingang erinnert an die Gründer der Schule.
     - frames: erinnern an + Akk
     - collocations: an die Opfer erinnern
     - grammar: valency Intr

### 52. Bank

**Lexeme 1: Bank**, NOUN
- grammar: gender Fem; plural_class -en; countability Count
- said: /ˈbaŋk/ (de-DE)
- forms: Bank [Case=Gen, Number=Sing] /ˈbaŋk/; Banken [Case=Nom, Number=Plur] /ˈbaŋ.kən/
  1. [A1] Unternehmen, das Geld aufbewahrt, Kredite vergibt und Zahlungen abwickelt
     - example: Für die neue Wohnung müssen wir einen Kredit bei der Bank aufnehmen.
     - collocations: Geld auf die Bank bringen; Geld von der Bank abheben; ein Konto bei einer Bank eröffnen; einen Kredit bei einer Bank aufnehmen; bei einer Bank arbeiten; zur Bank gehen
**Lexeme 2: Bank**, NOUN
- grammar: gender Fem; plural_class -¨e; countability Count
- said: /ˈbaŋk/ (de-DE)
- forms: Bank [Case=Gen, Number=Sing] /ˈbaŋk/; Bänke [Case=Nom, Number=Plur] /ˈbɛŋ.kə/
  1. [A2] lange Sitzgelegenheit, auf der mehrere Personen nebeneinander Platz haben
     - example: Im Schatten der alten Bäume habe ich eine freie Bank zum Ausruhen gefunden.
     - collocations: sich auf eine Bank setzen; auf einer Bank sitzen; auf einer Bank Platz nehmen; hölzerne Bank
  2. [B2] Platz für die Ersatzspieler am Rand des Spielfelds oder diese Spieler zusammen
     - example: Trotz guter Leistungen im Training blieb die Torhüterin heute auf der Bank.
     - collocations: auf der Bank sitzen; auf der Bank bleiben; von der Bank kommen

### 53. umfahren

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

### 54. geil

**Lexeme 1: geil**, ADJ
- grammar: comparable True
- said: /ˈɡaɪl/ (de-DE)
  1. [A2] so gut, dass es einen begeistert
     - example: Beim Konzert gestern war die Stimmung richtig geil.
     - frames: etw. geil finden
     - collocations: einfach nur geil; eine geile Zeit haben; eine geile Stimmung; ein geiler Song
     - labels: formality slang
  2. [B1] von starkem Verlangen nach Sex erfüllt
     - example: Wenn du mich so küsst, machst du mich geil.
     - frames: jmdn. geil machen; geil auf + Akk
     - collocations: geil werden; ein geiler Blick
     - labels: formality informal, attitude vulgar
  3. [B1] körperlich so anziehend, dass man bei anderen sexuelles Verlangen weckt
     - example: In dieser engen Jeans findet sie ihn besonders geil.
     - frames: jmdn. geil finden
     - collocations: ein geiler Körper
     - labels: formality informal, attitude vulgar
  4. [B2] von dem starken Wunsch erfüllt, etwas Bestimmtes zu bekommen
     - example: Er ist so geil auf Aufmerksamkeit, dass er jedes Interview annimmt.
     - frames: geil auf + Akk
     - collocations: geil auf Macht; geil auf Geld
     - labels: formality informal, attitude disapproving, figurative True

### 55. Band

**Lexeme 1: Band**, NOUN
- grammar: gender Fem; plural_class -s; countability Count
- said: /ˈbɛnt/ (de-DE)
- forms: Band [Case=Gen, Number=Sing] /ˈbɛnt/; Bands [Case=Nom, Number=Plur] /ˈbɛnts/
  1. [A2] Gruppe von Musikern, die gemeinsam moderne Musik spielen
     - example: Seit zwei Jahren singen wir zusammen in einer kleinen Band aus unserer Stadt.
     - collocations: eine Band gründen; in einer Band spielen; in einer Band singen
**Lexeme 2: Band**, NOUN
- grammar: gender Neut; plural_class -¨er; countability Count
- said: /ˈbant/ (de-DE)
- forms: Bandes [Case=Gen, Number=Sing] /ˈban.dəs/; Bänder [Case=Nom, Number=Plur] /ˈbɛn.dɐ/
  1. [B1] langer, schmaler Streifen aus biegsamem Material zum Zusammenhalten, Befestigen oder Schmücken
     - example: Sie trägt heute ein rotes Band im Haar.
     - collocations: ein Band im Haar tragen; ein Band durchschneiden; ein seidenes Band
  2. [B1] bewegliche Bahn einer Anlage, auf der Gegenstände oder Waren automatisch transportiert werden
     - example: Legen Sie Ihre Einkäufe an der Kasse bitte einzeln aufs Band.
     - collocations: Waren aufs Band legen; am Band arbeiten; vom Band laufen
  3. [B2] magnetischer Streifen zum Aufnehmen, Speichern und Abspielen von Tönen oder Bildern
     - example: Das gesamte Gespräch wurde mit Erlaubnis des Gastes auf Band aufgenommen.
     - collocations: auf Band aufnehmen; aufs Band sprechen; Musik vom Band
  4. [B2] fester Strang aus Gewebe im Körper, der besonders Gelenke stützt und zusammenhält
     - example: Beim Training bin ich umgeknickt und habe mir ein Band am Knöchel gerissen.
     - collocations: sich ein Band reißen; die Bänder überdehnen
     - labels: domain anatomy
- relations: derived_from binden (VERB)
**Lexeme 3: Band**, NOUN
- grammar: gender Masc; plural_class -¨e; countability Count
- said: /ˈbant/ (de-DE)
- forms: Bandes [Case=Gen, Number=Sing] /ˈban.dəs/; Bände [Case=Nom, Number=Plur] /ˈbɛn.də/
  1. [B1] einzelnes Buch, besonders als Teil eines größeren Werkes oder einer Reihe
     - example: Den dritten Band dieser Reihe leihe ich mir morgen in der Bibliothek aus.
     - collocations: der erste Band; ein schmaler Band; ein Werk in mehreren Bänden; in mehreren Bänden erscheinen
- relations: derived_from binden (VERB)
**Lexeme 4: Band**, NOUN
- grammar: gender Neut; plural_class -e; countability Count
- said: /ˈbant/ (de-DE)
- forms: Bandes [Case=Gen, Number=Sing] /ˈban.dəs/; Bande [Case=Nom, Number=Plur] /ˈban.də/
  1. [C1] enge innere Beziehung der Zusammengehörigkeit zwischen Menschen oder Gruppen
     - example: Durch die gemeinsame Reise entstand ein enges Band zwischen den beiden Familien.
     - frames: Band zwischen + Dat
     - collocations: ein enges Band; ein starkes Band; familiäre Bande; freundschaftliche Bande; das Band der Freundschaft; Bande knüpfen
     - labels: style elevated
- relations: derived_from binden (VERB); confusable Bande (NOUN): the plural die Bande 'ties' looks and sounds like singular die Bande 'gang'
