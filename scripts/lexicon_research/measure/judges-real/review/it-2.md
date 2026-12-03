# Italian: entries to check (2 of 3)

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

### 11. pulizia

**Lexeme 1: pulizia**, NOUN
- grammar: gender Fem; countability Mass
- said: /pu.ˈlit.tsja/ pulìzia (it-IT)
  1. [A2] operazione con cui si toglie lo sporco da una cosa o dal corpo
     - example: La pulizia dei denti va fatta almeno due volte al giorno.
     - frames: pulizia di qcs
     - collocations: pulizia del viso; pulizia dei denti; prodotti per la pulizia; pulizia a fondo
  2. [B1] condizione di ciò che è senza sporco, macchie o polvere
     - example: In questo ristorante la pulizia delle cucine è perfetta.
     - collocations: curare la pulizia; scarsa pulizia; mancanza di pulizia; igiene e pulizia
     - opposites: sporcizia
  3. [A2] lavori domestici per togliere sporco e polvere da una casa o da un locale
     - example: Il sabato mattina facciamo sempre le pulizie tutti insieme.
     - collocations: fare le pulizie; pulizie di primavera; donna delle pulizie; impresa di pulizie
     - grammar: number Plur
  4. [B2] eliminazione di persone o cose ritenute inutili, disoneste o indesiderate
     - example: Il nuovo direttore vuole fare pulizia tra i dirigenti dell’azienda.
     - collocations: fare pulizia; pulizia etnica
     - labels: figurative True
- relations: derived_from pulito (ADJ)

### 12. design

**Lexeme 1: design**, NOUN
- grammar: gender Masc; invariable True; countability Mass; note English loanword
- said: /di.ˈzajn/ desìgn (it-IT)
  1. [B1] progettazione di oggetti d’uso che unisce funzione e bellezza della forma
     - example: Mia figlia studia design industriale in una scuola di Milano.
     - collocations: design industriale; oggetti di design; mobili di design; studiare design
  2. [B1] forma e aspetto esteriore di un oggetto, studiati con cura
     - example: Questa macchina ha un design moderno ma poco pratico.
     - collocations: design moderno; design elegante; design innovativo; design accattivante

### 13. eccezione

**Lexeme 1: eccezione**, NOUN
- grammar: gender Fem; countability Count
- said: /ek.tʃet.ˈtsjo.ne/ eccezióne (it-IT)
  1. [B1] caso o cosa che non segue la regola generale o il comportamento normale
     - example: Di solito non lavoro il sabato, ma oggi faccio un'eccezione.
     - frames: eccezione a qcs; a eccezione di qcn/qcs; fare un'eccezione per qcn
     - collocations: fare un'eccezione; senza eccezione; senza eccezioni; l'eccezione che conferma la regola; con qualche eccezione; rara eccezione; d'eccezione; in via d'eccezione
     - opposites: regola
  2. [C1] obiezione presentata in un processo contro una richiesta o un atto dell'altra parte
     - example: La difesa ha sollevato un'eccezione di incostituzionalità durante l'udienza.
     - frames: eccezione di qcs
     - collocations: sollevare un'eccezione; respingere un'eccezione; accogliere un'eccezione; eccezione di incompetenza
     - labels: domain law

### 14. rubrica

**Lexeme 1: rubrica**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈru.bri.ka/ rùbrica (it-IT)
  1. [A2] quaderno o elenco di nomi, indirizzi e numeri di telefono in ordine alfabetico
     - example: Salvo sempre i numeri nuovi nella rubrica del telefono.
     - collocations: rubrica telefonica; salvare in rubrica; cercare in rubrica; rubrica del cellulare
  2. [B2] spazio di un giornale, di un programma o di un sito dedicato regolarmente a un argomento
     - example: Ogni settimana leggo la sua rubrica di cucina sul quotidiano.
     - frames: rubrica di qcs
     - collocations: tenere una rubrica; curare una rubrica; rubrica settimanale; rubrica sportiva; rubrica della posta

### 15. eventuale

**Lexeme 1: eventuale**, ADJ
- grammar: comparable False; position Attr, mainly; note usually before the noun
- said: /e.ven.tu.ˈa.le/ eventuàle (it-IT)
  1. [B2] che potrebbe accadere o esserci, ma non è sicuro
     - example: Per eventuali domande potete scriverci in qualsiasi momento.
     - collocations: varie ed eventuali; eventuali domande; eventuali danni; eventuali costi; eventuali modifiche; in caso di eventuali problemi

### 16. priorità

**Lexeme 1: priorità**, NOUN
- grammar: gender Fem; invariable True; countability Both
- said: /pri.o.ri.ˈta/ priorità (it-IT)
  1. [B2] diritto o condizione di venire prima di altri per importanza o urgenza
     - example: In caso di emergenza, anziani e bambini hanno la priorità sugli altri.
     - frames: priorità su qcn/qcs; dare priorità a qcn/qcs
     - collocations: avere la priorità; dare la priorità; in ordine di priorità; con priorità
     - grammar: countability Mass
  2. [B2] cosa più importante, da affrontare o fare prima delle altre
     - example: Per questo governo la scuola è una priorità assoluta.
     - collocations: priorità assoluta; stabilire le priorità; rivedere le priorità; fissare le priorità; tra le priorità
     - grammar: countability Count

### 17. riempire

**Lexeme 1: riempire**, VERB
- grammar: conjugation 3; irregular True; auxiliary both
- said: /rjem.ˈpi.re/ riempìre (it-IT)
- forms: riempio [Mood=Ind, Tense=Pres, Person=1, Number=Sing] /ˈrjem.pjo/ riémpio; riempi [Mood=Ind, Tense=Pres, Person=2, Number=Sing] /ˈrjem.pi/ riémpi; riempie [Mood=Ind, Tense=Pres, Person=3, Number=Sing] /ˈrjem.pje/ riémpie; riempiamo [Mood=Ind, Tense=Pres, Person=1, Number=Plur] /rjem.ˈpja.mo/ riempiàmo; riempiono [Mood=Ind, Tense=Pres, Person=3, Number=Plur] /ˈrjem.pjo.no/ riémpiono; riempii [Mood=Ind, Tense=Past, Person=1, Number=Sing] /rjem.ˈpi.i/ riempìi; riempì [Mood=Ind, Tense=Past, Person=3, Number=Sing] /rjem.ˈpi/ riempì; riempirò [Mood=Ind, Tense=Fut, Person=1, Number=Sing] /rjem.pi.ˈrɔ/ riempirò; riempia [Mood=Sub, Tense=Pres, Person=1, Number=Sing] /ˈrjem.pja/ riémpia; riempito [VerbForm=Part, Tense=Past] /rjem.ˈpi.to/ riempìto
  1. [A2] rendere pieno un contenitore o uno spazio mettendoci dentro qualcosa
     - example: Riempi la bottiglia d’acqua prima di partire per la gita.
     - frames: riempire qcs di qcs; riempire qcs con qcs
     - collocations: riempire un bicchiere; riempire la vasca; riempire fino all’orlo; riempire il serbatoio
     - grammar: valency Tr; auxiliary have
     - opposites: svuotare
  2. [B1] scrivere i dati richiesti negli spazi vuoti di un documento
     - example: Per l’iscrizione dovete riempire questo modulo in stampatello.
     - collocations: riempire un modulo; riempire un questionario; riempire gli spazi vuoti
     - grammar: valency Tr; auxiliary have
  3. [B2] occupare del tutto uno spazio o un periodo di tempo
     - example: Una folla enorme riempiva la piazza davanti al municipio.
     - collocations: riempire le giornate; riempire il tempo libero; riempire un vuoto
     - grammar: valency Tr; auxiliary have
  4. [B2] far provare a qualcuno un sentimento in grande misura
     - example: La tua lettera mi ha riempito di gioia.
     - frames: riempire qcn di qcs
     - collocations: riempire di gioia; riempire di orgoglio; riempire di rabbia
     - labels: figurative True
     - grammar: valency Tr; auxiliary have
  5. [B1] diventare pieno di persone, cose o sostanze
     - example: In pochi minuti la sala si è riempita di gente.
     - frames: riempirsi di qcs/qcn
     - collocations: riempirsi di lacrime; riempirsi la pancia
     - grammar: valency Refl; reflexive True; auxiliary be
     - opposites: svuotare

### 18. penale

**Lexeme 1: penale**, ADJ
- grammar: comparable False; position Attr, mainly
- said: /pe.ˈna.le/ penàle (it-IT)
  1. [B2] dei reati e delle punizioni che la legge prevede per chi li commette
     - example: Per quel reato è previsto un processo penale davanti al tribunale.
     - collocations: codice penale; diritto penale; processo penale; procedimento penale; responsabilità penale; fedina penale; rilevanza penale; causa penale
**Lexeme 2: penale**, NOUN
- grammar: gender Fem; countability Count
- said: /pe.ˈna.le/ penàle (it-IT)
  1. [B2] somma da pagare quando non si rispetta un contratto o un accordo
     - example: Se chiudi il contratto prima della scadenza, paghi una penale.
     - collocations: pagare una penale; penale di recesso; applicare una penale; penale salata
- relations: derived_from penale (ADJ)
**Lexeme 3: penale**, NOUN
- grammar: gender Masc; number Sing
- said: /pe.ˈna.le/ penàle (it-IT)
  1. [C1] settore della giustizia che si occupa dei reati e dei loro processi
     - example: Il vicino ha deciso di denunciarci al penale per i danni.
     - collocations: denunciare al penale; avvocato del penale
- relations: derived_from penale (ADJ)

### 19. ampio

**Lexeme 1: ampio**, ADJ
- grammar: comparable True
- said: /ˈam.pjo/ àmpio (it-IT)
  1. [B1] che occupa molto spazio, con grande estensione in larghezza o superficie
     - example: La casa ha un soggiorno ampio e molto luminoso.
     - collocations: ampia sala; ampio parcheggio; ampia vallata
     - opposites: stretto
  2. [B2] di vestito, largo e comodo, che non stringe il corpo
     - example: D'estate preferisco indossare gonne ampie e leggere.
     - collocations: gonna ampia; maniche ampie
     - opposites: stretto
  3. [B2] grande per quantità, importanza o varietà; abbondante
     - example: Il negozio offre un'ampia scelta di prodotti locali.
     - collocations: ampia scelta; ampio margine; ampi poteri; in ampia misura; ampio consenso; dare ampio spazio; di ampio respiro
     - labels: figurative True

### 20. fermare

**Lexeme 1: fermare**, VERB
- grammar: conjugation 1; irregular False; valency Both; auxiliary both
- said: /fer.ˈma.re/ fermàre (it-IT)
  1. [A2] far smettere di muoversi una persona, un animale o un veicolo
     - example: Ferma quel ragazzo, ha dimenticato lo zaino sul tavolo!
     - frames: fermare qcn/qcs
     - collocations: fermare un taxi; fermare la macchina; fermare la palla
     - grammar: valency Tr; auxiliary have
  2. [A1] smettere di muoversi o di fare qualcosa
     - example: Ci siamo fermati sul ponte a guardare il tramonto.
     - frames: fermarsi a + inf
     - collocations: fermarsi al semaforo; fermarsi di colpo; fermarsi un attimo
     - grammar: valency Refl; reflexive True; auxiliary be; note used as fermarsi
     - opposites: proseguire
  3. [A2] restare in un luogo per un certo tempo
     - example: Stasera mi fermo a cena dai miei genitori.
     - frames: fermarsi a + inf; fermarsi da qcn
     - collocations: fermarsi a cena; fermarsi a dormire; fermarsi qualche giorno
     - grammar: valency Refl; reflexive True; auxiliary be; note used as fermarsi
  4. [B1] interrompere o impedire che un'attività o un fenomeno continui
     - example: Il governo cerca di fermare la diffusione del virus con nuove regole.
     - frames: fermare qcs
     - collocations: fermare la produzione; fermare i lavori; fermare il tempo
     - grammar: valency Tr; auxiliary have
  5. [B1] fare sosta in un luogo per far salire o scendere passeggeri
     - example: Questo treno ferma in tutte le stazioni della linea.
     - frames: fermare a + luogo; fermare in + luogo
     - grammar: valency Intr; auxiliary have; note said of trains, buses and other public transport
  6. [B2] trattenere una persona sospettata di un reato per accertamenti
     - example: La polizia ha fermato due uomini vicino alla banca.
     - frames: fermare qcn
     - collocations: fermare un sospettato
     - grammar: valency Tr; auxiliary have
  7. [B2] fissare qualcosa in modo che non si sposti
     - example: Di solito fermava i capelli con un nastro di velluto.
     - frames: fermare qcs con qcs
     - grammar: valency Tr; auxiliary have
