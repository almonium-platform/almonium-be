# Italian: entries to check (1 of 6)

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

### 1. stato

**Lexeme 1: stato**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈsta.to/ stàto (it-IT)
- spellings: stato (it-IT); Stato (it-IT)
  1. [B1] condizione in cui si trova una persona o una cosa in un dato momento
     - example: La vecchia casa è rimasta per anni in stato di abbandono.
     - frames: stato di qcn/qcs; in stato di qcs
     - collocations: stato d’animo; stato di salute; stato di conservazione; stato di abbandono; in buono stato; stato civile; stato di avanzamento
  2. [B1] territorio con un proprio governo, indipendente o parte di una federazione
     - example: I due stati hanno firmato un accordo per proteggere il fiume.
     - collocations: stato membro; stato federale; stato sovrano; stato di diritto; capo di stato
  3. [B2] insieme delle istituzioni che esercitano il potere pubblico in un paese
     - example: Lo Stato finanzia i corsi per chi cerca lavoro.
     - collocations: a carico dello Stato; esame di Stato; segreto di Stato; aiuti di Stato; titoli di Stato
     - grammar: note Often capitalized in this sense.
  4. [B2] forma fisica in cui si presenta una sostanza
     - example: Quando il ghiaccio fonde, l’acqua passa dallo stato solido a quello liquido.
     - collocations: stato di aggregazione; passaggio di stato; stato solido; stato liquido; stato gassoso

### 2. casino

**Lexeme 1: casino**, NOUN
- grammar: gender Masc; countability Both
- said: /ka.ˈzi.no/ casìno (it-IT)
  1. [B1] grande confusione, disordine o rumore molto forte
     - example: I ragazzi del piano di sopra fanno sempre un gran casino.
     - collocations: fare casino; un gran casino; che casino; piantare un casino
     - labels: formality informal
  2. [B1] situazione molto complicata, problema o guaio difficile da risolvere
     - example: Senza la macchina oggi è un casino arrivare in ufficio.
     - collocations: combinare un casino; essere un casino; mettersi in un casino
     - labels: formality informal
     - grammar: countability Count
  3. [B2] grande quantità di persone o di cose
     - example: Questa settimana ho un casino di lavoro da finire.
     - frames: un casino di qcn/qcs
     - labels: formality informal
     - grammar: countability Count; number Sing
  4. [B2] luogo in cui si esercita la prostituzione
     - example: In quel vecchio romanzo il protagonista frequenta spesso i casini.
     - labels: formality informal
     - grammar: countability Count
  5. [C1] piccola villa di campagna usata per il riposo o per la caccia
     - example: Durante la gita abbiamo visitato un antico casino di caccia.
     - collocations: casino di caccia; casino di campagna
     - labels: time dated
     - grammar: countability Count
- relations: derived_from casa (NOUN); confusable casinò (NOUN): differs only by the final accent and means a gambling house

### 3. figo

**Lexeme 1: figo**, ADJ
- grammar: comparable True
- said: /ˈfi.ɡo/ fìgo (it-IT)
  1. [B1] molto bello, piacevole, divertente o interessante, capace di colpire ed entusiasmare
     - example: Conosco un posto davvero figo dove ascoltare musica dal vivo stasera.
     - collocations: che figo; troppo figo
     - labels: formality informal
  2. [B2] molto attraente nell’aspetto fisico, affascinante o curato nello stile
     - example: Con quel taglio di capelli sembri ancora più figo del solito.
     - collocations: sentirsi figo
     - labels: formality informal
**Lexeme 2: figo**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfi.ɡo/ fìgo (it-IT)
  1. [B2] ragazzo o uomo molto attraente, elegante o sicuro di sé
     - example: All’università faceva sempre il figo per farsi notare da tutti.
     - collocations: fare il figo; credersi un figo
     - labels: formality informal
- relations: derived_from figo (ADJ)

### 4. porto

**Lexeme 1: porto**, NOUN
- grammar: gender Masc; countability Both
- said: /ˈpɔr.to/ pòrto (it-IT)
  1. [A2] luogo riparato e attrezzato lungo una riva dove approdano e sostano le imbarcazioni
     - example: Dal balcone vediamo i traghetti che entrano in porto ogni mattina.
     - collocations: entrare in porto; attraccare in porto; lasciare il porto; porto turistico; porto commerciale; porto fluviale
     - grammar: countability Count
  2. [B2] luogo o condizione in cui si trovano rifugio, sicurezza e tranquillità
     - example: Dopo tanti anni difficili, hai finalmente trovato un porto sicuro tra gli amici.
     - collocations: porto sicuro; porto di pace
     - labels: figurative True
     - grammar: countability Count
  3. [B2] il circolare con armi fuori casa, o la licenza ufficiale che lo consente
     - example: Per comprare un fucile da caccia bisogna prima richiedere il porto d’armi.
     - collocations: porto d’armi; porto abusivo d’armi; revocare il porto d’armi
     - grammar: countability Both
  4. [C1] spedizione e consegna di merci, o il costo richiesto per questo servizio
     - example: Se ordini almeno tre libri, la libreria spedisce il pacco franco di porto.
     - collocations: franco di porto; porto assegnato; porto pagato; spese di porto
     - grammar: countability Mass
- relations: derived_from portare (VERB), for sense 3, 4 only
**Lexeme 2: porto**, NOUN
- grammar: gender Masc; countability Mass; invariable True
- said: /ˈpɔr.to/ pòrto (it-IT)
  1. [B2] vino rosso o bianco ad alta gradazione alcolica originario del Portogallo
     - example: A fine cena hanno servito dei biscotti secchi con un bicchiere di porto.
     - collocations: bicchiere di porto; porto rosso; porto bianco

### 5. bisognare

**Lexeme 1: bisognare**, VERB
- grammar: conjugation 1; irregular False; valency Impers; auxiliary be; note Personal use with a noun subject is rare.
- said: /bi.zoɲ.ˈɲa.re/ bisognàre (it-IT)
  1. [A2] essere necessario o opportuno in una certa situazione
     - example: Per arrivare in tempo, bisogna uscire prima delle otto.
     - frames: bisogna + inf; bisogna che + cong
- relations: derived_from bisogno (NOUN)

### 6. pesca

**Lexeme 1: pesca**, NOUN
- grammar: gender Fem; countability Both
- said: /ˈpes.ka/ pésca (it-IT)
  1. [A2] attività di catturare animali che vivono nell’acqua, per lavoro o per sport
     - example: D’estate andiamo spesso a pesca sul lago con il nonno.
     - frames: pesca di qcs; pesca a qcs
     - collocations: andare a pesca; canna da pesca; pesca subacquea; pesca sportiva; pesca a strascico; pesca d’altura; pesca di frodo; barca da pesca; licenza di pesca
     - grammar: countability Mass
  2. [B2] quantità di animali acquatici presi in una sola volta
     - example: Stamattina la pesca è stata scarsa per via del mare mosso.
     - collocations: pesca abbondante; pesca miracolosa
     - grammar: countability Count
  3. [C1] gioco in cui si estraggono a sorte biglietti che danno premi
     - example: Alla festa del paese ho vinto una bambola alla pesca di beneficenza.
     - collocations: pesca di beneficenza
     - grammar: countability Count
- relations: derived_from pescare (VERB)
**Lexeme 2: pesca**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈpɛs.ka/ pèsca (it-IT)
  1. [A2] frutto estivo dolce e succoso, con buccia vellutata e nocciolo duro
     - example: Dopo pranzo mangio volentieri una pesca matura e profumata.
     - collocations: pesca noce; pesca sciroppata; succo di pesca; tè alla pesca; pesca gialla; pesca bianca; sbucciare una pesca
**Lexeme 3: pesca**, ADJ
- grammar: invariable True; comparable False
- said: /ˈpɛs.ka/ pèsca (it-IT)
  1. [B2] di colore rosa chiaro tendente all’arancione
     - example: Per il matrimonio ha scelto un vestito pesca molto elegante.
     - collocations: rosa pesca
- relations: derived_from pesca (NOUN)

### 7. ancora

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

### 8. uovo

**Lexeme 1: uovo**, NOUN
- grammar: gender Masc; countability Count; irregular True
- said: /ˈwɔ.vo/ uòvo (it-IT)
- forms: uova [Number=Plur, Gender=Fem] /ˈwɔ.va/ uòva
  1. [A1] corpo ovale deposto da alcuni animali per riprodursi, spesso usato come alimento
     - example: Per preparare la frittata servono almeno quattro uova fresche.
     - collocations: uovo sodo; uovo al tegamino; uovo in camicia; uova strapazzate; sbattere le uova; deporre le uova; guscio d'uovo; pasta all'uovo
  2. [A2] dolce di cioccolato di forma ovale, vuoto dentro, che si regala a Pasqua
     - example: A Pasqua mia nonna regala sempre un uovo di cioccolato ai nipoti.
     - collocations: uovo di Pasqua; uovo di cioccolato
  3. [B2] cellula riproduttiva femminile degli animali, da cui si sviluppa un nuovo individuo
     - example: Dopo la fecondazione, l'uovo inizia a dividersi in nuove cellule.
     - collocations: uovo fecondato
     - labels: domain biology

### 9. problema

**Lexeme 1: problema**, NOUN
- grammar: gender Masc; countability Count
- said: /pro.ˈblɛ.ma/ problèma (it-IT)
- forms: problemi [Number=Plur] problèmi
  1. [A1] situazione o questione difficile che bisogna affrontare e risolvere
     - example: Se hai un problema con il computer, chiamami pure.
     - frames: problema con qcn/qcs; problema di qcs; il problema è che + ind
     - collocations: non c'è problema; risolvere un problema; affrontare un problema; porre un problema; creare problemi; problemi di salute; problema grave; senza problemi
  2. [A2] esercizio scolastico in cui si calcola un risultato partendo da dati noti
     - example: Non riesco a risolvere questo problema di geometria.
     - collocations: risolvere un problema; problema di matematica; i dati del problema

### 10. braccio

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

### 11. piacere

**Lexeme 1: piacere**, VERB
- grammar: conjugation 2; irregular True; auxiliary be
- said: /pja.ˈtʃe.re/ piacére (it-IT)
- forms: piaccio [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=1, Number=Sing] piàccio; piaci [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=2, Number=Sing] piàci; piace [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=3, Number=Sing] piàce; piacciamo [VerbForm=Fin, Mood=Ind,Sub, Tense=Pres, Person=1, Number=Plur] piacciàmo; piacciono [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=3, Number=Plur] piàcciono; piacqui [VerbForm=Fin, Mood=Ind, Tense=Past, Person=1, Number=Sing] piàcqui; piacque [VerbForm=Fin, Mood=Ind, Tense=Past, Person=3, Number=Sing] piàcque; piacquero [VerbForm=Fin, Mood=Ind, Tense=Past, Person=3, Number=Plur] piàcquero; piacerò [VerbForm=Fin, Mood=Ind, Tense=Fut, Person=1, Number=Sing] piacerò; piaccia [VerbForm=Fin, Mood=Sub, Tense=Pres, Person=1,2,3, Number=Sing] piàccia; piacciate [VerbForm=Fin, Mood=Sub, Tense=Pres, Person=2, Number=Plur] piacciàte; piacciano [VerbForm=Fin, Mood=Sub, Tense=Pres, Person=3, Number=Plur] piàcciano; piaciuto [VerbForm=Part, Tense=Past, Gender=Masc, Number=Sing] piaciùto
  1. [A1] essere gradito a qualcuno o rispondere ai suoi gusti
     - example: A mia sorella piacciono le pesche ancora un po’ acerbe.
     - frames: piacere a qcn; a qcn piace + inf; a qcn piace che + cong
     - collocations: piacere da morire; piacere un sacco
     - grammar: valency Intr
  2. [A2] suscitare in qualcuno un interesse amoroso o un’attrazione fisica
     - example: Mi piaci da tempo, ma non osavo dirtelo.
     - frames: piacere a qcn; qcn e qcn si piacciono
     - grammar: valency Intr; auxiliary be; note In the pronominal use, two people feel attracted to each other.
  3. [B1] essere soddisfatti di sé o del proprio aspetto
     - example: Con i capelli corti mi piaccio molto di più.
     - grammar: valency Refl; auxiliary be
  4. [B2] corrispondere alla volontà o alla libera scelta di qualcuno
     - example: Puoi disporre i mobili come più ti piace.
     - frames: come più piace a qcn
     - grammar: valency Intr
**Lexeme 2: piacere**, NOUN
- grammar: gender Masc; countability Both
- said: /pja.ˈtʃe.re/ piacére (it-IT)
  1. [A2] sensazione di benessere o di soddisfazione che si prova nel corpo o nell’animo
     - example: Ho letto con piacere la tua ultima lettera.
     - frames: il piacere di + inf; fare piacere a qcn
     - collocations: con piacere; provare piacere; dare piacere; trarre piacere; fare piacere; piacere fisico
     - grammar: countability Mass
     - opposites: dolore
  2. [A2] favore che si fa a qualcuno per aiutarlo o accontentarlo
     - example: Mi fai il piacere di accompagnarmi alla stazione?
     - frames: fare un piacere a qcn; fare a qcn il piacere di + inf; chiedere un piacere a qcn
     - collocations: per piacere; fare un piacere; chiedere un piacere
     - grammar: countability Count
  3. [B1] cosa o esperienza che dà gioia o soddisfazione
     - example: La prima nuotata dell’estate è uno dei miei piccoli piaceri.
     - collocations: i piaceri della vita; i piaceri della tavola; concedersi un piacere
     - grammar: countability Count
  4. [B1] libertà di scegliere secondo il proprio gusto o la propria volontà
     - example: Alla fine aggiungete le erbe aromatiche a piacere.
     - collocations: a piacere; a proprio piacere
     - grammar: countability Mass
- relations: derived_from piacere (VERB)
**Lexeme 3: piacere**, INTJ
- said: /pja.ˈtʃe.re/ piacére (it-IT)
  1. [A1] si usa per salutare qualcuno al momento delle presentazioni
     - example: Piacere, sono la sua nuova vicina di casa.
     - collocations: molto piacere; piacere di conoscerti
- relations: derived_from piacere (NOUN)
