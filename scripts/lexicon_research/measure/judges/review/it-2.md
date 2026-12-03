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

### 11. recente

**Lexeme 1: recente**, ADJ
- grammar: comparable True
- said: /re.ˈtʃɛn.te/ recènte (it-IT)
- spellings: recente (it-IT); ricente (it-IT) [older books only]
  1. [B1] avvenuto, nato o fatto da poco tempo
     - example: Secondo uno studio recente, i giovani leggono sempre meno giornali.
     - collocations: di recente
     - opposites: remoto

### 12. felicità

**Lexeme 1: felicità**, NOUN
- grammar: gender Fem; invariable True
- said: /fe.li.tʃi.ˈta/ felicità (it-IT)
  1. [A2] gioia profonda e serena di chi si sente pienamente soddisfatto
     - example: Per molti la felicità sta nelle piccole cose di ogni giorno.
     - collocations: sprizzare felicità; piangere di felicità; al colmo della felicità; la ricerca della felicità; provare felicità; felicità immensa; augurare felicità
     - grammar: countability Mass
     - opposites: infelicità
  2. [B2] persona o cosa che dà grande gioia a qualcuno
     - example: Quel nipotino appena nato è tutta la sua felicità.
     - grammar: countability Count
- relations: abstract_noun_of felice (ADJ)

### 13. pausa

**Lexeme 1: pausa**, NOUN
- grammar: gender Fem; countability Mass
- said: /ˈpau.za/ pàusa (it-IT)
  1. [A2] breve interruzione di un lavoro o di un'attività, spesso per riposare
     - example: Facciamo una pausa di dieci minuti e poi riprendiamo.
     - frames: pausa da qcs
     - collocations: fare una pausa; prendersi una pausa; pausa pranzo; pausa caffè; senza pausa; in pausa; breve pausa; mettere in pausa
  2. [B1] breve silenzio tra le parole di chi parla o legge
     - example: Dopo una lunga pausa, la nonna riprese il racconto.
     - collocations: lunga pausa; pausa di silenzio
  3. [C1] silenzio di durata stabilita in un brano, e il segno che lo indica
     - example: In questa battuta il violino ha due pause prima di entrare.
     - labels: domain music

### 14. sanità

**Lexeme 1: sanità**, NOUN
- grammar: gender Fem; countability Count; number Sing; invariable True
- said: /sa.ni.ˈta/ sanità (it-IT)
  1. [B1] insieme dei servizi e delle strutture che curano la salute dei cittadini
     - example: Il governo vuole investire più soldi nella sanità pubblica.
     - collocations: sanità pubblica; sanità privata; ministero della sanità; tagli alla sanità; lavorare nella sanità; spesa per la sanità
  2. [B2] buona condizione del corpo o della mente
     - example: Dopo quella decisione, tutti dubitavano della sua sanità mentale.
     - collocations: sanità mentale; sanità di mente; sanità fisica
- relations: abstract_noun_of sano (ADJ), for sense 2 only

### 15. assumere

**Lexeme 1: assumere**, VERB
- grammar: conjugation 2; irregular True; valency Tr; auxiliary be
- said: /as.ˈsu.me.re/ assùmere (it-IT)
- forms: assumo [Mood=Ind, Tense=Pres, Person=1, Number=Sing] assùmo; assumi [Mood=Ind, Tense=Pres, Person=2, Number=Sing] assùmi; assume [Mood=Ind, Tense=Pres, Person=3, Number=Sing] assùme; assumiamo [Mood=Ind, Tense=Pres, Person=1, Number=Plur] assumiàmo; assumono [Mood=Ind, Tense=Pres, Person=3, Number=Plur] assùmono; assunsi [Mood=Ind, Tense=Past, Person=1, Number=Sing] assùnsi; assunse [Mood=Ind, Tense=Past, Person=3, Number=Sing] assùnse; assumerò [Mood=Ind, Tense=Fut, Person=1, Number=Sing] assumerò; assuma [Mood=Sub, Tense=Pres, Person=1, Number=Sing] assùma; assunto [VerbForm=Part, Tense=Past] assùnto
  1. [B1] prendere una persona a lavorare alle proprie dipendenze
     - example: L’azienda assumerà dieci nuovi tecnici entro la fine dell’anno.
     - frames: assumere qcn; assumere qcn come qcs
     - collocations: assumere a tempo indeterminato; assumere personale; essere assunto in prova
     - opposites: licenziare
  2. [B2] prendere su di sé un incarico, un compito o un obbligo
     - example: Mi assumo io la responsabilità di questa scelta.
     - frames: assumere qcs; assumersi qcs
     - collocations: assumersi la responsabilità; assumere un incarico; assumere la direzione; assumere il controllo; assumersi un impegno
     - grammar: note often assumersi qcs, with essere in compound tenses
  3. [B2] acquistare un certo aspetto, carattere, valore o significato
     - example: Col passare dei giorni la vicenda assume contorni sempre più preoccupanti.
     - collocations: assumere un’espressione; assumere un significato; assumere importanza; assumere un atteggiamento; assumere una posizione
  4. [B2] introdurre nel corpo cibo, bevande o medicine
     - example: Prima di assumere questo farmaco è meglio consultare il medico.
     - collocations: assumere farmaci; assumere calorie; assumere sostanze stupefacenti; assumere liquidi
  5. [C1] considerare vero come base di partenza di un ragionamento
     - example: Assumiamo che il prezzo resti invariato per tutto l’anno.
     - frames: assumere che + cong; assumere qcs come qcs
     - labels: formality formal

### 16. relativamente

**Lexeme 1: relativamente**, ADV
- said: /re.la.ti.va.men.ˈte/ relativamentè (it-IT)
  1. [B1] fino a un certo punto, se si fa un confronto con altre cose
     - example: Per fortuna l’esame di ieri era relativamente facile.
     - collocations: relativamente facile; relativamente semplice; relativamente recente; relativamente poco
  2. [B2] per quanto riguarda una certa cosa o persona
     - example: Relativamente alla sua richiesta, le risponderemo entro una settimana.
     - frames: relativamente a qcs/qcn
     - labels: formality formal
- relations: adverb_of relativo (ADJ)

### 17. comprendere

**Lexeme 1: comprendere**, VERB
- grammar: conjugation 2; irregular True; valency Tr; auxiliary be
- said: /kom.ˈprɛn.de.re/ comprèndere (it-IT)
- forms: comprendo [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /kom.ˈprɛn.do/ comprèndo; comprendi [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /kom.ˈprɛn.di/ comprèndi; comprende [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /kom.ˈprɛn.de/ comprènde; comprendiamo [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /kom.pren.ˈdja.mo/ comprendiàmo; comprendono [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /kom.ˈprɛn.do.no/ comprèndono; compresi [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] /kom.ˈpre.si/ comprési; comprese [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] /kom.ˈpre.se/ comprése; comprenderò [Mood=Ind, Tense=Fut, Person=1, Number=Sing, VerbForm=Fin] /kom.pren.de.ˈrɔ/ comprenderò; comprenda [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /kom.ˈprɛn.da/ comprènda; compreso [VerbForm=Part, Tense=Past, Number=Sing, Gender=Masc] /kom.ˈpre.so/ compréso
  1. [B1] afferrare con la mente il senso o la natura di qualcosa
     - example: Non riesco a comprendere il senso di questa frase.
     - frames: comprendere qcs; comprendere che + ind
     - collocations: comprendere a fondo; comprendere appieno; far comprendere; comprendere il significato
  2. [B1] avere al proprio interno come parte di un insieme
     - example: Il prezzo del biglietto comprende anche la colazione in albergo.
     - frames: comprendere qcs
     - opposites: escludere
  3. [B2] capire le ragioni o i sentimenti di qualcuno e giustificarlo
     - example: Comprendo la tua rabbia, ma non posso darti ragione.
     - frames: comprendere qcn; comprendere qcs
     - collocations: comprendere il dolore

### 18. rock

**Lexeme 1: rock**, NOUN
- grammar: gender Masc; countability Count; invariable True
- said: /ˈrɔk/ rock (it-IT)
  1. [A2] genere di musica popolare dal ritmo forte, suonato soprattutto con chitarre elettriche
     - example: Da ragazzo ascoltavo soprattutto rock e un po' di jazz.
     - collocations: ascoltare il rock; suonare rock; rock italiano; hard rock
**Lexeme 2: rock**, ADJ
- grammar: invariable True
- said: /ˈrɔk/ rock (it-IT)
  1. [A2] appartenente al genere di musica dal ritmo forte con chitarre elettriche
     - example: Stasera in piazza suona un gruppo rock molto famoso.
     - collocations: musica rock; gruppo rock; concerto rock; cantante rock; band rock
     - grammar: comparable False
  2. [C1] energico, fuori dagli schemi e senza paura di stupire
     - example: Tua nonna va in moto a ottant'anni, è proprio rock!
     - collocations: essere molto rock
     - labels: formality informal, figurative True
     - grammar: comparable True; position Pred, mainly
- relations: derived_from rock (NOUN)

### 19. televisione

**Lexeme 1: televisione**, NOUN
- grammar: gender Fem; countability Both
- said: /tɛ.le.vi.ˈzjo.ne/ televisióne (it-IT)
  1. [A1] sistema che trasmette a distanza immagini e suoni, e i programmi così diffusi
     - example: La sera preferisco leggere un libro invece di guardare la televisione.
     - collocations: guardare la televisione; in televisione; alla televisione; andare in televisione; televisione digitale; televisione via cavo
     - grammar: countability Mass
  2. [A1] apparecchio che riceve e mostra immagini e suoni trasmessi a distanza
     - example: Spegni la televisione, è ora di andare a dormire!
     - collocations: accendere la televisione; spegnere la televisione; alzare il volume della televisione
     - grammar: countability Count; note in this sense also called televisore
  3. [B1] azienda o ente che produce e trasmette programmi per il pubblico
     - example: Dopo l'università ha trovato lavoro in una televisione locale.
     - collocations: televisione pubblica; televisione privata; lavorare in televisione
     - grammar: countability Count

### 20. comandante

**Lexeme 1: comandante**, NOUN
- grammar: gender Com; countability Count
- said: /ko.man.ˈdan.te/ comandànte (it-IT)
  1. [B1] ufficiale che guida e dirige un reparto militare o un corpo armato
     - example: Il comandante ha ordinato ai soldati di restare nell'accampamento.
     - frames: comandante di qcs
     - collocations: comandante di bordo; comandante della nave
  2. [B1] persona che dirige una nave o un aereo e ne ha la responsabilità
     - example: Tra venti minuti, ci ha detto il comandante, atterreremo a destinazione.
     - frames: comandante di qcs
     - collocations: comandante in capo; comandante supremo; comandante dei vigili; comandante dei carabinieri; comandante della guarnigione
- relations: agent_noun_of comandare (VERB)
