# German: entries to check (1 of 3)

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

### 1. Union

**Lexeme 1: Union**, NOUN
- grammar: gender Fem; plural_class -en; countability Count
- said: /u.ˈnjoːn/ (de-DE)
- forms: Union [Case=Gen, Number=Sing] /u.ˈnjoːn/; Unionen [Case=Nom, Number=Plur] /u.ˈnjoː.nən/
  1. [B1] Zusammenschluss von Staaten oder Organisationen mit gemeinsamen Zielen
     - example: Die beiden Länder wollen in Zukunft eine politische Union bilden.
     - collocations: die Europäische Union; eine Union bilden; Mitglied der Union; aus der Union austreten; der Union beitreten
  2. [B2] gemeinsamer Name für die beiden deutschen Parteien CDU und CSU
     - example: Bei der letzten Wahl hat die Union viele Stimmen verloren.
     - grammar: number Sing; note always with the definite article: die Union

### 2. Single

**Lexeme 1: Single**, NOUN
- grammar: gender Masc; plural_class -s; countability Count; note also used of women; often without article after sein: Sie ist Single
- said: /ˈsɪŋ.ɡəl/ (de-DE)
- forms: Singles [Case=Gen, Number=Sing] /ˈsɪŋ.ɡəls/; Singles [Case=Nom, Number=Plur] /ˈsɪŋ.ɡəls/
  1. [B1] Person, die ohne feste Partnerin oder festen Partner lebt
     - example: Seit der Trennung lebt meine Schwester als Single in der Stadt.
     - collocations: Single sein; als Single leben; überzeugter Single
**Lexeme 2: Single**, NOUN
- grammar: gender Fem; plural_class -s; countability Count
- said: /ˈsɪŋ.ɡəl/ (de-DE)
- forms: Single [Case=Gen, Number=Sing] /ˈsɪŋ.ɡəl/; Singles [Case=Nom, Number=Plur] /ˈsɪŋ.ɡəls/
  1. [B1] Veröffentlichung von Musik mit nur einem oder zwei Liedern
     - example: Nächsten Monat bringt die Band endlich ihre neue Single heraus.
     - collocations: eine Single veröffentlichen; eine Single herausbringen; die erste Single

### 3. Kategorie

**Lexeme 1: Kategorie**, NOUN
- grammar: gender Fem; plural_class -n; countability Count
- said: /ka.te.ɡo.ˈʁiː/ (de-DE)
- forms: Kategorie [Case=Gen, Number=Sing] /ka.te.ɡo.ˈʁiː/; Kategorien [Case=Nom, Number=Plur] /ka.te.ɡo.ˈʁiː.ən/
  1. [B1] Gruppe, in die man Dinge oder Personen mit gleichen Merkmalen einordnet
     - example: Dieser Film fällt eher in die Kategorie Komödie als Drama.
     - collocations: in eine Kategorie fallen; zu einer Kategorie gehören; in Kategorien einteilen; in eine Kategorie einordnen; eine eigene Kategorie

### 4. posten

**Lexeme 1: posten**, VERB
- grammar: conjugation weak; auxiliary have; valency Tr; irregular False
- said: /ˈpoːs.tən/ (de-DE)
- forms: postete [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈpoːs.tə.tə/; gepostet [Tense=Past, VerbForm=Part] /ɡə.ˈpoːs.tət/
  1. [B1] etwas im Internet, besonders in sozialen Netzwerken oder Foren, veröffentlichen
     - example: Sie postet jeden Morgen ein Foto von ihrem Frühstück.
     - frames: etw. posten
     - collocations: ein Foto posten; einen Kommentar posten; einen Beitrag posten; ein Video posten
**Lexeme 2: posten**, VERB
- grammar: conjugation weak; auxiliary have; valency Both; irregular False
- said: /ˈpɔs.tən/ (de-DE)
- forms: postete [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈpɔs.tə.tə/; gepostet [Tense=Past, VerbForm=Part] /ɡə.ˈpɔs.tət/
  1. [B2] Lebensmittel und andere Dinge für den Alltag kaufen
     - example: Nach der Arbeit muss ich noch schnell posten gehen.
     - collocations: posten gehen
     - regions: de-CH only
**Lexeme 3: Posten**, NOUN
- grammar: gender Masc; plural_class -; countability Count
- said: /ˈpɔs.tən/ (de-DE)
- forms: Postens [Case=Gen, Number=Sing] /ˈpɔs.təns/; Posten [Case=Nom, Number=Plur] /ˈpɔs.tən/
  1. [B2] berufliche Stelle mit bestimmten Aufgaben, besonders in einer Organisation
     - example: Nach zehn Jahren hat er seinen Posten als Direktor aufgegeben.
     - frames: Posten als + Nom
     - collocations: einen Posten besetzen; einen Posten übernehmen; einen Posten bekleiden; seinen Posten räumen; einen Posten antreten; ein hoher Posten
  2. [B2] Person, die an einem Ort Wache hält, oder der Ort dieser Wache
     - example: Vor dem Tor stehen Tag und Nacht zwei bewaffnete Posten.
     - collocations: Posten stehen; Posten beziehen; auf Posten sein; einen Posten aufstellen
  3. [C1] einzelner Betrag in einer Rechnung, Liste oder Bilanz
     - example: Der größte Posten in unserem Haushalt ist die Miete.
     - collocations: ein großer Posten
  4. [C1] bestimmte Menge einer Ware, die zusammen gekauft oder verkauft wird
     - example: Der Händler hat einen ganzen Posten Schuhe günstig gekauft.
     - labels: domain economics

### 5. Facebook

**Lexeme 1: Facebook**, PROPN
- grammar: gender Neut; number Sing; note usually used without an article
- said: /ˈfeːs.bʊk/ (de-DE)
- forms: Facebooks [Case=Gen, Number=Sing] /ˈfeːs.bʊks/
  1. [A2] großes soziales Netzwerk im Internet, in dem Menschen Fotos und Nachrichten teilen
     - example: Meine Großeltern sind seit letztem Jahr auch auf Facebook aktiv.
     - collocations: sich bei Facebook anmelden; auf Facebook posten; bei Facebook sein; auf Facebook teilen

### 6. drehen

**Lexeme 1: drehen**, VERB
- grammar: conjugation weak; auxiliary have; irregular False
- said: /ˈdʁeː.ən/ (de-DE)
- forms: drehte [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈdʁeː.tə/; gedreht [Tense=Past, VerbForm=Part] /ɡə.ˈdʁeːt/
  1. [A2] etwas im Kreis oder in eine andere Richtung bewegen
     - example: Du musst den Schlüssel zweimal nach links drehen.
     - frames: etw. drehen; drehen an + Dat
     - collocations: den Schlüssel drehen; den Kopf zur Seite drehen; die Heizung höher drehen; die Musik leiser drehen
     - grammar: valency Tr, mainly
  2. [B1] sich im Kreis um eine Achse oder einen Punkt bewegen
     - example: Die Erde dreht sich in vierundzwanzig Stunden einmal um sich selbst.
     - frames: sich drehen um + Akk
     - collocations: sich im Kreis drehen; sich um die eigene Achse drehen; sich auf die Seite drehen
     - grammar: valency Refl
  3. [B1] einen Film oder eine Szene mit der Kamera aufnehmen
     - example: Nächsten Sommer wollen wir in den Bergen einen Film drehen.
     - frames: etw. drehen
     - collocations: einen Film drehen; ein Video drehen; eine Szene drehen; einen Werbespot drehen
     - grammar: valency Tr
  4. [B1] ein bestimmtes Thema oder einen bestimmten Inhalt haben
     - example: In dem Gespräch dreht es sich vor allem um Geld.
     - frames: sich drehen um + Akk; es dreht sich um + Akk
     - labels: figurative True
     - grammar: valency Refl; note often impersonal: es dreht sich um etwas
  5. [B2] die Richtung ändern, in die man sich bewegt
     - example: Am Nachmittag hat der Wind plötzlich nach Westen gedreht.
     - collocations: der Wind dreht
     - grammar: valency Intr

### 7. real

**Lexeme 1: real**, ADJ
- said: /ʁe.ˈaːl/ (de-DE)
  1. [B2] in der Wirklichkeit vorhanden und nicht nur gedacht oder vorgestellt
     - example: Die Gefahr eines Hochwassers ist in dieser Region durchaus real.
     - collocations: die reale Welt; eine reale Gefahr; eine reale Chance; reale Bedingungen
     - opposites: irreal
  2. [C1] im Wert gerechnet, nachdem man die Steigerung der Preise abgezogen hat
     - example: Trotz der höheren Löhne ist das Einkommen vieler Familien real gesunken.
     - collocations: real sinken; real steigen; reales Wachstum
     - labels: domain economics
     - opposites: nominal
- relations: confusable reell (ADJ): similar form; reell means honest or fair, and in mathematics real (reelle Zahlen)
**Lexeme 2: Real**, NOUN
- grammar: gender Masc; countability Count; note plural Reais, borrowed from Portuguese
- said: /ʁe.ˈaːl/ (de-DE)
- forms: Reals [Case=Gen, Number=Sing] /ʁe.ˈaːls/; Reais [Case=Nom, Number=Plur] /ʁe.ˈaɪs/
  1. [C1] Geldeinheit, mit der man in Brasilien bezahlt
     - example: Für das Essen haben wir nur zwanzig Reais bezahlt.

### 8. eindeutig

**Lexeme 1: eindeutig**, ADJ
- grammar: comparable True
- said: /ˈaɪn.dɔʏ.tɪç/ (de-DE)
  1. [B1] so klar und sicher, dass kein Zweifel daran bleibt
     - example: Die Ergebnisse der Studie sind eindeutig und überraschen niemanden.
     - collocations: ein eindeutiger Beweis; ein eindeutiger Sieg; eine eindeutige Mehrheit; eindeutig besser; eindeutig zu viel; eindeutig feststehen
  2. [B2] so ausgedrückt, dass man es nur auf eine einzige Weise verstehen kann
     - example: Bitte formuliere deine Antwort so eindeutig wie möglich.
     - collocations: eine eindeutige Antwort; ein eindeutiges Signal; eindeutig formulieren; eindeutig Stellung beziehen; eine eindeutige Regelung
     - opposites: mehrdeutig

### 9. link

**Lexeme 1: link**, ADJ
- said: /ˈlɪŋk/ (de-DE)
  1. [A1] auf der Seite befindlich, auf der beim Menschen das Herz liegt
     - example: Beim Fußballspielen hat er sich den linken Arm gebrochen.
     - collocations: die linke Hand; auf der linken Seite; die linke Spur; linker Hand
     - grammar: position Attr; comparable False
     - opposites: recht
  2. [B1] zu einer politischen Richtung gehörend, die mehr soziale Gleichheit fordert
     - example: Bei der letzten Wahl haben die linken Parteien deutlich verloren.
     - collocations: linke Parteien; der linke Flügel
     - labels: domain politics
     - grammar: position Attr; comparable False
     - opposites: recht
  3. [B2] unehrlich und unfair, sodass man anderen heimlich schadet
     - example: Ich finde es ziemlich link, dass du mich angelogen hast.
     - collocations: eine linke Tour; ein linker Typ
     - labels: formality informal
     - grammar: comparable True
**Lexeme 2: Link**, NOUN
- grammar: gender Masc; plural_class -s; countability Count
- said: /ˈlɪŋk/ (de-DE)
- forms: Links [Case=Gen, Number=Sing] /ˈlɪŋks/; Links [Case=Nom, Number=Plur] /ˈlɪŋks/
  1. [A2] Verweis in einem elektronischen Text, der beim Anklicken zu einer anderen Seite führt
     - example: Schick mir bitte den Link zu dem Artikel per E-Mail.
     - frames: Link zu + Dat; Link auf + Akk
     - collocations: auf einen Link klicken; einen Link schicken; einen Link teilen; einen Link setzen

### 10. ohnehin

**Lexeme 1: ohnehin**, ADV
- said: /oː.nə.ˈhɪn/ (de-DE), /ˈoː.nə.hɪn/ (de-DE)
- parts: ohne (ohne) + hin (hin)
  1. [B2] auch ohne das Genannte, unabhängig davon in jedem Fall schon so
     - example: Du brauchst nicht zu kommen, ich bin ohnehin schon fertig.
     - collocations: ohnehin schon
