# Portuguese: entries to check (1 of 6)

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

### 1. fato

**Lexeme 1: fato**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfa.tu/ (pt-BR, fato), /ˈfak.tu/ (pt-PT, facto)
- spellings: fato (pt-BR); facto (pt-PT)
  1. [A2] aquilo que existe na realidade ou cuja verdade se pode provar
     - example: Não podemos ignorar o fato de que os preços subiram bastante.
     - frames: fato de + inf; fato de que + ind
     - collocations: de fato; baseado em fatos reais; contra fatos não há argumentos; fatos reais; constatar um fato; negar os fatos
  2. [B1] acontecimento que se passa ou se passou na realidade
     - example: Durante o depoimento, a testemunha descreveu os fatos com muita clareza.
     - collocations: relatar os fatos; apurar os fatos; fato histórico; fato isolado; fato consumado
**Lexeme 2: fato**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfa.tu/ (pt-BR), /ˈfa.tu/ (pt-PT)
  1. [A2] conjunto de roupa composto por casaco e calças ou saia do mesmo tecido
     - example: Comprei um fato escuro e uma gravata para o casamento.
     - collocations: de fato e gravata; fato completo; fato à medida; vestir um fato
     - regions: pt-PT only, pt-002 only
  2. [A2] roupa ou conjunto de peças próprio para determinada atividade ou função
     - example: Precisas de levar um fato térmico para mergulhar nestas águas frias.
     - collocations: fato de banho; fato de treino; fato de mergulho; fato espacial
     - regions: pt-PT only, pt-002 only

### 2. avô

**Lexeme 1: avô**, NOUN
- grammar: gender Masc; countability Count; note The regular plural avôs refers specifically to grandfathers.
- said: /a.ˈvo/ (pt-BR), /ɐ.ˈvo/ (pt-PT)
- forms: avós [Number=Plur] /a.ˈvɔs/ /ɐ.ˈvɔʃ/
  1. [A1] pai do pai ou da mãe de alguém
     - example: Meu avô me ensinou a andar de bicicleta.
     - collocations: avô materno; avô paterno
  2. [A1] pais dos pais de alguém, considerados em conjunto
     - example: Quando éramos pequenos, passávamos as férias com os nossos avós.
     - grammar: number Plur
  3. [B2] pessoas de gerações passadas das quais alguém descende
     - example: Os nossos avós fundaram esta aldeia há mais de trezentos anos.
     - grammar: number Plur
- relations: confusable avó (NOUN): Avó means grandmother and ends in open /ɔ/, while avô ends in close /o/.

### 3. cidadão

**Lexeme 1: cidadão**, NOUN
- grammar: gender Masc; countability Count; irregular True
- said: /si.da.ˈdɐ̃w/ (pt-BR), /si.dɐ.ˈdɐ̃w/ (pt-PT)
- forms: cidadãos [Number=Plur] /si.da.ˈdɐ̃ws/ /si.dɐ.ˈdɐ̃wʃ/
  1. [B1] membro de um Estado que tem direitos e deveres civis e políticos
     - example: Como cidadãos, temos o dever de respeitar as leis do país.
     - collocations: cidadão comum; cidadão de bem; cidadão de segunda classe; cidadão honorário; cidadão estrangeiro; direitos do cidadão
  2. [B2] pessoa qualquer, sobretudo alguém que não se conhece ou não se quer nomear
     - example: Ontem apareceu um cidadão na porta e perguntou pelo antigo morador.
     - labels: formality informal
- relations: derived_from cidade (NOUN)
**Lexeme 2: cidadão**, ADJ
- grammar: irregular True
- said: /si.da.ˈdɐ̃w/ (pt-BR), /si.dɐ.ˈdɐ̃w/ (pt-PT)
- forms: cidadã [Gender=Fem, Number=Sing] /si.da.ˈdɐ̃/ /si.dɐ.ˈdɐ̃/; cidadãos [Gender=Masc, Number=Plur] /si.da.ˈdɐ̃ws/ /si.dɐ.ˈdɐ̃wʃ/; cidadãs [Gender=Fem, Number=Plur] /si.da.ˈdɐ̃s/ /si.dɐ.ˈdɐ̃ʃ/
  1. [B2] que envolve participação ativa na vida pública ou compromisso com a sociedade
     - example: Projetos culturais no bairro ajudam a formar uma consciência cidadã nos jovens.
     - collocations: participação cidadã; consciência cidadã; jornalismo cidadão; ciência cidadã; empresa cidadã
- relations: derived_from cidadão (NOUN)

### 4. rapariga

**Lexeme 1: rapariga**, NOUN
- grammar: gender Fem; countability Count
- said: /ʁa.pa.ˈɾi.ɡɐ/ (pt-BR), /ʁɐ.pɐ.ˈɾi.ɡɐ/ (pt-PT)
  1. [A1] pessoa do sexo feminino na infância, na adolescência ou no início da idade adulta
     - example: Duas raparigas da minha turma vão comigo ao cinema.
     - regions: pt-PT mainly, pt-002 mainly
  2. [B2] mulher que tem relações sexuais em troca de dinheiro
     - example: No romance, os clientes chamam de raparigas as mulheres do bordel.
     - labels: attitude derogatory, offensive
     - regions: pt-BR mainly
  3. [C1] mulher com quem alguém mantém uma relação amorosa fora do casamento
     - example: Diziam que ele sustentava uma rapariga sem a esposa saber.
     - labels: formality informal, attitude derogatory
     - regions: pt-BR mainly
  4. [B1] mulher com quem alguém mantém uma relação de namoro
     - example: O meu irmão trouxe a rapariga dele ao jantar de família.
     - frames: rapariga de alguém
     - labels: formality informal
     - regions: pt-PT mainly
- relations: feminine_of rapaz (NOUN), for sense 1 only

### 5. haver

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

### 6. colher

**Lexeme 1: colher**, VERB
- grammar: conjugation 2; valency Tr; irregular False; note stressed o alternates between /o/ in colho and /ɔ/ in colhe
- said: /ko.ˈʎeɾ/ (pt-BR), /ku.ˈʎeɾ/ (pt-PT), /ko.ˈʎe/ (pt-BR, casual)
- forms: colho [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈko.ʎu/ /ˈko.ʎu/; colhes [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈkɔ.ʎis/ /ˈkɔ.ʎɨʃ/; colhe [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈkɔ.ʎi/ /ˈkɔ.ʎɨ/; colhemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /ko.ˈʎe.mus/ /ku.ˈʎe.muʃ/; colhem [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈkɔ.ʎẽj/ /ˈkɔ.ʎɐ̃j/; colhi [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] /ko.ˈʎi/ /ku.ˈʎi/; colheu [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] /ko.ˈʎew/ /ku.ˈʎew/; colha [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈko.ʎɐ/ /ˈko.ʎɐ/; colhido [VerbForm=Part, Tense=Past] /ko.ˈʎi.du/ /ku.ˈʎi.du/
  1. [B1] tirar da planta ou da terra frutos, flores ou outros produtos
     - example: Vamos colher as maçãs antes que comece a chover.
     - frames: colher algo
     - collocations: colher flores; colher frutas; colher uvas; colher legumes
  2. [B2] obter e reunir informações, provas ou material para um fim
     - example: Os alunos colheram dados em várias escolas da cidade.
     - frames: colher algo
     - collocations: colher informações; colher dados; colher depoimentos; colher assinaturas; colher provas; colher sangue; colher amostras
  3. [B2] receber o resultado, bom ou mau, daquilo que se fez
     - example: Depois de anos de estudo, começo a colher os frutos.
     - frames: colher algo
     - collocations: colher os frutos; colher os louros; colher resultados; colher benefícios
     - labels: figurative True
  4. [C1] atingir alguém com violência, derrubando-o ou ferindo-o, ao avançar
     - example: Um ciclista foi colhido por um carro ao atravessar a rua.
     - frames: colher alguém
     - grammar: note usually in the passive, mostly of a vehicle or a bull
- relations: confusable colher (NOUN): spelled the same, but the noun (spoon) has an open stressed /ɛ/ and the verb a close /e/
**Lexeme 2: colher**, NOUN
- grammar: gender Fem; countability Count
- said: /ko.ˈʎɛɾ/ (pt-BR), /ku.ˈʎɛɾ/ (pt-PT)
  1. [A1] utensílio de mesa com cabo e parte côncava, para comer ou mexer
     - example: Falta uma colher na mesa para a sopa.
     - collocations: colher de sopa; colher de chá; colher de sobremesa; colher de café; colher de pau
  2. [A2] quantidade que cabe no utensílio de parte côncava usado para comer
     - example: Junte duas colheres de açúcar e mexa bem.
     - frames: colher de algo
     - collocations: colher cheia; colher rasa
- relations: confusable colher (VERB): spelled the same, but the verb (to pick, to harvest) has a close stressed /e/ and the noun an open /ɛ/

### 7. ficar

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

### 8. óculos

**Lexeme 1: óculos**, NOUN
- grammar: gender Masc; number Plur; countability Count; note plural in form even for a single pair
- said: /ˈɔ.ku.lus/ (pt-BR), /ˈɔ.ku.luʃ/ (pt-PT)
  1. [A1] objeto com duas lentes usado para ver melhor ou proteger os olhos
     - example: Sem os meus óculos não consigo ler as letras pequenas deste livro.
     - collocations: usar óculos; tirar os óculos; pôr os óculos; óculos de sol; óculos escuros; óculos de grau; óculos de leitura; par de óculos

### 9. meio

**Lexeme 1: meio**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [A2] parte de um espaço ou período à mesma distância dos extremos
     - example: Há uma fonte bem no meio da praça.
     - frames: o meio de algo
     - collocations: cortar ao meio; dividir ao meio; bem no meio; pelo meio
  2. [B1] aquilo que se usa para conseguir um resultado ou objetivo
     - example: A bicicleta é o meu meio de transporte preferido.
     - frames: meio de + inf; meio para + inf; por meio de algo
     - collocations: meio de transporte; meio de comunicação; meio de pagamento; por todos os meios; os fins justificam os meios
  3. [B2] espaço, condições ou grupo social em que um ser vive
     - example: Ele é bastante conhecido no meio artístico da cidade.
     - collocations: meio ambiente; meio rural; meio urbano; meio social; meio familiar; meio artístico
  4. [B2] dinheiro ou bens de que alguém dispõe para viver ou agir
     - example: A família não tinha meios para pagar os estudos dos filhos.
     - frames: meios para + inf
     - collocations: ter meios; falta de meios; meios financeiros; meios de subsistência
     - grammar: number Plur
- relations: confusable médio (ADJ): meio is the middle or half of something, while médio means average or medium-sized
**Lexeme 2: meio**, ADJ
- grammar: position Attr; comparable False; note stands before the noun; after a number it follows as 'e meio' (duas horas e meia)
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [A1] igual a uma das duas partes iguais de um todo
     - example: Comprei meio quilo de queijo para o jantar.
     - collocations: meia hora; meio quilo; meio litro; meia dúzia; meio século; um ano e meio; uma hora e meia
  2. [B2] que não chega a ser completo ou inteiro
     - example: Respondeu com um meio sorriso e saiu da sala.
     - collocations: meio sorriso; meias palavras; meia verdade
- relations: confusable metade (NOUN): meio is the adjective 'half' before a noun (meio litro), while metade is the noun 'a half' (metade do bolo)
**Lexeme 3: meio**, ADV
- grammar: note invariable in the standard; agreeing with a feminine adjective (meia cansada) is common in speech
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [B1] em certa medida, mas não por completo
     - example: Hoje estou meio cansado, prefiro ficar em casa.
     - frames: meio + adj

### 10. sede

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

### 11. ônibus

**Lexeme 1: ônibus**, NOUN
- grammar: gender Masc; countability Count; invariable True
- said: /ˈo.ni.bus/ (pt-BR), /ˈo.ni.buʃ/ (pt-PT)
  1. [A1] veículo grande com motor, feito para transportar muitos passageiros pelas ruas e estradas
     - example: Pego o ônibus perto de casa para ir à escola.
     - collocations: pegar o ônibus; andar de ônibus; perder o ônibus; ponto de ônibus; linha de ônibus; passagem de ônibus; ônibus lotado; ônibus escolar
     - regions: pt-BR only
