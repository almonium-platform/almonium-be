# Italian: entries to check (3 of 3)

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

### 21. gesto

**Lexeme 1: gesto**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈdʒɛ.sto/ gèsto (it-IT)
  1. [A2] movimento della mano, delle braccia o del corpo che comunica qualcosa
     - example: Mi ha salutato con un gesto della mano dall'altra parte della strada.
     - collocations: fare un gesto; gesto della mano; fare un gesto di saluto; gesto osceno; parlare a gesti
  2. [B1] azione che mostra un sentimento, un'intenzione o un modo di essere
     - example: Pagare la cena a tutti è stato davvero un bel gesto.
     - frames: un gesto di qcs
     - collocations: un bel gesto; compiere un gesto; gesto simbolico; gesto disperato; gesto estremo; un gesto di solidarietà; un gesto di generosità

### 22. cattivo

**Lexeme 1: cattivo**, ADJ
- grammar: comparable True
- said: /kat.ˈti.vo/ cattìvo (it-IT)
- forms: peggiore [Degree=Cmp] peggióre (beside più cattivo; in the sense of wicked, più cattivo is usual); pessimo [Degree=Abs] pèssimo (beside cattivissimo)
  1. [A1] che fa del male agli altri volentieri e senza pietà
     - example: Nella fiaba la regina cattiva vuole avvelenare la ragazza.
     - frames: cattivo con qcn
     - collocations: persona cattiva; cattive intenzioni; lingua cattiva
     - opposites: buono
  2. [A1] che non ubbidisce e si comporta male, detto di bambini o animali
     - example: Se fai il cattivo, stasera niente televisione!
     - collocations: fare il cattivo; bambino cattivo; cane cattivo
     - opposites: buono
  3. [B1] di scarsa qualità, fatto male o poco adatto allo scopo
     - example: Questa scarpa è fatta con un cuoio di cattiva qualità.
     - collocations: cattiva qualità; fare una cattiva figura; in cattive condizioni; cattivo gusto; cattivo esempio; cattiva abitudine; cattivo uso
     - opposites: buono
  4. [B1] che dà una sensazione sgradevole o spiacevole
     - example: Da quella stanza chiusa esce un cattivo odore.
     - collocations: cattivo odore; cattivo sapore; cattivo tempo; di cattivo umore; cattiva notizia
     - opposites: buono

### 23. elenco

**Lexeme 1: elenco**, NOUN
- grammar: gender Masc; countability Count
- said: /e.ˈlɛn.ko/ elènco (it-IT)
- forms: elenche [Number=Plur] elènchi
  1. [A2] serie di nomi, cose o dati scritti uno dopo l’altro
     - example: Prima di uscire faccio sempre l’elenco delle cose da comprare.
     - frames: elenco di qcs
     - collocations: fare un elenco; stilare un elenco; compilare un elenco; elenco telefonico; lungo elenco; elenco della spesa; in elenco

### 24. rapidamente

**Lexeme 1: rapidamente**, ADV
- said: /ra.pi.da.ˈmen.te/ rapidaménte (it-IT)
  1. [A2] con grande velocità o nel giro di poco tempo
     - example: Dopo le piogge il livello del fiume è salito rapidamente.
     - collocations: crescere rapidamente; diffondersi rapidamente; cambiare rapidamente; muoversi rapidamente; aumentare rapidamente
     - opposites: lentamente
- relations: adverb_of rapido (ADJ)

### 25. dialogo

**Lexeme 1: dialogo**, NOUN
- grammar: gender Masc
- said: /di.ˈa.lo.ɡo/ diàlogo (it-IT)
  1. [B1] confronto tra persone o gruppi diversi per capirsi o trovare un accordo
     - example: Il governo vuole riaprire il dialogo con i sindacati.
     - frames: dialogo con qcn; dialogo tra qcn e qcn
     - collocations: aprire il dialogo; avviare un dialogo; cercare il dialogo; interrompere il dialogo; disponibilità al dialogo; dialogo costruttivo; dialogo tra le parti
     - grammar: countability Mass, mainly
  2. [B1] parti di un film, di un libro o di uno spettacolo in cui i personaggi parlano
     - example: I dialoghi di questo film sono scritti molto bene.
     - grammar: countability Count; number Plur, mainly
  3. [C1] opera letteraria o filosofica scritta come conversazione tra personaggi
     - example: A scuola stiamo leggendo un dialogo di Platone sull’amicizia.
     - labels: domain literature
     - grammar: countability Count

### 26. industria

**Lexeme 1: industria**, NOUN
- grammar: gender Fem; countability Both
- said: /in.ˈdus.trja/ indùstria (it-IT)
  1. [B1] attività di produzione di beni in grande quantità con macchine e lavoro organizzato
     - example: In questa regione l’industria dà lavoro a migliaia di persone.
     - collocations: industria pesante; industria leggera; lavorare nell’industria; sviluppo dell’industria
     - grammar: countability Mass
     - opposites: artigianato
  2. [B1] insieme delle imprese che producono beni o servizi dello stesso tipo
     - example: Negli ultimi anni l’industria del turismo è cresciuta moltissimo.
     - frames: l’industria di qcs
     - collocations: industria tessile; industria alimentare; industria automobilistica; industria farmaceutica; industria chimica; industria cinematografica
     - grammar: countability Count
  3. [B1] impresa o stabilimento dove si producono beni in grande quantità
     - example: Mio padre lavora da vent’anni in un’industria di mobili.
     - grammar: countability Count
  4. [C2] abilità e impegno costante nel fare qualcosa
     - example: Con grande industria riuscì a costruirsi la casa da solo.
     - labels: style literary
     - grammar: countability Mass

### 27. milione

**Lexeme 1: milione**, NOUN
- grammar: gender Masc; countability Count; note takes di before a noun: un milione di persone
- said: /mi.ˈljo.ne/ milióne (it-IT)
  1. [A2] numero uguale a mille volte mille
     - example: Ogni anno la città accoglie più di un milione di turisti.
     - frames: un milione di qcs
     - collocations: un milione di euro; milioni di persone; milioni di anni; guadagnare milioni
  2. [B1] quantità grandissima, molto più grande di quanto si possa contare
     - example: Te l'ho già spiegato un milione di volte!
     - frames: un milione di qcs
     - collocations: un milione di volte; uno su un milione
     - labels: figurative True, formality formal

### 28. minimo

**Lexeme 1: minimo**, ADJ
- grammar: comparable False; note superlative of piccolo
- said: /ˈmi.ni.mo/ mìnimo (it-IT)
  1. [B1] più piccolo o più basso tra quelli possibili, richiesti o consentiti
     - example: L’età minima per partecipare al corso è di sedici anni.
     - opposites: massimo
  2. [B2] molto piccolo, di poca importanza o quasi nullo
     - example: Tra le due versioni ci sono soltanto differenze minime.
     - collocations: non avere la minima idea
**Lexeme 2: minimo**, NOUN
- grammar: gender Masc; countability Both
- said: /ˈmi.ni.mo/ mìnimo (it-IT)
  1. [B1] la quantità o il grado più basso possibile o richiesto
     - example: Per aprire il corso serve un minimo di otto iscritti.
     - frames: un minimo di qcs
     - collocations: come minimo; ridurre al minimo
     - grammar: countability Count
     - opposites: massimo
  2. [B2] regime di un motore acceso quando non si preme l’acceleratore
     - example: Al semaforo il motore non tiene il minimo e si spegne.
     - collocations: girare al minimo; tenere il minimo
     - grammar: countability Mass
- relations: derived_from minimo (ADJ)

### 29. terremoto

**Lexeme 1: terremoto**, NOUN
- grammar: gender Masc; countability Count
- said: /ter.re.ˈmɔ.to/ terremòto (it-IT)
  1. [B1] scossa improvvisa e violenta del suolo, causata da movimenti profondi del pianeta
     - example: Il terremoto di stanotte ha svegliato tutto il paese.
     - collocations: scossa di terremoto; un forte terremoto; terremoto di magnitudo; sentire il terremoto; zona colpita dal terremoto; vittime del terremoto
  2. [B2] cambiamento improvviso e profondo che sconvolge una situazione
     - example: Lo scandalo ha provocato un vero terremoto nel governo.
     - collocations: terremoto politico; terremoto giudiziario; scatenare un terremoto
     - labels: figurative True
  3. [B2] persona molto vivace che non sta mai ferma e crea disordine
     - example: Quel bambino è un terremoto, non sta fermo un minuto.
     - labels: formality formal, figurative True

### 30. fiscale

**Lexeme 1: fiscale**, ADJ
- said: /fi.ˈska.le/ fiscàle (it-IT)
  1. [B1] che riguarda le tasse e il modo in cui lo Stato le riscuote
     - example: Il nostro professore è fiscale anche sui minuti di ritardo.
     - collocations: codice fiscale; evasione fiscale; pressione fiscale; scontrino fiscale; ricevuta fiscale; paradiso fiscale; anno fiscale; dichiarazione fiscale; regime fiscale
     - grammar: position Attr; comparable False
  2. [C1] molto severo e rigido nel rispettare o far rispettare le regole
     - example: Ogni anno dobbiamo presentare la dichiarazione fiscale entro giugno.
     - frames: essere fiscale su qcs
     - collocations: controllo fiscale
     - labels: figurative True
     - grammar: comparable True
- relations: adjective_of fisco (NOUN)
