# Portuguese: two entries for each word (11 words)

Each word below has two entries of a learner's dictionary of Portuguese, A and B, written by two different writers
under the same rules. You are not told which writer wrote which, and the sides change from word to word. Some of
these words are hard on purpose: two words under one spelling, forms that are not words of their own, senses of
one country only, rude words.

For each word say which entry serves a learner better, and name the faults of each. A writer may have refused a
word as no dictionary word of its own ("refused: inflected form of ..."); that is right for an inflected form, an
abbreviation or a name, and wrong for a word a dictionary of Portuguese lists.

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
  sense, or an example is not natural Portuguese.
- **collocation**: a collocation that is not said that way in Portuguese; or one that does not belong
  among the ten a learner is shown for the sense, because anyone would build it from the meanings
  or because it is rare; or a list that lacks the commonest partner of the sense while it has
  rarer ones. Quote the collocation in "what". A frame with the wrong preposition or case is a
  fact, not this.

These are this dictionary's own definitions, not faults:

- valency Refl stands for every use with a reflexive pronoun, whatever a grammar of Portuguese calls it
  (reflexive, reciprocal, pronominal); Tr means the verb takes a direct object, so a verb whose
  object needs a preposition or the dative is Intr.
- a grammar value (countability, valency, position, number) says how the word is ordinarily used, as
  a learner's dictionary of Portuguese prints it: "Mass" is "uncountable" in that sense, although kinds
  of the thing can be counted. Followed by "mainly", the other use is common too. Report a value
  only when a learner's dictionary would not print it for this word or sense.
- position Attr means the adjective is used joined to a noun and not after a verb such as "be",
  wherever Portuguese puts it (before the noun in English, mostly after it in French); Pred means only
  after such a verb. Neither says on which side of the noun the adjective stands.
- a lexeme is one word with one way of saying and inflecting it. Two homonyms that are said and
  inflected alike are senses of one lexeme here, although dictionaries of Portuguese number them apart.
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

### 1. sede

#### Entry A

**Lexeme 1: sede**, NOUN
- grammar: gender Fem; countability Mass
- said: /ˈse.dʒi/ (pt-BR), /ˈse.dɨ/ (pt-PT)
- spellings: sede (pt-BR, pt-PT); sêde (pt-BR, pt-PT) [older books only]
  1. [A1] vontade ou necessidade física de beber água ou outro líquido
     - example: Depois da corrida, bebi dois copos de água para matar a sede.
     - collocations: ter sede; matar a sede; morrer de sede; estar com sede; ficar com sede; passar sede; dar sede
  2. [B2] desejo muito forte de obter ou alcançar alguma coisa
     - example: Muitos jovens mostram uma grande sede de conhecimento e aventura.
     - frames: sede de algo; sede de + inf
     - collocations: sede de poder; sede de justiça; sede de conhecimento; sede de vingança
     - labels: figurative True
**Lexeme 2: sede**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈsɛ.dʒi/ (pt-BR), /ˈsɛ.dɨ/ (pt-PT)
  1. [B1] local ou edifício principal onde funciona uma empresa ou instituição
     - example: A empresa vai inaugurar a sua nova sede no próximo mês.
     - frames: sede de algo
     - collocations: ter sede; sede social; sede própria; sede administrativa; sede do governo; mudar de sede
  2. [B2] cidade, país ou espaço escolhido para receber um evento ou competição
     - example: Nossa cidade foi escolhida como sede do festival internacional de cinema.
     - frames: sede de algo
     - collocations: ser sede; servir de sede; escolher a sede

#### Entry B

**Lexeme 1: sede**, NOUN
- grammar: gender Fem; countability Mass
- said: /ˈse.dʒi/ (pt-BR), /ˈse.dɨ/ (pt-PT)
  1. [A1] necessidade ou vontade de beber água ou outro líquido
     - example: Depois da corrida, fiquei com tanta sede que bebi dois copos.
     - collocations: ter sede; estar com sede; matar a sede; morrer de sede; sentir sede; dar sede
  2. [B2] desejo forte e impaciente de ter ou conseguir alguma coisa
     - example: A sede de poder acabou por destruir a carreira do ministro.
     - frames: sede de algo
     - collocations: sede de poder; sede de vingança; sede de justiça; sede de conhecimento
     - labels: figurative True
**Lexeme 2: sede**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈsɛ.dʒi/ (pt-BR), /ˈse.dʒi/ (pt-BR), /ˈsɛ.dɨ/ (pt-PT)
  1. [B1] lugar onde funciona a direção principal de uma organização ou governo
     - example: A sede da empresa fica no centro da cidade.
     - frames: sede de algo; ter sede em + lugar
     - collocations: sede social; sede do governo; sede central; mudar de sede
  2. [B2] lugar escolhido para receber um evento, uma competição ou uma reunião
     - example: Esta cidade foi escolhida como sede dos próximos jogos.
     - frames: sede de algo
     - collocations: cidade-sede; país-sede; ser sede

### 2. colher

#### Entry A

**Lexeme 1: colher**, NOUN
- grammar: gender Fem; countability Count
- said: /ko.ˈʎɛɾ/ (pt-BR), /ku.ˈʎɛɾ/ (pt-PT), /ku.ˈʎɛɾ/ (pt-BR, casual)
  1. [A1] utensílio com cabo e uma parte côncava, usado para comer ou mexer
     - example: Podes trazer uma colher para eu provar a sopa?
     - collocations: colher de sopa; colher de chá; colher de sobremesa; colher de café; colher de pau
  2. [C1] ferramenta plana e triangular com cabo, usada para espalhar argamassa
     - example: O pedreiro alisava o cimento com a colher.
     - collocations: colher de pedreiro; colher de trolha
- relations: confusable colher (VERB): same spelling, but the noun has an open stressed é (/ɛ/) and the verb a close ê (/e/)
**Lexeme 2: colher**, VERB
- grammar: conjugation 2; valency Tr; irregular False; note stressed o alternates between /o/ in colho and /ɔ/ in colhe
- said: /ko.ˈʎeɾ/ (pt-BR), /ku.ˈʎeɾ/ (pt-PT)
- forms: colho [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈko.ʎu/ /ˈko.ʎu/; colhes [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈkɔ.ʎis/ /ˈkɔ.ʎɨʃ/; colhe [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈkɔ.ʎi/ /ˈkɔ.ʎɨ/; colhemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /ko.ˈʎe.mus/ /ku.ˈʎe.muʃ/; colhem [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈkɔ.ʎẽj/ /ˈkɔ.ʎɐ̃j/; colhi [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] /ko.ˈʎi/ /ku.ˈʎi/; colheu [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] /ko.ˈʎew/ /ku.ˈʎew/; colha [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈko.ʎɐ/ /ˈko.ʎɐ/; colhido [VerbForm=Part, Tense=Past] /ko.ˈʎi.du/ /ku.ˈʎi.du/
  1. [B1] tirar frutos, flores ou outros produtos da planta ou da terra
     - example: Todos os verões colhemos uvas na quinta dos meus avós.
     - frames: colher algo
     - collocations: colher frutos; colher flores; colher uvas; colher a safra
  2. [B2] juntar ou obter informações, provas ou opiniões de várias fontes
     - example: A polícia ainda está a colher depoimentos das testemunhas.
     - frames: colher algo
     - collocations: colher dados; colher informações; colher depoimentos; colher assinaturas; colher amostras
  3. [B2] obter como resultado do que se fez antes
     - example: Depois de anos de esforço, ela começa a colher os frutos.
     - frames: colher algo
     - collocations: colher os frutos; colher o que se plantou; colher resultados
     - labels: figurative True
  4. [B2] bater com força numa pessoa ou num animal, falando de um veículo
     - example: Um carro colheu o ciclista na estrada nacional.
     - frames: colher alguém
     - regions: pt-PT mainly
     - grammar: note often in the passive: ser colhido por um carro

#### Entry B

**Lexeme 1: colher**, NOUN
- grammar: gender Fem; countability Count
- said: /ko.ˈʎɛɾ/ (pt-BR), /ku.ˈʎɛɾ/ (pt-PT)
  1. [A1] utensílio com cabo e ponta funda usado para comer, mexer ou servir
     - example: Use uma colher limpa para mexer o molho na panela.
     - collocations: colher de sopa; colher de chá; colher de sobremesa; colher de pau; colher de café
- relations: confusable colher (VERB): spelled the same as the verb colher, which is pronounced with a close /e/
**Lexeme 2: colher**, VERB
- grammar: conjugation 2; valency Tr; irregular False; note stressed o alternates between /o/ in colho and /ɔ/ in colhe
- said: /ko.ˈʎeɾ/ (pt-BR), /ku.ˈʎeɾ/ (pt-PT), /ko.ˈʎe/ (pt-BR, casual)
- forms: colho [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈko.ʎu/ /ˈko.ʎu/; colhes [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈkɔ.ʎis/ /ˈkɔ.ʎɨʃ/; colhe [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈkɔ.ʎi/ /ˈkɔ.ʎɨ/; colhemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /ko.ˈʎe.mus/ /ku.ˈʎe.muʃ/; colhem [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈkɔ.ʎẽj/ /ˈkɔ.ʎɐ̃j/; colhi [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] /ko.ˈʎi/ /ku.ˈʎi/; colheu [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] /ko.ˈʎew/ /ku.ˈʎew/; colha [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈko.ʎɐ/ /ˈko.ʎɐ/; colhido [VerbForm=Part, Tense=Past] /ko.ˈʎi.du/ /ku.ˈʎi.du/
  1. [B1] apanhar frutos, flores ou produtos agrícolas da terra ou das plantas
     - example: No outono, costumamos colher uvas frescas logo de manhã cedo.
     - frames: colher algo
     - collocations: colher frutas; colher flores; colher a safra; colher legumes
  2. [B2] receber ou obter como resultado ou consequência de algo
     - example: Depois de anos de estudo, ela finalmente colheu bons resultados.
     - frames: colher algo
     - collocations: colher os frutos; colher resultados; colher benefícios; colher vantagens; colher elogios
     - labels: figurative True
  3. [B2] obter ou reunir dados, informações, declarações ou amostras
     - example: Os investigadores precisam colher mais dados antes de publicar o relatório.
     - frames: colher algo
     - collocations: colher dados; colher informações; colher amostras; colher depoimentos; colher assinaturas; colher sangue
- relations: confusable colher (NOUN): spelled the same as the noun colher (spoon), which is pronounced with an open /ɛ/

### 3. avô

#### Entry A

**Lexeme 1: avô**, NOUN
- grammar: gender Masc; countability Count; note plural avôs for grandfathers; avós for grandparents together
- said: /a.ˈvo/ (pt-BR), /ɐ.ˈvo/ (pt-PT)
- forms: avôs [Number=Plur] /a.ˈvos/ /ɐ.ˈvoʃ/ (grandfathers only); avós [Number=Plur] /a.ˈvɔs/ /ɐ.ˈvɔʃ/ (grandfather and grandmother together, or ancestors)
  1. [A1] pai do pai ou da mãe de uma pessoa
     - example: O meu avô conta histórias da guerra sempre que o visitamos.
     - collocations: avô materno; avô paterno
  2. [C1] pessoas de quem uma família descende e que viveram há muito tempo
     - example: Estas tradições vêm dos nossos avós de há muitos séculos.
     - labels: style literary
     - grammar: number Plur
- relations: confusable avó (NOUN): avó (grandmother) differs only by the accent: closed ô /o/ in avô, open ó /ɔ/ in avó

#### Entry B

**Lexeme 1: avô**, NOUN
- grammar: gender Masc; countability Count; note plural is avôs for grandfathers and avós for grandparents or ancestors
- said: /a.ˈvo/ (pt-BR), /ɐ.ˈvo/ (pt-PT)
- forms: avôs [Number=Plur] /a.ˈvos/ /ɐ.ˈvoʃ/ (two or more grandfathers); avós [Number=Plur] /a.ˈvɔs/ /ɐ.ˈvɔʃ/
  1. [A1] pai do pai ou da mãe de uma pessoa
     - example: Todos os domingos almoço na casa do meu avô.
     - collocations: avô paterno; avô materno
  2. [A1] os pais do pai ou da mãe de uma pessoa
     - example: Eles costumam visitar os avós durante as férias escolares.
     - collocations: avós paternos; avós maternos
     - grammar: number Plur
  3. [B2] pessoa de gerações antigas da mesma família ou do mesmo povo
     - example: Esta canção tradicional já era cantada pelos nossos avós há muito tempo.
     - grammar: number Plur, mainly
- relations: confusable avó (NOUN): avô (circumflex, closed /o/) is grandfather, while avó (acute, open /ɔ/) is grandmother

### 4. cidadão

#### Entry A

**Lexeme 1: cidadão**, NOUN
- grammar: gender Masc; countability Count; note feminine cidadã, plural cidadãos
- said: /si.da.ˈdɐ̃w/ (pt-BR), /si.dɐ.ˈdɐ̃w/ (pt-PT)
- forms: cidadãos [Number=Plur, Gender=Masc] /si.da.ˈdɐ̃ws/ /si.dɐ.ˈdɐ̃wʃ/; cidadã [Number=Sing, Gender=Fem] /si.da.ˈdɐ̃/ /si.dɐ.ˈdɐ̃/; cidadãs [Number=Plur, Gender=Fem] /si.da.ˈdɐ̃s/ /si.dɐ.ˈdɐ̃ʃ/
  1. [B1] pessoa que pertence a um país e nele tem direitos e deveres
     - example: Todo cidadão tem o direito de votar nas eleições.
     - collocations: cidadão comum; direitos do cidadão; cidadão de bem; cidadão do mundo; cidadão exemplar; cidadão estrangeiro
  2. [B2] pessoa que mora numa cidade
     - example: Os cidadãos da capital reclamam do trânsito todos os dias.
  3. [B2] homem qualquer, cujo nome não se sabe ou não se diz
     - example: Um cidadão parou o carro e me perguntou o caminho.
     - labels: formality informal
     - regions: pt-BR mainly
- relations: derived_from cidade (NOUN)
**Lexeme 2: cidadão**, ADJ
- grammar: comparable False; position Attr, mainly
- said: /si.da.ˈdɐ̃w/ (pt-BR), /si.dɐ.ˈdɐ̃w/ (pt-PT)
- forms: cidadã [Number=Sing, Gender=Fem] /si.da.ˈdɐ̃/ /si.dɐ.ˈdɐ̃/; cidadãos [Number=Plur, Gender=Masc] /si.da.ˈdɐ̃ws/ /si.dɐ.ˈdɐ̃wʃ/; cidadãs [Number=Plur, Gender=Fem] /si.da.ˈdɐ̃s/ /si.dɐ.ˈdɐ̃ʃ/
  1. [C1] que envolve a participação ativa das pessoas na vida da sociedade
     - example: O projeto promove a participação cidadã nas decisões do bairro.
     - collocations: participação cidadã; consciência cidadã; jornalismo cidadão
- relations: derived_from cidade (NOUN)

#### Entry B

**Lexeme 1: cidadão**, NOUN
- grammar: gender Masc; countability Count
- said: /si.da.ˈdɐ̃w/ (pt-BR), /si.dɐ.ˈdɐ̃w/ (pt-PT)
- forms: cidadãos [Number=Plur] /si.da.ˈdɐ̃ws/ /si.dɐ.ˈdɐ̃wʃ/
  1. [B1] pessoa que tem direitos e deveres legais como membro de um país
     - example: Todos os cidadãos têm o direito de votar nas eleições.
     - collocations: cidadão comum; cidadão estrangeiro; cidadão honorário; cidadão do mundo; direitos do cidadão; deveres do cidadão
  2. [B2] pessoa qualquer, geralmente desconhecida, de quem se fala de modo vago
     - example: Quem é aquele cidadão sentado no banco da praça?
     - labels: formality informal
- relations: derived_from cidade (NOUN)
**Lexeme 2: cidadão**, ADJ
- said: /si.da.ˈdɐ̃w/ (pt-BR), /si.dɐ.ˈdɐ̃w/ (pt-PT)
- forms: cidadã [Gender=Fem, Number=Sing] /si.da.ˈdɐ̃/ /si.dɐ.ˈdɐ̃/; cidadãos [Gender=Masc, Number=Plur] /si.da.ˈdɐ̃ws/ /si.dɐ.ˈdɐ̃wʃ/; cidadãs [Gender=Fem, Number=Plur] /si.da.ˈdɐ̃s/ /si.dɐ.ˈdɐ̃ʃ/
  1. [B2] próprio de quem participa de modo responsável e ativo na sociedade
     - example: Esta escola promove projetos de educação cidadã entre os jovens.
     - collocations: participação cidadã; consciência cidadã; educação cidadã; ciência cidadã; atitude cidadã; jornalismo cidadão
- relations: adjective_of cidadão (NOUN)

### 5. óculos

#### Entry A

**Lexeme 1: óculos**, NOUN
- grammar: gender Masc; number Plur; countability Count; note plural in form even for a single pair
- said: /ˈɔ.ku.lus/ (pt-BR), /ˈɔ.ku.luʃ/ (pt-PT)
  1. [A1] objeto com duas lentes usado para ver melhor ou proteger os olhos
     - example: Sem os meus óculos não consigo ler as letras pequenas deste livro.
     - collocations: usar óculos; tirar os óculos; pôr os óculos; óculos de sol; óculos escuros; óculos de grau; óculos de leitura; par de óculos

#### Entry B

**Lexeme 1: óculos**, NOUN
- grammar: gender Masc; number Plur; countability Count; note plural agreement even for one pair (os meus óculos); 'o óculos' is heard in Brazil but is nonstandard
- said: /ˈɔ.ku.lus/ (pt-BR), /ˈɔ.ku.luʃ/ (pt-PT)
  1. [A2] par de lentes presas numa armação, usado diante dos olhos para ver melhor ou protegê-los
     - example: Esqueci os meus óculos em casa e não consigo ler nada.
     - collocations: usar óculos; pôr os óculos; tirar os óculos; óculos de sol; óculos escuros; óculos de grau; óculos graduados; óculos de leitura; óculos de proteção; armação dos óculos

### 6. haver

#### Entry A

**Lexeme 1: haver**, VERB
- grammar: conjugation 2; irregular True
- said: /a.ˈveɾ/ (pt-BR), /ɐ.ˈveɾ/ (pt-PT), /a.ˈve/ (pt-BR, casual)
- forms: hei [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈej/ /ˈɐj/; hás [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈas/ /ˈaʃ/; há [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈa/ /ˈa/; havemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /a.ˈve.mus/ /ɐ.ˈve.muʃ/; hão [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈɐ̃w/ /ˈɐ̃w/; houve [Mood=Ind, Tense=Past, Person=1,3, Number=Sing, VerbForm=Fin] /ˈo.vi/ /ˈo.vɨ/; haja [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈa.ʒɐ/ /ˈa.ʒɐ/; havido [VerbForm=Part, Tense=Past] /a.ˈvi.du/ /ɐ.ˈvi.du/
  1. [A1] existir, estar presente ou acontecer em determinado lugar ou momento
     - example: Ainda há muito trabalho por fazer antes do fim do dia.
     - frames: haver algo/alguém
     - collocations: haver dúvida; haver problema; haver necessidade; haver possibilidade; haver risco; haver motivo; haver tempo
     - grammar: valency Impers; note used only in the third person singular
  2. [A2] indicar o tempo decorrido desde um acontecimento passado até outro momento
     - example: Moro nesta cidade há quase dez anos e gosto muito dela.
     - frames: haver + tempo
     - grammar: valency Impers; note used only in the third person singular
  3. [C1] comportar-se de certa maneira ou acertar contas com outra pessoa
     - example: Os jogadores souberam haver-se muito bem sob forte pressão.
     - frames: haver-se com alguém/algo
     - labels: formality formal
     - grammar: valency Refl; reflexive True
- relations: confusable a (ADP), for sense 2 only: the form 'há' for elapsed time sounds like the preposition 'a', used for future time or distance
**Lexeme 2: haver**, AUX
- grammar: conjugation 2; irregular True
- said: /a.ˈveɾ/ (pt-BR), /ɐ.ˈveɾ/ (pt-PT), /a.ˈve/ (pt-BR, casual)
- forms: hei [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈej/ /ˈɐj/; hás [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈas/ /ˈaʃ/; há [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈa/ /ˈa/; havemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /a.ˈve.mus/ /ɐ.ˈve.muʃ/; hão [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈɐ̃w/ /ˈɐ̃w/; houve [Mood=Ind, Tense=Past, Person=1,3, Number=Sing, VerbForm=Fin] /ˈo.vi/ /ˈo.vɨ/; haja [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈa.ʒɐ/ /ˈa.ʒɐ/; havido [VerbForm=Part, Tense=Past] /a.ˈvi.du/ /ɐ.ˈvi.du/
  1. [B2] empregar-se antes do particípio passado para formar tempos verbais compostos
     - example: Quando cheguei à festa, todos os convidados já haviam saído.
     - frames: haver + particípio
     - labels: formality formal
  2. [B2] indicar intenção, obrigação ou certeza quanto a uma ação futura
     - example: Não desanime, pois tudo há de correr bem no final.
     - frames: haver de + inf
     - grammar: note used with the preposition de followed by an infinitive
**Lexeme 3: haver**, NOUN
- grammar: gender Masc; countability Count; number Plur, mainly
- said: /a.ˈveɾ/ (pt-BR), /ɐ.ˈveɾ/ (pt-PT)
  1. [C1] conjunto de bens, dinheiro ou propriedades que uma pessoa possui
     - example: A família perdeu quase todos os seus haveres durante a tempestade.
     - labels: formality formal
- relations: derived_from haver (VERB)

#### Entry B

**Lexeme 1: haver**, VERB
- grammar: conjugation 2; irregular True; note meaning 'exist', 'happen' or time ago, used only in the 3rd person singular: há, houve, havia
- said: /a.ˈveɾ/ (pt-BR), /ɐ.ˈveɾ/ (pt-PT), /a.ˈve/ (pt-BR, casual)
- forms: hei [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈej/ /ˈɐj/; hás [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈas/ /ˈaʃ/; há [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈa/ /ˈa/; havemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /a.ˈve.mus/ /ɐ.ˈve.muʃ/; hão [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈɐ̃w/ /ˈɐ̃w/; houve [Mood=Ind, Tense=Past, Person=1,3, Number=Sing, VerbForm=Fin] /ˈow.vi/ /ˈo.vɨ/; haja [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈa.ʒɐ/ /ˈa.ʒɐ/; havido [VerbForm=Part, Tense=Past] /a.ˈvi.du/ /ɐ.ˈvi.du/
  1. [A1] existir ou estar presente em algum lugar ou momento
     - example: Perto da minha casa há muitas lojas e dois mercados.
     - frames: haver algo; haver alguém
     - collocations: não há problema; não há dúvida; há de tudo; há quem diga; não há nada
     - grammar: valency Impers; note the verb stays singular: há livros, houve festas
  2. [A2] acontecer ou realizar-se
     - example: Ontem houve um acidente grave na estrada principal.
     - frames: haver algo
     - collocations: haver um acidente; haver uma reunião; haver um problema
     - grammar: valency Impers; note the verb stays singular: houve muitas greves
  3. [A2] usado para dizer quanto tempo passou desde um acontecimento
     - example: Moro nesta cidade há cinco anos e gosto muito.
     - frames: há + tempo
     - collocations: há muito tempo; há pouco; há anos; há dias
     - grammar: valency Impers
  4. [B2] usado com de para exprimir intenção firme, certeza ou futuro
     - example: Um dia hei de conhecer todos os países da Europa.
     - frames: haver de + inf
  5. [B2] usado com o particípio para formar os tempos compostos
     - example: Quando cheguei, ela já havia saído de casa.
     - frames: haver + particípio
     - labels: formality formal
  6. [C1] enfrentar alguém ou ter de lhe prestar contas
     - example: Se mexeres nas minhas coisas, vais ter de te haver comigo!
     - frames: haver-se com alguém
     - grammar: valency Refl; note the pronoun does not mean 'oneself'; it is part of the verb
**Lexeme 2: haver**, NOUN
- grammar: gender Masc; countability Count
- said: /a.ˈveɾ/ (pt-BR), /ɐ.ˈveɾ/ (pt-PT)
  1. [C1] bens e riquezas que uma pessoa possui
     - example: Antes de morrer, deixou todos os seus haveres aos sobrinhos.
     - labels: formality formal
     - grammar: number Plur
  2. [C2] parte de uma conta onde se registam os valores recebidos
     - example: O contabilista confere o deve e o haver todos os meses.
     - collocations: o deve e o haver
     - labels: domain finance
- relations: derived_from haver (VERB)

### 7. meio

#### Entry A

**Lexeme 1: meio**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [A1] ponto ou parte que fica à mesma distância das extremidades
     - example: Deixaram a mesa grande bem no meio da sala.
     - frames: no meio de algo; a meio de algo
     - collocations: no meio; pelo meio; a meio; meio da noite; meio do caminho; meio da rua
     - grammar: note 'a meio de' is mostly used in Portugal
  2. [B1] aquilo que se usa para conseguir ou fazer alguma coisa
     - example: A bicicleta é o meio de transporte mais barato da cidade.
     - frames: por meio de algo; meio de + inf; meio para algo
     - collocations: meio de transporte; meios de comunicação; meio de pagamento; por todos os meios; por meio de
  3. [B1] ambiente físico ou social em que alguém vive ou trabalha
     - example: Ela cresceu no meio rural e só depois foi estudar fora.
     - collocations: meio ambiente; meio rural; meio urbano; meio artístico; meio académico; meio social
  4. [B2] recursos, sobretudo dinheiro, de que alguém dispõe
     - example: A família não tinha meios para pagar a universidade.
     - frames: meios para + inf; meios para algo
     - collocations: falta de meios; meios financeiros; ter meios
     - grammar: number Plur
**Lexeme 2: meio**, ADJ
- grammar: position Attr; comparable False; note feminine meia, plurals meios and meias
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [A1] que corresponde a uma de duas partes iguais de um todo
     - example: Compra meio quilo de tomates e uma dúzia de ovos.
     - collocations: meia hora; meio quilo; meio litro; meia dúzia; e meia
- relations: confusable metade (NOUN): meio stands before a noun (meio bolo), while 'half of' is metade de (metade do bolo)
**Lexeme 3: meio**, ADV
- grammar: invariable True; note stays meio before a feminine adjective in standard use (meio cansada)
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [A2] um pouco, em parte, não completamente
     - example: Hoje estou meio cansada, por isso vou deitar-me cedo.
     - frames: meio + adj
     - collocations: meio cansado; meio estranho; meio triste; meio aberto

#### Entry B

**Lexeme 1: meio**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [A1] parte central de um espaço, objeto ou período de tempo
     - example: Parei no meio do caminho para descansar um pouco.
     - frames: no meio de algo
     - collocations: cortar ao meio; dobrar ao meio; partir ao meio; meio do caminho; meio da noite
  2. [B1] recurso, método ou instrumento usado para alcançar um objetivo
     - example: Precisamos encontrar um meio de resolver esse problema hoje.
     - frames: meio de + inf; meio para + inf; por meio de algo
     - collocations: meio de transporte; meio de comunicação; meio de pagamento; meio de vida; encontrar um meio
  3. [B1] ambiente natural, social ou profissional em que alguém vive ou atua
     - example: Ela ganhou respeito rapidamente no meio artístico da cidade.
     - collocations: meio ambiente; meio social; meio artístico; meio profissional; meio rural; meio urbano
  4. [B2] recursos financeiros ou materiais de que uma pessoa dispõe
     - example: Sem meios para pagar o curso, ela pediu uma bolsa.
     - frames: meios para + inf; meios de + inf
     - collocations: ter meios; meios financeiros; meios de subsistência; falta de meios
     - grammar: number Plur
**Lexeme 2: meio**, ADJ
- grammar: comparable False; position Attr, mainly
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [A1] que equivale à metade de uma quantidade, medida ou período
     - example: A reunião vai começar daqui a meia hora na sala principal.
     - collocations: meia hora; meio quilo; meio litro; meio copo; meia garrafa; meia dúzia
     - opposites: inteiro
  2. [B2] que é incompleto ou parcial, sem se realizar por inteiro
     - example: Não quero ouvir meias verdades sobre o que aconteceu ontem.
     - collocations: meia verdade; meia palavra; meia volta; meio sorriso; a meio caminho
     - opposites: completo
**Lexeme 3: meio**, ADV
- grammar: invariable True; note does not inflect for gender or number
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [A2] até certo ponto, de maneira parcial ou um pouco
     - example: A porta ficou meio aberta durante toda a tarde.
     - frames: meio + adj

### 8. rapariga

#### Entry A

**Lexeme 1: rapariga**, NOUN
- grammar: gender Fem; countability Count
- said: /ʁa.pa.ˈɾi.ɡɐ/ (pt-BR), /ʁɐ.pɐ.ˈɾi.ɡɐ/ (pt-PT)
  1. [A2] pessoa jovem do sexo feminino, já não criança mas ainda não adulta
     - example: Aquela rapariga de cabelo curto é a minha prima.
     - collocations: rapariga nova
     - regions: pt-PT only, pt-002 only
  2. [C1] mulher que recebe dinheiro para ter relações sexuais
     - example: Chamar uma mulher de rapariga é um insulto grave aqui.
     - labels: attitude derogatory, vulgar
     - regions: pt-BR only
- relations: feminine_of rapaz (NOUN), for sense 1 only; confusable menina (NOUN): the ordinary word for a girl in Portugal is an insult in Brazil, where 'menina' or 'moça' is used instead

#### Entry B

**Lexeme 1: rapariga**, NOUN
- grammar: gender Fem; countability Count
- said: /ʁa.pa.ˈɾi.ɡɐ/ (pt-BR), /ʁɐ.pɐ.ˈɾi.ɡɐ/ (pt-PT)
  1. [A1] pessoa do sexo feminino que ainda é criança ou jovem
     - example: Aquela rapariga sentada perto da janela lê um livro antigo.
     - regions: pt-PT mainly, pt-002 mainly
  2. [B2] mulher que trabalha na prostituição ou é amante de alguém
     - example: Ele perdeu o controle e a chamou de rapariga durante a discussão.
     - labels: formality informal, attitude derogatory, offensive
     - regions: pt-BR only
- relations: feminine_of rapaz (NOUN), for sense 1 only

### 9. ônibus

#### Entry A

**Lexeme 1: ônibus**, NOUN
- grammar: gender Masc; countability Count; invariable True
- said: /ˈõ.ni.bus/ (pt-BR, ônibus), /ˈɔ.ni.buʃ/ (pt-PT, ónibus)
- spellings: ônibus (pt-BR); ónibus (pt-PT)
  1. [A1] veículo motorizado grande que transporta muitos passageiros por ruas e estradas
     - example: Peguei o ônibus cedo para não chegar atrasado ao trabalho.
     - collocations: de ônibus; pegar o ônibus; perder o ônibus; ponto de ônibus; passagem de ônibus; linha de ônibus; ônibus escolar
     - regions: pt-BR mainly

#### Entry B

**Lexeme 1: ônibus**, NOUN
- grammar: gender Masc; countability Count; invariable True; note plural is the same: os ônibus
- said: /ˈo.ni.bus/ (pt-BR), /ˈɔ.ni.buʃ/ (pt-PT)
- spellings: ônibus (pt-BR); ónibus (pt-PT)
  1. [A1] veículo grande que leva muitos passageiros por ruas e estradas
     - example: Pego o ônibus das sete para chegar cedo ao trabalho.
     - collocations: pegar o ônibus; ponto de ônibus; andar de ônibus; ir de ônibus; perder o ônibus; linha de ônibus; motorista de ônibus; passagem de ônibus; ônibus lotado
     - regions: pt-BR mainly

### 10. fato

#### Entry A

**Lexeme 1: fato**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfa.tu/ (pt-BR, fato), /ˈfak.tu/ (pt-PT, facto)
- spellings: fato (pt-BR); facto (pt-PT)
  1. [A2] coisa que realmente aconteceu ou que se sabe ser verdadeira
     - example: Os fatos mostram que a situação melhorou bastante este ano.
     - frames: o fato de + inf; o fato de que + ind; o fato de que + subj
     - collocations: de fato; o fato é que; pelo fato de; fato consumado; fato histórico; apresentar os fatos; ater-se aos fatos; na verdade e de fato
**Lexeme 2: fato**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfa.tu/ (pt-PT), /ˈfa.tu/ (pt-BR)
  1. [A2] conjunto de casaco e calças do mesmo tecido
     - example: Ele vestiu um fato escuro para o casamento da irmã.
     - collocations: fato e gravata; vestir um fato; fato completo
     - regions: pt-PT mainly
  2. [B1] roupa própria para fazer uma certa atividade
     - example: Não te esqueças de levar o fato de banho para a praia.
     - frames: fato de algo
     - collocations: fato de banho; fato de treino; fato de mergulho; fato de macaco
     - regions: pt-PT mainly

#### Entry B

**Lexeme 1: fato**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfa.tu/ (pt-BR, fato), /ˈfak.tu/ (pt-PT, facto)
- spellings: fato (pt-BR); facto (pt-PT)
  1. [B1] acontecimento ou situação real, que verdadeiramente existe ou ocorreu
     - example: O fato de morar longe dificulta a chegada ao trabalho.
     - frames: fato de + inf; fato de que + ind
     - collocations: fato real; fato histórico; fato consumado; fato isolado; comprovar um fato; negar um fato; relatar um fato
**Lexeme 2: fato**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfa.tu/ (pt-BR), /ˈfa.tu/ (pt-PT)
  1. [A2] conjunto de casaco e calças ou saia do mesmo tecido
     - example: Ele vestiu um fato escuro e gravata para a entrevista.
     - collocations: fato e gravata; vestir um fato; usar fato; fato à medida
     - regions: pt-PT mainly, pt-002 mainly
  2. [B1] vestuário próprio para uma atividade, profissão ou festa
     - example: Comprei um fato de banho novo antes das férias de verão.
     - collocations: fato de banho; fato de treino; fato de carnaval; fato de mergulho
     - regions: pt-PT mainly, pt-002 mainly

### 11. ficar

#### Entry A

**Lexeme 1: ficar**, VERB
- grammar: conjugation 1; valency Intr; irregular False; note c becomes qu before e (fiquei, fique)
- said: /fi.ˈkaɾ/ (pt-BR), /fi.ˈkaɾ/ (pt-PT), /fi.ˈka/ (pt-BR, casual)
- forms: fico [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈfi.ku/ /ˈfi.ku/; ficas [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈfi.kɐs/ /ˈfi.kɐʃ/; fica [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈfi.kɐ/ /ˈfi.kɐ/; ficamos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /fi.ˈkɐ̃.mus/ /fi.ˈkɐ.muʃ/; ficam [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈfi.kɐ̃w/ /ˈfi.kɐ̃w/; fiquei [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] /fi.ˈkej/ /fi.ˈkɐj/; ficou [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] /fi.ˈkow/ /fi.ˈko/; fique [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈfi.ki/ /ˈfi.kɨ/; ficado [VerbForm=Part, Tense=Past] /fi.ˈka.du/ /fi.ˈka.du/
  1. [A1] continuar no mesmo lugar ou na mesma situação, sem sair nem mudar
     - example: Hoje vou ficar em casa porque está a chover muito.
     - frames: ficar em + lugar; ficar + adj
     - collocations: ficar em casa; ficar parado; ficar quieto; ficar acordado; ficar sozinho; ficar calado
  2. [A1] passar a estar num estado ou numa condição diferente
     - example: A minha mãe ficou muito contente com a notícia.
     - frames: ficar + adj
     - collocations: ficar doente; ficar com medo; ficar com fome; ficar nervoso; ficar grávida; ficar pronto; ficar sem dinheiro; ficar com raiva
  3. [A1] estar situado num determinado lugar
     - example: A farmácia fica ao lado do supermercado.
     - frames: ficar em + lugar
     - collocations: ficar perto; ficar longe
  4. [A2] guardar para si ou passar a ter alguma coisa
     - example: Pode ficar com o troco, não precisa devolver.
     - frames: ficar com algo
     - collocations: ficar com o troco
  5. [B1] continuar a fazer alguma coisa durante algum tempo
     - example: Ficamos conversando na varanda até de madrugada.
     - frames: ficar + gerúndio; ficar a + inf
     - grammar: note ficar a + inf is mostly used in Portugal, ficar + gerund in Brazil
  6. [B1] ter como preço ou custo total
     - example: O conserto do carro ficou em quinhentos reais.
     - frames: ficar em + quantia
     - collocations: ficar caro; ficar barato
  7. [B1] combinar ou prometer fazer alguma coisa
     - example: Ele ficou de me ligar amanhã à tarde.
     - frames: ficar de + inf
  8. [B1] ter boa ou má aparência em quem usa ou veste
     - example: Esse casaco fica muito bem em você.
     - frames: ficar + adv + em alguém; ficar + adv + a alguém
     - collocations: ficar bem; ficar mal
     - grammar: note em alguém is usual in Brazil, a alguém in Portugal
  9. [B1] ser adiado ou marcado para outro momento
     - example: A reunião ficou para a próxima semana.
     - frames: ficar para + tempo
  10. [B2] trocar beijos e carícias com alguém sem compromisso de namoro
     - example: Os dois ficaram na festa, mas não estão namorando.
     - frames: ficar com alguém
     - labels: formality informal
     - regions: pt-BR only

#### Entry B

**Lexeme 1: ficar**, VERB
- grammar: conjugation 1; valency Intr; irregular False; note c changes to qu before e (fiquei, fique)
- said: /fi.ˈkaɾ/ (pt-BR), /fi.ˈkaɾ/ (pt-PT), /fi.ˈka/ (pt-BR, casual)
- forms: fico [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈfi.ku/ /ˈfi.ku/; ficas [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈfi.kɐs/ /ˈfi.kɐʃ/; fica [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈfi.kɐ/ /ˈfi.kɐ/; ficamos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /fi.ˈkɐ.mus/ /fi.ˈkɐ.muʃ/; ficam [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈfi.kɐ̃w/ /ˈfi.kɐ̃w/; fiquei [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] /fi.ˈkej/ /fi.ˈkɐj/; ficou [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] /fi.ˈkow/ /fi.ˈko/; fique [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈfi.ki/ /ˈfi.kɨ/; ficado [VerbForm=Part, Tense=Past] /fi.ˈka.du/ /fi.ˈka.du/
  1. [A1] permanecer num lugar durante algum tempo sem sair dele
     - example: Preferimos ficar em casa hoje por causa da chuva forte.
     - frames: ficar em + lugar; ficar com alguém
     - collocations: ficar em casa; ficar para trás; ficar parado; ficar de pé
     - opposites: sair
  2. [A1] passar a estar num determinado estado, condição ou situação
     - example: Ela ficou muito surpresa ao abrir a porta e ver os amigos.
     - frames: ficar + adj; ficar com algo
     - collocations: ficar feliz; ficar triste; ficar pronto; ficar doente; ficar calmo; ficar com medo; ficar com fome
  3. [A1] estar situado ou localizado num determinado ponto ou lugar
     - example: A farmácia mais próxima fica na esquina desta rua.
     - frames: ficar em + lugar; ficar + adv
     - collocations: ficar perto; ficar longe; ficar à direita; ficar à esquerda
  4. [A2] passar algum tempo ou continuar a realizar determinada ação
     - example: Fiquei olhando pela janela até o sol desaparecer no horizonte.
     - frames: ficar a + inf; ficar + ger
     - grammar: note followed by a + infinitive in Portugal and by the gerund in Brazil
  5. [A2] restar ou sobrar depois de uma parte ser usada ou retirada
     - example: Depois do jantar, ainda ficaram duas fatias de bolo na mesa.
     - collocations: ficar por fazer; ficar de fora
  6. [A2] passar a ter, guardar ou assumir algo para si
     - example: Decidi ficar com o casaco azul porque era mais quente.
     - frames: ficar com algo
     - collocations: ficar com o troco; ficar com a impressão; ficar com a dúvida
  7. [A2] ter determinado preço ou atingir certo valor a pagar
     - example: Quanto fica o bilhete de ida e volta para o porto?
     - frames: ficar em algo; ficar por algo
     - collocations: ficar caro; ficar barato; ficar em conta
  8. [B1] produzir certo efeito visual ou aparência em alguém ou algo
     - example: Esta cor clara fica ótima nas paredes da sala.
     - frames: ficar + adv; ficar + adj
     - collocations: ficar bem; ficar mal; ficar apertado; ficar largo
  9. [B1] ser combinado para um momento ou acordar realizar algo
     - example: Ficamos de conversar novamente depois das férias de verão.
     - frames: ficar de + inf; ficar para algo
     - collocations: ficar combinado
  10. [B1] ter um envolvimento amoroso ou físico passageiro e sem compromisso
     - example: Eles se conheceram na festa e ficaram durante a noite.
     - frames: ficar com alguém
     - labels: formality informal
     - regions: pt-BR mainly
