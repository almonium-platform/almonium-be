# Italian: entries to check (6 of 6)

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

### 56. braccio

**Lexeme 1: braccio**, NOUN
- grammar: gender Masc; countability Count; irregular True
- said: /ˈbrat.tʃo/ bràccio (it-IT)
- forms: braccia [Gender=Fem, Number=Plur] /ˈbrat.tʃa/ bràccia; bracci [Gender=Masc, Number=Plur] /ˈbrat.tʃi/ bràcci
  1. [A1] parte del corpo umano che va dalla spalla alla mano
     - example: Mi fa male il braccio destro da ieri sera.
     - collocations: prendere in braccio; tenere in braccio; a braccia aperte; a braccia conserte; stringere tra le braccia; dare il braccio
  2. [B2] parte lunga e sporgente di una macchina, un oggetto o una struttura
     - example: Dalla finestra vedevamo il braccio della gru muoversi lentamente.
     - collocations: braccio meccanico; braccio della gru; braccio del giradischi; braccio della bilancia
  3. [B2] tratto stretto di mare tra due terre, o ramo di un fiume
     - example: Un piccolo traghetto collega le due isole attraverso un braccio di mare.
     - collocations: braccio di mare; braccio di fiume
  4. [B2] ala o sezione lunga e distinta di un grande edificio
     - example: Hanno ristrutturato l’intero braccio orientale dell’ospedale in pochi mesi.
     - collocations: braccio della morte; braccio di massima sicurezza
  5. [C1] persone disponibili per svolgere un lavoro manuale o faticoso
     - example: Durante la vendemmia servono sempre nuove braccia per raccogliere l’uva.
     - labels: figurative True
     - grammar: number Plur

### 57. bisognare

**Lexeme 1: bisognare**, VERB
- grammar: conjugation 1; irregular False; valency Impers; auxiliary be; note Compound tenses are rare.
- said: /bi.zoɲ.ˈɲa.re/ bisognàre (it-IT)
  1. [A2] essere necessario che si faccia o accada qualcosa
     - example: Per salire sul treno bisogna avere un biglietto.
     - frames: bisogna + inf; bisogna che + cong
     - collocations: bisogna fare attenzione; bisogna avere pazienza; bisogna fare presto
- relations: derived_from bisogno (NOUN)

### 58. casino

**Lexeme 1: casino**, NOUN
- grammar: gender Masc; countability Both
- said: /ka.ˈzi.no/ casìno (it-IT), /ka.ˈsi.no/ casìno (it-IT)
  1. [B1] grande confusione, rumore o disordine, oppure situazione complicata e difficile
     - example: Non fate casino in corridoio mentre gli altri stanno dormendo.
     - collocations: fare casino; combinare un casino; essere nei casini; mettersi nei casini; piantare un casino
     - labels: formality informal, figurative True
     - grammar: countability Both
  2. [B2] locale in cui si esercita la prostituzione in modo organizzato
     - example: Molti decenni fa una legge nazionale fece chiudere tutti i casini.
     - labels: formality informal
     - grammar: countability Count
  3. [C1] piccolo edificio in campagna o in un parco, usato per riposo o caccia
     - example: Durante la gita visiteremo un antico casino di caccia immerso nel bosco.
     - collocations: casino di caccia; casino di campagna
     - grammar: countability Count
- relations: derived_from casa (NOUN); confusable casinò (NOUN): casinò, with a final accent, means gambling house

### 59. ancora

**Lexeme 1: ancora**, ADV
- said: /an.ˈko.ra/ ancóra (it-IT)
  1. [A1] fino al momento presente o a un momento indicato, senza cambiamento
     - example: Alle dieci di sera i negozi del centro sono ancora aperti.
     - collocations: non ancora; ancora oggi; ancora adesso
  2. [A1] un’altra volta, ripetendo qualcosa che è già accaduto
     - example: Puoi ripetere ancora quella frase, per favore, non ho capito bene.
     - collocations: ancora una volta; ancora e ancora
  3. [A1] in aggiunta a una quantità o a un numero già presenti
     - example: Mancano ancora venti minuti prima che parta il nostro treno.
     - collocations: ancora un po’; ancora un attimo
  4. [A2] in grado o misura maggiore rispetto a quanto già detto
     - example: Oggi fa freddo, ma domani le temperature saranno ancora più basse.
     - frames: ancora più + agg; ancora meno + agg
     - collocations: ancora meglio; ancora peggio; ancora di più; ancora di meno; ancora prima
     - grammar: note used before a comparative
  5. [C1] inoltre, aggiungendo un altro elemento o argomento al discorso
     - example: Il progetto è costoso e, ancora, richiede tempi troppo lunghi.
     - collocations: e ancora
     - labels: formality formal
- relations: confusable ancora (NOUN): same spelling as àncora (anchor), which is stressed on the first syllable
**Lexeme 2: ancora**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈan.ko.ra/ àncora (it-IT)
  1. [B2] pesante strumento di metallo calato sul fondo per tenere ferma un’imbarcazione
     - example: Prima della tempesta i marinai hanno gettato l’ancora in una baia riparata.
     - collocations: gettare l’ancora; levare l’ancora; salpare l’ancora; calare l’ancora; essere all’ancora
  2. [C1] persona o cosa che offre sostegno e sicurezza in un momento difficile
     - example: La famiglia è stata la sua unica ancora durante quegli anni difficili.
     - collocations: ancora di salvezza
     - labels: figurative True
- relations: confusable ancora (ADV): same spelling as ancóra (still, again), which is stressed on the second syllable

### 60. figo

**Lexeme 1: figo**, ADJ
- grammar: comparable True
- said: /ˈfi.ɡo/ fìgo (it-IT, figo), /ˈfi.ko/ fìco (it-IT, fico)
- spellings: figo (it-IT); fico (it-IT)
  1. [B1] molto bello, interessante o divertente, tanto da suscitare entusiasmo
     - example: È stato figo vedere il concerto dalla prima fila.
     - frames: è figo + inf
     - collocations: che figo!; troppo figo; un’idea figa
     - labels: formality informal
  2. [B1] molto attraente per l’aspetto fisico o per il modo di presentarsi
     - example: Con quel taglio di capelli sei ancora più figo.
     - collocations: un tipo figo
     - labels: formality informal
**Lexeme 2: figo**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfi.ɡo/ fìgo (it-IT, figo), /ˈfi.ko/ fìco (it-IT, fico)
- spellings: figo (it-IT); fico (it-IT)
  1. [B1] uomo molto attraente per il suo aspetto o il suo modo di fare
     - example: Ho ballato tutta la sera con un gran figo.
     - collocations: un gran figo; fare il figo
     - labels: formality informal

### 61. porto

**Lexeme 1: porto**, NOUN
- grammar: gender Masc; countability Both
- said: /ˈpɔr.to/ pòrto (it-IT)
  1. [A2] luogo riparato dove le imbarcazioni possono fermarsi, caricare merci e accogliere passeggeri
     - example: Dal porto partono ogni mattina i traghetti per le isole.
     - collocations: entrare in porto; uscire dal porto; attraccare in porto; imboccatura del porto; porto turistico; porto commerciale
     - grammar: countability Count
  2. [B2] disponibilità immediata di un’arma che si ha con sé fuori casa
     - example: Il porto abusivo di armi è punito dalla legge.
     - collocations: porto d’armi; licenza di porto d’armi; porto abusivo di armi
     - labels: domain law
     - grammar: countability Mass
  3. [B2] luogo o persona presso cui si trova protezione o tranquillità
     - example: Nei momenti più difficili, la casa dei nonni era il mio porto.
     - collocations: porto sicuro
     - labels: figurative True
     - grammar: countability Count
  4. [C1] somma dovuta per la consegna di ciò che viene spedito
     - example: Il porto è a carico di chi riceve il pacco.
     - collocations: porto franco; porto assegnato; porto pagato; spese di porto
     - grammar: countability Mass
- relations: verbal_noun_of portare (VERB), for sense 2 only
**Lexeme 2: porto**, NOUN
- grammar: gender Masc; countability Mass; invariable True
- said: /ˈpɔr.to/ pòrto (it-IT)
  1. [B2] vino della valle del Douro, generalmente dolce, a cui si aggiunge alcol
     - example: Dopo cena ci hanno offerto un bicchiere di porto.
     - collocations: porto bianco; porto rosso

### 62. problema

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

### 63. stato

**Lexeme 1: stato**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈsta.to/ stàto (it-IT)
- spellings: stato (it-IT); Stato (it-IT)
  1. [A2] condizione in cui si trova qualcuno o qualcosa in un dato momento
     - example: Dopo la tempesta, il tetto è ancora in buono stato.
     - frames: lo stato di qcn/qcs; in stato di qcs
     - collocations: in buono stato; in cattivo stato; stato d’animo; stato di salute; stato di emergenza; stato di abbandono; stato di avanzamento dei lavori; allo stato attuale delle cose
  2. [A2] comunità politica che governa un proprio territorio in modo indipendente
     - example: I due Stati confinanti hanno firmato un accordo commerciale.
     - collocations: capo dello Stato; Stato di diritto; Stato sovrano; Stato membro; Stato federale; confine di Stato
     - grammar: note Often capitalized in this sense.
  3. [B1] insieme delle istituzioni che esercitano il potere pubblico in un paese
     - example: Lo Stato finanzia la costruzione di nuove scuole.
     - collocations: le casse dello Stato; il bilancio dello Stato; segreto di Stato; aiuti di Stato; apparato dello Stato
     - grammar: note Usually capitalized in this sense.
  4. [B1] forma fisica in cui si presenta una sostanza
     - example: Quando il ghiaccio si scioglie, l’acqua passa allo stato liquido.
     - collocations: allo stato solido; allo stato liquido; allo stato gassoso; passaggio di stato
  5. [B1] territorio con un proprio governo che fa parte di una federazione
     - example: In questa federazione ogni stato elegge il proprio governatore.
     - collocations: stato federato
  6. [B2] posizione di una persona nella società o di fronte alla legge
     - example: Sul modulo bisogna indicare il proprio stato civile.
     - collocations: stato civile; stato coniugale; stato clericale
  7. [B1] contenuto che un utente rende visibile ai propri contatti su un’app
     - example: Ho messo una foto del viaggio nel mio stato.
     - collocations: aggiornare lo stato; pubblicare uno stato
  8. [C1] gruppo sociale con diritti e doveri propri nelle società del passato
     - example: I rappresentanti del terzo stato chiedevano di pagare meno tasse.
     - collocations: terzo stato
     - labels: time historical

### 64. pesca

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

### 65. uovo

**Lexeme 1: uovo**, NOUN
- grammar: gender Masc; countability Count; irregular True
- said: /ˈwɔ.vo/ uòvo (it-IT)
- forms: uova [Gender=Fem, Number=Plur] /ˈwɔ.va/ uòva
  1. [A1] corpo con guscio o membrana deposto da molti animali, usato anche come alimento
     - example: A colazione mangio volentieri un uovo sodo con una fetta di pane.
     - collocations: uovo sodo; uovo al tegamino; uovo in camicia; uova strapazzate; deporre le uova; sbattere le uova; pasta all’uovo
  2. [B1] oggetto o dolce dalla forma tondeggiante, più stretta a una delle estremità
     - example: Dentro quel grande uovo di cioccolato abbiamo trovato una bella sorpresa.
     - collocations: uovo di Pasqua; uovo di cioccolato

### 66. piacere

**Lexeme 1: piacere**, VERB
- grammar: conjugation 2; irregular True; valency Intr; auxiliary be; note the thing liked is the subject and the person is an indirect object (mi piace, a qcn piace)
- said: /pja.ˈtʃe.re/ piacére (it-IT)
- forms: piaccio [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈpjat.tʃo/ piàccio; piaci [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈpja.tʃi/ piàci; piace [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈpja.tʃe/ piàce; piacciamo [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /pjat.ˈtʃa.mo/ piacciàmo; piacciono [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈpjat.tʃo.no/ piàcciono; piacqui [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] /ˈpjak.kwi/ piàcqui; piacque [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] /ˈpjak.kwe/ piàcque; piacerò [Mood=Ind, Tense=Fut, Person=1, Number=Sing, VerbForm=Fin] /pja.tʃe.ˈrɔ/ piacerò; piaccia [Mood=Sub, Tense=Pres, Person=1,2,3, Number=Sing, VerbForm=Fin] /ˈpjat.tʃa/ piàccia; piaciuto [VerbForm=Part, Tense=Past] /pja.ˈtʃu.to/ piaciùto
  1. [A1] essere gradito a qualcuno o corrispondere ai suoi gusti
     - example: Mi piace molto camminare in montagna la mattina presto.
     - frames: piacere a qcn; a qcn piace + inf; a qcn piace che + cong
     - collocations: piacere molto; piacere tanto; piacere da morire; piacere da matti; piacere un sacco; piaccia o non piaccia
     - opposites: dispiacere
  2. [C1] corrispondere a ciò che qualcuno vuole o decide di fare
     - example: Qui ognuno entra ed esce come gli pare e piace.
     - collocations: come pare e piace; a Dio piacendo
**Lexeme 2: piacere**, NOUN
- grammar: gender Masc; countability Both
- said: /pja.ˈtʃe.re/ piacére (it-IT)
  1. [A2] sensazione gradevole data da ciò che soddisfa i sensi o l’animo
     - example: È sempre un piacere passare una serata con voi.
     - frames: è un piacere + inf; avere il piacere di + inf; fare piacere a qcn
     - collocations: con piacere; provare piacere; dare piacere; fare piacere; che piacere; un vero piacere; il piacere è tutto mio
     - opposites: dispiacere
  2. [A2] azione gentile fatta per aiutare un’altra persona
     - example: Ti chiedo un piacere: puoi innaffiare le piante mentre sono via?
     - frames: fare un piacere a qcn
     - collocations: fare un piacere; chiedere un piacere; per piacere; fammi il piacere
     - grammar: countability Count
  3. [B1] cosa o attività che diverte e fa stare bene
     - example: Dopo tanti anni ho riscoperto i piaceri della vita in campagna.
     - collocations: viaggio di piacere; i piaceri della tavola; i piaceri della vita; i piaceri della carne
     - grammar: countability Count
  4. [B2] ciò che una persona desidera o decide liberamente
     - example: Aggiungete zucchero a piacere e mescolate bene.
     - collocations: a piacere
     - grammar: countability Mass
- relations: derived_from piacere (VERB)
**Lexeme 3: piacere**, INTJ
- said: /pja.ˈtʃe.re/ piacére (it-IT)
  1. [A1] si usa per salutare con cortesia una persona appena conosciuta
     - example: Piacere, sono il nuovo collega dell’ufficio accanto.
     - collocations: molto piacere; piacere mio
- relations: derived_from piacere (NOUN)
