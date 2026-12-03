# Portuguese: entries to check (5 of 6)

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

### 45. fato

**Lexeme 1: fato**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfa.tu/ (pt-BR, fato), /ˈfak.tu/ (pt-PT, facto)
- spellings: fato (pt-BR); facto (pt-PT)
  1. [B1] acontecimento que ocorreu ou situação que existe na realidade
     - example: A reportagem descreve os fatos na ordem em que aconteceram.
     - frames: o fato de + inf; o fato de que + ind
     - collocations: de fato; constatar um fato; apurar os fatos; fato consumado; fato histórico; com base nos fatos
**Lexeme 2: fato**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfa.tu/ (pt-BR), /ˈfa.tu/ (pt-PT)
  1. [A2] conjunto de casaco e calças ou saia feitos do mesmo tecido
     - example: Para o casamento, escolhi um fato azul e uma gravata clara.
     - collocations: de fato e gravata; fato de três peças; fato à medida; fato escuro
     - regions: pt-PT mainly, pt-002 mainly
  2. [B1] roupa própria para uma atividade, uma ocasião ou um papel
     - example: No ensaio, a atriz já usava o fato de rainha.
     - frames: fato de algo
     - collocations: fato de banho; fato de mergulho; fato de treino; fato de macaco; fato de carnaval
     - regions: pt-PT mainly, pt-002 mainly

### 46. sede

**Lexeme 1: sede**, NOUN
- grammar: gender Fem; countability Mass
- said: /ˈse.dʒi/ (pt-BR), /ˈse.dɨ/ (pt-PT)
- spellings: sede (pt-BR, pt-PT); sêde (pt-BR, pt-PT) [older books only]
  1. [A1] necessidade ou vontade de beber água ou outro líquido
     - example: Trouxe uma garrafa de água fresca porque estou com muita sede.
     - collocations: estar com sede; ter sede; matar a sede; saciar a sede; morrer de sede; passar sede; dar sede
  2. [B2] desejo muito intenso de ter, alcançar ou conhecer alguma coisa
     - example: Desde jovem ela sempre mostrou uma enorme sede de aprender coisas novas.
     - frames: sede de algo; sede de + inf
     - collocations: sede de justiça; sede de saber; sede de conhecimento; sede de poder; sede de vingança
     - labels: figurative True
**Lexeme 2: sede**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈsɛ.dʒi/ (pt-BR), /ˈsɛ.dɨ/ (pt-PT)
  1. [B1] lugar ou edifício principal onde funciona uma empresa, instituição, associação ou governo
     - example: Vamos transferir a sede do clube para um espaço maior no centro.
     - frames: sede de algo
     - collocations: sede social; sede central; sede administrativa; mudar de sede; transferir a sede; sede do governo
  2. [B2] local, cidade ou país onde se realiza um evento, encontro ou competição
     - example: Que cidade foi escolhida como sede do próximo congresso internacional?
     - frames: sede de algo
     - collocations: servir de sede; escolher a sede

### 47. ficar

**Lexeme 1: ficar**, VERB
- grammar: conjugation 1; irregular False
- said: /fi.ˈkaɾ/ (pt-BR), /fi.ˈkaɾ/ (pt-PT), /fi.ˈka/ (pt-BR, casual)
  1. [A2] passar a estar num certo estado ou numa certa situação
     - example: Fiquei preocupada quando o meu irmão deixou de responder.
     - frames: ficar + adj; ficar com algo; ficar sem algo; ficar em algo
     - collocations: ficar com medo; ficar com fome; ficar sem palavras; ficar doente; ficar grávida; ficar pronto; ficar em silêncio
     - grammar: valency Intr
  2. [A1] continuar no lugar, estado ou situação em que se estava
     - example: Vou ficar em casa enquanto vocês vão ao mercado.
     - frames: ficar em + lugar; ficar + adj; ficar com alguém; ficar por + inf
     - collocations: ficar em casa; ficar até tarde; ficar acordado; ficar de pé
     - grammar: valency Intr; note Ficar por + infinitive describes something still undone.
  3. [A1] estar situado num lugar ou a certa distância de algo
     - example: A farmácia fica perto da entrada principal do mercado.
     - frames: ficar em + lugar; ficar perto de algo; ficar longe de algo; ficar ao lado de algo
     - grammar: valency Intr
  4. [A2] receber ou conservar algo para si ou sob sua responsabilidade
     - example: Podes ficar com o troco para a próxima viagem.
     - frames: ficar com algo/alguém
     - collocations: ficar com o troco; ficar com o resto; ficar com a maior parte; ficar com a guarda
     - grammar: valency Intr
  5. [A1] passar algum tempo num lugar que serve de alojamento
     - example: Nas férias, vamos ficar num hotel perto da praia.
     - frames: ficar em + lugar; ficar em casa de alguém
     - collocations: ficar hospedado; ficar num hotel
     - grammar: valency Intr
  6. [B1] fazer algo durante algum tempo ou de maneira repetida
     - example: Ele fica mexendo no celular durante toda a aula.
     - frames: ficar + ger; ficar a + inf
     - grammar: valency Intr; note Brazil usually uses the gerund and Portugal usually uses a + infinitive.
  7. [A2] custar certa quantia ou atingir determinado valor como resultado
     - example: Com o desconto, o bilhete fica por vinte euros.
     - frames: ficar por + quantia; ficar em + quantia
     - collocations: ficar mais barato; ficar em conta
     - grammar: valency Intr
  8. [B1] ser marcado ou deixado para um momento determinado
     - example: A entrega dos móveis ficou para o fim da semana.
     - frames: ficar para + data
     - collocations: ficar para depois
     - grammar: valency Intr
  9. [B1] ser adequado ou inadequado a alguém ou a uma situação
     - example: Esse casaco fica muito bem em ti com essas botas.
     - frames: ficar bem em alguém; ficar bem a alguém; ficar bem com algo; ficar mal + inf
     - collocations: ficar bem; ficar mal
     - grammar: valency Intr; note With clothes, a alguém is usual in Portugal and em alguém is usual in Brazil.
  10. [B1] beijar ou ter intimidade física com alguém sem compromisso de namoro
     - example: Fiquei com ele algumas vezes antes de começarmos a namorar.
     - frames: ficar com alguém
     - labels: formality informal
     - regions: pt-BR mainly
     - grammar: valency Intr
  11. [B1] combinar ou assumir o compromisso de fazer algo
     - example: Fiquei de levar o pão para o almoço de domingo.
     - frames: ficar de + inf
     - grammar: valency Intr
  12. [B1] sobrar depois de se retirar, gastar ou perder uma parte
     - example: Da casa antiga só ficaram as paredes de pedra.
     - grammar: valency Intr
  13. [B2] limitar-se a certo ponto, valor ou quantidade sem ir além
     - example: Vou ficar-me por duas perguntas para não alongar a reunião.
     - frames: ficar-se por algo
     - regions: pt-PT mainly
     - grammar: valency Refl; reflexive True; note The pronoun is part of the construction that expresses a limit.

### 48. óculos

**Lexeme 1: óculos**, NOUN
- grammar: gender Masc; number Plur; countability Count
- said: /ˈɔ.ku.lus/ (pt-BR), /ˈɔ.ku.luʃ/ (pt-PT)
  1. [A1] acessório com lentes usado no rosto para ver melhor ou proteger os olhos
     - example: Sem os meus óculos, mal consigo ler as letras pequenas.
     - collocations: par de óculos; pôr os óculos; tirar os óculos; usar óculos; óculos de sol; óculos de leitura; óculos de proteção; armação de óculos

### 49. colher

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

### 50. ônibus

**Lexeme 1: ônibus**, NOUN
- grammar: gender Masc; countability Count; invariable True; note plural is the same as the singular: os ônibus
- said: /ˈo.ni.bus/ (pt-BR, ônibus), /ˈɔ.ni.buʃ/ (pt-PT, ónibus)
- spellings: ônibus (pt-BR); ónibus (pt-PT)
  1. [A1] veículo grande com muitos lugares para transportar passageiros por estrada
     - example: Pego o ônibus todos os dias para ir ao trabalho.
     - collocations: pegar o ônibus; tomar o ônibus; perder o ônibus; ir de ônibus; ponto de ônibus; descer do ônibus; linha de ônibus; passagem de ônibus; motorista de ônibus; ônibus lotado
     - regions: pt-BR only
- relations: confusable autocarro (NOUN): Portugal calls a bus 'autocarro'; 'ônibus' is the Brazilian word

### 51. cidadão

**Lexeme 1: cidadão**, NOUN
- grammar: gender Masc; countability Count; note The feminine is cidadã.
- said: /si.da.ˈdɐ̃w/ (pt-BR), /si.dɐ.ˈdɐ̃w/ (pt-PT)
- forms: cidadãos [Number=Plur] /si.da.ˈdɐ̃ws/ /si.dɐ.ˈdɐ̃wʃ/
  1. [B1] pessoa reconhecida como membro de um país, com direitos e deveres
     - example: Sou cidadão de dois países e posso votar em ambos.
     - frames: cidadão de + lugar
     - collocations: cidadão de pleno direito; direitos do cidadão; deveres do cidadão; cidadão comum
  2. [B2] pessoa que vive numa determinada localidade urbana
     - example: Os cidadãos pediram à câmara mais autocarros para os bairros afastados.
     - frames: cidadão de + lugar
  3. [B2] pessoa a quem se faz referência sem dizer o nome
     - example: Um cidadão entrou na loja e pediu um copo de água.
     - labels: formality informal
**Lexeme 2: cidadão**, ADJ
- said: /si.da.ˈdɐ̃w/ (pt-BR), /si.dɐ.ˈdɐ̃w/ (pt-PT)
- forms: cidadã [Gender=Fem, Number=Sing] /si.da.ˈdɐ̃/ /si.dɐ.ˈdɐ̃/; cidadãos [Gender=Masc, Number=Plur] /si.da.ˈdɐ̃ws/ /si.dɐ.ˈdɐ̃wʃ/; cidadãs [Gender=Fem, Number=Plur] /si.da.ˈdɐ̃s/ /si.dɐ.ˈdɐ̃ʃ/
  1. [B2] ligado aos direitos, aos deveres ou à participação das pessoas na vida coletiva
     - example: A participação cidadã permitiu aos moradores decidir como gastar o dinheiro público.
     - collocations: participação cidadã; ciência cidadã; jornalismo cidadão; formação cidadã
- relations: adjective_of cidadão (NOUN)

### 52. avô

**Lexeme 1: avô**, NOUN
- grammar: gender Masc; countability Count; note plural avôs for grandfathers only; avós for a grandfather and grandmother together
- said: /a.ˈvo/ (pt-BR), /ɐ.ˈvo/ (pt-PT)
- forms: avôs [Number=Plur] /a.ˈvos/ /ɐ.ˈvoʃ/ (grandfathers only); avós [Number=Plur] /a.ˈvɔs/ /ɐ.ˈvɔʃ/ (grandfather and grandmother together; ancestors)
  1. [A1] pai do pai ou da mãe de uma pessoa
     - example: Meu avô ainda trabalha na horta todas as manhãs.
     - collocations: avô materno; avô paterno
  2. [A1] o pai e a mãe do pai ou da mãe de alguém
     - example: Passo as férias de verão na casa dos meus avós.
     - collocations: avós maternos; avós paternos
     - grammar: number Plur; note in the plural form avós
  3. [C1] pessoas de quem alguém descende, que viveram há muito tempo
     - example: Estas tradições vêm do tempo dos nossos avós.
     - grammar: number Plur; note in the plural form avós
- relations: confusable avó (NOUN): avó (grandmother) differs only in the accent and the open vowel /ɔ/; avô has close /o/

### 53. meio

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

### 54. haver

**Lexeme 1: haver**, VERB
- grammar: conjugation 2; valency Impers; irregular True; note used only in the third person singular, even with a plural complement
- said: /a.ˈveɾ/ (pt-BR), /ɐ.ˈveɾ/ (pt-PT), /a.ˈve/ (pt-BR, casual)
- forms: há [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈa/ /ˈa/; houve [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] /ˈow.vi/ /ˈo.vɨ/; haja [Mood=Sub, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈa.ʒɐ/ /ˈa.ʒɐ/; havido [VerbForm=Part, Tense=Past] /a.ˈvi.du/ /ɐ.ˈvi.du/
  1. [A1] existir na realidade ou estar presente em determinado lugar ou situação
     - example: Ainda há lugares livres nas primeiras filas do cinema.
     - frames: haver algo/alguém
     - collocations: não haver dúvida; haver problema; haver motivo; haver necessidade; haver possibilidade
  2. [A2] acontecer ou realizar-se em determinado momento ou lugar
     - example: Ontem à noite houve uma tempestade forte na região costeira.
     - frames: haver algo
     - collocations: haver festa; haver aula; haver reunião; haver eleições
  3. [A2] ter passado determinada quantidade de tempo antes do momento considerado
     - example: Trabalhamos juntos na mesma empresa há mais de cinco anos.
- relations: confusable a (ADP), for sense 3 only: the form 'há' sounds like the preposition 'a', which is used for future time or distance
**Lexeme 2: haver**, AUX
- grammar: conjugation 2; irregular True
- said: /a.ˈveɾ/ (pt-BR), /ɐ.ˈveɾ/ (pt-PT), /a.ˈve/ (pt-BR, casual)
- forms: hei [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈej/ /ˈɐj/; hás [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈas/ /ˈaʃ/; há [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈa/ /ˈa/; havemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /a.ˈve.mus/ /ɐ.ˈve.muʃ/; hão [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈɐ̃w/ /ˈɐ̃w/; houve [Mood=Ind, Tense=Past, Person=1,3, Number=Sing, VerbForm=Fin] /ˈow.vi/ /ˈo.vɨ/; haja [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈa.ʒɐ/ /ˈa.ʒɐ/; havido [VerbForm=Part, Tense=Past] /a.ˈvi.du/ /ɐ.ˈvi.du/
  1. [B2] usado para indicar que uma ação ou situação ocorreu antes de outro momento
     - example: Quando cheguei ao aeroporto, o avião já havia partido.
     - labels: formality formal
     - grammar: note used with a past participle
  2. [B2] usado para exprimir intenção firme, certeza ou esperança em relação ao futuro
     - example: Com paciência e esforço, havemos de encontrar uma boa solução.
     - frames: haver de + inf

### 55. rapariga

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
