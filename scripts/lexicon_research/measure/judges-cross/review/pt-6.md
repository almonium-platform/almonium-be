# Portuguese: entries to check (6 of 6)

These are entries of a learner's dictionary of Portuguese, written by a model. Do not correct them and do
not rank them. For each entry say which of the faults below it has, if any. Most entries of a good
dictionary have none: report a fault only when you could show it from a dictionary of Portuguese.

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

Do not report: the order of senses, a CEFR level off by one step, how syllables are divided, a
definition you would have worded differently when the given one is true, or anything about style.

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

### 56. ônibus

**Lexeme 1: ônibus**, NOUN
- grammar: gender Masc; countability Count; invariable True
- said: /ˈõ.ni.bus/ (pt-BR, ônibus), /ˈɔ.ni.buʃ/ (pt-PT, ónibus)
- spellings: ônibus (pt-BR); ónibus (pt-PT)
- forms: ônibus [Number=Plur] /ˈõ.ni.bus/ (pt-BR); ónibus [Number=Plur] /ˈɔ.ni.buʃ/ (pt-PT)
  1. [A1] veículo grande com motor que transporta muitos passageiros pelas ruas e estradas
     - example: Pego o ônibus na esquina para ir à escola.
     - collocations: pegar o ônibus; andar de ônibus; ponto de ônibus; linha de ônibus; passagem de ônibus; motorista de ônibus; ônibus escolar
     - regions: pt-BR mainly
  2. [C1] carruagem puxada por cavalos para o transporte público de passageiros
     - example: Naquela época, os ônibus cruzavam a cidade puxados por cavalos.
     - labels: time historical

### 57. meio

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

### 58. avô

**Lexeme 1: avô**, NOUN
- grammar: gender Masc; countability Count
- said: /a.ˈvo/ (pt-BR), /ɐ.ˈvo/ (pt-PT)
- forms: avôs [Number=Plur] /a.ˈvos/ /ɐ.ˈvoʃ/ (used specifically for two or more grandfathers); avós [Number=Plur] /a.ˈvɔs/ /ɐ.ˈvɔʃ/
  1. [A1] pai do pai ou da mãe de alguém
     - example: Meu avô materno ensinou minha mãe a nadar e depois me ensinou também.
     - frames: avô de alguém
     - collocations: avô materno; avô paterno
  2. [A1] pais do pai ou da mãe de alguém
     - example: Meus avós maternos estão casados há quarenta anos.
     - frames: avós de alguém
     - collocations: avós maternos; avós paternos; casa dos avós
     - grammar: number Plur
  3. [B2] pessoas de gerações passadas de quem alguém descende
     - example: Ainda falamos a língua que os nossos avós trouxeram há séculos.
     - grammar: number Plur
- relations: confusable avó (NOUN): avô has a close /o/ and means grandfather, while avó has an open /ɔ/ and means grandmother

### 59. haver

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

### 60. colher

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

### 61. cidadão

**Lexeme 1: cidadão**, NOUN
- grammar: gender Masc; countability Count; note The feminine counterpart is cidadã.
- said: /si.da.ˈdɐ̃w/ (pt-BR), /si.dɐ.ˈdɐ̃w/ (pt-PT)
- forms: cidadãos [Number=Plur] /si.da.ˈdɐ̃ws/ /si.dɐ.ˈdɐ̃wʃ/
  1. [B1] pessoa reconhecida como membro de um Estado, com direitos e deveres
     - example: Sou cidadão de um país que permite a dupla nacionalidade.
     - frames: cidadão de + lugar
     - collocations: direitos do cidadão; deveres do cidadão; cidadão de segunda classe; cidadão de pleno direito; cidadão naturalizado; cidadão estrangeiro
  2. [B2] pessoa qualquer de quem se está a falar
     - example: Um cidadão apareceu aqui ontem à procura do síndico.
     - labels: formality informal
  3. [B2] pessoa que faz parte da população de um centro urbano
     - example: A nova linha de autocarros facilita a vida dos cidadãos.
- relations: derived_from cidade (NOUN)
**Lexeme 2: cidadão**, ADJ
- said: /si.da.ˈdɐ̃w/ (pt-BR), /si.dɐ.ˈdɐ̃w/ (pt-PT)
- forms: cidadã [Gender=Fem, Number=Sing] /si.da.ˈdɐ̃/ /si.dɐ.ˈdɐ̃/; cidadãos [Gender=Masc, Number=Plur] /si.da.ˈdɐ̃ws/ /si.dɐ.ˈdɐ̃wʃ/
  1. [B2] voltado para o exercício de direitos e deveres na sociedade
     - example: A escola promove a formação cidadã desde os primeiros anos.
     - collocations: comportamento cidadão; engajamento cidadão
  2. [C1] feito com a participação direta de pessoas do público
     - example: O jornalismo cidadão ajudou a documentar as cheias na região.
     - collocations: jornalismo cidadão; monitoramento cidadão
- relations: adjective_of cidadão (NOUN)

### 62. rapariga

**Lexeme 1: rapariga**, NOUN
- grammar: gender Fem; countability Count
- said: /ʁa.pa.ˈɾi.ɡɐ/ (pt-BR), /ʁɐ.pɐ.ˈɾi.ɡɐ/ (pt-PT)
  1. [A2] pessoa do sexo feminino que é adolescente ou jovem adulta
     - example: Conheci uma rapariga muito simpática na aula de dança.
     - collocations: rapariga nova; rapazes e raparigas
     - regions: pt-PT only, pt-002 only
  2. [C1] mulher que tem relações sexuais em troca de dinheiro
     - example: Ela ficou furiosa quando a chamaram de rapariga na rua.
     - labels: formality informal, attitude derogatory, offensive
     - regions: pt-BR only
- relations: feminine_of rapaz (NOUN), for sense 1 only; confusable moça (NOUN): in Brazil a young woman is called 'moça' or 'garota'; 'rapariga' is neutral in Portugal but an insult in Brazil

### 63. óculos

**Lexeme 1: óculos**, NOUN
- grammar: gender Masc; number Plur; note in Brazil often used in the singular in informal speech
- said: /ˈɔ.ku.lus/ (pt-BR), /ˈɔ.ku.luʃ/ (pt-PT)
  1. [A1] par de lentes numa armação para melhorar a visão ou proteger os olhos
     - example: Sem óculos, não consigo ler o que está escrito no quadro.
     - collocations: usar óculos; pôr os óculos; tirar os óculos; óculos de sol; óculos escuros; óculos de leitura; par de óculos; óculos de proteção

### 64. sede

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

### 65. fato

**Lexeme 1: fato**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfa.tu/ (pt-BR, fato), /ˈfak.tu/ (pt-PT, facto)
- spellings: fato (pt-BR); facto (pt-PT)
  1. [B1] algo real ou verdadeiro que se pode confirmar
     - example: O fato de a água se expandir ao congelar surpreendeu a turma.
     - frames: o fato de + inf; o fato de que + ind; é fato que + ind
     - collocations: de fato; fato comprovado; fato incontestável; fato conhecido; constatar um fato
  2. [B1] acontecimento real que se pode relatar ou investigar
     - example: A testemunha descreveu os fatos na ordem em que ocorreram.
     - collocations: apurar os fatos; reconstituir os fatos; fato consumado; fato histórico; baseado em fatos reais
**Lexeme 2: fato**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfa.tu/ (pt-BR), /ˈfa.tu/ (pt-PT)
  1. [A2] conjunto de roupa com casaco e calças ou saia a condizer
     - example: Vou mandar fazer um fato para a cerimónia de sábado.
     - collocations: fato e gravata; fato por medida; fato de três peças; fato de cerimónia
     - regions: pt-PT mainly
  2. [A2] peça ou conjunto de roupa para determinada atividade ou ocasião
     - example: Antes de entrar na água, veste o fato de mergulho.
     - collocations: fato de banho; fato de treino; fato de mergulho; fato de proteção
     - regions: pt-PT mainly

### 66. ficar

**Lexeme 1: ficar**, VERB
- grammar: conjugation 1; valency Intr; irregular False; note c changes to qu before e, as in fiquei and fique
- said: /fi.ˈkaɾ/ (pt-BR), /fi.ˈkaɾ/ (pt-PT), /fi.ˈka/ (pt-BR, casual)
  1. [A1] continuar num lugar sem sair dele ou passar ali algum tempo
     - example: Prefiro ficar em casa hoje por causa do frio intenso.
     - frames: ficar + lugar; ficar com alguém
     - collocations: ficar em casa; ficar até tarde; ficar para jantar; ficar para trás; ficar por aqui
  2. [A1] passar a estar de certa maneira ou numa nova condição
     - example: Quando ouvi a notícia, fiquei muito feliz pelos meus amigos.
     - frames: ficar + adj; ficar sem algo/alguém
     - collocations: ficar doente; ficar pronto; ficar feliz; ficar triste; ficar calado; ficar em silêncio; ficar com fome; ficar com medo
  3. [A1] estar situado num determinado lugar ou a certa distância
     - example: Onde fica a saída principal deste edifício, por favor?
     - frames: ficar + lugar
     - collocations: ficar perto; ficar longe; ficar a caminho
  4. [A2] guardar uma coisa para si ou passar a tê-la consigo
     - example: Pode ficar com o troco, obrigado pelo excelente atendimento.
     - frames: ficar com algo
     - collocations: ficar com o troco; ficar com o resto; ficar com a culpa
  5. [A2] assentar ou combinar bem ou mal em alguém ou algo
     - example: Esse casaco azul fica muito bem com calças escuras.
     - collocations: ficar bem; ficar mal
  6. [B1] continuar a existir ou sobrar depois de algo terminar
     - example: Depois do jantar, ainda ficaram três fatias de bolo.
     - collocations: ficar na memória; ficar para a história; ficar uma marca
  7. [B1] combinar algo ou comprometer-se a fazer determinada coisa
     - example: Ela ficou de enviar todos os documentos até sexta-feira.
     - frames: ficar de + inf
  8. [B2] ter envolvimento amoroso passageiro com alguém, sem compromisso sério
     - example: Os dois ficaram na festa, mas não começaram a namorar.
     - frames: ficar com alguém
     - labels: formality informal
     - regions: pt-BR mainly
