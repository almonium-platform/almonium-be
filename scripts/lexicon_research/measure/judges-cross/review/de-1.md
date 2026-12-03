# German: entries to check (1 of 6)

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

### 1. erinnern

**Lexeme 1: erinnern**, VERB
- grammar: conjugation weak; auxiliary have; irregular False; separable False
- said: /ɛɐ.ˈɪ.nɐn/ (de-DE)
- forms: erinnerte [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ɛɐ.ˈɪ.nɐ.tə/; erinnert [Tense=Past, VerbForm=Part] /ɛɐ.ˈɪ.nɐt/
  1. [A2] etwas von früher noch wissen oder wieder im Gedächtnis haben
     - example: Ich erinnere mich noch gut an unseren ersten gemeinsamen Urlaub.
     - frames: sich erinnern an + Akk; sich erinnern, dass ...; etw. erinnern
     - collocations: sich noch gut erinnern; sich dunkel erinnern; sich lebhaft erinnern; sich genau erinnern
     - grammar: valency Refl; note Sich marks recall, which also takes a direct object without sich chiefly in northern Germany.
     - opposites: vergessen
  2. [A2] jemandem etwas wieder ins Gedächtnis rufen
     - example: Bitte erinnere mich morgen daran, die Rechnung zu bezahlen.
     - frames: jmdn. erinnern an + Akk; jmdn. daran erinnern, etw. zu tun; jmdn. daran erinnern, dass ...
     - collocations: an einen Termin erinnern; an eine Frist erinnern; an ein Versprechen erinnern
     - grammar: valency Tr
  3. [B1] wegen einer Ähnlichkeit den Gedanken an jemanden oder etwas wecken
     - example: Die Form der Wolke erinnert mich an einen schlafenden Hund.
     - frames: jmd./etw. erinnert an + Akk; jmd./etw. erinnert jmdn. an + Akk
     - grammar: valency Tr

### 2. Bank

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

### 3. E-Mail

**Lexeme 1: E-Mail**, NOUN
- grammar: gender Fem; plural_class -s; by_variety {"de-AT": {"gender": "Neut"}, "de-CH": {"gender": "Neut"}}
- said: /ˈiː.meːl/ (de-DE)
- forms: E-Mail [Case=Gen, Number=Sing] /ˈiː.meːl/; E-Mails [Case=Nom, Number=Plur] /ˈiː.meːls/
  1. [A1] Nachricht, die man mit dem Computer über das Internet an jemanden schickt
     - example: Ich schreibe dir morgen eine E-Mail mit allen Informationen.
     - frames: E-Mail an + Akk; E-Mail von + Dat
     - collocations: eine E-Mail schreiben; eine E-Mail schicken; eine E-Mail senden; eine E-Mail bekommen; eine E-Mail erhalten; eine E-Mail beantworten; eine E-Mail weiterleiten; E-Mails abrufen; E-Mails checken
     - grammar: countability Count
  2. [A2] System, mit dem man Nachrichten über das Internet schickt und empfängt
     - example: Bitte schicken Sie uns Ihre Unterlagen bis Freitag per E-Mail.
     - collocations: per E-Mail; via E-Mail
     - grammar: countability Mass
- relations: confusable Email (NOUN): E-Mail is often misspelled Email, which is a different word meaning enamel

### 4. See

**Lexeme 1: See**, NOUN
- grammar: gender Masc; plural_class -n; countability Count
- said: /ˈzeː/ (de-DE)
- forms: Sees [Case=Gen, Number=Sing] /ˈzeːs/; Seen [Case=Nom, Number=Plur] /ˈzeː.ən/
  1. [A2] große Wasserfläche, die auf allen Seiten von Land umgeben ist
     - example: Im Sommer schwimmen wir jeden Abend im See hinter dem Dorf.
     - collocations: im See baden; im See schwimmen; über den See fahren; ein künstlicher See; ein zugefrorener See; ein stiller See; ein tiefer See
**Lexeme 2: See**, NOUN
- grammar: gender Fem; number Sing
- said: /ˈzeː/ (de-DE)
- forms: See [Case=Gen, Number=Sing] /ˈzeː/
  1. [B1] großes salziges Gewässer, das weite Teile der Erde bedeckt
     - example: Wir fahren im August für zwei Wochen an die See.
     - collocations: auf hoher See; in See stechen; zur See fahren; an die See fahren; auf See sein; raue See; stürmische See; ruhige See

### 5. Joghurt

**Lexeme 1: Joghurt**, NOUN
- grammar: gender Masc; plural_class -s; countability Mass, mainly; by_variety {"de-AT": {"gender": "Neut"}, "de-CH": {"gender": "Neut"}}; note Feminine usage also occurs in parts of Austria.
- said: /ˈjoː.ɡʊʁt/ (de-DE), /ˈjɔ.ɡʊʁt/ (de-DE)
- spellings: Joghurt (de-DE, de-AT, de-CH); Jogurt (de-DE, de-AT, de-CH)
- forms: Joghurts [Case=Gen, Number=Sing] /ˈjoː.ɡʊʁts/; Joghurts [Case=Nom, Number=Plur] /ˈjoː.ɡʊʁts/; Joghurte [Case=Nom, Number=Plur] /ˈjoː.ɡʊʁ.tə/
  1. [A1] leicht säuerliches Lebensmittel aus Milch, die durch bestimmte Bakterien dick wird
     - example: Zum Frühstück esse ich Joghurt mit frischen Beeren.
     - collocations: ein Becher Joghurt; stichfester Joghurt; fettarmer Joghurt; griechischer Joghurt; Joghurt mit Früchten

### 6. Wort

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

### 7. geil

**Lexeme 1: geil**, ADJ
- grammar: comparable True
- said: /ˈɡaɪl/ (de-DE)
  1. [B1] besonders gut, beeindruckend oder große Begeisterung auslösend
     - example: Am Wochenende haben wir am See eine richtig geile Party gefeiert.
     - labels: formality informal
  2. [B2] sexuell stark erregt oder voller Verlangen nach Sex
     - example: Deine zärtlichen Berührungen am Hals machen mich jedes Mal sofort geil.
     - frames: jmd. ist geil auf + Akk; jmdn. geil machen
     - labels: formality informal, attitude vulgar
  3. [B2] übermäßig begierig danach, etwas Bestimmtes zu bekommen oder zu erleben
     - example: Er denkt kaum an gute Arbeit und ist nur geil auf Ruhm.
     - frames: jmd. ist geil auf + Akk
     - labels: formality informal, attitude disapproving, figurative True
     - grammar: position Pred

### 8. doch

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

### 9. modern

**Lexeme 1: modern**, ADJ
- grammar: comparable True
- said: /mo.ˈdɛʁn/ (de-DE)
  1. [A2] dem heutigen Stand der Entwicklung in einem Bereich entsprechend
     - example: Mit modernen Geräten können wir den Stromverbrauch genauer messen.
     - collocations: moderne Technik; moderne Medizin; moderne Methoden; eine moderne Gesellschaft; eine moderne Infrastruktur
     - opposites: veraltet
  2. [A2] dem Stil entsprechend, der gerade bei vielen Menschen beliebt ist
     - example: Diese weiten Hosen waren schon vor dreißig Jahren modern.
     - collocations: wieder modern sein; modern werden; eine moderne Frisur; moderne Kleidung
     - opposites: unmodern
  3. [B2] zu einer jüngeren Epoche oder Entwicklungsstufe gehörend
     - example: Das Museum zeigt moderne Kunst aus der ersten Hälfte des zwanzigsten Jahrhunderts.
     - collocations: moderne Kunst; moderne Literatur; moderne Geschichte
     - grammar: comparable False
**Lexeme 2: modern**, ADV
- said: /mo.ˈdɛʁn/ (de-DE)
  1. [B1] auf eine Weise, die dem heutigen Stand der Entwicklung entspricht
     - example: Wir haben die Werkstatt modern ausgestattet und sparen jetzt Strom.
     - collocations: modern ausgestattet; modern bauen
  2. [B1] nach dem Stil, der gerade bei vielen Menschen beliebt ist
     - example: Für die Feier habe ich mich modern und trotzdem bequem gekleidet.
     - collocations: sich modern kleiden; modern geschnitten; modern eingerichtet
- relations: adverb_of modern (ADJ)
**Lexeme 3: modern**, VERB
- grammar: conjugation weak; auxiliary have; valency Intr; irregular False
- said: /ˈmoː.dɐn/ (de-DE)
- forms: moderte [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈmoː.dɐ.tə/; gemodert [Tense=Past, VerbForm=Part] /ɡə.ˈmoː.dɐt/
  1. [C1] unter dem Einfluss von Feuchtigkeit langsam zerfallen
     - example: Unter der feuchten Erde modern die alten Bretter seit Jahren.
     - collocations: vor sich hin modern
  2. [C1] einen dumpfen Geruch nach feuchtem, zerfallendem Material verbreiten
     - example: Sobald man die Kellertür öffnet, merkt man, dass es modert.
     - grammar: note Often used with impersonal es
- relations: derived_from Moder (NOUN)

### 10. umfahren

**Lexeme 1: umfahren**, VERB
- grammar: conjugation strong; irregular True; auxiliary have; valency Tr; separable False
- said: /ʊm.ˈfaː.ʁən/ (de-DE)
- forms: umfährt [Tense=Pres, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ʊm.ˈfɛːɐt/; umfuhr [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ʊm.ˈfuːɐ/; umfahren [Tense=Past, VerbForm=Part] /ʊm.ˈfaː.ʁən/
  1. [B1] mit einem Verkehrsmittel einen Weg um jemanden oder etwas herum nehmen
     - example: Wir umfahren die Baustelle und kommen von der anderen Seite zum Bahnhof.
     - frames: jmdn./etw. umfahren
     - collocations: einen Stau umfahren; eine Baustelle umfahren; ein Hindernis umfahren; die Innenstadt umfahren; weiträumig umfahren
- relations: derived_from fahren (VERB)
**Lexeme 2: umfahren**, VERB
- grammar: conjugation strong; irregular True; auxiliary have; valency Tr; separable True; separable_prefix um
- said: /ˈʊm.faː.ʁən/ (de-DE)
- forms: fährt um [Tense=Pres, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈfɛːɐt ˈʊm/; fuhr um [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈfuːɐ ˈʊm/; umgefahren [Tense=Past, VerbForm=Part] /ˈʊm.ɡə.faː.ʁən/
  1. [B1] jemanden oder etwas durch einen Zusammenstoß mit einem Verkehrsmittel zu Fall bringen
     - example: Beim Einparken habe ich aus Versehen einen Pfosten umgefahren.
     - frames: jmdn./etw. umfahren
     - collocations: einen Pfosten umfahren; ein Verkehrsschild umfahren
- relations: derived_from fahren (VERB)

### 11. Band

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
