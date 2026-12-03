# Italian: entries to check (3 of 6)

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

### 23. pesca

**Lexeme 1: pesca**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈpɛs.ka/ pèsca (it-IT)
  1. [A1] frutto tondeggiante dalla polpa succosa e dal grosso nocciolo, di solito con buccia vellutata
     - example: Ho tagliato una pesca matura a fettine per la merenda.
     - collocations: pesca noce; pesca sciroppata; pesca a polpa bianca; pesca a polpa gialla; succo di pesca; tè alla pesca
**Lexeme 2: pesca**, NOUN
- grammar: gender Fem; countability Both
- said: /ˈpes.ka/ pésca (it-IT)
  1. [A2] attività diretta a catturare animali che vivono nell’acqua
     - example: Mio zio va a pesca sul lago ogni domenica.
     - collocations: andare a pesca; licenza di pesca; pesca a strascico; pesca a mosca; pesca d’altura; pesca sportiva; pesca subacquea; pesca di frodo
     - grammar: countability Mass
  2. [B2] insieme degli animali acquatici catturati in una determinata occasione
     - example: I pescatori tornarono a riva con una pesca abbondante.
     - collocations: fare una buona pesca; pesca abbondante
     - grammar: countability Count
  3. [B2] gioco in cui i premi vengono assegnati estraendo biglietti oppure oggetti a sorte
     - example: Alla festa del quartiere abbiamo organizzato una pesca di beneficenza.
     - collocations: pesca di beneficenza; pesca a premi
     - grammar: countability Count
- relations: verbal_noun_of pescare (VERB), for sense 1, 2 only
**Lexeme 3: pesca**, ADJ
- grammar: invariable True; comparable False
- said: /ˈpɛs.ka/ pèsca (it-IT)
  1. [B2] di un colore generalmente chiaro tra il rosa e l’arancione
     - example: Ho scelto delle tende pesca per la camera da letto.
     - collocations: color pesca; rosa pesca
**Lexeme 4: pesca**, NOUN
- grammar: gender Masc; countability Mass; invariable True
- said: /ˈpɛs.ka/ pèsca (it-IT)
  1. [B2] colore tra il rosa e l’arancione, di solito chiaro
     - example: Per le pareti preferisco il pesca al rosa acceso.

### 24. casino

**Lexeme 1: casino**, NOUN
- grammar: gender Masc
- said: /ka.ˈzi.no/ casìno (it-IT), /ka.ˈsi.no/ casìno (it-IT, regional: centre and south of Italy)
  1. [B2] grande disordine o forte rumore che dà fastidio
     - example: Con tutto questo casino non riesco a sentire la tua voce.
     - collocations: fare casino; che casino; un gran casino
     - labels: formality informal
     - grammar: countability Both
  2. [B2] situazione complicata o difficile da cui è faticoso uscire
     - example: Se non paghiamo entro domani, finiamo in un bel casino.
     - collocations: combinare un casino; mettersi nei casini; essere nei casini; un bel casino
     - labels: formality informal
     - grammar: countability Count
  3. [C1] quantità molto grande di persone o di cose
     - example: Alla festa di ieri c'era un casino di gente.
     - frames: un casino di qcs
     - collocations: un casino di gente; piacere un casino
     - labels: formality informal
     - grammar: countability Count; number Sing; note always with un; un casino is also used alone as an adverb meaning very much
  4. [C1] locale in cui le prostitute ricevono i clienti a pagamento
     - example: In quel romanzo il protagonista passa le serate in un casino.
     - labels: time dated
     - grammar: countability Count
  5. [C2] piccola villa di campagna dei nobili, usata per la caccia o lo svago
     - example: Il conte invitava spesso gli amici nel suo casino di caccia.
     - collocations: casino di caccia
     - labels: time historical
     - grammar: countability Count
- relations: diminutive_of casa (NOUN), for sense 5 only; confusable casinò (NOUN): differs only by the final accent and stress; casinò is a gambling house

### 25. bisognare

**Lexeme 1: bisognare**, VERB
- grammar: conjugation 1; irregular False; auxiliary be; note used mostly in the third person singular
- said: /bi.zoɲ.ˈɲa.re/ bisognàre (it-IT)
  1. [A2] essere necessario fare qualcosa o che qualcosa accada
     - example: Per imparare bene una lingua bisogna fare molta pratica.
     - frames: bisogna + inf; bisogna che + cong
     - collocations: bisogna vedere; bisogna avere pazienza; bisogna fare attenzione
     - grammar: valency Impers
  2. [C1] essere necessario o utile a qualcuno
     - example: Se ti bisognano altri documenti, puoi chiedermeli in qualsiasi momento.
     - frames: bisognare a qcn
     - labels: time dated, style literary
     - grammar: valency Intr
- relations: derived_from bisogno (NOUN)

### 26. piacere

**Lexeme 1: piacere**, VERB
- grammar: conjugation 2; irregular True; auxiliary be
- said: /pja.ˈtʃe.re/ piacére (it-IT)
- forms: piaccio [Mood=Ind, Number=Sing, Person=1, Tense=Pres, VerbForm=Fin] /ˈpjat.tʃo/ piàccio; piaci [Mood=Ind, Number=Sing, Person=2, Tense=Pres, VerbForm=Fin] /ˈpja.tʃi/ piàci; piace [Mood=Ind, Number=Sing, Person=3, Tense=Pres, VerbForm=Fin] /ˈpja.tʃe/ piàce; piacciamo [Mood=Ind, Number=Plur, Person=1, Tense=Pres, VerbForm=Fin] /pjat.ˈtʃa.mo/ piacciàmo; piacciono [Mood=Ind, Number=Plur, Person=3, Tense=Pres, VerbForm=Fin] /ˈpjat.tʃo.no/ piàcciono; piacqui [Mood=Ind, Number=Sing, Person=1, Tense=Past, VerbForm=Fin] /ˈpjak.kwi/ piàcqui; piacque [Mood=Ind, Number=Sing, Person=3, Tense=Past, VerbForm=Fin] /ˈpjak.kwe/ piàcque; piacerò [Mood=Ind, Number=Sing, Person=1, Tense=Fut, VerbForm=Fin] /pja.tʃe.ˈrɔ/ piacerò; piaccia [Mood=Sub, Number=Sing, Person=1, Tense=Pres, VerbForm=Fin] /ˈpjat.tʃa/ piàccia; piaciuto [Tense=Past, VerbForm=Part] /pja.ˈtʃu.to/ piaciùto
  1. [A1] essere gradito ai sensi o alla mente, o corrispondere ai gusti di qualcuno
     - example: A mio fratello piace camminare nei boschi quando cade la neve.
     - frames: piacere a qcn; a qcn piace + inf; a qcn piace che + cong
     - collocations: piacere da matti; piacere da morire; fare come pare e piace; piacere a prima vista; piacere al pubblico
     - grammar: valency Intr
  2. [A2] suscitare simpatia, affetto o attrazione in una persona
     - example: Credo che a mia sorella piaccia davvero il nuovo vicino di casa.
     - frames: piacere a qcn
     - collocations: piacere al primo sguardo
     - grammar: valency Intr
  3. [B1] provare simpatia, interesse o attrazione in modo reciproco
     - example: Si sono conosciuti in treno e si sono piaciuti quasi subito.
     - grammar: valency Refl; reflexive True; auxiliary be; note reciprocal: each other
**Lexeme 2: piacere**, NOUN
- grammar: gender Masc; countability Both
- said: /pja.ˈtʃe.re/ piacére (it-IT)
  1. [A2] sensazione viva di benessere, gioia o soddisfazione del corpo o della mente
     - example: Accetto con grande piacere il vostro invito per la cena di sabato.
     - frames: il piacere di + inf; il piacere di qcs
     - collocations: con piacere; fare piacere; provare piacere; per puro piacere; i piaceri della tavola; i piaceri della vita
     - grammar: countability Both
     - opposites: dispiacere
  2. [A2] azione gentile fatta per aiutare qualcuno o rispondere a una richiesta
     - example: Potresti farmi il piacere di ritirare questo pacco prima di tornare?
     - frames: il piacere di + inf
     - collocations: per piacere; fare un piacere; chiedere un piacere; ricambiare il piacere
     - grammar: countability Count
  3. [B1] libera scelta, volontà o preferenza di una persona
     - example: Nella prova orale puoi iniziare parlando di un argomento a piacere.
     - collocations: a piacere; argomento a piacere; a proprio piacere
     - grammar: countability Mass
- relations: derived_from piacere (VERB)
**Lexeme 3: piacere**, INTJ
- said: /pja.ˈtʃe.re/ piacére (it-IT)
  1. [A1] si usa per salutare con cortesia una persona appena conosciuta
     - example: Sono la nuova insegnante di musica, piacere, cercavo proprio la segreteria.
     - collocations: piacere mio
- relations: derived_from piacere (NOUN)

### 27. stato

**Lexeme 1: stato**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈsta.to/ stàto (it-IT)
  1. [B1] condizione in cui si trova una persona, una cosa o una situazione
     - example: Nonostante gli anni, questa bicicletta è ancora in ottimo stato.
     - frames: stato di qcs
     - collocations: in buono stato; in cattivo stato; stato d’animo; stato di salute; stato di emergenza; stato di abbandono; stato di coscienza; stato di ebbrezza
  2. [A2] organizzazione politica che governa un territorio con proprie leggi, o il territorio stesso
     - example: Ogni cittadino ha diritti e doveri verso lo Stato.
     - collocations: capo di Stato; colpo di Stato; uomo di Stato; segreto di Stato; stato di diritto; stato sovrano; stato membro; affari di Stato
     - grammar: note often capitalized as Stato when referring to the government or nation as an institution
  3. [B1] posizione giuridica o sociale riconosciuta a una persona all’interno della comunità
     - example: Sul modulo devi indicare il tuo nome e il tuo stato civile.
     - collocations: stato civile; stato di famiglia; stato sociale; stato giuridico
  4. [B2] forma fisica che una sostanza assume in base a temperatura e pressione
     - example: Quando fa molto freddo, l’acqua passa dallo stato liquido a quello solido.
     - collocations: stato solido; stato liquido; stato gassoso; cambiamento di stato; passaggio di stato
     - labels: domain physics
- relations: confusable essere (VERB): identical in form to the past participle of essere; confusable stare (VERB): identical in form to the past participle of stare

### 28. problema

**Lexeme 1: problema**, NOUN
- grammar: gender Masc; countability Count
- said: /pro.ˈblɛ.ma/ problèma (it-IT)
- forms: problemi [Number=Plur] problèmi
  1. [A2] difficoltà o inconveniente che ostacola qualcosa o causa disagio
     - example: Da ieri ho un problema con la connessione di casa.
     - frames: avere un problema con qcn/qcs
     - collocations: non c’è problema; risolvere un problema; creare un problema; segnalare un problema; problema di salute; problema tecnico
  2. [B1] questione aperta che richiede una risposta o una decisione
     - example: In filosofia abbiamo discusso il problema del libero arbitrio.
     - frames: il problema di qcs
     - collocations: porsi il problema; sollevare un problema; affrontare un problema; problema di fondo
  3. [B1] quesito da risolvere con calcoli o ragionamenti a partire da dati noti
     - example: Oggi abbiamo risolto un problema di geometria usando due formule.
     - collocations: problema di geometria; problema di logica; dati del problema; risolvere un problema

### 29. porto

**Lexeme 1: porto**, NOUN
- grammar: gender Masc
- said: /ˈpɔr.to/ pòrto (it-IT)
  1. [A2] luogo riparato sulla costa dove le navi si fermano, caricano e scaricano
     - example: Ogni mattina i pescatori rientrano in porto con le reti piene.
     - collocations: entrare in porto; lasciare il porto; porto turistico; porto commerciale; porto franco; capitaneria di porto
     - grammar: countability Count
  2. [B2] luogo o condizione che offre riparo e sicurezza, o meta raggiunta con successo
     - example: Dopo tanti viaggi, questa casa è diventata il mio porto sicuro.
     - collocations: porto sicuro; andare in porto; condurre in porto
     - labels: figurative True
     - grammar: countability Count
  3. [C1] il portare con sé armi, permesso dalla legge solo con una licenza
     - example: Per andare a caccia bisogna avere il porto d’armi.
     - collocations: porto d’armi; porto abusivo di armi
     - labels: domain law
     - grammar: countability Mass
  4. [C1] spesa per il trasporto o la spedizione di una merce
     - example: Il pacco arriverà con porto assegnato, quindi paga il destinatario.
     - collocations: porto assegnato; franco di porto
     - grammar: countability Mass
  5. [B2] vino dolce e forte prodotto nel nord del Portogallo
     - example: Dopo cena il nonno beve sempre un bicchierino di porto.
     - grammar: countability Mass
- relations: derived_from portare (VERB), for sense 3, 4 only

### 30. ancora

**Lexeme 1: ancora**, ADV
- said: /an.ˈko.ra/ ancóra (it-IT, ancora), /an.ˈkor/ ancór (it-IT, ancor, less_common)
- spellings: ancora (it-IT); ancor (it-IT)
  1. [A1] indica che una situazione continua nel momento di cui si parla
     - example: Quando sono uscita, fuori pioveva ancora.
     - collocations: ancora oggi; ancora adesso; ancora per poco
  2. [A1] indica che fino al momento considerato un fatto atteso non è avvenuto
     - example: Il treno non è ancora arrivato in stazione.
     - collocations: non ancora
     - grammar: note Used with negation, including in the short answer «non ancora».
  3. [A1] un’altra volta, ripetendo qualcosa di già fatto
     - example: La storia mi è piaciuta tanto che vorrei sentirla ancora.
     - collocations: ancora una volta; una volta ancora
  4. [A2] in aggiunta a quanto già presente, previsto o detto
     - example: Per finire la torta mi servono ancora due uova.
     - collocations: ancora un po’; ancora uno; e altro ancora
  5. [B1] indica che la differenza espressa da un confronto è maggiore
     - example: La seconda salita è ancora più ripida della prima.
     - frames: ancora più + agg; ancora meno + agg
     - collocations: ancora meglio; peggio ancora; ancora di più
- relations: confusable ancora (NOUN): The noun is stressed on the first syllable and the adverb on the second.
**Lexeme 2: ancora**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈan.ko.ra/ àncora (it-IT)
  1. [B1] attrezzo che fa presa sul fondo per tenere ferma un’imbarcazione
     - example: Abbiamo gettato l’ancora in una baia al riparo dal vento.
     - collocations: gettare l’ancora; levare l’ancora; dare fondo all’ancora; salpare l’ancora; restare all’ancora
  2. [B2] persona o cosa su cui contare in un momento difficile
     - example: In quei mesi difficili mia sorella è stata la mia ancora.
     - collocations: ancora di salvezza
     - labels: figurative True

### 31. uovo

**Lexeme 1: uovo**, NOUN
- grammar: gender Masc; countability Count; irregular True; note the plural is feminine: le uova
- said: /ˈwɔ.vo/ uòvo (it-IT)
- forms: uova [Number=Plur, Gender=Fem] /ˈwɔ.va/ uòva
  1. [A1] prodotto della gallina, chiuso in un guscio, che si mangia cotto o crudo
     - example: A colazione mangio spesso un uovo sodo con il pane.
     - collocations: uovo sodo; uovo alla coque; uovo al tegamino; uova strapazzate; uovo in camicia; sbattere le uova; rompere un uovo; tuorlo d'uovo; bianco d'uovo; pasta all'uovo
  2. [A2] corpo deposto dalle femmine di molti animali, da cui nasce il piccolo
     - example: La tartaruga depone le uova nella sabbia calda della spiaggia.
     - collocations: deporre le uova; covare le uova; fare l'uovo; uova di pesce; guscio d'uovo
  3. [A2] oggetto di forma ovale, in particolare dolce di cioccolato regalato a Pasqua
     - example: I bambini hanno trovato una sorpresa dentro l'uovo di cioccolato.
     - collocations: uovo di Pasqua; uovo di cioccolato

### 32. figo

**Lexeme 1: figo**, ADJ
- grammar: comparable True
- said: /ˈfi.ɡo/ fìgo (it-IT, figo), /ˈfi.ko/ fìco (it-IT, fico)
- spellings: figo (it-IT); fico (it-IT)
  1. [B1] di aspetto molto bello e attraente
     - example: Il nuovo collega di mia sorella è proprio figo.
     - labels: formality informal
  2. [B1] che piace molto perché bello, originale o di moda
     - example: Ieri sera abbiamo visto un film davvero figo al cinema.
     - collocations: che figo
     - labels: formality informal
**Lexeme 2: figo**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfi.ɡo/ fìgo (it-IT, figo), /ˈfi.ko/ fìco (it-IT, fico)
- spellings: figo (it-IT); fico (it-IT)
  1. [B2] ragazzo o uomo molto bello e attraente
     - example: Si crede un gran figo, ma nessuno lo sopporta.
     - collocations: fare il figo; un gran figo
     - labels: formality informal
- relations: derived_from figo (ADJ)

### 33. braccio

**Lexeme 1: braccio**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈbrat.tʃo/ bràccio (it-IT)
- forms: braccia [Number=Plur, Gender=Fem] bràccia; bracci [Number=Plur, Gender=Masc] bràcci
  1. [A1] parte del corpo che va dalla spalla alla mano
     - example: Mi ha preso per un braccio per aiutarmi a salire.
     - frames: prendere qcn per un braccio; tenere qcn/qcs in braccio
     - collocations: prendere in braccio; andare a braccetto; dare il braccio; incrociare le braccia; allargare le braccia; stringere tra le braccia; accogliere a braccia aperte
  2. [B2] parte allungata che sporge dal corpo principale di un oggetto o di una macchina
     - example: Il braccio della gru solleva la trave sopra il tetto.
     - collocations: braccio della gru; braccio meccanico; braccio del giradischi; candelabro a più bracci
  3. [B2] tratto d’acqua stretto e allungato che si dirama o separa due terre
     - example: Un breve braccio di mare separa l’isola dalla costa.
     - collocations: braccio di mare; braccio di un fiume
  4. [B2] parte di un edificio che si estende da una zona centrale
     - example: Le celle del nuovo braccio del carcere sono ancora vuote.
     - collocations: braccio del carcere; braccio della morte
  5. [C1] persona o gruppo che mette in pratica le decisioni di altri
     - example: Quella società è il braccio operativo della banca.
     - collocations: braccio destro; braccio operativo; braccio armato
     - labels: figurative True
  6. [C1] persone che con il loro lavoro fisico svolgono un compito
     - example: Per finire la raccolta prima della pioggia servono altre braccia.
     - collocations: braccia da lavoro
     - labels: figurative True
     - grammar: number Plur
  7. [C2] antica unità di lunghezza il cui valore variava da luogo a luogo
     - example: Il mercante misurò quattro braccia di stoffa sul banco.
     - labels: time historical
