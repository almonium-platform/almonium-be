# Italian: entries to check (2 of 6)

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

### 12. uovo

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

### 13. ancora

**Lexeme 1: ancora**, ADV
- said: /an.ˈko.ra/ ancóra (it-IT)
  1. [A1] anche nel momento di cui si parla, come prima
     - example: Mio nonno lavora ancora nei campi ogni mattina.
     - collocations: ancora oggi; ancora adesso
  2. [A1] fino a questo momento, detto di ciò che si aspetta
     - example: Non ho ancora finito i compiti per domani.
     - collocations: non ancora; ancora no
     - grammar: note used in negative sentences
  3. [A2] un'altra volta, come è già successo prima
     - example: Prova ancora, vedrai che questa volta ci riesci.
     - collocations: ancora una volta
  4. [A2] in più rispetto a quanto c'è o si ha già
     - example: Vuoi ancora un po' di pasta o sei pieno?
     - collocations: ancora un po'; ancora un momento
  5. [B1] si usa per rendere più forte un paragone
     - example: Oggi fa ancora più freddo di ieri sera.
     - frames: ancora più + agg; ancora meno + agg
     - collocations: ancora meglio; ancora peggio; ancora di più
- relations: confusable ancora (NOUN): same spelling, but the noun is stressed on the first syllable (àncora)
**Lexeme 2: ancora**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈan.ko.ra/ àncora (it-IT)
  1. [B2] pesante oggetto di ferro calato sul fondo per tenere ferma un'imbarcazione
     - example: Arrivati nella baia, abbiamo gettato l'ancora vicino alla spiaggia.
     - collocations: gettare l'ancora; levare l'ancora; calare l'ancora; salpare l'ancora; stare all'ancora
  2. [C1] persona o cosa che dà sicurezza e aiuto nelle difficoltà
     - example: In quel periodo difficile gli amici sono stati la mia ancora.
     - collocations: ancora di salvezza
     - labels: figurative True
- relations: confusable ancora (ADV): same spelling, but the adverb is stressed on the second syllable (ancóra)

### 14. figo

**Lexeme 1: figo**, ADJ
- grammar: comparable True
- said: /ˈfi.ɡo/ fìgo (it-IT)
  1. [B1] molto bello, interessante, alla moda o degno di ammirazione
     - example: Il posto dove siamo andati ieri sera era davvero figo.
     - collocations: che figo
     - labels: formality informal
  2. [B2] di persona, molto attraente e piacevole nell’aspetto fisico
     - example: Tutti dicono che il nuovo istruttore di nuoto è molto figo.
     - labels: formality informal
**Lexeme 2: figo**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfi.ɡo/ fìgo (it-IT)
  1. [B2] uomo molto attraente, alla moda o che suscita ammirazione
     - example: Quando arrivano gli amici, mio fratello cerca sempre di fare il figo.
     - collocations: fare il figo
     - labels: formality informal
- relations: derived_from figo (ADJ)

### 15. bisognare

**Lexeme 1: bisognare**, VERB
- grammar: conjugation 1; irregular False; valency Impers; auxiliary be; note usually only in simple tenses
- said: /bi.zoɲ.ˈɲa.re/ bisognàre (it-IT)
  1. [A1] essere necessario, opportuno o doveroso che qualcosa si faccia o avvenga
     - example: Per arrivare in orario alla stazione bisogna uscire di casa subito.
     - frames: bisogna + inf; bisogna che + cong
- relations: derived_from bisogno (NOUN)

### 16. pesca

**Lexeme 1: pesca**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈpɛ.ska/ pèsca (it-IT)
  1. [A2] frutto dalla polpa dolce e succosa, con un grosso nocciolo
     - example: Ho tagliato una pesca a fettine e l’ho aggiunta allo yogurt.
     - collocations: pesca sciroppata; pesca a polpa bianca; pesca a polpa gialla; succo di pesca; tè alla pesca
**Lexeme 2: pesca**, NOUN
- grammar: gender Fem
- said: /ˈpe.ska/ pésca (it-IT)
  1. [A2] attività di chi cattura animali acquatici nel loro ambiente
     - example: Andiamo a pesca di trote lungo il fiume.
     - frames: pesca di qcs; pesca a qcs
     - collocations: andare a pesca; canna da pesca; rete da pesca; pesca a strascico; pesca d’altura; pesca subacquea; pesca sportiva; divieto di pesca
     - grammar: countability Mass
  2. [B2] gioco in cui si estrae a sorte un biglietto per vincere un premio
     - example: Alla pesca di beneficenza ho vinto una scatola di biscotti.
     - collocations: pesca di beneficenza
     - grammar: countability Count
  3. [B2] insieme degli animali acquatici catturati in una volta
     - example: I gabbiani aspettavano che i marinai scaricassero la pesca del giorno.
     - collocations: pesca abbondante; pesca miracolosa
- relations: verbal_noun_of pescare (VERB)
**Lexeme 3: pesca**, ADJ
- grammar: invariable True; comparable False
- said: /ˈpɛ.ska/ pèsca (it-IT)
  1. [B2] di un rosa chiaro che tende all’arancione
     - example: Ho scelto una camicetta pesca da portare con i pantaloni bianchi.
     - collocations: color pesca; rosa pesca
- relations: derived_from pesca (NOUN)
**Lexeme 4: pesca**, NOUN
- grammar: gender Masc; invariable True; countability Mass
- said: /ˈpɛ.ska/ pèsca (it-IT)
  1. [B2] colore rosa chiaro con una sfumatura arancione
     - example: Il pesca sta bene con il bianco e il grigio.

### 17. porto

**Lexeme 1: porto**, NOUN
- grammar: gender Masc; countability Both
- said: /ˈpɔr.to/ pòrto (it-IT)
  1. [A2] zona d’acqua riparata e attrezzata dove le navi possono attraccare e sostare
     - example: Molti pescatori rientrano nel porto prima che faccia buio.
     - collocations: entrare in porto; approdare in porto; salpare dal porto; porto turistico; porto commerciale; porto di mare
     - grammar: countability Count
  2. [B2] luogo o condizione che offre riparo, sicurezza e tranquillità
     - example: La casa di campagna era diventata il loro porto sicuro.
     - collocations: porto sicuro; porto di pace
     - labels: figurative True
     - grammar: countability Count
  3. [C1] trasporto di merci o corrispondenza, oppure il tenere con sé determinati oggetti
     - example: Per andare a caccia serve il porto d’armi.
     - collocations: porto d’armi; porto assegnato; porto franco; porto pagato
     - grammar: countability Mass
- relations: derived_from portare (VERB), for sense 3 only
**Lexeme 2: porto**, NOUN
- grammar: gender Masc; countability Mass; invariable True
- said: /ˈpɔr.to/ pòrto (it-IT)
  1. [B2] vino liquoroso dolce o secco, dal gusto intenso, servito spesso a fine pasto
     - example: Dopo il dolce ci hanno offerto un bicchierino di porto.
     - collocations: porto bianco; porto rosso

### 18. problema

**Lexeme 1: problema**, NOUN
- grammar: gender Masc; countability Count
- said: /pro.ˈblɛ.ma/ problèma (it-IT)
- forms: problemi [Number=Plur] problèmi
  1. [A1] difficoltà che richiede una soluzione o causa preoccupazione
     - example: Ho un problema con la chiave e non riesco a entrare.
     - frames: un problema con qcn/qcs; un problema di qcs
     - collocations: non c’è problema; farsi un problema; creare problemi; risolvere un problema; problema di salute; problema tecnico; problemi economici
  2. [A2] esercizio in cui si cerca una soluzione partendo dai dati forniti
     - example: Per risolvere il problema dobbiamo calcolare la lunghezza del ponte.
     - collocations: risolvere un problema; problema di matematica; dati del problema; soluzione del problema
  3. [B2] questione aperta su cui si riflette o si discute
     - example: Il libro affronta il problema del rapporto tra libertà e sicurezza.
     - frames: il problema di qcs
     - collocations: porre un problema; sollevare un problema; affrontare un problema; problema aperto; problema di fondo

### 19. braccio

**Lexeme 1: braccio**, NOUN
- grammar: gender Masc; countability Count; irregular True; note plural le braccia (feminine) for the limbs of the body, i bracci (masculine) for parts of things
- said: /ˈbrat.tʃo/ bràccio (it-IT)
- forms: braccia [Number=Plur, Gender=Fem] /ˈbrat.tʃa/ bràccia; bracci [Number=Plur, Gender=Masc] /ˈbrat.tʃi/ bràcci
  1. [A1] ciascuno dei due arti superiori del corpo umano, dalla spalla alla mano
     - example: Mi sono rotto il braccio cadendo dalla bicicletta.
     - collocations: prendere in braccio; tenere in braccio; a braccia aperte; incrociare le braccia; allargare le braccia; stringere tra le braccia; alzare il braccio; sotto braccio
  2. [B2] parte allungata che sporge dal corpo centrale di un oggetto o di una macchina
     - example: Il braccio della gru sollevava lentamente le travi d’acciaio.
     - collocations: braccio della gru; braccio meccanico; bracci della bilancia; bracci della croce
  3. [C1] parte di un edificio che si stacca dal corpo principale
     - example: I detenuti più pericolosi sono rinchiusi in un braccio separato del carcere.
     - collocations: braccio della morte; braccio del carcere
  4. [B2] stretta striscia di mare o corso secondario di un fiume
     - example: Soltanto un braccio di mare separa l’isola dalla costa.
     - collocations: braccio di mare; braccio di fiume
  5. [C1] persone che fanno un lavoro manuale, viste come forza disponibile
     - example: Nelle campagne mancano braccia per raccogliere la frutta.
     - collocations: braccia rubate all’agricoltura
     - labels: figurative True
     - grammar: number Plur

### 20. stato

**Lexeme 1: stato**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈsta.to/ stàto (it-IT)
  1. [A2] condizione o modo in cui si trova o si presenta qualcuno o qualcosa
     - example: Domani parleremo con il medico dello stato di salute di mio nonno.
     - frames: stato di qcn/qcs; in stato di qcs
     - collocations: stato d’animo; stato interessante; in ottimo stato; stato di salute; stato di emergenza; allo stato puro; allo stato liquido
  2. [A2] comunità politica con un territorio e un governo, o le sue istituzioni pubbliche
     - example: Ogni stato stabilisce le proprie regole per la sicurezza delle strade.
     - collocations: stato di diritto; stato sociale; esame di stato; colpo di stato; capo di stato; segreto di stato; stato membro
     - grammar: note often capitalized when referring to public institutions
  3. [B2] posizione legale o sociale di una persona nella famiglia o nella comunità
     - example: Nel modulo ho dovuto indicare anche il mio stato civile.
     - collocations: stato civile; stato di famiglia; stato libero

### 21. casino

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

### 22. piacere

**Lexeme 1: piacere**, VERB
- grammar: conjugation 2; irregular True; auxiliary be
- said: /pja.ˈtʃe.re/ piacére (it-IT)
- forms: piaccio [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=1, Number=Sing] piàccio; piaci [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=2, Number=Sing] piàci; piace [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=3, Number=Sing] piàce; piacciamo [VerbForm=Fin, Mood=Ind,Sub, Tense=Pres, Person=1, Number=Plur] piacciàmo; piacciono [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=3, Number=Plur] piàcciono; piacqui [VerbForm=Fin, Mood=Ind, Tense=Past, Person=1, Number=Sing] piàcqui; piacque [VerbForm=Fin, Mood=Ind, Tense=Past, Person=3, Number=Sing] piàcque; piacerò [VerbForm=Fin, Mood=Ind, Tense=Fut, Person=1, Number=Sing] piacerò; piaccia [VerbForm=Fin, Mood=Sub, Tense=Pres, Person=1,2,3, Number=Sing] piàccia; piaciuto [VerbForm=Part, Tense=Past, Gender=Masc, Number=Sing] piaciùto
  1. [A1] risultare gradevole a qualcuno o dargli gioia o soddisfazione
     - example: Mi piace ascoltare la pioggia mentre preparo la cena.
     - frames: qcs piace a qcn; a qcn piace + inf; a qcn piace che + cong
     - collocations: piacere da morire; non piacere per niente; piacere a tutti
     - grammar: valency Intr
     - opposites: dispiacere
  2. [A2] suscitare in qualcuno simpatia o attrazione verso di sé
     - example: Credo che gli piaccia la ragazza che suona il piano.
     - frames: qcn piace a qcn
     - collocations: piacere a prima vista
     - grammar: valency Intr; note Reciprocal si indicates mutual attraction or liking.
  3. [A2] corrispondere a ciò che qualcuno vuole o ha voglia di fare
     - example: Mi piacerebbe restare qui ancora qualche giorno, se posso.
     - frames: a qcn piacerebbe + inf; a qcn piacerebbe che + cong
     - collocations: come pare e piace
     - grammar: valency Intr; note The conditional often expresses a wish.
  4. [B1] sentirsi soddisfatti di sé o del proprio aspetto
     - example: Con questi occhiali nuovi mi piaccio molto di più.
     - grammar: valency Refl; auxiliary be
**Lexeme 2: piacere**, NOUN
- grammar: gender Masc; countability Both
- said: /pja.ˈtʃe.re/ piacére (it-IT)
  1. [A2] sensazione di gioia, benessere o soddisfazione del corpo o della mente
     - example: Provo un vero piacere quando torno a lavorare nell’orto.
     - frames: il piacere di + inf
     - collocations: fare piacere; con piacere; provare piacere; trarre piacere; per puro piacere
     - opposites: dispiacere
  2. [A2] gesto con cui si aiuta qualcuno o si accoglie una sua richiesta
     - example: Mi faresti un piacere enorme occupandoti tu delle valigie.
     - frames: fare il piacere di + inf
     - collocations: fare un piacere; per piacere; chiedere un piacere; ricambiare un piacere
     - grammar: countability Count
  3. [B1] cosa o attività da cui si ricavano gioia e soddisfazione
     - example: Leggere a letto è uno dei miei piccoli piaceri.
     - collocations: i piaceri della vita; i piaceri della tavola; i piccoli piaceri quotidiani
     - grammar: countability Count
- relations: verbal_noun_of piacere (VERB)
**Lexeme 3: piacere**, INTJ
- said: /pja.ˈtʃe.re/ piacére (it-IT)
  1. [A1] formula di cortesia usata quando si fa conoscenza con qualcuno
     - example: Buongiorno, piacere, sono il nuovo vicino del piano di sopra.
- relations: derived_from piacere (NOUN)
