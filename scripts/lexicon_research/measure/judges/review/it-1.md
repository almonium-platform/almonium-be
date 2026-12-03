# Italian: entries to check (1 of 3)

These are entries of a learner's dictionary of Italian, written by a model. Do not correct them and do
not rank them. For each entry say which of the faults below it has, if any. Most entries of a good
dictionary have none: report a fault only when you could show it from a dictionary of Italian.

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
  sense, or an example is not natural Italian.
- **collocation**: a collocation that is not said that way in Italian; or one that does not belong
  among the ten a learner is shown for the sense, because anyone would build it from the meanings
  or because it is rare; or a list that lacks the commonest partner of the sense while it has
  rarer ones. Quote the collocation in "what". A frame with the wrong preposition or case is a
  fact, not this.

Do not report: the order of senses, a CEFR level off by one step, how syllables are divided, a
definition you would have worded differently when the given one is true, or anything about style.

These are this dictionary's own definitions, not faults:

- valency Refl stands for every use with a reflexive pronoun, whatever a grammar of Italian calls it
  (reflexive, reciprocal, pronominal); Tr means the verb takes a direct object, so a verb whose
  object needs a preposition or the dative is Intr.
- a grammar value (countability, valency, position, number) says how the word is ordinarily used, as
  a learner's dictionary of Italian prints it: "Mass" is "uncountable" in that sense, although kinds
  of the thing can be counted. Followed by "mainly", the other use is common too. Report a value
  only when a learner's dictionary would not print it for this word or sense.
- position Attr means the adjective is used joined to a noun and not after a verb such as "be",
  wherever Italian puts it (before the noun in English, mostly after it in French); Pred means only
  after such a verb. Neither says on which side of the noun the adjective stands.
- a lexeme is one word with one way of saying and inflecting it. Two homonyms that are said and
  inflected alike are senses of one lexeme here, although dictionaries of Italian number them apart.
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

### 1. razzismo

**Lexeme 1: razzismo**, NOUN
- grammar: gender Fem; countability Mass
- said: /rat.ˈtsiz.mo/ razzìsmo (it-IT)
  1. [B1] atteggiamento di ostilità o disprezzo verso persone di altra origine o colore
     - example: Molti giovani si impegnano ogni giorno nella lotta al razzismo.
     - frames: razzismo verso qcn; razzismo contro qcn
     - collocations: lotta al razzismo; combattere il razzismo; episodio di razzismo; denunciare il razzismo; subire razzismo
  2. [B2] teoria secondo cui alcuni gruppi umani sono per natura superiori agli altri
     - example: Il razzismo del secolo scorso ha portato a persecuzioni terribili.
     - collocations: razzismo scientifico
- relations: derived_from razza (NOUN)

### 2. governatore

**Lexeme 1: governatore**, NOUN
- grammar: gender Masc; countability Count; note feminine governatrice
- said: /ɡo.ver.na.ˈto.re/ governatóre (it-IT)
  1. [B2] persona che amministra e dirige uno stato federato, una regione o una colonia
     - example: Ogni quattro anni gli elettori scelgono il nuovo governatore dello stato.
     - frames: governatore di qcs
     - collocations: governatore della Banca d'Italia; governatore della banca centrale
  2. [C1] persona che dirige la banca centrale di un paese
     - example: Domani il governatore della banca centrale presenterà la relazione annuale.
     - frames: governatore di qcs
     - collocations: eleggere il governatore; governatore della regione; governatore dello stato; governatore della colonia
- relations: agent_noun_of governare (VERB)

### 3. regolare

**Lexeme 1: regolare**, ADJ
- grammar: comparable True
- said: /re.ɡo.ˈla.re/ regolàre (it-IT)
  1. [B1] che si ripete o procede in modo costante, a intervalli uguali
     - example: Il medico ha detto che il battito del cuore è regolare.
     - collocations: a intervalli regolari; battito regolare; respiro regolare; con cadenza regolare
     - opposites: irregolare
  2. [B1] che si svolge in modo normale, senza problemi né imprevisti
     - example: Ai controlli dell’aeroporto per fortuna era tutto regolare.
     - collocations: tutto regolare
  3. [B2] armonioso e ben proporzionato nella forma
     - example: Quella ragazza ha un viso dai lineamenti molto regolari.
     - collocations: lineamenti regolari; poligono regolare
  4. [A2] che si coniuga o si declina seguendo il modello comune
     - example: In italiano molti verbi della prima coniugazione sono regolari.
     - collocations: verbo regolare
     - labels: domain grammar
     - grammar: comparable False
     - opposites: irregolare
- relations: derived_from regola (NOUN)
**Lexeme 2: regolare**, VERB
- grammar: conjugation 1; irregular False; note stress falls on the first syllable in some present forms: règolo, règolano
- said: /re.ɡo.ˈla.re/ regolàre (it-IT)
  1. [B1] modificare un apparecchio perché funzioni nel modo desiderato
     - example: Ho regolato la sveglia per le sei di domani mattina.
     - collocations: regolare il volume; regolare la temperatura; regolare la velocità; regolare l’orologio
     - grammar: valency Tr; auxiliary have
  2. [B2] stabilire con norme come deve svolgersi un’attività
     - example: Una nuova legge regola l’uso dei monopattini in città.
     - collocations: regolare il traffico
     - grammar: valency Tr; auxiliary have
  3. [B2] pagare quanto si deve per chiudere un conto o un debito
     - example: Prima di partire dobbiamo regolare il conto dell’albergo.
     - collocations: regolare il conto; regolare i conti
     - grammar: valency Tr; auxiliary have
  4. [B2] comportarsi in modo adatto alla situazione, anche moderandosi
     - example: Non conosco bene il capo e non so come regolarmi con lui.
     - frames: regolarsi con qcn/qcs; regolarsi in qcs
     - grammar: valency Refl; reflexive True; auxiliary be
- relations: derived_from regola (NOUN)

### 4. fenomeno

**Lexeme 1: fenomeno**, NOUN
- grammar: gender Masc; countability Count
- said: /fe.ˈnɔ.me.no/ fenòmeno (it-IT)
  1. [B1] fatto che si manifesta e può essere osservato o studiato
     - example: L’arcobaleno è un fenomeno che si vede spesso dopo un temporale.
  2. [B2] fatto o tendenza che assume particolare importanza nella società
     - example: Il lavoro da casa è ormai un fenomeno di massa.
  3. [B2] persona o cosa che stupisce per le sue qualità eccezionali
     - example: Mia sorella è un fenomeno con i numeri.
     - labels: formality informal, figurative True

### 5. salire

**Lexeme 1: salire**, VERB
- grammar: conjugation 3; irregular True; valency Both; auxiliary both
- said: /sa.ˈli.rɛ/ salìre (it-IT)
- forms: salgo [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] sàlgo; sali [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] sàli; sale [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] sàle; saliamo [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] saliàmo; salgono [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] sàlgono; salii [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] salìi; salì [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] salì; salirò [Mood=Ind, Tense=Fut, Person=1, Number=Sing, VerbForm=Fin] salirò; salga [Mood=Sub, Tense=Pres, Person=1,2,3, Number=Sing, VerbForm=Fin] sàlga; salito [Tense=Past, VerbForm=Part, Gender=Masc, Number=Sing] salìto
  1. [A1] andare verso un luogo più alto, a piedi o con un mezzo
     - example: Ogni sera salgo a piedi fino al quinto piano.
     - frames: salire qcs; salire su qcs; salire a + luogo
     - collocations: salire le scale; salire in cima; salire al piano di sopra; salire a piedi
     - grammar: valency Both; auxiliary both; note essere without a direct object, avere with one (ho salito le scale)
     - opposites: scendere
  2. [A1] entrare in un veicolo per fare un viaggio
     - example: Sali in macchina, ti accompagno io alla stazione.
     - frames: salire su qcs; salire in qcs
     - collocations: salire in macchina; salire sul treno; salire a bordo; salire sull'autobus
     - grammar: valency Intr; auxiliary be
     - opposites: scendere
  3. [B1] diventare più alto di livello, valore o quantità
     - example: In agosto la temperatura è salita oltre i quaranta gradi.
     - frames: qcs sale; salire di qcs
     - collocations: salire alle stelle; i prezzi salgono; la febbre sale; salire bruscamente
     - grammar: valency Intr; auxiliary be
     - opposites: scendere
  4. [B2] arrivare a una posizione o a un grado più alto
     - example: Il nuovo re salì al trono a soli vent'anni.
     - frames: salire a qcs
     - collocations: salire al trono; salire al potere; salire in classifica; salire di grado
     - labels: figurative True
     - grammar: valency Intr; auxiliary be

### 6. falso

**Lexeme 1: falso**, ADJ
- grammar: comparable True
- said: /ˈfal.so/ fàlso (it-IT)
  1. [A2] che non corrisponde alla verità o alla realtà
     - example: Quella notizia si è rivelata falsa dopo poche ore.
     - collocations: falso allarme; falsa testimonianza; notizia falsa; falsa speranza; vero o falso
     - opposites: vero
  2. [B1] non autentico, fatto a imitazione di un originale per ingannare
     - example: Alla frontiera hanno fermato un uomo con un passaporto falso.
     - collocations: banconota falsa; documenti falsi; nome falso; gioielli falsi
     - grammar: comparable False
     - opposites: autentico
  3. [B1] che mostra sentimenti o intenzioni diversi da quelli che ha davvero
     - example: Sembra gentile, ma con i colleghi è piuttosto falso.
     - frames: falso con qcn
     - collocations: amico falso; sorriso falso; falsa modestia
     - opposites: sincero
  4. [B2] sbagliato, che porta a un errore o a un risultato non voluto
     - example: Basta un passo falso e perdiamo il cliente.
     - collocations: passo falso; falsa partenza; falsa pista; falso problema
     - grammar: comparable False

### 7. obbligo

**Lexeme 1: obbligo**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈɔb.bli.ɡo/ òbbligo (it-IT)
- forms: obblighe [Number=Plur] òbblighi
  1. [B1] dovere imposto da una legge, da una regola, da un accordo o dalla coscienza
     - example: In molti uffici c’è l’obbligo di indossare il badge.
     - frames: obbligo di + inf; obbligo di qcs; avere l'obbligo di + inf
     - collocations: scuola dell'obbligo; essere d'obbligo; obbligo scolastico; obbligo di legge; imporre un obbligo; rispettare un obbligo; venir meno a un obbligo; senza obbligo d'acquisto
     - opposites: diritto
  2. [B2] debito di riconoscenza verso chi ci ha fatto un favore
     - example: Mi hai aiutato tanto, e adesso mi sento in obbligo con te.
     - frames: in obbligo con qcn; obbligo verso qcn
     - collocations: sentirsi in obbligo; essere in obbligo
- relations: derived_from obbligare (VERB)

### 8. iniziare

**Lexeme 1: iniziare**, VERB
- grammar: conjugation 1; irregular False; valency Both; auxiliary both
- said: /i.nit.ˈtsja.re/ iniziàre (it-IT)
  1. [A1] compiere i primi passi di un’attività o mettersi a fare qualcosa
     - example: Dopo cena ho iniziato a leggere il tuo libro.
     - frames: iniziare qcs; iniziare a + inf
     - grammar: valency Both; auxiliary have
     - opposites: finire
  2. [A2] prendere avvio in un certo momento o luogo
     - example: La lezione è iniziata mentre cercavo un posto libero.
     - frames: qcs inizia; iniziare con qcs
     - grammar: valency Intr; auxiliary be
     - opposites: finire
  3. [C1] guidare qualcuno nei primi passi di una nuova attività
     - example: È stata mia zia a iniziarmi alla fotografia.
     - frames: iniziare qcn a qcs
     - grammar: valency Tr; auxiliary have
  4. [C1] ammettere qualcuno in un gruppo attraverso un rito
     - example: Gli anziani iniziavano i giovani ai misteri della loro comunità.
     - frames: iniziare qcn a qcs
     - collocations: iniziare ai misteri di un culto
     - grammar: valency Tr; auxiliary have

### 9. museo

**Lexeme 1: museo**, NOUN
- grammar: gender Masc; countability Count
- said: /mu.ˈzɛ.o/ musèo (it-IT)
  1. [A1] raccolta di opere o oggetti di valore culturale, o il luogo dove si espongono
     - example: Domenica andiamo al museo a vedere una mostra di pittura.

### 10. evoluzione

**Lexeme 1: evoluzione**, NOUN
- grammar: gender Fem; countability Both
- said: /e.vo.lut.ˈtsjo.ne/ evoluzióne (it-IT)
  1. [B1] cambiamento graduale di qualcosa che si sviluppa nel corso del tempo
     - example: Negli ultimi anni la situazione ha avuto un’evoluzione positiva.
     - frames: l'evoluzione di qcs
     - collocations: in evoluzione; evoluzione storica; evoluzione tecnologica; in continua evoluzione; seguire l'evoluzione; evoluzione della situazione
     - opposites: involuzione
  2. [B2] processo per cui gli esseri viventi si trasformano attraverso molte generazioni
     - example: A scuola stiamo studiando la teoria dell’evoluzione delle specie.
     - collocations: teoria dell'evoluzione; evoluzione della specie; evoluzione umana
     - labels: domain biology
     - grammar: countability Mass
  3. [C1] movimento agile e complesso, compiuto da un atleta, un ballerino o un velivolo
     - example: I bambini guardavano a bocca aperta le evoluzioni degli acrobati.
     - collocations: evoluzioni aeree; fare evoluzioni
     - grammar: countability Count; number Plur, mainly
