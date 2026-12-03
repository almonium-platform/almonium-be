# German: entries to check (2 of 4)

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

### 11. Kommission

**Lexeme 1: Kommission**, NOUN
- grammar: gender Fem; plural_class -en
- said: /kɔ.mɪ.ˈsjoːn/ (de-DE)
- forms: Kommission [Case=Gen, Number=Sing] /kɔ.mɪ.ˈsjoːn/; Kommissionen [Case=Nom, Number=Plur] /kɔ.mɪ.ˈsjoː.nən/
  1. [B2] Gruppe von Personen, die gemeinsam eine bestimmte Aufgabe prüfen oder erledigen soll
     - example: Die Regierung will eine unabhängige Kommission zur Untersuchung des Unfalls einsetzen.
     - frames: Kommission für + Akk; Kommission zu + Dat
     - collocations: eine Kommission einsetzen; eine Kommission bilden; die Kommission tagt; in der Kommission sitzen; die Europäische Kommission; eine unabhängige Kommission
     - grammar: countability Count
  2. [C2] Auftrag, Waren im eigenen Namen auf fremde Rechnung zu verkaufen
     - example: Der kleine Laden verkauft die Bilder der Künstler nur in Kommission.
     - frames: etw. in Kommission geben; etw. in Kommission nehmen
     - collocations: in Kommission
     - labels: domain economics
     - grammar: countability Mass
  3. [B2] kleiner Einkauf oder Weg, den man im Alltag erledigen muss
     - example: Am Samstagmorgen mache ich meistens die Kommissionen im Dorf.
     - collocations: Kommissionen machen
     - regions: de-DE only
     - grammar: countability Count; number Plur, mainly

### 12. punkten

**Lexeme 1: punkten**, VERB
- grammar: conjugation weak; auxiliary have; valency Intr; irregular False
- said: /ˈpʊŋk.tən/ (de-DE)
- forms: punktete [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈpʊŋk.tə.tə/; gepunktet [Tense=Past, VerbForm=Part] /ɡə.ˈpʊŋk.tət/
  1. [B2] in einem Spiel oder Wettkampf Zähler für die Wertung gewinnen
     - example: Nach drei Niederlagen hat unsere Mannschaft endlich wieder gepunktet.
     - collocations: bei den Wählern punkten; beim Publikum punkten
     - labels: domain sport
  2. [B2] Erfolg haben und bei anderen einen guten Eindruck machen
     - example: Mit ihrer ehrlichen Art kann sie bei den Kunden punkten.
     - frames: bei jmdm. punkten; mit etw. punkten
     - collocations: auswärts punkten; dreifach punkten
     - labels: figurative True
- relations: derived_from Punkt (NOUN)

### 13. Schweiz

**Lexeme 1: Schweiz**, PROPN
- grammar: gender Fem; number Sing; note always used with the article: die Schweiz, in der Schweiz
- said: /ˈʃvaɪts/ (de-DE)
- forms: Schweiz [Case=Gen, Number=Sing] /ˈʃvaɪts/
  1. [A1] Staat in Mitteleuropa in den Alpen mit vier offiziellen Landessprachen
     - example: Nächsten Sommer fahren wir mit dem Zug in die Schweiz.

### 14. Achtung

**Lexeme 1: Achtung**, INTJ
- said: /ˈax.tʊŋ/ (de-DE)
  1. [A1] verwendet, um vor einer Gefahr zu warnen oder um Aufmerksamkeit zu bitten
     - example: Achtung, der Boden ist hier nach dem Putzen sehr glatt!
     - collocations: Achtung, fertig, los
**Lexeme 2: Achtung**, NOUN
- grammar: gender Fem; number Sing; countability Mass
- said: /ˈax.tʊŋ/ (de-DE)
- forms: Achtung [Case=Gen, Number=Sing] /ˈax.tʊŋ/
  1. [B2] hohe Meinung von einer Person und Respekt vor ihrem Wert
     - example: Für seinen Mut verdient er unsere volle Achtung.
     - frames: Achtung vor + Dat
     - collocations: alle Achtung; Achtung verdienen; sich Achtung verschaffen; Achtung entgegenbringen; die Achtung verlieren; gegenseitige Achtung
     - opposites: Verachtung
  2. [C1] Respektieren und Einhalten von Rechten, Regeln oder Gesetzen
     - example: Die Regierung verpflichtet sich zur Achtung der Menschenrechte.
     - frames: Achtung + Gen
     - collocations: Achtung der Menschenrechte; Achtung der Menschenwürde
     - labels: formality formal
- relations: verbal_noun_of achten (VERB)

### 15. Person

**Lexeme 1: Person**, NOUN
- grammar: gender Fem; plural_class -en; countability Count
- said: /pɛʁ.ˈzoːn/ (de-DE)
- forms: Person [Case=Gen, Number=Sing] /pɛʁ.ˈzoːn/; Personen [Case=Nom, Number=Plur] /pɛʁ.ˈzoː.nən/
  1. [A1] ein einzelner Mensch, gleich welchen Alters oder Geschlechts
     - example: Wir hätten gern einen Tisch für vier Personen am Fenster.
     - collocations: erste Person; dritte Person Singular
  2. [A2] Form von Verb oder Pronomen, die Sprecher, Angesprochene oder andere bezeichnet
     - example: Bei der dritten Person Singular endet das Verb meist auf -t.
     - collocations: pro Person; in Person; eine wichtige Person; eine ältere Person; Angaben zur Person; juristische Person; ich für meine Person
     - labels: domain grammar
  3. [C1] Figur, die in einem Theaterstück, Film oder Roman vorkommt
     - example: Im Programmheft findet man eine Liste aller Personen des Stücks.

### 16. Ost

**Lexeme 1: Ost**, NOUN
- grammar: gender Fem; plural_class -e
- said: /ˈɔst/ (de-DE)
- forms: Osts [Case=Gen, Number=Sing] /ˈɔsts/; Ostes [Case=Gen, Number=Sing] /ˈɔs.təs/; Oste [Case=Nom, Number=Plur] /ˈɔs.tə/
  1. [B1] Himmelsrichtung, in der morgens die Sonne aufgeht
     - example: Von hier aus fahren die Züge in Richtung Ost weiter.
     - collocations: Ost und West; von Ost nach West; aus Ost und West; Richtung Ost
     - grammar: number Sing; countability Mass; note usually without article; also after place names for the eastern part
     - opposites: West
  2. [C2] Wind, der aus der Richtung der aufgehenden Sonne weht
     - example: Ein eisiger Ost fegte die ganze Nacht über das Meer.
     - labels: style poetic, domain nautical
     - grammar: countability Count
     - opposites: West

### 17. kein

**Lexeme 1: kein**, DET
- grammar: note inflects like ein in the singular; plural keine, keiner, keinen
- said: /ˈkaɪn/ (de-DE)
  1. [A1] verwendet, um ein Nomen zu verneinen: nicht ein, nicht irgendein
     - example: Heute habe ich leider keine Zeit für einen Kaffee.
     - collocations: auf keinen Fall; keine Ahnung haben; keine Lust haben; keine Zeit haben; kein Problem; kein Wunder; in keiner Weise
  2. [B1] verwendet vor Zahlen: nicht ganz, weniger als
     - example: Der Bahnhof ist keine fünf Minuten von hier entfernt.
     - labels: formality formal
     - grammar: note before a number or an amount
**Lexeme 2: kein**, PRON
- grammar: note used without a noun: keiner, keine, kein(e)s; other cases like the determiner
- said: /ˈkaɪn/ (de-DE)
- forms: keiner [Case=Nom, Gender=Masc, Number=Sing] /ˈkaɪ.nɐ/; keins [Case=Nom,Acc, Gender=Neut, Number=Sing] /ˈkaɪns/; keines [Case=Nom,Acc, Gender=Neut, Number=Sing] /ˈkaɪ.nəs/
  1. [A2] nicht eine einzige Person; niemand
     - example: Gestern Abend hat mich keiner mehr angerufen.
     - frames: keiner von + Dat
     - collocations: keiner von beiden
  2. [A2] nicht ein einziges Stück von etwas schon Genanntem
     - example: Ich wollte Brötchen kaufen, aber der Bäcker hatte keine mehr.
     - frames: keins von + Dat

### 18. pflanzen

**Lexeme 1: pflanzen**, VERB
- grammar: conjugation weak; auxiliary have; irregular False
- said: /ˈpflan.tsən/ (de-DE)
- forms: pflanzte [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ˈpflants.tə/; gepflanzt [Tense=Past, VerbForm=Part] /ɡə.ˈpflantst/
  1. [A2] einen jungen Baum, Strauch oder Samen in die Erde setzen, damit er wächst
     - example: Im Frühling pflanzen wir Tomaten und Salat in unserem Garten.
     - collocations: einen Baum pflanzen; Blumen pflanzen; Kartoffeln pflanzen; Gemüse pflanzen
     - grammar: valency Tr
  2. [C1] sich irgendwo breit und bequem hinsetzen oder hinstellen
     - example: Nach der Arbeit pflanzt er sich sofort vor den Fernseher.
     - frames: sich pflanzen auf + Akk; sich pflanzen vor + Akk; sich pflanzen in + Akk
     - labels: formality formal
     - grammar: valency Refl
  3. [C1] jemanden necken oder ihm zum Spaß etwas Falsches erzählen
     - example: Das glaube ich dir nicht, du willst mich doch nur pflanzen!
     - frames: jmdn. pflanzen
     - labels: formality informal
     - regions: de-AT only
     - grammar: valency Tr

### 19. Trainer

**Lexeme 1: Trainer**, NOUN
- grammar: gender Masc; plural_class -; countability Count
- said: /ˈtʁɛː.nɐ/ (de-DE), /ˈtʁeː.nɐ/ (de-DE)
- forms: Trainers [Case=Gen, Number=Sing] /ˈtʁɛː.nɐs/; Trainer [Case=Nom, Number=Plur] /ˈtʁɛː.nɐ/
  1. [A2] Person, die Menschen oder Tiere durch regelmäßige Übungen ausbildet
     - example: Unser Trainer zeigt uns heute Übungen für den Rücken.
  2. [B2] bequemer Anzug aus Jacke und Hose, den man beim Sport trägt
     - example: Am Sonntag sitze ich gern im Trainer auf dem Sofa.
     - regions: de-AT only, de-CH only

### 20. YouTube

**Lexeme 1: YouTube**, PROPN
- grammar: number Sing; note usually used without an article; with one, mostly neuter (das)
- said: /ˈjʊ.tjuːp/ (de-DE)
  1. [A2] Internetplattform, auf der man Videos hochladen, ansehen und teilen kann
     - example: Abends schaue ich mir oft Kochvideos auf YouTube an.
     - collocations: auf YouTube; ein Video auf YouTube hochladen; auf YouTube ansehen; auf YouTube posten
