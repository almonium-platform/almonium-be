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

### 1. terribile

**Lexeme 1: terribile**, ADJ
- grammar: comparable True
- said: /ter.ˈri.bi.le/ terrìbile (it-IT)
  1. [B1] che fa molta paura o provoca spavento e orrore
     - example: La città fu distrutta da un terribile terremoto all’inizio del secolo.
     - collocations: un incidente terribile; una terribile tragedia; un terribile sospetto; una notizia terribile
  2. [B1] molto forte o intenso, tanto da essere difficile da sopportare
     - example: Stamattina mi sono svegliato con un mal di testa terribile.
     - collocations: un caldo terribile; un freddo terribile; una fame terribile; una paura terribile; un mal di testa terribile
  3. [B1] molto brutto o fatto molto male, di pessima qualità
     - example: Il film era terribile, perciò siamo usciti prima della fine.
     - grammar: position Pred, mainly
  4. [B2] di persona, molto vivace e difficile da controllare o da sopportare
     - example: Quel bambino è terribile: non sta fermo un minuto.
     - labels: formality informal

### 2. meridionale

**Lexeme 1: meridionale**, ADJ
- grammar: comparable False
- said: /me.ri.dʒo.ˈna.le/ meridionàle (it-IT)
  1. [B1] che si trova a sud o è rivolto verso sud
     - example: La parte meridionale dell'isola è più calda e meno abitata.
     - collocations: emisfero meridionale; costa meridionale; versante meridionale; Europa meridionale
     - opposites: settentrionale
  2. [B1] del Sud dell'Italia, della sua gente e delle sue tradizioni
     - example: Mi piace molto la cucina meridionale, soprattutto i dolci.
     - collocations: Italia meridionale; dialetti meridionali; accento meridionale; regioni meridionali
     - opposites: settentrionale
**Lexeme 2: meridionale**, NOUN
- grammar: gender Com; countability Count
- said: /me.ri.dʒo.ˈna.le/ meridionàle (it-IT)
  1. [B1] persona nata o che vive nel Sud dell'Italia
     - example: Negli anni Sessanta molti meridionali si trasferirono nelle città del Nord.
     - opposites: settentrionale
- relations: derived_from meridionale (ADJ)

### 3. turismo

**Lexeme 1: turismo**, NOUN
- grammar: gender Masc; countability Mass
- said: /tu.ˈriz.mo/ turìsmo (it-IT)
  1. [A2] attività di chi viaggia per piacere e insieme dei servizi che la rendono possibile
     - example: In estate il turismo porta molto lavoro nei paesi di mare.
     - collocations: turismo di massa; fare turismo; vivere di turismo; turismo sostenibile; turismo culturale; settore del turismo; ufficio del turismo

### 4. permettere

**Lexeme 1: permettere**, VERB
- grammar: conjugation 2; irregular True; note conjugated like mettere
- said: /per.ˈmet.te.re/ perméttere (it-IT)
- forms: permetto [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] perlétto; permetti [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] perméttі; permette [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] perméttе; permettiamo [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] permettiàmo; permettono [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] perméttono; permisi [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] permìsi; permise [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] permìse; permetterò [Mood=Ind, Tense=Fut, Person=1, Number=Sing, VerbForm=Fin] permetterò; permetta [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] perméttа; permesso [VerbForm=Part, Tense=Past] permésso
  1. [A2] dare a qualcuno il consenso a fare qualcosa
     - example: I miei genitori non mi permettono di uscire la sera.
     - frames: permettere a qcn di + inf; permettere qcs a qcn; permettere che + cong
     - collocations: se permetti; mi permetta; permettere l'accesso; permettere l'ingresso
     - grammar: auxiliary have; valency Tr
     - opposites: vietare, proibire
  2. [B1] rendere possibile qualcosa, dare la possibilità di fare
     - example: Il nuovo treno permette di arrivare in città in due ore.
     - frames: permettere di + inf; permettere qcs; permettere a qcn di + inf
     - collocations: tempo permettendo
     - grammar: auxiliary have; valency Tr
     - opposites: impedire
  3. [B1] avere i soldi o i mezzi per avere o fare qualcosa
     - example: Quest'anno non possiamo permetterci una vacanza al mare.
     - frames: permettersi qcs; permettersi di + inf
     - grammar: valency Refl; auxiliary be; reflexive True; note pronominal: permettersi; usually with potere
  4. [B2] prendersi la libertà di fare qualcosa senza averne il diritto
     - example: Non permetterti più di parlarmi con quel tono!
     - frames: permettersi di + inf
     - collocations: come ti permetti
     - grammar: valency Refl; auxiliary be; reflexive True; note pronominal: permettersi

### 5. vendere

**Lexeme 1: vendere**, VERB
- grammar: conjugation 2; irregular False
- said: /ˈven.de.re/ véndere (it-IT)
- forms: vendei [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] /ven.ˈde.i/ vendéi; vendetti [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] /ven.ˈdet.ti/ vendétti; vendé [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] /ven.ˈde/ vendé; vendette [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] /ven.ˈdet.te/ vendétte
  1. [A1] dare qualcosa a qualcuno ricevendo in cambio del denaro
     - example: Vogliamo vendere la macchina vecchia prima dell’estate.
     - frames: vendere qcs a qcn; vendere qcs per + prezzo
     - collocations: vendere all’asta; vendere all’ingrosso; vendere al dettaglio; vendere a rate; vendere sottocosto; vendere a buon mercato; vendere bene
     - grammar: auxiliary have; valency Tr, mainly; note also intransitive of a product: questo libro vende molto
     - opposites: comprare
  2. [B2] tradire qualcuno o qualcosa in cambio di denaro o vantaggi
     - example: Per pochi soldi ha venduto i suoi compagni alla polizia.
     - frames: vendere qcn a qcn
     - collocations: vendere l’anima al diavolo; vendere la patria
     - labels: figurative True
     - grammar: auxiliary have; valency Tr
  3. [C1] rinunciare alla propria onestà o alle proprie idee per denaro o vantaggi
     - example: Quel giornalista si è venduto al miglior offerente.
     - frames: vendersi a qcn
     - labels: figurative True, attitude disapproving
     - grammar: valency Refl; reflexive True; auxiliary be

### 6. successione

**Lexeme 1: successione**, NOUN
- grammar: gender Fem
- said: /suk.tʃes.ˈsjo.ne/ successióne (it-IT)
  1. [B2] serie di cose o fatti che vengono uno dopo l'altro
     - example: Il film racconta una successione di eventi sempre più strani.
     - frames: una successione di qcs
     - collocations: in successione; in rapida successione; successione cronologica; successione di eventi
     - grammar: countability Count
  2. [B2] passaggio di una carica o di un titolo da una persona a un'altra
     - example: Dopo la morte del re si aprì una lunga lotta per la successione.
     - frames: la successione a qcn/qcs
     - collocations: successione al trono; linea di successione; guerra di successione
     - grammar: countability Mass, mainly
  3. [C1] passaggio dei beni di una persona morta ai suoi eredi
     - example: Per la casa dei nonni dobbiamo ancora pagare l'imposta di successione.
     - collocations: imposta di successione; tassa di successione; dichiarazione di successione; aprire la successione
     - labels: domain law
     - grammar: countability Count

### 7. circuito

**Lexeme 1: circuito**, NOUN
- grammar: gender Masc; countability Count
- said: /tʃir.ˈku.i.to/ circùito (it-IT), /tʃir.ku.ˈi.to/ circuìto (it-IT, disputed)
  1. [B2] percorso chiuso di conduttori attraverso cui passa la corrente elettrica
     - example: Se il circuito si interrompe, la lampadina resta spenta.
     - collocations: circuito elettrico; circuito integrato; circuito stampato; chiudere il circuito; telecamere a circuito chiuso
  2. [B1] pista chiusa su cui si svolgono gare di velocità
     - example: Durante le prove i piloti hanno girato sul circuito per ore.
     - collocations: circuito automobilistico; circuito cittadino; giro del circuito; uscire di pista sul circuito
  3. [C1] insieme di locali, enti o attività collegati tra loro
     - example: Quel film è uscito soltanto nel circuito delle piccole sale.
     - frames: il circuito di qcs
     - collocations: circuito commerciale; circuito bancario; circuito internazionale; fuori dai circuiti ufficiali

### 8. boh

**Lexeme 1: boh**, INTJ
- grammar: invariable True
- said: /ˈbɔ/ boh (it-IT)
  1. [A2] usato per dire che non si sa o non si conosce la risposta
     - example: Boh, non ho proprio idea di dove abbia lasciato le chiavi.
     - labels: formality informal
  2. [B1] usato per esprimere dubbio, perplessità o indifferenza verso qualcosa
     - example: Boh, per me potete decidere voi dove andare stasera.
     - labels: formality informal

### 9. contento

**Lexeme 1: contento**, ADJ
- grammar: comparable True
- said: /kon.ˈtɛn.to/ contènto (it-IT)
  1. [A1] che prova gioia o piacere per qualcosa che succede
     - example: Sono davvero contento che tu sia venuta alla festa.
     - frames: contento di + inf; contento che + cong; contento per qcn
     - collocations: contento come una Pasqua; tutto contento; felice e contento
     - opposites: triste
  2. [A2] soddisfatto di ciò che ha, che ha fatto o che ha ottenuto
     - example: Il professore non era contento del mio ultimo compito.
     - frames: contento di qcs; contento di qcn
     - collocations: fare contento qualcuno; contento del risultato
     - opposites: scontento

### 10. fortemente

**Lexeme 1: fortemente**, ADV
- said: /for.te.ˈmen.te/ forteménte (it-IT)
  1. [B2] in misura molto grande, in modo intenso e deciso
     - example: Sono fortemente convinto che questa sia la scelta giusta.
     - collocations: fortemente convinto; volere fortemente; credere fortemente; fortemente sconsigliato; dipendere fortemente; fortemente voluto
     - opposites: debolmente
  2. [B2] con molta forza fisica, con energia
     - example: Il vento soffiava fortemente e piegava gli alberi del viale.
     - collocations: stringere fortemente; colpire fortemente
     - opposites: debolmente
- relations: adverb_of forte (ADJ)
