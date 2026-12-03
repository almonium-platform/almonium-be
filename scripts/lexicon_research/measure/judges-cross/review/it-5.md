# Italian: entries to check (5 of 6)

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

### 45. ancora

**Lexeme 1: ancora**, ADV
- said: /an.ˈko.ra/ ancóra (it-IT)
  1. [A1] fino a questo momento o al momento di cui si parla, come prima
     - example: A quest’ora la biblioteca è ancora aperta al pubblico.
     - collocations: non ancora; ancora oggi; ancora adesso; ancora in tempo; ancora per poco
  2. [A1] una seconda volta o un’altra volta dopo quelle precedenti
     - example: Se non hai capito la regola, te la spiego ancora.
     - collocations: ancora una volta
  3. [A2] in aggiunta a quanto c’è già, oppure in misura maggiore
     - example: Restiamo ancora dieci minuti al parco e poi torniamo a casa.
     - collocations: ancora un po’; ancora meglio; ancora peggio
**Lexeme 2: ancora**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈan.ko.ra/ àncora (it-IT)
  1. [B2] pesante oggetto di metallo calato in acqua per tenere ferma un’imbarcazione
     - example: Al tramonto i marinai hanno gettato l’ancora vicino alla costa.
     - collocations: gettare l’ancora; levare l’ancora; salpare l’ancora; all’ancora
  2. [B2] persona o cosa che offre sicurezza, sostegno o aiuto in una situazione difficile
     - example: Quando tutto sembra perduto, un amico sincero diventa un’ancora di salvezza.
     - collocations: ancora di salvezza
     - labels: figurative True
- relations: confusable ancora (ADV): written the same as the adverb ancora, which is stressed on the second syllable

### 46. pesca

**Lexeme 1: pesca**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈpɛs.ka/ pèsca (it-IT)
  1. [A1] frutto estivo rotondo e dolce, con polpa succosa e un grosso nocciolo
     - example: Ho comprato un chilo di pesche mature al mercato stamattina.
     - collocations: pesca noce; pesca sciroppata; tè alla pesca; succo di pesca
**Lexeme 2: pesca**, NOUN
- grammar: gender Fem; countability Both
- said: /ˈpes.ka/ pésca (it-IT)
  1. [A2] cattura di animali acquatici in mare, nei fiumi o nei laghi
     - example: Mio nonno va spesso a pesca sul fiume la domenica mattina.
     - collocations: andare a pesca; canna da pesca; pesca sportiva; pesca subacquea; barca da pesca; pesca a strascico
     - grammar: countability Mass
  2. [B1] quantità di animali acquatici catturati in una sola uscita o giornata
     - example: Oggi la pesca è stata abbondante nonostante il mare agitato.
     - collocations: fare una buona pesca; pesca miracolosa
     - grammar: countability Count
  3. [B2] gioco in cui si estraggono a sorte biglietti per vincere piccoli premi
     - example: Alla festa del paese abbiamo organizzato una pesca con tanti premi.
     - collocations: pesca di beneficenza
     - grammar: countability Count
  4. [B2] ricerca insistente o interessata di qualcosa difficile da ottenere
     - example: I partiti vanno spesso a pesca di voti prima delle elezioni.
     - frames: a pesca di qcs
     - collocations: andare a pesca di voti; andare a pesca di notizie
     - labels: figurative True
     - grammar: countability Mass
- relations: derived_from pescare (VERB)
**Lexeme 3: pesca**, ADJ
- grammar: invariable True; comparable False
- said: /ˈpɛs.ka/ pèsca (it-IT)
  1. [B2] di colore rosato chiaro che tende leggermente all’arancione
     - example: Per la cerimonia ha scelto un vestito pesca molto elegante.
     - collocations: color pesca
- relations: derived_from pesca (NOUN)

### 47. porto

**Lexeme 1: porto**, NOUN
- grammar: gender Masc; countability Both
- said: /ˈpɔr.to/ pòrto (it-IT)
  1. [A2] luogo riparato dove le imbarcazioni possono fermarsi, accogliere passeggeri o caricare merci
     - example: Il traghetto entra in porto con un’ora di ritardo.
     - collocations: entrare in porto; capitaneria di porto; imboccatura del porto; porto turistico; porto commerciale; porto di partenza; porto di destinazione
     - grammar: countability Count
  2. [B1] città o paese dove fanno scalo le navi
     - example: Sono cresciuta in un piccolo porto di pescatori.
     - collocations: porto di pescatori
     - grammar: countability Count
  3. [B2] persona o luogo in cui si trova riparo dalle difficoltà
     - example: Nei momenti difficili mia sorella è il mio porto sicuro.
     - collocations: un porto sicuro
     - labels: figurative True
     - grammar: countability Count
  4. [C1] il tenere con sé un’arma fuori dalla propria abitazione
     - example: La polizia lo ha denunciato per porto abusivo di armi.
     - collocations: porto d’armi; licenza di porto d’armi; porto abusivo di armi
     - labels: domain law
     - grammar: countability Mass
  5. [C1] spesa per spedire merci, pacchi o lettere
     - example: Se la merce viaggia in porto assegnato, paga chi la riceve.
     - collocations: spese di porto; in porto assegnato; in porto franco
- relations: verbal_noun_of portare (VERB), for sense 4, 5 only
**Lexeme 2: porto**, NOUN
- grammar: gender Masc; countability Mass; invariable True
- said: /ˈpɔr.to/ pòrto (it-IT)
  1. [B2] vino liquoroso prodotto nella valle del Douro in Portogallo
     - example: Con il dolce ci hanno servito un bicchiere di porto.
     - collocations: un bicchiere di porto; porto bianco; porto rosso
**Lexeme 3: Porto**, PROPN
- said: /ˈpɔr.to/ Pòrto (it-IT)
  1. [A2] città del nord del Portogallo vicina alla foce del Douro
     - example: A Porto abbiamo passeggiato lungo il fiume fino al ponte.

### 48. stato

**Lexeme 1: stato**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈsta.to/ stàto (it-IT)
  1. [B1] condizione in cui una persona o una cosa si trova in un certo momento
     - example: La casa è vecchia, ma il tetto è ancora in buono stato.
     - frames: in stato di qcs; stato di qcs
     - collocations: in buono stato; in cattivo stato; stato d'animo; stato di salute; stato civile; stato di emergenza; stato di cose; in stato interessante
  2. [B1] comunità politica organizzata, con un proprio territorio e un proprio governo
     - example: Ogni Stato membro deve rispettare le regole comuni dell'unione.
     - collocations: capo di Stato; colpo di Stato; Stato membro; Stato sovrano; Stato di diritto; segreto di Stato
     - grammar: note often written with a capital letter: Stato
  3. [B2] insieme delle autorità e degli uffici pubblici che governano un paese
     - example: Questi ospedali sono finanziati dallo Stato e dalle regioni.
     - collocations: dipendente dello Stato; a spese dello Stato; titoli di Stato; aiuti di Stato; esame di Stato; polizia di Stato
     - grammar: note usually with the definite article and a capital letter: lo Stato
  4. [B2] forma in cui la materia si presenta secondo la temperatura e la pressione
     - example: A zero gradi l'acqua passa dallo stato liquido a quello solido.
     - collocations: stato solido; stato liquido; stato gassoso; passaggio di stato
     - labels: domain physics

### 49. uovo

**Lexeme 1: uovo**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈwɔ.vo/ uòvo (it-IT, uovo), /ˈɔ.vo/ òvo (it-IT, ovo, less_common)
- spellings: uovo (it-IT); ovo (it-IT)
- forms: uova [Number=Plur, Gender=Fem] uòva; ova [Number=Plur, Gender=Fem] òva (Regional or older plural)
  1. [A1] corpo prodotto da alcuni animali, in cui può svilupparsi un piccolo
     - example: Per la torta ho sbattuto un uovo con lo zucchero.
     - collocations: uovo sodo; uovo alla coque; uovo al tegamino; uovo in camicia; uovo strapazzato; deporre le uova; covare le uova; sbattere le uova
  2. [A2] oggetto tondeggiante e allungato, più stretto a un’estremità
     - example: Abbiamo rotto l’uovo di cioccolato per vedere la sorpresa.
     - collocations: uovo di Pasqua; uovo di cioccolato

### 50. problema

**Lexeme 1: problema**, NOUN
- grammar: gender Masc; countability Count
- said: /pro.ˈblɛ.ma/ problèma (it-IT)
  1. [A1] situazione difficile o ostacolo che bisogna affrontare o superare
     - example: Se hai qualche problema con il computer, chiamami pure.
     - frames: problema con qcn/qcs; problema di qcs
     - collocations: risolvere un problema; affrontare un problema; creare un problema; problema grave; senza problemi; nessun problema; non c’è problema; farsi problemi
  2. [B1] questione complessa o importante che richiede riflessione, discussione o una decisione
     - example: Durante la riunione abbiamo discusso il problema dei rifiuti in città.
     - frames: problema di qcs; problema di + inf
     - collocations: porre un problema; sollevare un problema; discutere un problema; problema sociale; problema economico; problema politico
  3. [A2] esercizio di calcolo o di ragionamento di cui bisogna trovare il risultato
     - example: Riesci a risolvere questo problema di matematica senza usare la calcolatrice?
     - collocations: risolvere un problema; problema di matematica; problema di geometria; problema di fisica; problema di logica

### 51. bisognare

**Lexeme 1: bisognare**, VERB
- grammar: conjugation 1; irregular False; auxiliary be; note defective: used only in the third person, mostly in simple tenses; compound tenses are rare
- said: /bi.zoɲ.ˈɲa.re/ bisognàre (it-IT)
  1. [A2] essere necessario o opportuno che si faccia una certa cosa
     - example: Bisogna prenotare il tavolo almeno due giorni prima.
     - frames: bisogna + inf; bisogna che + cong
     - collocations: bisogna vedere
     - grammar: valency Impers
  2. [C2] essere necessario a qualcuno, detto di una cosa che gli manca
     - example: Gli bisognano ancora molti soldi per finire la casa.
     - frames: qcs bisogna a qcn
     - labels: style literary, rare True
     - grammar: valency Intr; note only in the third person singular and plural, with the thing needed as subject
- relations: derived_from bisogno (NOUN)

### 52. figo

**Lexeme 1: figo**, ADJ
- grammar: comparable True
- said: /ˈfi.ɡo/ fìgo (it-IT, figo), /ˈfi.ko/ fìco (it-IT, fico)
- spellings: figo (it-IT); fico (it-IT)
  1. [B1] bello o interessante al punto da suscitare entusiasmo
     - example: Sarebbe figo poter dormire in una casa sull’albero.
     - frames: è figo + inf
     - collocations: che figo; un locale figo
     - labels: formality slang
  2. [B1] molto attraente per l’aspetto o per il modo di presentarsi
     - example: Con quel nuovo taglio di capelli sei proprio figo.
     - collocations: un ragazzo figo
     - labels: formality slang
**Lexeme 2: figo**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfi.ɡo/ fìgo (it-IT, figo), /ˈfi.ko/ fìco (it-IT, fico)
- spellings: figo (it-IT); fico (it-IT)
  1. [B1] uomo o ragazzo ammirato per il suo aspetto o per il suo modo di fare
     - example: Si è messo gli occhiali da sole per fare il figo.
     - collocations: fare il figo; un gran figo
     - labels: formality slang
- relations: derived_from figo (ADJ)

### 53. braccio

**Lexeme 1: braccio**, NOUN
- grammar: gender Masc; countability Count; irregular True
- said: /ˈbrat.tʃo/ bràccio (it-IT)
- forms: braccia [Gender=Fem, Number=Plur] /ˈbrat.tʃa/ bràccia; bracci [Gender=Masc, Number=Plur] /ˈbrat.tʃi/ bràcci
  1. [A1] ciascuno dei due arti superiori del corpo umano, dalla spalla alla mano
     - example: Dopo la caduta in giardino non riuscivo più a muovere il braccio sinistro.
     - collocations: prendere in braccio; tenere in braccio; a braccia aperte; incrociare le braccia; stringere tra le braccia; dare il braccio
  2. [B2] parte lunga e sporgente di un oggetto, uno strumento o una macchina
     - example: Puoi spostare il braccio della lampada per illuminare meglio la scrivania.
     - collocations: braccio meccanico; braccio articolato; braccio di una gru; bracci di una bilancia
  3. [B2] tratto stretto e allungato di mare o fiume, oppure ala di un edificio
     - example: Un breve braccio di mare separa la piccola isola dalla costa.
     - collocations: braccio di mare; braccio di un fiume; braccio di un carcere; braccio della morte

### 54. piacere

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

### 55. casino

**Lexeme 1: casino**, NOUN
- grammar: gender Masc; countability Both
- said: /ka.ˈzi.no/ casìno (it-IT)
  1. [B1] rumore molto forte o situazione in cui c’è molta confusione
     - example: Non fate casino in corridoio mentre gli altri stanno studiando.
     - collocations: fare casino; piantare un casino; che casino; un casino infernale
     - labels: formality informal, figurative True
  2. [B2] situazione difficile da gestire o problema difficile da risolvere
     - example: Se perdiamo la ricevuta, sarà un casino ottenere il rimborso.
     - frames: è un casino + inf
     - collocations: combinare un casino; cacciarsi in un casino
     - labels: formality informal, figurative True
     - grammar: countability Count
  3. [B2] quantità o numero molto grande di persone o cose
     - example: Per svuotare la cantina ci vorrà un casino di tempo.
     - frames: un casino di qcn/qcs
     - collocations: un casino di soldi; un casino di tempo
     - labels: formality informal, figurative True
     - grammar: number Sing; note Used adverbially in the expression un casino.
  4. [C1] locale in cui si offrono rapporti sessuali a pagamento
     - example: Un tempo in quel vicolo c’era un casino molto frequentato.
     - labels: time dated
     - grammar: countability Count
  5. [C1] piccolo edificio destinato al soggiorno, spesso in campagna o in un parco
     - example: Il sentiero sale fino al vecchio casino di caccia.
     - collocations: casino di caccia; casino di campagna
     - grammar: countability Count
  6. [C1] locale aperto al pubblico dove si praticano giochi d’azzardo
     - example: Il casino municipale riaprirà dopo due mesi di lavori.
     - collocations: casino da gioco; casino municipale
     - grammar: countability Count; note Casinò is more common in this sense.
- relations: diminutive_of casa (NOUN), for sense 5 only; confusable casinò (NOUN), for sense 1, 2, 3 only: The spelling with final stress refers to a gambling venue.
