# German: entries to check (2 of 3)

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

### 11. betroffen

**Lexeme 1: betroffen**, ADJ
- said: /bə.ˈtʁɔ.fən/ (de-DE)
  1. [B1] von etwas Unangenehmem direkt erfasst und die negativen Folgen spürend
     - example: Vom Hochwasser sind vor allem die Dörfer am Fluss betroffen.
     - frames: betroffen sein von + Dat
     - collocations: stark betroffen; direkt betroffen; unmittelbar betroffen; besonders betroffen; die betroffenen Gebiete; die betroffenen Personen
     - grammar: comparable False
  2. [B2] durch etwas Trauriges oder Unerwartetes innerlich erschrocken und tief bewegt
     - example: Nach der traurigen Nachricht schwiegen alle im Raum betroffen.
     - frames: betroffen sein über + Akk
     - collocations: betroffen schweigen; tief betroffen; betroffen reagieren; betroffene Gesichter
- relations: derived_from betreffen (VERB)

### 12. Haltung

**Lexeme 1: Haltung**, NOUN
- grammar: gender Fem; plural_class -en
- said: /ˈhal.tʊŋ/ (de-DE)
- forms: Haltung [Case=Gen, Number=Sing] /ˈhal.tʊŋ/; Haltungen [Case=Nom, Number=Plur] /ˈhal.tʊ.ŋən/
  1. [B1] innere Einstellung und Meinung, die jemand zu einer Sache hat
     - example: Viele Bürger haben eine sehr kritische Haltung zu diesem Projekt.
     - frames: Haltung zu + Dat; Haltung gegenüber + Dat
     - collocations: Haltung zeigen; eine Haltung einnehmen; eine klare Haltung; eine kritische Haltung; eine ablehnende Haltung
     - grammar: countability Count
  2. [B1] Stellung des Körpers beim Stehen, Sitzen oder Gehen
     - example: Beim Arbeiten am Computer solltest du auf eine gerade Haltung achten.
     - collocations: eine aufrechte Haltung; eine gerade Haltung; eine schlechte Haltung; Haltung annehmen
     - grammar: countability Count; note mostly singular
  3. [B2] Unterbringung und Pflege von Tieren über längere Zeit
     - example: Die Haltung von Hunden ist in dieser Wohnung leider nicht erlaubt.
     - frames: Haltung von + Dat
     - collocations: artgerechte Haltung
     - grammar: countability Mass
  4. [B2] Ruhe und Beherrschung, die man auch in schwierigen Lagen zeigt
     - example: Trotz der schlechten Nachricht hat sie bewundernswert Haltung bewahrt.
     - collocations: Haltung bewahren; die Haltung verlieren
     - grammar: countability Mass
- relations: derived_from halten (VERB)

### 13. Stock

**Lexeme 1: Stock**, NOUN
- grammar: gender Masc; plural_class -¨e; countability Count
- said: /ˈʃtɔk/ (de-DE)
- forms: Stocks [Case=Gen, Number=Sing] /ˈʃtɔks/; Stöcke [Case=Nom, Number=Plur] /ˈʃtœ.kə/
  1. [B1] langer, dünner und fester Stab, meist aus Holz, den man in der Hand hält
     - example: Seit seiner Operation geht mein Großvater nur noch am Stock.
     - collocations: am Stock gehen; sich auf einen Stock stützen; mit dem Stock schlagen
**Lexeme 2: Stock**, NOUN
- grammar: gender Masc; plural_class -; countability Count; note plural Stock mostly after numbers; otherwise Stockwerke is used
- said: /ˈʃtɔk/ (de-DE)
- forms: Stocks [Case=Gen, Number=Sing] /ˈʃtɔks/; Stock [Case=Nom, Number=Plur] /ˈʃtɔk/
  1. [A2] Ebene eines Hauses, die über dem Erdgeschoss liegt
     - example: Unsere neue Wohnung liegt im dritten Stock ohne Aufzug.
     - collocations: im ersten Stock; im obersten Stock; drei Stock hoch

### 14. trotz

**Lexeme 1: trotz**, ADP
- grammar: note takes the genitive; in colloquial and southern use often the dative
- said: /ˈtʁɔts/ (de-DE)
  1. [B1] drückt aus, dass etwas geschieht, obwohl etwas anderes dagegen spricht
     - example: Trotz des starken Regens sind wir zu Fuß nach Hause gegangen.
     - frames: trotz + Gen; trotz + Dat
     - collocations: trotz allem; trotz alledem
- relations: derived_from Trotz (NOUN)
**Lexeme 2: Trotz**, NOUN
- grammar: gender Masc; number Sing; countability Mass
- said: /ˈtʁɔts/ (de-DE)
- forms: Trotzes [Case=Gen, Number=Sing] /ˈtʁɔ.tsəs/
  1. [B2] eigensinniger Widerstand gegen den Willen oder die Wünsche anderer
     - example: Aus reinem Trotz wollte das Kind seine Suppe nicht essen.
     - frames: jmdm. zum Trotz; etw. zum Trotz
     - collocations: aus Trotz; kindlicher Trotz; allen Warnungen zum Trotz

### 15. gefallen

**Lexeme 1: gefallen**, VERB
- grammar: conjugation strong; irregular True; auxiliary have; note takes a dative object
- said: /ɡə.ˈfa.lən/ (de-DE)
- forms: gefällt [Tense=Pres, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ɡə.ˈfɛlt/; gefiel [Tense=Past, Person=3, Number=Sing, VerbForm=Fin, Mood=Ind] /ɡə.ˈfiːl/; gefallen [Tense=Past, VerbForm=Part] /ɡə.ˈfa.lən/
  1. [A1] von jemandem als schön, angenehm oder gut empfunden werden
     - example: Die neue Wohnung gefällt mir viel besser als die alte.
     - frames: jmdm. gefallen
     - collocations: gut gefallen; sehr gefallen; nicht gefallen; Das gefällt mir.
     - grammar: valency Intr
  2. [C1] sich selbst in einer bestimmten Rolle oder Haltung gut finden
     - example: Offenbar gefällt er sich in der Rolle des großen Kritikers.
     - frames: sich in + Dat gefallen
     - collocations: sich in der Rolle gefallen
     - grammar: valency Refl
- relations: confusable fallen (VERB): gefallen is also the past participle of fallen 'to fall'
**Lexeme 2: Gefallen**, NOUN
- grammar: gender Masc; plural_class -; countability Count
- said: /ɡə.ˈfa.lən/ (de-DE)
- forms: Gefallens [Case=Gen, Number=Sing] /ɡə.ˈfa.ləns/; Gefallen [Case=Nom, Number=Plur] /ɡə.ˈfa.lən/
  1. [B1] freundliche Hilfe, die man einer anderen Person aus Gefälligkeit leistet
     - example: Kannst du mir einen Gefallen tun und kurz die Tür aufhalten?
     - frames: jmdm. einen Gefallen tun; jmdn. um einen Gefallen bitten
     - collocations: einen Gefallen tun; um einen Gefallen bitten; einen Gefallen schulden; einen großen Gefallen tun
- relations: derived_from gefallen (VERB)
**Lexeme 3: Gefallen**, NOUN
- grammar: gender Neut; number Sing; countability Mass
- said: /ɡə.ˈfa.lən/ (de-DE)
- forms: Gefallens [Case=Gen, Number=Sing] /ɡə.ˈfa.ləns/
  1. [B2] Freude, die man an einer Person oder Sache empfindet
     - example: Mit der Zeit fand sie immer mehr Gefallen an der Gartenarbeit.
     - frames: Gefallen an + Dat
     - collocations: Gefallen finden; nach Gefallen
- relations: derived_from gefallen (VERB)

### 16. Promi

**Lexeme 1: Promi**, NOUN
- grammar: gender Masc; plural_class -s; countability Count; note for a woman also die Promi, genitive der Promi
- said: /ˈpʁoː.mi/ (de-DE)
- forms: Promis [Case=Gen, Number=Sing] /ˈpʁoː.mis/; Promis [Case=Nom, Number=Plur] /ˈpʁoː.mis/
  1. [B1] sehr bekannte Person, über die oft in den Medien berichtet wird
     - example: Bei der Filmpremiere standen viele Promis auf dem roten Teppich.
     - collocations: ein echter Promi; Promis aus Film und Fernsehen
     - labels: formality informal
- relations: derived_from Prominente (NOUN)

### 17. Westdeutsche

**Lexeme 1: Westdeutsche**, NOUN
- grammar: gender Com; declension adjectival; countability Count; note declined like an adjective: der Westdeutsche, ein Westdeutscher, eine Westdeutsche
- said: /ˈvɛst.ˌdɔʏ.tʃə/ (de-DE)
- forms: Westdeutschen [Case=Gen, Number=Sing] /ˈvɛst.ˌdɔʏ.tʃən/; Westdeutschen [Case=Nom, Number=Plur] /ˈvɛst.ˌdɔʏ.tʃən/ (with the definite article; without an article: Westdeutsche)
  1. [B2] Person aus dem westlichen Teil Deutschlands oder aus der früheren Bundesrepublik
     - example: Vor der Wende kannten viele Westdeutsche den Osten kaum.
     - opposites: Ostdeutsche
- relations: derived_from westdeutsch (ADJ)

### 18. Österreich

**Lexeme 1: Österreich**, PROPN
- grammar: gender Neut; number Sing; note used without an article unless an adjective stands before it
- said: /ˈøː.stə.ʁaɪç/ (de-DE)
- forms: Österreichs [Case=Gen, Number=Sing] /ˈøː.stə.ʁaɪçs/
  1. [A1] Staat in Mitteleuropa südlich von Deutschland mit der Hauptstadt Wien
     - example: Im Sommer fahren wir mit dem Zug nach Österreich in die Berge.
     - collocations: nach Österreich; in Österreich

### 19. Website

**Lexeme 1: Website**, NOUN
- grammar: gender Fem; plural_class -s; countability Count
- said: /ˈvɛp.saɪt/ (de-DE)
- forms: Website [Case=Gen, Number=Sing] /ˈvɛp.saɪt/; Websites [Case=Nom, Number=Plur] /ˈvɛp.saɪts/
  1. [A2] zusammengehörende Seiten im Internet, die man unter einer gemeinsamen Adresse findet
     - example: Alle Informationen zum Kurs finden Sie auf unserer Website.
     - collocations: eine Website besuchen; eine Website erstellen; eine Website betreiben; die offizielle Website; eine Website aufrufen

### 20. Feedback

**Lexeme 1: Feedback**, NOUN
- grammar: gender Neut; plural_class -s; countability Mass, mainly
- said: /ˈfiːt.bɛk/ (de-DE)
- forms: Feedbacks [Case=Gen, Number=Sing] /ˈfiːt.bɛks/; Feedbacks [Case=Nom, Number=Plur] /ˈfiːt.bɛks/
  1. [B1] Reaktion oder Meinung anderer Menschen zu einer Leistung oder Arbeit
     - example: Nach der Präsentation hat uns die Chefin ein sehr positives Feedback gegeben.
     - frames: jmdm. Feedback geben; Feedback zu + Dat; Feedback von + Dat; Feedback auf + Akk
     - collocations: Feedback geben; Feedback bekommen; um Feedback bitten; Feedback einholen; positives Feedback; konstruktives Feedback; negatives Feedback
