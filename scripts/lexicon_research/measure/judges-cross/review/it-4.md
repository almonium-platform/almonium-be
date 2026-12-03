# Italian: entries to check (4 of 6)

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

### 34. bisognare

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

### 35. figo

**Lexeme 1: figo**, ADJ
- grammar: comparable True
- said: /ˈfi.ɡo/ fìgo (it-IT)
  1. [B2] che piace molto perché è bello, divertente o alla moda
     - example: Sarebbe figo passare tutta l'estate in viaggio con gli amici.
     - frames: è figo + inf
     - collocations: che figo; troppo figo
     - labels: formality informal
  2. [B2] di bell'aspetto e capace di attirare l'attenzione degli altri
     - example: Tutte dicono che il nuovo allenatore è molto figo.
     - labels: formality informal
**Lexeme 2: figo**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfi.ɡo/ fìgo (it-IT)
  1. [B2] ragazzo o uomo bello e sicuro di sé, ammirato dagli altri
     - example: Si crede un gran figo, ma non lo sopporta nessuno.
     - collocations: fare il figo; un gran figo
     - labels: formality informal

### 36. piacere

**Lexeme 1: piacere**, VERB
- grammar: conjugation 2; irregular True; auxiliary be
- said: /pja.ˈtʃe.re/ piacére (it-IT)
- forms: piaccio [Mood=Ind, Number=Sing, Person=1, Tense=Pres, VerbForm=Fin] /ˈpjat.tʃo/ piàccio; piaci [Mood=Ind, Number=Sing, Person=2, Tense=Pres, VerbForm=Fin] /ˈpja.tʃi/ piàci; piace [Mood=Ind, Number=Sing, Person=3, Tense=Pres, VerbForm=Fin] /ˈpja.tʃe/ piàce; piacciamo [Mood=Ind, Number=Plur, Person=1, Tense=Pres, VerbForm=Fin] /pjat.ˈtʃa.mo/ piacciàmo; piacciono [Mood=Ind, Number=Plur, Person=3, Tense=Pres, VerbForm=Fin] /ˈpjat.tʃo.no/ piàcciono; piacqui [Mood=Ind, Number=Sing, Person=1, Tense=Past, VerbForm=Fin] /ˈpjak.kwi/ piàcqui; piacque [Mood=Ind, Number=Sing, Person=3, Tense=Past, VerbForm=Fin] /ˈpjak.kwe/ piàcque; piacerò [Mood=Ind, Number=Sing, Person=1, Tense=Fut, VerbForm=Fin] /pja.tʃe.ˈrɔ/ piacerò; piaccia [Mood=Sub, Number=Sing, Person=1,2,3, Tense=Pres, VerbForm=Fin] /ˈpjat.tʃa/ piàccia; piaciuto [Tense=Past, VerbForm=Part] /pja.ˈtʃu.to/ piaciùto
  1. [A1] essere gradito, attraente o fonte di soddisfazione per qualcuno
     - example: Mi piace molto camminare nel parco la domenica mattina.
     - frames: piacere a qcn; a qcn piace + inf; a qcn piace che + cong
     - collocations: piacere da morire; piacere un sacco; piacere a prima vista; farsi piacere
     - grammar: valency Intr
  2. [B1] provare attrazione, simpatia o gradimento l’uno per l’altro
     - example: Si sono piaciuti subito appena si sono conosciuti alla festa.
     - grammar: valency Refl; auxiliary be; note reciprocal: each other
**Lexeme 2: piacere**, NOUN
- grammar: gender Masc; countability Both
- said: /pja.ˈtʃe.re/ piacére (it-IT)
  1. [A1] sentimento di gioia, soddisfazione o benessere fisico e mentale
     - example: È sempre un grande piacere passare la serata insieme a voi.
     - frames: il piacere di + inf; il piacere di qcs
     - collocations: con piacere; fare piacere; molto piacere; provare piacere; i piaceri della vita; un piacere per gli occhi
     - opposites: dispiacere
  2. [A2] favore o cortesia che si fa o si chiede a qualcuno
     - example: Mi fai un piacere e controlli se ho chiuso la porta?
     - frames: fare un piacere a qcn; chiedere un piacere a qcn
     - collocations: fare un piacere; chiedere un piacere; per piacere
     - grammar: countability Count
  3. [B2] volontà, scelta o gusto personale di chi decide liberamente
     - example: Aggiungi sale e pepe a piacere prima di servire la zuppa.
     - collocations: a piacere; a proprio piacere
     - grammar: countability Mass; number Sing
- relations: derived_from piacere (VERB)

### 37. ancora

**Lexeme 1: ancora**, ADV
- said: /an.ˈko.ra/ ancóra (it-IT, ancora), /an.ˈkor/ ancór (it-IT, ancor)
- spellings: ancora (it-IT); ancor (it-IT)
  1. [A1] fino al momento di cui si parla, senza che la situazione sia cambiata
     - example: A quest’ora i bambini dormono ancora, quindi parliamo piano.
     - collocations: non ancora; ancora oggi; ancora in corso; ancora in vita
  2. [A2] un’altra volta, dopo che la stessa cosa è già successa
     - example: La stampante si è bloccata ancora mentre preparavo i documenti.
     - collocations: ancora una volta; provare ancora
  3. [A1] in più rispetto a quanto c’è o è già stato detto
     - example: Vorrei ancora un po’ di pane per finire la zuppa.
     - frames: ancora + quantità
     - collocations: ancora un po’; ancora un attimo; ancora una cosa
  4. [A2] a un grado più alto o più basso di quello preso a confronto
     - example: Con le tende chiuse la stanza sembrava ancora più piccola.
     - frames: ancora più + agg; ancora meno + agg; ancora più + avv; ancora meno + avv
     - collocations: ancora meglio; ancora peggio; ancora di più
- relations: confusable ancora (NOUN): The noun has the same spelling and takes stress on its first syllable.
**Lexeme 2: ancora**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈan.ko.ra/ àncora (it-IT)
  1. [B1] oggetto pesante che fa presa sul fondo per tenere ferma un’imbarcazione
     - example: Prima che arrivasse il temporale, abbiamo gettato l’ancora nella baia.
     - collocations: gettare l’ancora; levare l’ancora; calare l’ancora; restare all’ancora; catena dell’ancora
  2. [B2] persona o cosa che dà sostegno o sicurezza in un momento difficile
     - example: Le telefonate di mia sorella sono state la mia ancora durante quel periodo.
     - collocations: ancora di salvezza
     - labels: figurative True
- relations: confusable ancora (ADV): The adverb has the same spelling and takes stress on its second syllable.

### 38. pesca

**Lexeme 1: pesca**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈpɛs.ka/ pèsca (it-IT)
  1. [A2] frutto rotondo dalla polpa dolce e succosa, con buccia sottile e un nocciolo duro
     - example: Per merenda taglio una pesca matura e la mangio con lo yogurt.
     - collocations: pesca noce; tè alla pesca; color pesca; succo di pesca; pesca sciroppata; pesca gialla
- relations: confusable pesco (NOUN): the peach tree, whereas pesca is the fruit; confusable pesce (NOUN): means fish, not peach
**Lexeme 2: pesca**, NOUN
- grammar: gender Fem; countability Both
- said: /ˈpes.ka/ pésca (it-IT)
  1. [A2] cattura di animali che vivono in acqua, praticata per lavoro, cibo o sport
     - example: Domenica mattina andremo a pesca lungo il fiume con nostro nonno.
     - collocations: andare a pesca; canna da pesca; barca da pesca; rete da pesca; pesca sportiva; pesca subacquea; pesca a strascico; licenza di pesca
     - grammar: countability Mass
  2. [B1] insieme o quantità degli animali acquatici che sono stati catturati
     - example: Al ritorno in porto i marinai vendono tutta la pesca al mercato.
     - collocations: fare una buona pesca; pesca abbondante; pesca miracolosa
     - grammar: countability Count
  3. [B2] gioco a premi in cui si estraggono a sorte biglietti numerati o oggetti
     - example: Alla festa della scuola ho vinto una sciarpa alla pesca di beneficenza.
     - collocations: pesca di beneficenza
     - grammar: countability Count
- relations: derived_from pescare (VERB)

### 39. uovo

**Lexeme 1: uovo**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈwɔ.vo/ uòvo (it-IT)
- forms: uova [Number=Plur, Gender=Fem] uòva
  1. [A1] alimento con guscio, albume e tuorlo, di solito prodotto dalla gallina
     - example: Per la frittata, sbatti le uova con un pizzico di sale.
     - collocations: uovo alla coque; uovo in camicia; uovo al tegamino; uovo sodo; uova strapazzate; sbattere le uova; sgusciare un uovo; pasta all’uovo
  2. [A2] corpo deposto dalla femmina di molti animali, da cui può nascere un piccolo
     - example: La tartaruga scava una buca nella sabbia per deporre le uova.
     - collocations: deporre le uova; covare le uova; schiudersi delle uova
  3. [B1] oggetto dalla forma arrotondata, più stretto a una delle due estremità
     - example: Per rammendare la calza, infilaci dentro un uovo di legno.
     - collocations: uovo di Pasqua; uovo di cioccolato; uovo da rammendo

### 40. stato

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

### 41. braccio

**Lexeme 1: braccio**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈbrat.tʃo/ bràccio (it-IT)
- forms: braccia [Number=Plur, Gender=Fem] bràccia
  1. [A1] ciascuno dei due arti che vanno dalla spalla alla mano
     - example: Mi sono fatto male al braccio cadendo dalla bicicletta.
     - collocations: prendere in braccio; tenere in braccio; dare il braccio; a braccia conserte; a braccia aperte; incrociare le braccia
  2. [B2] persone che svolgono o possono svolgere un lavoro manuale
     - example: Durante la vendemmia servono più braccia per finire in tempo.
     - labels: figurative True
     - grammar: number Plur
  3. [C2] antica unità di lunghezza di valore diverso a seconda del luogo
     - example: Il mercante comprò tre braccia di stoffa per il mantello.
     - labels: time historical
**Lexeme 2: braccio**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈbrat.tʃo/ bràccio (it-IT)
  1. [B2] parte allungata che sporge da una macchina o da un oggetto
     - example: Il braccio della gru ha sollevato il carico oltre il muro.
     - collocations: braccio della gru; braccio meccanico; braccio articolato; braccio della bilancia
  2. [B2] tratto d’acqua allungato che si apre tra due terre o si stacca dal corso principale
     - example: Un braccio di mare separa l’isola dalla costa.
     - collocations: braccio di mare; braccio di un fiume
  3. [B2] parte di un edificio o di un complesso che si estende lateralmente
     - example: Per i colloqui devi entrare nel braccio nord del carcere.
     - collocations: braccio del carcere; braccio della morte
  4. [C1] persona o gruppo che esegue le decisioni di chi dirige
     - example: La fondazione è il braccio operativo dell’associazione sul territorio.
     - collocations: braccio operativo; braccio armato
     - labels: figurative True

### 42. porto

**Lexeme 1: porto**, NOUN
- grammar: gender Masc
- said: /ˈpɔr.to/ pòrto (it-IT)
  1. [A2] luogo riparato sulla riva dove le navi si fermano, caricano e scaricano
     - example: Dalla finestra dell’albergo vediamo le navi entrare nel porto.
     - collocations: entrare in porto; lasciare il porto; porto turistico; porto commerciale; porto franco; capitaneria di porto
     - grammar: countability Count
  2. [B2] conclusione positiva di un’impresa, o luogo sicuro dove trovare riparo
     - example: Dopo mesi di trattative l’affare è finalmente andato in porto.
     - collocations: andare in porto; condurre in porto; giungere in porto; porto sicuro
     - labels: figurative True
     - grammar: countability Count
  3. [C1] l’avere con sé un’arma fuori di casa, o il permesso necessario
     - example: Per andare a caccia serve un regolare porto d’armi.
     - frames: porto di qcs
     - collocations: porto d’armi; porto abusivo di armi
     - grammar: countability Mass
- relations: derived_from portare (VERB), for sense 3 only
**Lexeme 2: porto**, NOUN
- grammar: gender Masc; invariable True; countability Mass
- said: /ˈpɔr.to/ pòrto (it-IT)
  1. [B2] vino portoghese dolce e forte, bevuto di solito a fine pasto
     - example: Dopo il dolce ci hanno offerto un bicchiere di porto.
     - collocations: un bicchiere di porto

### 43. problema

**Lexeme 1: problema**, NOUN
- grammar: gender Masc; countability Count
- said: /pro.ˈblɛ.ma/ problèma (it-IT)
  1. [A1] difficoltà, inconveniente o questione complessa che bisogna affrontare o risolvere
     - example: Se hai un problema con il biglietto, rivolgiti subito allo sportello.
     - frames: problema con qcn/qcs; problema di qcs
     - collocations: senza problemi; sollevare un problema; porre un problema; creare problemi; affrontare un problema; risolvere un problema; un problema grave
  2. [A2] esercizio in cui si cerca la soluzione con il calcolo o il ragionamento
     - example: Mio fratello sta risolvendo tre problemi di geometria sul quaderno.
     - collocations: svolgere un problema; impostare un problema; risolvere un problema; i dati del problema

### 44. casino

**Lexeme 1: casino**, NOUN
- grammar: gender Masc; countability Both
- said: /ka.ˈzi.no/ casìno (it-IT)
  1. [B1] grande disordine o situazione confusa e difficile da sistemare
     - example: Con tutti questi cambi di orario è venuto fuori un casino.
     - collocations: combinare un casino; fare casino; cacciarsi in un casino
     - labels: formality informal, figurative True
  2. [B1] rumore forte e confuso che disturba
     - example: Chiudiamo la finestra perché dalla strada arriva un casino tremendo.
     - collocations: fare casino; fare un casino della madonna
     - labels: formality informal, figurative True
  3. [B1] quantità o grado molto superiore alla media
     - example: Abbiamo perso un casino di tempo a cercare parcheggio.
     - frames: un casino di qcs
     - collocations: costare un casino; piacere un casino
     - labels: formality informal, figurative True
  4. [C1] locale in cui si offrono prestazioni sessuali a pagamento
     - example: Nel romanzo, il protagonista scopre che sopra il bar c’è un casino.
     - collocations: andare a casino
     - labels: formality informal
     - grammar: countability Count
  5. [C1] piccolo edificio signorile usato per lo svago o per la caccia
     - example: Un viale alberato conduce al vecchio casino di caccia.
     - collocations: casino di caccia
     - grammar: countability Count
  6. [C2] circolo privato dove i soci si riunivano per conversare o giocare
     - example: La sera i soci si ritrovavano al casino di lettura.
     - collocations: casino di conversazione; casino di lettura
     - labels: time historical
     - grammar: countability Count
- relations: diminutive_of casa (NOUN), for sense 5 only; confusable casinò (NOUN): The final accent marks stress on the last syllable and identifies a gambling venue.
