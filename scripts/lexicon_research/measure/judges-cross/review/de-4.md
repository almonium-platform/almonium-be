# German: entries to check (4 of 6)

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

### 34. Band

**Lexeme 1: Band**, NOUN
- grammar: gender Neut; plural_class -¨er; countability Count
- said: /ˈbant/ (de-DE)
- forms: Bandes [Case=Gen, Number=Sing] /ˈban.dəs/; Bands [Case=Gen, Number=Sing] /ˈbants/; Bänder [Case=Nom, Number=Plur] /ˈbɛn.dɐ/
  1. [A2] langer, schmaler Streifen aus Stoff oder einem anderen Material
     - example: Ich habe ein rotes Band um das Geschenk gebunden.
     - collocations: ein Band zur Schleife binden; ein Band ins Haar flechten; ein Band durchschneiden; ein elastisches Band
  2. [B2] fester Streifen im Körper, der andere Teile zusammenhält oder stützt
     - example: Beim Umknicken habe ich mir ein Band im Fuß gerissen.
     - collocations: sich ein Band reißen; ein Band überdehnen; ein gerissenes Band
  3. [B2] bewegliche Fläche, die Dinge von einer Stelle zur anderen befördert
     - example: In dieser Halle laufen jeden Tag Hunderte Geräte vom Band.
     - collocations: vom Band laufen; am Band arbeiten
  4. [B2] dünner Streifen, auf dem Töne, Bilder oder andere Daten gespeichert werden
     - example: Das Konzert wurde damals noch auf Band aufgenommen.
     - collocations: auf Band aufnehmen; auf Band sprechen; das Band zurückspulen; ein Band abspielen
**Lexeme 2: Band**, NOUN
- grammar: gender Fem; plural_class -s; countability Count
- said: /ˈbɛnt/ (de-DE)
- forms: Band [Case=Gen, Number=Sing] /ˈbɛnt/; Bands [Case=Nom, Number=Plur] /ˈbɛnts/
  1. [A2] Gruppe von Menschen, die zusammen vor allem populäre Musik spielen
     - example: Meine Schwester spielt seit drei Jahren Schlagzeug in einer Band.
     - collocations: eine Band gründen; in einer Band spielen; mit einer Band auftreten; eine Band buchen
**Lexeme 3: Band**, NOUN
- grammar: gender Masc; plural_class -¨e; countability Count
- said: /ˈbant/ (de-DE)
- forms: Bandes [Case=Gen, Number=Sing] /ˈban.dəs/; Bands [Case=Gen, Number=Sing] /ˈbants/; Bände [Case=Nom, Number=Plur] /ˈbɛn.də/
  1. [B1] einzelnes Buch, besonders als Teil eines Werks oder einer Reihe
     - example: Den zweiten Band der Reihe habe ich gestern zu Ende gelesen.
     - collocations: ein Werk in mehreren Bänden; der erste Band; einen Band herausgeben; ein vergriffener Band
**Lexeme 4: Band**, NOUN
- grammar: gender Neut; plural_class -e; countability Count
- said: /ˈbant/ (de-DE)
- forms: Bandes [Case=Gen, Number=Sing] /ˈban.dəs/; Bands [Case=Gen, Number=Sing] /ˈbants/; Bande [Case=Nom, Number=Plur] /ˈban.də/
  1. [B2] enge Beziehung, durch die jemand einem Menschen oder einer Sache nahesteht
     - example: Die gemeinsame Reise hat das Band zwischen uns gestärkt.
     - frames: Band zwischen + Dat
     - collocations: das Band der Freundschaft; das Band der Ehe; enge Bande knüpfen
     - labels: figurative True

### 35. doch

**Lexeme 1: doch**, PART
- said: /ˈdɔx/ (de-DE: in isolation or under emphasis), /dɔx/ (de-DE: weak form, usual in running speech)
  1. [A2] erinnert an etwas, das der andere schon weiß oder bestätigen kann
     - example: Du kennst doch meine Schwester, sie war auf deinem Geburtstag.
  2. [A2] gibt einer Bitte oder Aufforderung einen freundlichen oder drängenden Ton
     - example: Komm doch rein und setz dich zu uns!
     - collocations: sag doch mal; lass doch; hör doch auf
  3. [B1] drückt Überraschung oder Ärger über etwas Unerwartetes aus
     - example: Da hat doch tatsächlich jemand mein Fahrrad ins Wohnzimmer gestellt!
     - collocations: doch tatsächlich
  4. [B1] betont, wie sehr man sich etwas wünscht
     - example: Wenn wir doch noch einen Tag länger bleiben könnten!
     - collocations: doch nur; doch bloß
  5. [B2] zeigt, dass man sich an etwas gerade nicht erinnern kann
     - example: Wie hieß doch gleich die Straße, in der du wohnst?
     - collocations: doch gleich
  6. [C1] weist auf den Grund für das zuvor Gesagte hin
     - example: Der Brief überraschte mich, hatten wir doch jahrelang keinen Kontakt gehabt.
     - grammar: note The explanation usually begins with the finite verb.
**Lexeme 2: doch**, CONJ
- said: /ˈdɔx/ (de-DE: in isolation or under emphasis), /dɔx/ (de-DE: weak form, usual in running speech)
  1. [A2] leitet einen Gegensatz oder eine Einschränkung zum vorher Gesagten ein
     - example: Ich wollte dich anrufen, doch mein Handy war leer.
     - grammar: note When doch joins two main clauses, each keeps its usual word order.
**Lexeme 3: doch**, ADV
- said: /ˈdɔx/ (de-DE)
  1. [A2] entgegen dem, was man erwartet oder vorher gesagt hat
     - example: Erst wollte sie zu Hause bleiben, kam dann aber doch mit.
     - collocations: dann doch; doch noch; nun doch; doch nicht
**Lexeme 4: doch**, INTJ
- said: /ˈdɔx/ (de-DE)
  1. [A1] widerspricht einer verneinten Aussage oder bejaht eine verneinte Frage
     - example: Doch, ich habe dir den Schlüssel gestern zurückgegeben.
     - collocations: aber doch; und ob; na doch

### 36. Bank

**Lexeme 1: Bank**, NOUN
- grammar: gender Fem; plural_class -en; countability Count
- said: /ˈbaŋk/ (de-DE)
- forms: Bank [Case=Gen, Number=Sing] /ˈbaŋk/; Banken [Case=Nom, Number=Plur] /ˈbaŋ.kən/
  1. [A1] Unternehmen, das für seine Kunden Geld verwaltet und finanzielle Geschäfte abwickelt
     - example: Meine Bank hat mir für den Hauskauf einen Kredit angeboten.
     - collocations: bei einer Bank ein Konto eröffnen; bei einer Bank einen Kredit aufnehmen; Geld auf die Bank bringen; Geld von der Bank abheben; eine Bank überfallen
  2. [B2] Person oder Sache, auf die man sich fest verlassen kann
     - example: Seit Jahren ist unsere Torhüterin auch in engen Spielen eine Bank.
     - collocations: eine sichere Bank sein
     - labels: figurative True
     - grammar: number Sing
  3. [B2] Gegenseite der Spieler, die beim Glücksspiel Einsätze annimmt und Gewinne auszahlt
     - example: Beim Roulette spielen alle Teilnehmer gegen die Bank.
     - collocations: gegen die Bank spielen; die Bank sprengen
**Lexeme 2: Bank**, NOUN
- grammar: gender Fem; plural_class -¨e; countability Count
- said: /ˈbaŋk/ (de-DE)
- forms: Bank [Case=Gen, Number=Sing] /ˈbaŋk/; Bänke [Case=Nom, Number=Plur] /ˈbɛŋ.kə/
  1. [A1] Langes Möbel, auf dem mehrere Personen nebeneinander sitzen können
     - example: Setz dich zu mir auf die Bank unter dem Baum.
     - collocations: auf einer Bank sitzen; eine Bank aufstellen; eine Bank mit Rückenlehne

### 37. Wort

**Lexeme 1: Wort**, NOUN
- grammar: gender Neut; plural_class -¨er; countability Count
- said: /ˈvɔʁt/ (de-DE)
- forms: Wortes [Case=Gen, Number=Sing] /ˈvɔʁ.təs/; Worts [Case=Gen, Number=Sing] /ˈvɔʁts/; Wörter [Case=Nom, Number=Plur] /ˈvœʁ.tɐ/
  1. [A1] kleinste selbstständige Einheit einer Sprache, die eine Bedeutung hat
     - example: Kennst du ein anderes Wort für diesen Gegenstand?
     - frames: ein Wort für + Akk
     - collocations: ein Wort nachschlagen; Wort für Wort; ein Wort buchstabieren; ein Wort aussprechen; ein Wort übersetzen
**Lexeme 2: Wort**, NOUN
- grammar: gender Neut; plural_class -e
- said: /ˈvɔʁt/ (de-DE)
- forms: Wortes [Case=Gen, Number=Sing] /ˈvɔʁ.təs/; Worts [Case=Gen, Number=Sing] /ˈvɔʁts/; Worte [Case=Nom, Number=Plur] /ˈvɔʁ.tə/
  1. [A2] das, was jemand sagt oder schreibt, um Gedanken oder Gefühle auszudrücken
     - example: Für deine tröstenden Worte bin ich dir sehr dankbar.
     - collocations: etwas in Worte fassen; die richtigen Worte finden; mit anderen Worten; in eigenen Worten; tröstende Worte; ein offenes Wort; Worten Taten folgen lassen
  2. [B2] Recht oder Gelegenheit, in einem Gespräch oder vor anderen zu sprechen
     - example: Bei der Diskussion kamen auch die Kinder zu Wort.
     - frames: jmdm. das Wort erteilen; jmdm. das Wort entziehen
     - collocations: zu Wort kommen; sich zu Wort melden; das Wort ergreifen; das Wort erteilen; das Wort haben
     - grammar: number Sing
  3. [B1] festes Versprechen, auf das sich jemand verlassen kann
     - example: Du hast mir dein Wort gegeben, mich morgen abzuholen.
     - frames: jmdm. sein Wort geben; jmdn. beim Wort nehmen
     - collocations: sein Wort halten; sein Wort geben; sein Wort brechen; bei seinem Wort bleiben
     - grammar: number Sing
  4. [C1] einprägsamer Ausspruch, den andere aufgreifen und zitieren
     - example: Der Satz aus dem Theaterstück wurde zum geflügelten Wort.
     - collocations: ein geflügeltes Wort
     - grammar: countability Count

### 38. See

**Lexeme 1: See**, NOUN
- grammar: gender Masc; plural_class -n; countability Count
- said: /ˈzeː/ (de-DE)
- forms: Sees [Case=Gen, Number=Sing] /ˈzeːs/; Seen [Case=Nom, Number=Plur] /ˈzeː.ən/
  1. [A1] größeres stehendes Gewässer, das auf allen Seiten von Land umgeben ist
     - example: Im Sommer schwimmen wir am Morgen gern in dem klaren See.
     - collocations: im See baden; am See liegen; ein tiefer See; ein künstlicher See; ein zugefrorener See
**Lexeme 2: See**, NOUN
- grammar: gender Fem; number Sing; countability Mass
- said: /ˈzeː/ (de-DE)
- forms: See [Case=Gen, Number=Sing] /ˈzeː/
  1. [B1] großes zusammenhängendes Gewässer aus Salzwasser, das Kontinente und Inseln umgibt
     - example: Nach drei Wochen auf hoher See erreichte das Schiff endlich den Hafen.
     - collocations: auf hoher See; zur See fahren; in See stechen; an die See fahren; raue See; ruhige See

### 39. erinnern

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

### 40. Joghurt

**Lexeme 1: Joghurt**, NOUN
- grammar: gender Masc; plural_class -s; countability Both; note often neuter in southern Germany; rarely feminine; by_variety {"de-AT": {"gender": "Neut"}, "de-CH": {"gender": "Neut"}}
- said: /ˈjoː.ɡʊʁt/ (de-DE), /ˈjɔ.ɡʊʁt/ (de-DE)
- spellings: Joghurt (de-DE, de-AT, de-CH); Jogurt (de-DE, de-AT, de-CH)
- forms: Joghurts [Case=Gen, Number=Sing] /ˈjoː.ɡʊʁts/; Joghurts [Case=Nom, Number=Plur] /ˈjoː.ɡʊʁts/
  1. [A1] cremiges, leicht säuerliches Lebensmittel, das aus Milch mit bestimmten Bakterien hergestellt wird
     - example: Zum Frühstück esse ich am liebsten Joghurt mit frischen Beeren und Honig.
     - collocations: ein Becher Joghurt; griechischer Joghurt; fettarmer Joghurt; stichfester Joghurt; cremiger Joghurt; Joghurt löffeln

### 41. geil

**Lexeme 1: geil**, ADJ
- grammar: comparable True
- said: /ˈɡaɪl/ (de-DE)
  1. [B1] sehr gut, schön oder aufregend und daher begeisternd
     - example: Das Konzert gestern Abend war wirklich richtig geil.
     - frames: etw. geil finden
     - collocations: richtig geil; echt geil; voll geil; geil aussehen
     - labels: formality informal
  2. [B2] sexuell erregt und mit starkem Verlangen nach Sex
     - example: Der lange Kuss machte ihn so geil, dass er alles vergaß.
     - frames: jmdn. geil machen; geil auf + Akk
     - labels: formality informal, attitude vulgar
  3. [C1] von starkem Verlangen erfüllt, etwas Bestimmtes zu bekommen oder zu erleben
     - example: Viele Sammler sind ganz geil auf diese seltenen Schallplatten.
     - frames: geil auf + Akk
     - labels: formality informal
     - grammar: position Pred

### 42. umfahren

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

### 43. modern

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

### 44. E-Mail

**Lexeme 1: E-Mail**, NOUN
- grammar: gender Fem; plural_class -s; countability Both; by_variety {"de-AT": {"gender": "Neut"}, "de-CH": {"gender": "Neut"}}
- said: /ˈiː.meːl/ (de-DE), /ˈeː.meːl/ (de-DE, less_common)
- forms: E-Mail [Case=Gen, Number=Sing] /ˈiː.meːl/; E-Mails [Case=Nom, Number=Plur] /ˈiː.meːls/
  1. [A1] Nachricht, die auf elektronischem Weg über das Internet verschickt wird
     - example: Heute Morgen habe ich endlich eine E-Mail von der Hausverwaltung bekommen.
     - frames: E-Mail an + Akk; E-Mail von + Dat
     - collocations: E-Mails abrufen; eine E-Mail weiterleiten; eine E-Mail beantworten; eine E-Mail schreiben; eine E-Mail schicken; eine E-Mail bekommen
     - grammar: countability Count
  2. [A2] System zum Verschicken und Empfangen von Nachrichten und Dateien über das Internet
     - example: Sie erreichen unseren Kundenservice jederzeit telefonisch oder kostenlos per E-Mail.
     - collocations: per E-Mail; Kontakt per E-Mail
     - grammar: countability Mass; number Sing
