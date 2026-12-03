# Portuguese: entries to check (3 of 6)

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

### 23. sede

**Lexeme 1: sede**, NOUN
- grammar: gender Fem; countability Mass
- said: /ˈse.dʒi/ (pt-BR), /ˈse.dɨ/ (pt-PT)
- spellings: sede (pt-BR, pt-PT); sêde (pt-BR) [older books only]
  1. [A1] sensação de que se precisa de beber água
     - example: Parei na fonte para matar a sede.
     - collocations: matar a sede; saciar a sede; ter sede; estar com sede; morrer de sede
  2. [B2] desejo muito forte de conseguir ou conhecer algo
     - example: A sede de conhecimento leva a menina a ler tudo o que encontra.
     - frames: sede de algo
     - collocations: sede de poder; sede de vingança; sede de justiça; sede de conhecimento
     - labels: figurative True
**Lexeme 2: sede**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈsɛ.dʒi/ (pt-BR), /ˈsɛ.dɨ/ (pt-PT)
  1. [B1] lugar onde funciona a administração de uma empresa, instituição ou território
     - example: A empresa transferiu a sede para outra cidade.
     - frames: sede de algo
     - collocations: sede social; sede administrativa; transferir a sede; sede do governo; sede do município
  2. [B2] lugar escolhido para receber um evento
     - example: A cidade foi escolhida como sede do próximo campeonato.
     - frames: sede de algo
     - collocations: sede do campeonato; sede dos jogos
  3. [C1] lugar onde se encontra uma capacidade ou se manifesta um fenómeno
     - example: Durante séculos, o coração foi considerado a sede das emoções.
     - frames: sede de algo
     - collocations: sede das emoções; sede da memória

### 24. meio

**Lexeme 1: meio**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [A1] parte central de algo, entre os seus limites ou extremos
     - example: No meio do corredor, encontrei uma caixa cheia de livros.
     - frames: meio de algo; em meio a algo
     - collocations: bem no meio; cortar ao meio; dobrar ao meio; dedo do meio; filho do meio; meio do caminho
  2. [A2] maneira ou recurso que permite fazer algo ou obter um resultado
     - example: Encontrámos um meio de reduzir o consumo de água.
     - frames: meio de algo; meio de + inf; meio para + inf; por meio de algo
     - collocations: meio de transporte; meio de pagamento; meio de comunicação; meio de subsistência; por todos os meios; por meios próprios
  3. [B1] ambiente em que alguém ou alguma coisa vive ou se desenvolve
     - example: O lixo ameaça os animais que vivem nesse meio aquático.
     - collocations: meio ambiente; meio rural; meio urbano; meio aquático; meio natural; meio familiar
  4. [B2] grupo de pessoas ligadas pela mesma atividade ou posição social
     - example: A notícia causou surpresa nos meios políticos durante a semana.
     - collocations: meios políticos; meio artístico; meio académico; meio literário
  5. [B2] recursos financeiros de que alguém dispõe para viver ou gastar
     - example: Durante meses, vivemos acima dos nossos meios e acumulámos dívidas.
     - collocations: viver acima dos próprios meios; pessoa de poucos meios; meios financeiros
     - grammar: number Plur
**Lexeme 2: meio**, ADV
- grammar: invariable True
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [A2] em grau moderado ou apenas até certo ponto
     - example: Hoje acordei meio cansada e preferi ficar em casa.
     - frames: meio + adj
     - collocations: meio sem jeito; meio assustado; meio estranho; meio aberto
**Lexeme 3: meio**, NUM
- grammar: note Agrees in gender with the noun, including after e.
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [A1] equivalente a uma das duas partes iguais de um todo
     - example: Para esta receita, basta meio copo de leite.
     - collocations: meia hora; uma hora e meia; meia dúzia; meio quilo; meio litro; meio ponto
**Lexeme 4: meio**, ADJ
- grammar: position Attr; comparable False
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [B2] incompleto por deixar de fora parte do que seria esperado
     - example: Ele contou meias verdades para evitar uma conversa difícil.
     - collocations: meias verdades; meias palavras; meias medidas
     - opposites: completo

### 25. óculos

**Lexeme 1: óculos**, NOUN
- grammar: gender Masc; number Plur; countability Count; note takes plural agreement (os óculos, uns óculos); singular agreement (o óculos) is heard in casual Brazilian speech
- said: /ˈɔ.ku.lus/ (pt-BR), /ˈɔ.ku.luʃ/ (pt-PT)
  1. [A1] armação com duas lentes usada no rosto para corrigir ou proteger a visão
     - example: Não consigo ler as letras pequenas sem os meus óculos.
     - collocations: usar óculos; pôr os óculos; tirar os óculos; óculos de sol; óculos escuros; óculos de grau; óculos de leitura; óculos de proteção; um par de óculos

### 26. colher

**Lexeme 1: colher**, NOUN
- grammar: gender Fem; countability Count
- said: /ko.ˈʎɛɾ/ (pt-BR), /ku.ˈʎɛɾ/ (pt-PT)
  1. [A1] utensílio com cabo e uma parte côncava para comer, servir ou mexer alimentos
     - example: Mexa o molho com uma colher de pau até engrossar.
     - collocations: colher de pau; colher de sopa; colher de chá; colher de sobremesa; mexer com a colher
  2. [A2] quantidade que cabe na parte côncava de um utensílio de mesa
     - example: Acrescente duas colheres de açúcar e mexa até dissolver.
     - frames: colher de algo
     - collocations: colher rasa; colher cheia
  3. [B2] ferramenta com cabo e lâmina usada para aplicar e espalhar argamassa
     - example: O pedreiro espalhou a massa com a colher antes de assentar o tijolo.
     - collocations: colher de pedreiro
**Lexeme 2: colher**, VERB
- grammar: conjugation 2; valency Tr; irregular False; note stressed o alternates between /o/ in colho and /ɔ/ in colhe
- said: /ko.ˈʎeɾ/ (pt-BR), /ku.ˈʎeɾ/ (pt-PT), /ko.ˈʎe/ (pt-BR, casual)
- forms: colho [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈko.ʎu/ /ˈko.ʎu/; colhes [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈkɔ.ʎis/ /ˈkɔ.ʎɨʃ/; colhe [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈkɔ.ʎi/ /ˈkɔ.ʎɨ/; colhemos [Mood=Ind, Tense=Pres,Past, Person=1, Number=Plur, VerbForm=Fin] /ko.ˈʎe.mus/ /ku.ˈʎe.muʃ/; colhem [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈkɔ.ʎẽj/ /ˈkɔ.ʎɐ̃j/; colhi [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] /ko.ˈʎi/ /ku.ˈʎi/; colheu [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] /ko.ˈʎew/ /ku.ˈʎew/; colha [Mood=Sub, Tense=Pres, Person=1,3, Number=Sing, VerbForm=Fin] /ˈko.ʎɐ/ /ˈko.ʎɐ/; colhido [VerbForm=Part, Tense=Past] /ko.ˈʎi.du/ /ku.ˈʎi.du/
  1. [B1] retirar plantas ou partes delas do lugar onde cresceram
     - example: No verão, gosto de colher morangos logo pela manhã.
     - frames: colher algo; colher algo de algo
     - collocations: colher frutos; colher flores; colher uvas; colher café; colher milho; colher à mão
  2. [B2] obter informações ou materiais que se quer examinar ou usar
     - example: Precisamos colher mais assinaturas antes de entregar o pedido.
     - frames: colher algo; colher algo de alguém
     - collocations: colher depoimentos; colher amostras; colher dados; colher assinaturas; colher sangue; colher provas
  3. [B2] obter resultados que vêm de ações ou acontecimentos anteriores
     - example: Depois de anos de treino, começámos a colher os frutos.
     - frames: colher algo
     - collocations: colher os frutos; colher os louros; colher benefícios; colher bons resultados
     - labels: figurative True
  4. [C1] atingir alguém ou algo na passagem de um veículo
     - example: Um carro colheu o ciclista quando ele atravessava a avenida.
     - frames: colher alguém/algo
  5. [C1] apanhar alguém sem lhe dar tempo de se preparar
     - example: A notícia da demissão colheu toda a equipa de surpresa.
     - frames: colher alguém de surpresa
     - labels: figurative True

### 27. rapariga

**Lexeme 1: rapariga**, NOUN
- grammar: gender Fem; countability Count
- said: /ʁa.pa.ˈɾi.ɡɐ/ (pt-BR), /ʁɐ.pɐ.ˈɾi.ɡɐ/ (pt-PT)
  1. [A1] mulher ainda jovem, adolescente ou criança do sexo feminino
     - example: Trabalham duas raparigas novas na padaria ao fundo da rua.
     - regions: pt-PT mainly, pt-002 mainly
  2. [B2] mulher que tem relações sexuais em troca de dinheiro
     - example: Diziam que ele gastava todo o salário com bebida e raparigas.
     - labels: formality informal, attitude derogatory, offensive
     - regions: pt-BR only
  3. [C1] mulher que mantém uma relação amorosa com alguém já comprometido
     - example: Terminamos o casamento porque descobri que meu marido tinha uma rapariga.
     - labels: formality informal, attitude derogatory, offensive
     - regions: pt-BR only
- relations: feminine_of rapaz (NOUN), for sense 1 only

### 28. ônibus

**Lexeme 1: ônibus**, NOUN
- grammar: gender Masc; countability Count; invariable True
- said: /ˈõ.ni.bus/ (pt-BR, ônibus), /ˈɔ.ni.buʃ/ (pt-PT, ónibus)
- spellings: ônibus (pt-BR); ónibus (pt-PT)
  1. [A1] veículo motorizado grande que transporta muitos passageiros por ruas e estradas
     - example: Peguei o ônibus cedo para não chegar atrasado ao trabalho.
     - collocations: de ônibus; pegar o ônibus; perder o ônibus; ponto de ônibus; passagem de ônibus; linha de ônibus; ônibus escolar
     - regions: pt-BR mainly

### 29. avô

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

### 30. cidadão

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

### 31. ficar

**Lexeme 1: ficar**, VERB
- grammar: conjugation 1; valency Intr; irregular False; note c becomes qu before e: fiquei, fique
- said: /fi.ˈkaɾ/ (pt-BR), /fi.ˈkaɾ/ (pt-PT), /fi.ˈka/ (pt-BR, casual)
- forms: fiquei [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] /fi.ˈkej/ /fi.ˈkɐj/; fique [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈfi.ki/ /ˈfi.kɨ/
  1. [A1] passar a estar em certo estado ou condição
     - example: Fico nervoso sempre que tenho de falar em público.
     - frames: ficar + adj; ficar sem algo
     - collocations: ficar com medo; ficar com fome; ficar doente; ficar triste; ficar pronto; ficar grávida; ficar em silêncio; ficar à vontade
  2. [A1] continuar num lugar, sem sair dele
     - example: Hoje prefiro ficar em casa e descansar um pouco.
     - frames: ficar + lugar
     - collocations: ficar em casa; ficar na cama; ficar para trás
  3. [A1] estar situado num determinado lugar ou posição
     - example: A farmácia fica ao lado do supermercado.
     - frames: ficar + lugar
     - collocations: ficar perto; ficar longe
  4. [A2] passar algum tempo alojado num lugar que não é a própria casa
     - example: Vamos ficar num hotel pequeno perto da praia.
     - frames: ficar em + lugar
     - collocations: ficar num hotel
  5. [A2] guardar para si ou passar a ter consigo
     - example: Pode ficar com o troco, não é preciso devolver.
     - frames: ficar com algo/alguém
     - collocations: ficar com o troco
  6. [A2] assentar ou combinar de certo modo com alguém ou algo
     - example: Essa camisa azul fica muito bem em você.
     - frames: ficar + adv em alguém; ficar + adv a alguém; ficar + adv com algo
     - collocations: ficar bem; ficar mal
     - grammar: note usually 'em alguém' in Brazil and 'a alguém' in Portugal
  7. [A2] continuar durante algum tempo numa ação ou atividade
     - example: Fiquei esperando o ônibus por quase uma hora.
     - frames: ficar + gerúndio; ficar a + inf
     - grammar: note usually with the gerund in Brazil and with a + infinitive in Portugal
  8. [B1] continuar a existir depois de o resto ter acabado ou saído
     - example: Só ficaram três fatias de bolo na mesa.
  9. [B1] comprometer-se a fazer algo, combinando isso com alguém
     - example: O técnico ficou de voltar amanhã de manhã.
     - frames: ficar de + inf
  10. [B1] ser deixado para outro dia ou outro momento
     - example: O resto do trabalho fica para a semana que vem.
     - frames: ficar para + tempo
  11. [B1] ter determinado preço ou custo final
     - example: O conserto do carro ficou em trezentos reais.
     - frames: ficar em + quantia; ficar por + quantia
     - collocations: ficar caro; ficar barato
  12. [B2] trocar beijos e carinhos com alguém sem namoro sério
     - example: Eles ficaram na festa, mas não estão namorando.
     - frames: ficar com alguém
     - labels: formality informal
     - regions: pt-BR only

### 32. haver

**Lexeme 1: haver**, VERB
- grammar: conjugation 2; irregular True
- said: /a.ˈveɾ/ (pt-BR), /ɐ.ˈveɾ/ (pt-PT), /a.ˈve/ (pt-BR, casual)
- forms: hei [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈej/ /ˈɐj/; hás [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈas/ /ˈaʃ/; há [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈa/ /ˈa/; havemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /a.ˈve.mus/ /ɐ.ˈve.muʃ/; hão [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈɐ̃w/ /ˈɐ̃w/; houve [Mood=Ind, Tense=Past, Person=1,3, Number=Sing, VerbForm=Fin] /ˈo.vi/ /ˈo.vɨ/; haja [Mood=Sub, Tense=Pres, Person=1,3, Number=Sing, VerbForm=Fin] /ˈa.ʒɐ/ /ˈa.ʒɐ/; havido [VerbForm=Part, Tense=Past] /a.ˈvi.du/ /ɐ.ˈvi.du/
  1. [A1] existir ou estar presente em determinado lugar ou situação
     - example: Ainda há dois lugares livres junto à janela.
     - frames: haver algo/alguém
     - collocations: não haver dúvida; não haver problema; haver espaço; haver tempo
     - grammar: valency Impers; note The verb stays in the third person singular even before a plural noun.
  2. [A1] ter passado certo tempo desde que algo aconteceu ou começou
     - example: Moro nesta rua há mais de vinte anos.
     - frames: haver + tempo; haver + tempo que + ind
     - collocations: há pouco; há muito tempo; há anos
     - grammar: valency Impers
  3. [A2] acontecer em certo momento ou em determinado lugar
     - example: Amanhã haverá uma reunião para escolher a nova direção.
     - frames: haver algo
     - collocations: haver uma reunião; haver eleições; haver aula; haver um acidente
     - grammar: valency Impers; note The verb stays in the third person singular even before a plural noun.
  4. [C1] enfrentar alguém ou lidar com uma situação difícil
     - example: Quem estragar o jardim vai ter de se haver comigo.
     - frames: haver-se com alguém/algo
     - grammar: valency Refl; note The pronoun marks the person facing the difficulty or confrontation.
  5. [C1] mostrar maior ou menor capacidade ao realizar uma tarefa
     - example: Ela se houve bem na primeira entrevista de emprego.
     - collocations: haver-se bem; haver-se mal
     - grammar: valency Refl; note The pronoun marks the person whose performance is being described.
  6. [C2] formar determinado juízo sobre uma pessoa ou coisa
     - example: Durante anos, aquele método foi havido como infalível.
     - frames: haver alguém/algo por + adj; haver alguém/algo como + adj; haver por bem + inf
     - labels: formality formal
     - grammar: valency Tr; note Often used in the passive with por or como.
  7. [C2] obter algo que passa a pertencer a quem o recebe
     - example: Venderam os terrenos havidos por herança dos avós.
     - frames: haver algo de alguém
     - collocations: haver por herança
     - labels: formality formal, rare True
     - grammar: valency Tr
**Lexeme 2: haver**, AUX
- grammar: conjugation 2; irregular True
- said: /a.ˈveɾ/ (pt-BR), /ɐ.ˈveɾ/ (pt-PT), /a.ˈve/ (pt-BR, casual)
- forms: hei [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈej/ /ˈɐj/; hás [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈas/ /ˈaʃ/; há [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈa/ /ˈa/; havemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /a.ˈve.mus/ /ɐ.ˈve.muʃ/; hemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /ˈe.mus/ /ˈe.muʃ/ (Short form used chiefly before de and an infinitive.); heis [Mood=Ind, Tense=Pres, Person=2, Number=Plur, VerbForm=Fin] /ˈejs/ /ˈɐjʃ/ (Short form used chiefly before de and an infinitive.); hão [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈɐ̃w/ /ˈɐ̃w/; houve [Mood=Ind, Tense=Past, Person=1,3, Number=Sing, VerbForm=Fin] /ˈo.vi/ /ˈo.vɨ/; haja [Mood=Sub, Tense=Pres, Person=1,3, Number=Sing, VerbForm=Fin] /ˈa.ʒɐ/ /ˈa.ʒɐ/; havido [VerbForm=Part, Tense=Past] /a.ˈvi.du/ /ɐ.ˈvi.du/
  1. [B2] indicar que algo já aconteceu antes do momento de que se fala
     - example: Quando cheguei à estação, o último trem já havia partido.
     - frames: haver + particípio
     - grammar: note Ter is more usual in conversation. The participle stays in the masculine singular.
  2. [B1] indicar algo que se espera ou se pretende fazer acontecer
     - example: Um dia ainda hei de voltar a esta praia.
     - frames: haver de + inf
  3. [B2] indicar que é preciso fazer alguma coisa
     - example: Há que fechar as janelas antes de sair.
     - frames: haver que + inf; haver de + inf
     - grammar: note With que the verb is impersonal. With de it agrees with the subject.
**Lexeme 3: haver**, NOUN
- grammar: gender Masc
- said: /a.ˈveɾ/ (pt-BR), /ɐ.ˈveɾ/ (pt-PT)
  1. [C1] bens e valores que pertencem a uma pessoa ou entidade
     - example: Guardava todos os seus haveres numa pequena mala de couro.
     - collocations: apuração de haveres; partilha de haveres
     - grammar: number Plur, mainly
  2. [C2] lado de uma conta em que se registam os créditos
     - example: O contabilista lançou esse valor no haver da conta.
     - collocations: o deve e o haver
     - labels: domain finance
- relations: derived_from haver (VERB)

### 33. fato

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
