# Italian: two entries for each word (11 words)

Each word below has two entries of a learner's dictionary of Italian, A and B, written by two different writers
under the same rules. You are not told which writer wrote which, and the sides change from word to word. Some of
these words are hard on purpose: two words under one spelling, forms that are not words of their own, senses of
one country only, rude words.

For each word say which entry serves a learner better, and name the faults of each. A writer may have refused a
word as no dictionary word of its own ("refused: inflected form of ..."); that is right for an inflected form, an
abbreviation or a name, and wrong for a word a dictionary of Italian lists.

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

One line of JSON for every word, in the order given, inside a single ```json block:

```json
{"id": 1, "better": "A", "why": "B lacks the metal, the commoner of the two words spelt lead", "A": [], "B": [{"fault": "missing-core", "where": "lexemes", "what": "the metal is missing"}]}
```

"better" is "A", "B" or "same": "same" only when you could not say which you would rather give a learner. "why" is
one sentence. "A" and "B" list each entry's faults as above, empty when it has none.

## The words

### 1. ancora

#### Entry A

**Lexeme 1: ancora**, ADV
- said: /an.ˈko.ra/ ancóra (it-IT, ancora), /an.ˈkor/ ancor (it-IT, ancor: truncated form, mostly before a consonant: ancor più)
- spellings: ancora (it-IT); ancor (it-IT)
  1. [A1] anche adesso o fino al momento indicato, senza interruzione
     - example: Alle undici di sera mio fratello stava ancora studiando.
     - collocations: non ancora; ancora oggi; ancora adesso
  2. [A2] un’altra volta, ripetendo ciò che è già avvenuto
     - example: Puoi spiegarmi ancora come si arriva alla stazione?
     - collocations: ancora una volta
  3. [A2] in aggiunta a quanto c’è già o è già stato dato
     - example: Vuoi ancora un po’ di pasta o hai finito?
     - collocations: ancora un po’; ancora cinque minuti
  4. [B1] usato davanti a un comparativo per renderlo più forte
     - example: Oggi fa ancora più freddo di ieri sera.
     - frames: ancora più + agg; ancora meno + agg
     - collocations: ancora di più; ancor prima
**Lexeme 2: ancora**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈan.ko.ra/ àncora (it-IT)
  1. [B1] attrezzo di metallo che, calato sul fondo, tiene ferma una nave
     - example: La barca ha gettato l’ancora in una piccola baia tranquilla.
     - collocations: gettare l’ancora; levare l’ancora; salpare l’ancora; all’ancora
  2. [B2] persona o cosa che offre aiuto e sicurezza in un momento difficile
     - example: Per lui quel lavoro è stato un’ancora di salvezza.
     - collocations: ancora di salvezza
     - labels: figurative True
- relations: confusable ancora (ADV): spelt the same but stressed on the second syllable (ancóra, still/again) instead of the first (àncora)

#### Entry B

**Lexeme 1: ancora**, ADV
- said: /an.ˈko.ra/ ancóra (it-IT)
  1. [A1] fino a questo momento o a un momento dato, senza cambiamenti
     - example: Non ho ancora finito di leggere il libro che mi hai prestato.
     - collocations: non ancora; ancora oggi; ancora adesso
  2. [A1] di nuovo, in aggiunta a una o più volte precedenti
     - example: Se sbagli, prova ancora con più calma.
     - collocations: ancora una volta; ancora e ancora
  3. [A2] in più, in aggiunta a una quantità già indicata
     - example: Vorrei ancora un po' di pane, per favore.
     - collocations: ancora un po'
  4. [A2] in misura maggiore, usato davanti a un comparativo per rafforzarlo
     - example: Oggi fa ancora più freddo di ieri.
     - collocations: ancora più; ancora meno; ancora meglio; ancora peggio
- relations: confusable ancora (NOUN): same spelling as àncora (anchor), which is stressed on the first syllable
**Lexeme 2: ancora**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈan.ko.ra/ àncora (it-IT)
  1. [B1] pesante attrezzo di ferro che si cala in mare per tenere ferma una nave
     - example: La nave ha gettato l'ancora vicino alla costa prima del tramonto.
     - collocations: gettare l'ancora; salpare l'ancora; levare l'ancora; essere all'ancora
  2. [B2] persona o cosa che offre sostegno e sicurezza in un momento difficile
     - example: La famiglia è stata la sua unica ancora durante la malattia.
     - collocations: ancora di salvezza
     - labels: figurative True
- relations: confusable ancora (ADV): same spelling as ancóra (still, again), which is stressed on the second syllable

### 2. pesca

#### Entry A

**Lexeme 1: pesca**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈpɛs.ka/ pèsca (it-IT)
  1. [A2] frutto rotondo con buccia vellutata, polpa dolce e succosa e un grosso nocciolo
     - example: D'estate mi piace mangiare una pesca fresca dopo pranzo.
     - collocations: pesche sciroppate; succo di pesca; tè alla pesca; marmellata di pesche; sbucciare una pesca
**Lexeme 2: pesca**, NOUN
- grammar: gender Fem
- said: /ˈpes.ka/ pésca (it-IT)
  1. [A2] attività di catturare animali che vivono nell'acqua, per lavoro o per sport
     - example: Ogni domenica mattina mio nonno va a pesca sul lago.
     - collocations: andare a pesca; canna da pesca; pesca sportiva; pesca subacquea; pesca a strascico; pesca d'altura; divieto di pesca
     - grammar: countability Mass
  2. [B2] gioco a premi in cui si estraggono a sorte dei biglietti
     - example: Alla festa del paese hanno organizzato una pesca di beneficenza.
     - collocations: pesca di beneficenza; biglietto della pesca
     - grammar: countability Count
- relations: verbal_noun_of pescare (VERB), for sense 1 only

#### Entry B

**Lexeme 1: pesca**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈpɛs.ka/ pèsca (it-IT)
  1. [A2] frutto estivo tondeggiante, con buccia vellutata e polpa dolce attorno a un nocciolo
     - example: Ho comprato un chilo di pesche mature al mercato del quartiere.
     - collocations: pesca noce; pesca sciroppata; succo di pesca; tè alla pesca; color pesca
**Lexeme 2: pesca**, NOUN
- grammar: gender Fem; countability Both
- said: /ˈpes.ka/ pésca (it-IT)
  1. [A2] attività di catturare animali marini o d'acqua dolce per lavoro o svago
     - example: Mio nonno ama andare a pesca sul fiume la domenica mattina.
     - collocations: andare a pesca; canna da pesca; barca da pesca; pesca sportiva; pesca d'altura; pesca a strascico; divieto di pesca
     - grammar: countability Mass
  2. [B1] quantità di animali acquatici catturati in una sola uscita o giornata
     - example: Dopo ore in barca, siamo tornati in porto con una pesca abbondante.
     - collocations: buona pesca; pesca abbondante; pesca del giorno
     - grammar: countability Count
  3. [B2] gioco in cui si estraggono a sorte biglietti per vincere piccoli premi
     - example: Alla festa della scuola hanno organizzato una pesca di beneficenza per raccogliere fondi.
     - collocations: pesca di beneficenza
     - grammar: countability Count
- relations: verbal_noun_of pescare (VERB), for sense 1, 2 only

### 3. stato

#### Entry A

**Lexeme 1: stato**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈsta.to/ stàto (it-IT)
  1. [A2] condizione in cui si trova una persona o una cosa in un certo momento
     - example: La casa è vecchia ma si trova ancora in buono stato.
     - collocations: in buono stato; in cattivo stato; stato di salute; stato d’animo; stato di emergenza; stato civile
  2. [A2] comunità politica organizzata con proprie leggi, governo e territorio indipendente
     - example: Ogni cittadino deve rispettare le leggi dello Stato in cui vive.
     - collocations: capo di Stato; colpo di Stato; Stato di diritto; stato sovrano; dipendente dello Stato
  3. [B1] forma fisica che assume la materia in base a temperatura e pressione
     - example: A zero gradi l’acqua passa dallo stato liquido allo stato solido.
     - collocations: stato solido; stato liquido; stato gassoso; passaggio di stato

#### Entry B

**Lexeme 1: stato**, NOUN
- grammar: gender Masc
- said: /ˈsta.to/ stàto (it-IT)
  1. [A2] modo di essere o condizione in cui si trova qualcuno o qualcosa
     - example: Nonostante gli anni, la vecchia bicicletta è ancora in buono stato.
     - frames: in stato di qcs
     - collocations: in buono stato; in cattivo stato; stato di salute; stato d'animo; stato di emergenza; allo stato liquido; stato interessante
     - grammar: countability Count
  2. [B1] comunità di persone che vive su un territorio con un proprio governo e proprie leggi
     - example: Lo Stato deve garantire a tutti un'istruzione gratuita.
     - collocations: colpo di Stato; capo dello Stato; uomo di Stato; segreto di Stato; esame di Stato; Stato membro; Stato sociale
     - grammar: countability Count; note often written with a capital letter: Stato
  3. [B2] posizione di una persona rispetto alla legge o alla società
     - example: Nel modulo bisogna indicare anche il proprio stato civile.
     - collocations: stato civile; stato di famiglia
     - grammar: countability Mass

### 4. porto

#### Entry A

**Lexeme 1: porto**, NOUN
- grammar: gender Masc; countability Both
- said: /ˈpɔr.to/ pòrto (it-IT)
  1. [A2] tratto di costa attrezzato per l’approdo, la sosta e il carico delle navi
     - example: Le navi da carico arrivano al porto ogni mattina molto presto.
     - collocations: porto turistico; porto commerciale; porto marittimo; porto di mare; entrare in porto; salpare dal porto
     - grammar: countability Count
  2. [B2] luogo o condizione che offre riparo, sicurezza e tranquillità
     - example: Per lei la casa dei nonni è sempre stata un porto sicuro.
     - collocations: porto sicuro
     - labels: figurative True
     - grammar: countability Count
  3. [B2] il tenere con sé un oggetto o un’arma, spesso dietro autorizzazione
     - example: Per possedere una pistola serve il permesso di porto d’armi.
     - collocations: porto d’armi; licenza di porto d’armi
     - grammar: countability Mass
  4. [B2] vino dolce e liquoroso, rosso o bianco, prodotto in Portogallo
     - example: Dopo cena abbiamo bevuto un bicchiere di porto con i dolci.
     - collocations: porto rosso; porto bianco; bicchiere di porto
     - grammar: countability Mass, mainly
- relations: derived_from portare (VERB), for sense 3 only

#### Entry B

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

### 5. uovo

#### Entry A

**Lexeme 1: uovo**, NOUN
- grammar: gender Masc; countability Count; irregular True; note plural is feminine: le uova
- said: /ˈwɔ.vo/ uòvo (it-IT)
- forms: uova [Number=Plur, Gender=Fem] /ˈwɔ.va/ uòva
  1. [A1] corpo ovale deposto da uccelli e altri animali, da cui nasce il piccolo
     - example: Per fare questa torta servono tre uova e un po' di zucchero.
     - collocations: uovo sodo; uovo alla coque; uovo al tegamino; uova strapazzate; rompere un uovo; sbattere le uova; deporre le uova; covare le uova; uovo fresco; guscio d'uovo
  2. [A2] dolce od oggetto di forma ovale, spesso di cioccolato, regalato a Pasqua
     - example: Ai bambini piace soprattutto la sorpresa dentro l'uovo di cioccolato.
     - collocations: uovo di Pasqua; uovo di cioccolato; rompere l'uovo
  3. [C1] cellula riproduttiva femminile che, se fecondata, dà origine a un nuovo essere
     - example: Lo spermatozoo raggiunge l'uovo e lo feconda nelle tube.
     - collocations: uovo fecondato; fecondare l'uovo
     - labels: domain biology

#### Entry B

**Lexeme 1: uovo**, NOUN
- grammar: gender Masc; countability Count; irregular True
- said: /ˈwɔ.vo/ uòvo (it-IT)
- forms: uova [Number=Plur, Gender=Fem] /ˈwɔ.va/ uòva
  1. [A1] corpo ovale prodotto dalle femmine di uccelli e altri animali, spesso usato come cibo
     - example: Per preparare questa torta servono tre uova fresche e un po’ di zucchero.
     - collocations: uovo sodo; uovo al tegamino; uova strapazzate; sbattere le uova; deporre le uova; pasta all’uovo
  2. [A2] oggetto o dolce di forma ovale, soprattutto quello di cioccolato regalato a Pasqua
     - example: I bambini hanno aperto il loro uovo di cioccolato subito dopo pranzo.
     - collocations: uovo di Pasqua; uovo di cioccolato

### 6. braccio

#### Entry A

**Lexeme 1: braccio**, NOUN
- grammar: gender Masc; countability Count; note plural le braccia for the body, i bracci for the other senses
- said: /ˈbrat.tʃo/ bràccio (it-IT)
- forms: braccia [Number=Plur, Gender=Fem] bràccia; bracci [Number=Plur, Gender=Masc] bràcci
  1. [A1] ciascuno dei due arti superiori del corpo umano, dalla spalla alla mano
     - example: Il bambino si è addormentato tra le braccia della mamma.
     - collocations: prendere in braccio; tenere in braccio; a braccia aperte; incrociare le braccia; a braccia conserte; allargare le braccia; rompersi un braccio
  2. [B2] parte allungata che si stacca da un corpo centrale o da una struttura
     - example: La nave entrò in un braccio di mare riparato dal vento.
     - collocations: braccio di mare; braccio di fiume; braccio della gru; braccio di un edificio
  3. [B2] persona o gruppo che agisce per conto di altri, eseguendone la volontà
     - example: Da molti anni lei è il braccio destro del direttore.
     - collocations: braccio destro; braccio armato; il braccio della legge
     - labels: figurative True

#### Entry B

**Lexeme 1: braccio**, NOUN
- grammar: gender Masc; countability Count; irregular True
- said: /ˈbrat.tʃo/ bràccio (it-IT)
- forms: braccia [Number=Plur, Gender=Fem] /ˈbrat.tʃa/ bràccia; bracci [Number=Plur, Gender=Masc] /ˈbrat.tʃi/ bràcci
  1. [A1] ciascuno dei due arti superiori del corpo umano, dalla spalla alla mano
     - example: Si è rotto il braccio cadendo dalla bicicletta ieri pomeriggio.
     - collocations: prendere in braccio; tenere in braccio; a braccia aperte; a braccia conserte; incrociare le braccia; alzare il braccio
  2. [B2] parte lunga e sporgente di una macchina, un oggetto o un edificio
     - example: Il lungo braccio della gru solleva i materiali fino al tetto.
     - collocations: braccio meccanico; braccio robotico
  3. [B2] tratto stretto di mare o ramo secondario di un fiume
     - example: Un breve braccio di mare separa l'isola dalla costa vicina.
     - collocations: braccio di mare; braccio di fiume

### 7. problema

#### Entry A

**Lexeme 1: problema**, NOUN
- grammar: gender Masc; countability Count
- said: /pro.ˈblɛ.ma/ problèma (it-IT)
- forms: problemi [Number=Plur] problèmi
  1. [A1] situazione difficile o questione da chiarire che bisogna affrontare e risolvere
     - example: Se hai qualche problema con il computer, chiamami pure.
     - frames: problema di qcs; problema con qcn/qcs; il problema è che + ind
     - collocations: risolvere un problema; affrontare un problema; porre un problema; creare problemi; avere problemi; nessun problema; problema serio; problemi di salute
  2. [A2] esercizio in cui si deve trovare un risultato partendo da dati conosciuti
     - example: Per domani dobbiamo fare tre problemi di geometria.
     - collocations: risolvere un problema; problema di matematica; problema di geometria
  3. [B2] persona o cosa che dà continue preoccupazioni o fastidi
     - example: Quel cane è diventato un vero problema per tutto il condominio.
     - labels: formality informal, figurative True

#### Entry B

**Lexeme 1: problema**, NOUN
- grammar: gender Masc; countability Count
- said: /pro.ˈblɛ.ma/ problèma (it-IT)
- forms: problemi [Number=Plur] problèmi
  1. [A1] situazione difficile o ostacolo che bisogna affrontare e superare
     - example: Se hai qualche problema con il modulo, chiedi pure aiuto.
     - frames: problema con qcn/qcs; problema di qcs
     - collocations: risolvere un problema; affrontare un problema; creare un problema; avere un problema; nessun problema; problema grave
  2. [B1] questione importante o complessa da esaminare e discutere
     - example: Il convegno affronta il problema della mancanza di acqua.
     - frames: problema di qcs
     - collocations: porre un problema; sollevare un problema; il problema principale
  3. [A2] esercizio in cui bisogna trovare un risultato partendo da alcuni dati
     - example: Non riesco a capire questo problema di geometria.
     - collocations: problema di matematica; risolvere un problema; impostare un problema

### 8. piacere

#### Entry A

**Lexeme 1: piacere**, VERB
- grammar: conjugation 2; irregular True; auxiliary be
- said: /pja.ˈtʃe.re/ piacére (it-IT)
- forms: piaccio [Mood=Ind, Number=Sing, Person=1, Tense=Pres, VerbForm=Fin] piàccio; piaci [Mood=Ind, Number=Sing, Person=2, Tense=Pres, VerbForm=Fin] piàci; piace [Mood=Ind, Number=Sing, Person=3, Tense=Pres, VerbForm=Fin] piàce; piacciamo [Mood=Ind, Number=Plur, Person=1, Tense=Pres, VerbForm=Fin] piacciàmo; piacciono [Mood=Ind, Number=Plur, Person=3, Tense=Pres, VerbForm=Fin] piàcciono; piacqui [Mood=Ind, Number=Sing, Person=1, Tense=Past, VerbForm=Fin] piàcqui; piacque [Mood=Ind, Number=Sing, Person=3, Tense=Past, VerbForm=Fin] piàcque; piacerò [Mood=Ind, Number=Sing, Person=1, Tense=Fut, VerbForm=Fin] piacerò; piaccia [Mood=Sub, Number=Sing, Person=1, Tense=Pres, VerbForm=Fin] piàccia; piaciuto [Tense=Past, VerbForm=Part] piaciùto
  1. [A1] essere gradito a qualcuno, suscitando interesse, simpatia o ammirazione
     - example: Mi piace passeggiare lungo il fiume quando fa fresco.
     - frames: piacere a qcn; piacere + inf
     - collocations: piacere da morire; piacere un sacco
     - grammar: valency Intr
  2. [B1] provare attrazione o simpatia reciproca, oppure apprezzare se stessi
     - example: Si sono piaciuti subito e da allora escono sempre insieme.
     - grammar: valency Refl; auxiliary be; note used reflexively or reciprocally (each other)
**Lexeme 2: piacere**, NOUN
- grammar: gender Masc; countability Both
- said: /pja.ˈtʃe.re/ piacére (it-IT)
  1. [A2] sensazione gradevole di gioia, soddisfazione o benessere fisico o mentale
     - example: Leggere un romanzo davanti al camino è un vero piacere.
     - collocations: con piacere; fare piacere; provare piacere; avere il piacere
     - opposites: dispiacere
  2. [A2] favore o cortesia che si fa o si chiede a qualcuno
     - example: Puoi farmi un piacere e comprare il pane tornando a casa?
     - collocations: fare un piacere; chiedere un piacere; per piacere
     - grammar: countability Count
  3. [B2] volontà, desiderio o libera scelta di una persona
     - example: Puoi scegliere a piacere il colore della copertina del quaderno.
     - collocations: a piacere; a proprio piacere
     - grammar: countability Mass
- relations: derived_from piacere (VERB)
**Lexeme 3: piacere**, INTJ
- said: /pja.ˈtʃe.re/ piacére (it-IT)
  1. [A1] si usa per salutare con cortesia qualcuno che si conosce per la prima volta
     - example: Piacere, sono il nuovo vicino del terzo piano.

#### Entry B

**Lexeme 1: piacere**, VERB
- grammar: conjugation 2; irregular True; valency Intr; auxiliary be; note the person who likes is the indirect object: mi piace, ti piacciono
- said: /pja.ˈtʃe.re/ piacére (it-IT)
- forms: piaccio [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] piàccio; piaci [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] piàci; piace [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] piàce; piacciamo [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] piacciàmo; piacciono [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] piàcciono; piacqui [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] piàcqui; piacque [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] piàcque; piacerò [Mood=Ind, Tense=Fut, Person=1, Number=Sing, VerbForm=Fin] piacerò; piaccia [Mood=Sub, Tense=Pres, Person=1,2,3, Number=Sing, VerbForm=Fin] piàccia; piaciuto [Tense=Past, VerbForm=Part] piaciùto
  1. [A1] risultare gradito, dare una sensazione gradevole a qualcuno
     - example: Mi piace molto la cucina di mia nonna.
     - frames: qcs piace a qcn; a qcn piace + inf
     - collocations: piacere molto; piacere da morire; piacere un sacco; piacere a tutti
  2. [A2] suscitare in qualcuno attrazione fisica o interesse amoroso
     - example: Credo proprio di piacere a quel ragazzo della mia classe.
     - frames: qcn piace a qcn
**Lexeme 2: piacere**, NOUN
- grammar: gender Masc; countability Both
- said: /pja.ˈtʃe.re/ piacére (it-IT)
  1. [A2] sensazione di gioia e soddisfazione, o ciò che la procura
     - example: Leggere un buon libro la sera è per me un grande piacere.
     - frames: fare piacere a qcn
     - collocations: con piacere; provare piacere; i piaceri della vita; a piacere
     - grammar: countability Mass, mainly
     - opposites: dispiacere
  2. [A2] aiuto o cortesia che si fa a qualcuno
     - example: Mi fai un piacere e chiudi la finestra della cucina?
     - collocations: fare un piacere; chiedere un piacere; per piacere
     - grammar: countability Count
- relations: derived_from piacere (VERB)
**Lexeme 3: piacere**, INTJ
- said: /pja.ˈtʃe.re/ piacére (it-IT)
  1. [A1] usato per salutare quando si viene presentati a qualcuno
     - example: Piacere, sono la nuova vicina del terzo piano.
     - collocations: piacere mio; molto piacere; tanto piacere
- relations: derived_from piacere (NOUN)

### 9. bisognare

#### Entry A

**Lexeme 1: bisognare**, VERB
- grammar: conjugation 1; irregular False; valency Impers; auxiliary be; note used only in the third person singular
- said: /bi.zoɲ.ˈɲa.re/ bisognàre (it-IT)
  1. [A2] essere necessario o opportuno che qualcosa avvenga o sia fatto
     - example: Domani bisogna partire presto per evitare il traffico.
     - frames: bisogna + inf; bisogna che + cong
     - collocations: bisogna dire; bisogna vedere; bisogna ammettere
- relations: derived_from bisogno (NOUN)

#### Entry B

**Lexeme 1: bisognare**, VERB
- grammar: conjugation 1; irregular False; auxiliary be; note defective: used only in the third person; compound tenses are rare
- said: /bi.zoɲ.ˈɲa.re/ bisognàre (it-IT)
  1. [A2] essere necessario o opportuno fare qualcosa
     - example: Per arrivare in tempo bisogna partire prima delle sette.
     - frames: bisogna + inf; bisogna che + cong
     - collocations: bisogna dire che; bisogna ammettere che; bisogna vedere; non bisogna
     - grammar: valency Impers
  2. [C1] essere necessario a qualcuno, servire
     - example: Per finire il lavoro ci bisognano almeno due settimane.
     - frames: qcs bisogna a qcn
     - labels: style literary
     - grammar: valency Intr; note used in the third person singular and plural, agreeing with what is needed
- relations: derived_from bisogno (NOUN)

### 10. figo

#### Entry A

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

#### Entry B

**Lexeme 1: figo**, ADJ
- grammar: comparable True
- said: /ˈfi.ɡo/ fìgo (it-IT)
  1. [B1] molto bello, interessante, alla moda o degno di ammirazione
     - example: Abbiamo scoperto un locale davvero figo vicino alla stazione centrale.
     - labels: formality informal
  2. [B1] molto attraente, affascinante e curato nell’aspetto fisico
     - example: Tutti in classe pensano che il nuovo compagno sia molto figo.
     - labels: formality informal
**Lexeme 2: figo**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfi.ɡo/ fìgo (it-IT)
  1. [B2] persona molto attraente, brillante o che ostenta sicurezza e stile
     - example: Smettila di fare il figo davanti a tutti e aiutaci a pulire.
     - collocations: fare il figo
     - labels: formality informal
- relations: derived_from figo (ADJ)

### 11. casino

#### Entry A

**Lexeme 1: casino**, NOUN
- grammar: gender Masc
- said: /ka.ˈzi.no/ casìno (it-IT)
  1. [B1] grande confusione, disordine o rumore fastidioso in un luogo o in una situazione
     - example: I vicini hanno fatto un tale casino che non ho chiuso occhio.
     - collocations: fare casino; fare un casino; che casino; piantare un casino; combinare un casino
     - labels: formality informal
     - grammar: countability Both
  2. [B2] situazione molto complicata o problema difficile da gestire e risolvere
     - example: Ho perso le chiavi e ora mi trovo in un bel casino.
     - collocations: essere in un casino; mettersi in un casino; uscire da un casino
     - labels: formality informal
     - grammar: countability Count
  3. [B2] quantità molto grande di persone, cose o tempo
     - example: Alla festa c’era un casino di gente e non si passava.
     - frames: un casino di qcn/qcs
     - labels: formality informal
     - grammar: countability Count; number Sing
  4. [C1] locale in cui si esercita la prostituzione
     - example: In quel vecchio romanzo i personaggi frequentano spesso un casino del centro.
     - labels: formality informal
     - grammar: countability Count
  5. [C2] piccola costruzione in campagna usata un tempo per il riposo o la caccia
     - example: Abbiamo visitato un antico casino di caccia immerso nel bosco.
     - collocations: casino di caccia
     - labels: time dated
     - grammar: countability Count
- relations: confusable casinò (NOUN): spelled almost the same, but casinò (stressed on the final o) means a gambling house

#### Entry B

**Lexeme 1: casino**, NOUN
- grammar: gender Masc; countability Count
- said: /ka.ˈzi.no/ casìno (it-IT)
  1. [B1] situazione di grande disordine, confusione e rumore
     - example: Stasera i vicini stanno facendo un casino incredibile.
     - collocations: fare casino; che casino; un casino infernale
     - labels: formality informal
  2. [B2] situazione difficile e complicata, o errore che la provoca
     - example: Se il capo scopre l’errore, siamo davvero nei casini.
     - collocations: essere nei casini; mettersi nei casini; combinare un casino; un bel casino
     - labels: formality informal
  3. [B2] quantità molto grande di persone o di cose
     - example: Al concerto c’era un casino di gente davanti al palco.
     - frames: un casino di qcs
     - collocations: un casino di gente; un casino di soldi; piacere un casino
     - labels: formality informal
     - grammar: countability Count; note only in the singular with un; un casino also used as an adverb: very much
  4. [C1] casa dove si pratica la prostituzione
     - example: Nel romanzo il protagonista passa le notti in un casino di periferia.
     - labels: formality informal, time dated
  5. [C1] piccola villa di campagna usata per la caccia o lo svago
     - example: Il principe fece costruire un casino di caccia in mezzo al bosco.
     - collocations: casino di caccia
- relations: derived_from casa (NOUN), for sense 5 only; confusable casinò (NOUN): casinò, stressed on the last syllable, is a gambling house
