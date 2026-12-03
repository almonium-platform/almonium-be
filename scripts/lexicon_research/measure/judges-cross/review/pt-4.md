# Portuguese: entries to check (4 of 6)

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

### 34. meio

**Lexeme 1: meio**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [A1] parte ou ponto central de um espaço, objeto ou período de tempo
     - example: Coloquei o vaso de flores bem no meio da mesa.
     - frames: meio de algo
     - collocations: cortar ao meio; partir ao meio; dividir ao meio; dobrar ao meio; meio do caminho
  2. [B1] recurso, maneira ou instrumento usado para fazer ou alcançar algo
     - example: Ainda procuramos um meio seguro de atravessar o rio.
     - frames: meio de + inf; meio para + inf; meio de algo
     - collocations: meio de transporte; meio de comunicação; meio de pagamento; meio de vida; por todos os meios
  3. [B1] conjunto das condições naturais ou sociais em que se vive
     - example: Muitas famílias trocam o meio urbano pela calma do campo.
     - collocations: meio ambiente; meio social; meio rural; meio urbano; meio familiar; meio artístico
  4. [B2] recursos financeiros ou materiais de que alguém ou algo dispõe
     - example: Naquela época, a família não tinha meios para pagar os estudos.
     - frames: meios para + inf; meios para algo
     - collocations: sem meios
     - grammar: number Plur
**Lexeme 2: meio**, ADJ
- grammar: comparable False; position Attr
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [A1] que equivale a uma das duas partes iguais de algo
     - example: Levei apenas meia hora para chegar ao trabalho hoje cedo.
     - collocations: meia hora; meia dúzia; meio quilo; meio litro; meio caminho
     - grammar: note stands before a noun ('meia hora') or after 'e' ('uma hora e meia')
  2. [B2] que não é completo, total ou feito com toda a intensidade
     - example: Prefiro uma resposta sincera a desculpas ditas com meias palavras.
     - collocations: meias palavras; meio sorriso; a meia voz; meia verdade; a meia altura
**Lexeme 3: meio**, ADV
- grammar: invariable True; note invariable even with a feminine subject: 'ela está meio cansada'
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [A2] um pouco ou em parte, mas não de maneira completa
     - example: Ela ficou meio cansada depois de caminhar a tarde toda.
     - frames: meio + adj

### 35. ficar

**Lexeme 1: ficar**, VERB
- grammar: conjugation 1; irregular False; note The stem is written with qu before e to preserve the /k/ sound.
- said: /fi.ˈkaɾ/ (pt-BR), /fi.ˈkaɾ/ (pt-PT), /fi.ˈka/ (pt-BR, casual)
  1. [A1] passar a estar num estado diferente do anterior
     - example: Fiquei contente quando soube que vinhas jantar conosco.
     - frames: ficar + adj; ficar com algo; ficar sem algo
     - collocations: ficar com medo; ficar doente; ficar em silêncio; ficar de pé; ficar sem palavras
     - grammar: valency Intr
  2. [A1] continuar no mesmo lugar ou no mesmo estado
     - example: Os outros foram ao cinema, mas eu fiquei em casa.
     - frames: ficar em + lugar; ficar com alguém; ficar + adj
     - collocations: ficar em casa; ficar para trás; ficar quieto
     - grammar: valency Intr
  3. [A1] ter a sua localização num determinado lugar
     - example: A farmácia fica entre o mercado e a estação.
     - frames: ficar em + lugar; ficar perto de algo; ficar longe de algo; ficar entre algo e algo; ficar ao lado de algo
     - grammar: valency Intr
  4. [A2] passar uma ou mais noites num lugar como hóspede
     - example: Na viagem, ficamos num hotel perto da praia.
     - frames: ficar em + lugar; ficar com alguém
     - collocations: ficar num hotel; ficar em casa de amigos
     - grammar: valency Intr
  5. [A2] receber ou conservar algo em seu poder ou à sua guarda
     - example: Podes ficar com a chave até eu voltar.
     - frames: ficar com algo/alguém
     - collocations: ficar com o troco; ficar com a guarda dos filhos
     - grammar: valency Intr
  6. [B1] restar depois de os outros partirem ou de algo acabar
     - example: Depois da mudança, só ficaram duas cadeiras na sala.
     - collocations: ficar na memória; ficar de fora
     - grammar: valency Intr
  7. [A2] assentar de certa maneira ou combinar com outra peça ou cor
     - example: A camisa fica apertada nos ombros, mesmo com os botões abertos.
     - frames: ficar + adj; ficar bem a alguém; ficar bem com algo
     - collocations: ficar bem; ficar mal; ficar largo; ficar justo
     - grammar: valency Intr
  8. [B1] ser deixado ou marcado para uma ocasião posterior
     - example: Não temos tempo hoje, por isso a conversa fica para amanhã.
     - frames: ficar para + momento
     - collocations: ficar para depois; ficar para outra vez; ficar para a próxima
     - grammar: valency Intr
  9. [B1] combinar com alguém fazer algo mais tarde
     - example: Ficámos de telefonar assim que tivéssemos uma resposta.
     - frames: ficar de + inf
     - grammar: valency Intr
  10. [B1] ter um custo ou preço de determinado valor
     - example: Com o desconto, o conserto ficou em cem reais.
     - frames: ficar em + quantia; ficar por + quantia
     - collocations: ficar caro; ficar barato
     - grammar: valency Intr
  11. [B1] envolver-se com alguém de maneira amorosa sem assumir um compromisso
     - example: Eles ficaram pela primeira vez na festa de ontem.
     - frames: ficar com alguém
     - labels: formality informal
     - regions: pt-BR mainly
     - grammar: valency Intr
  12. [B2] caber a alguém como tarefa ou responsabilidade
     - example: A organização da festa ficou por minha conta.
     - frames: ficar a cargo de alguém; ficar por conta de alguém; ficar para alguém
     - grammar: valency Intr
  13. [C1] não ir além de certo ponto ou resultado
     - example: A proposta ficou-se pelas boas intenções e nada mudou.
     - frames: ficar-se por algo
     - collocations: ficar-se por aqui; ficar-se pelas aparências
     - regions: pt-PT mainly
     - grammar: valency Refl; note The pronoun marks a limit on what the subject does or achieves.
**Lexeme 2: ficar**, AUX
- grammar: conjugation 1; irregular False
- said: /fi.ˈkaɾ/ (pt-BR), /fi.ˈkaɾ/ (pt-PT), /fi.ˈka/ (pt-BR, casual)
  1. [A2] indicar que uma ação continua ou se repete durante algum tempo
     - example: Fiquei esperando o ônibus até começar a chover.
     - frames: ficar + ger; ficar a + inf
     - grammar: note Brazil usually uses the gerund and Portugal usually uses a with the infinitive.

### 36. fato

**Lexeme 1: fato**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfa.tu/ (pt-BR, fato), /ˈfak.tu/ (pt-PT, facto)
- spellings: fato (pt-BR); facto (pt-PT)
  1. [B1] coisa que realmente aconteceu ou que se sabe ser verdadeira
     - example: O fato de morar longe não me impede de visitar vocês.
     - frames: fato de + inf; fato de que + ind
     - collocations: de fato; fato consumado; apurar os fatos; relatar os fatos; fato histórico; fato real; fato verídico; contra fatos não há argumentos
**Lexeme 2: fato**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfa.tu/ (pt-BR), /ˈfa.tu/ (pt-PT)
  1. [A2] conjunto de casaco e calças ou saia feitos do mesmo tecido
     - example: Vestiu um fato escuro e uma gravata para a entrevista.
     - collocations: fato e gravata; vestir um fato; fato completo; fato escuro; fato de cerimónia; fato por medida
     - regions: pt-PT only, pt-002 only
  2. [B1] roupa feita para ser usada numa certa atividade
     - example: Não te esqueças de levar o fato de banho para a praia.
     - collocations: fato de banho; fato de treino; fato de mergulho; fato de macaco; fato espacial
     - regions: pt-PT only, pt-002 only

### 37. óculos

**Lexeme 1: óculos**, NOUN
- grammar: gender Masc; number Plur; countability Count
- said: /ˈɔ.ku.lus/ (pt-BR), /ˈɔ.ku.luʃ/ (pt-PT)
  1. [A1] armação com lentes que se usa para ver melhor ou proteger os olhos
     - example: Sem os meus óculos, não consigo ler as letras pequenas.
     - collocations: um par de óculos; usar óculos; pôr os óculos; tirar os óculos; óculos de sol; óculos de grau; óculos de leitura; óculos de proteção

### 38. sede

**Lexeme 1: sede**, NOUN
- grammar: gender Fem; countability Mass
- said: /ˈse.dʒi/ (pt-BR), /ˈse.dɨ/ (pt-PT)
- spellings: sede (pt-BR, pt-PT); sêde (pt-BR, pt-PT) [older books only]
  1. [A1] sensação física de vontade ou necessidade de beber algum líquido
     - example: Depois da caminhada, bebemos água para matar a sede.
     - collocations: matar a sede; ter sede; ficar com sede; saciar a sede; morrer de sede; sentir sede
  2. [B2] desejo muito forte de obter algo ou de fazer alguma coisa
     - example: A sede de justiça levou os moradores a exigir respostas.
     - frames: sede de algo; sede de + inf
     - collocations: sede de poder; sede de vingança; sede de justiça; sede de conhecimento
     - labels: figurative True
**Lexeme 2: sede**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈsɛ.dʒi/ (pt-BR), /ˈsɛ.dɨ/ (pt-PT)
- spellings: sede (pt-BR, pt-PT); séde (pt-BR, pt-PT) [older books only]
  1. [B1] local onde funciona a administração principal de uma organização
     - example: A associação transferiu a sede para um prédio perto da estação.
     - frames: sede de algo
     - collocations: transferir a sede; inaugurar a sede; sede social; sede própria; sede regional; sede administrativa
  2. [B2] localidade que serve de centro administrativo de um território
     - example: A ligação entre a aldeia e a sede do concelho melhorou.
     - frames: sede de algo
     - collocations: sede do município; sede do concelho; sede de comarca
  3. [B2] lugar onde se realiza ou se vai realizar um evento
     - example: O país foi escolhido como sede do próximo campeonato mundial.
     - frames: sede de algo; ser sede de algo
  4. [C1] lugar onde se concentra ou se manifesta uma atividade ou função
     - example: Durante séculos, considerou-se o coração a sede das emoções.
     - frames: sede de algo

### 39. ônibus

**Lexeme 1: ônibus**, NOUN
- grammar: gender Masc; countability Count; invariable True; note plural is the same: os ônibus
- said: /ˈo.ni.bus/ (pt-BR), /ˈɔ.ni.buʃ/ (pt-PT)
- spellings: ônibus (pt-BR); ónibus (pt-PT)
  1. [A1] veículo grande que leva muitos passageiros por ruas e estradas
     - example: Pego o ônibus das sete para chegar cedo ao trabalho.
     - collocations: pegar o ônibus; ponto de ônibus; andar de ônibus; ir de ônibus; perder o ônibus; linha de ônibus; motorista de ônibus; passagem de ônibus; ônibus lotado
     - regions: pt-BR mainly

### 40. rapariga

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

### 41. colher

**Lexeme 1: colher**, NOUN
- grammar: gender Fem; countability Count
- said: /ku.ˈʎɛɾ/ (pt-BR), /ku.ˈʎɛɾ/ (pt-PT), /ko.ˈʎɛɾ/ (pt-BR), /ku.ˈʎɛ/ (pt-BR, casual)
  1. [A1] utensílio com uma pequena concha na ponta, usado para comer, mexer ou servir alimentos
     - example: Preciso de uma colher limpa para mexer o molho.
     - collocations: colher de sopa; colher de chá; colher de sobremesa; colher de café; colher de pau
  2. [A2] quantidade de alimento ou líquido que cabe na concha desse utensílio
     - example: Junte duas colheres de açúcar à massa antes de bater.
     - frames: colher de algo
- relations: confusable colher (VERB): spelled the same, but the verb has close /e/ and means to pick or gather
**Lexeme 2: colher**, VERB
- grammar: conjugation 2; valency Tr; irregular False; note stressed o alternates between /o/ in colho and /ɔ/ in colhe
- said: /ko.ˈʎeɾ/ (pt-BR), /ku.ˈʎeɾ/ (pt-PT), /ko.ˈʎe/ (pt-BR, casual)
- forms: colho [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈko.ʎu/ /ˈko.ʎu/; colhes [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈkɔ.ʎis/ /ˈkɔ.ʎɨʃ/; colhe [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈkɔ.ʎi/ /ˈkɔ.ʎɨ/; colhemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /ko.ˈʎe.mus/ /ku.ˈʎe.muʃ/; colhem [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈkɔ.ʎẽj/ /ˈkɔ.ʎɐ̃j/; colhi [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] /ko.ˈʎi/ /ku.ˈʎi/; colheu [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] /ko.ˈʎew/ /ku.ˈʎew/; colha [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈko.ʎɐ/ /ˈko.ʎɐ/; colhido [VerbForm=Part, Tense=Past] /ko.ˈʎi.du/ /ku.ˈʎi.du/
  1. [B1] retirar da planta ou da terra frutos, flores ou produtos agrícolas
     - example: No fim do verão, muitas famílias vão ao campo colher uvas.
     - frames: colher algo
     - collocations: colher frutos; colher flores; colher uvas; colher café
  2. [B2] obter ou reunir dados, declarações ou amostras para estudo ou análise
     - example: Os investigadores foram ao local para colher provas e depoimentos.
     - frames: colher algo
     - collocations: colher informações; colher dados; colher depoimentos; colher provas; colher amostras; colher sangue
  3. [B2] obter resultados ou consequências daquilo que se fez antes
     - example: Depois de anos de esforço, finalmente começamos a colher bons resultados.
     - frames: colher algo
     - collocations: colher os frutos; colher resultados; colher benefícios
     - labels: figurative True
- relations: confusable colher (NOUN): spelled the same, but the noun has open /ɛ/ and means spoon

### 42. haver

**Lexeme 1: haver**, VERB
- grammar: conjugation 2; irregular True
- said: /a.ˈveɾ/ (pt-BR), /ɐ.ˈveɾ/ (pt-PT), /a.ˈve/ (pt-BR, casual)
- forms: hei [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈej/ /ˈɐj/; hás [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈas/ /ˈaʃ/; há [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈa/ /ˈa/; havemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /a.ˈve.mus/ /ɐ.ˈve.muʃ/; hão [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈɐ̃w/ /ˈɐ̃w/; houve [Mood=Ind, Tense=Past, Person=1,3, Number=Sing, VerbForm=Fin] /ˈo.vi/ /ˈo.vɨ/; haja [Mood=Sub, Tense=Pres, Person=1,3, Number=Sing, VerbForm=Fin] /ˈa.ʒɐ/ /ˈa.ʒɐ/; havido [VerbForm=Part, Tense=Past] /a.ˈvi.du/ /ɐ.ˈvi.du/
  1. [A1] existir ou estar presente em algum lugar ou situação
     - example: Ainda há lugares livres na primeira fila.
     - frames: haver algo/alguém
     - collocations: haver vagas; haver espaço; haver necessidade; não haver dúvida
     - grammar: valency Impers; note The standard construction uses the third-person singular
  2. [A2] indicar quanto tempo se passou desde um acontecimento ou o início de algo
     - example: Não vejo meus primos há quase dois anos.
     - frames: haver + expressão de tempo; haver + expressão de tempo que + ind
     - grammar: valency Impers
  3. [A2] acontecer num dado momento ou ao longo de um período
     - example: Houve um acidente na ponte durante a madrugada.
     - frames: haver algo
     - collocations: haver um acidente; haver uma reunião; haver uma discussão; haver um aumento
     - grammar: valency Impers
  4. [C1] ter de lidar com alguém ou enfrentar uma dificuldade
     - example: Se quebrares outra janela, vais haver-te comigo.
     - frames: haver-se com alguém/algo
     - grammar: valency Refl; note The pronoun is an inherent part of the verb in this use
  5. [C2] conseguir para si algo que ainda não se tem
     - example: A cliente recorreu à justiça para haver o dinheiro de volta.
     - frames: haver algo
     - collocations: haver o dinheiro de volta
     - labels: formality formal
     - grammar: valency Tr
  6. [C2] agir ou sair-se de certa maneira diante de uma situação
     - example: Apesar do pouco treino, ela houve-se bem na prova.
     - frames: haver-se + adv
     - collocations: haver-se bem; haver-se mal
     - labels: formality formal
     - grammar: valency Refl; note The pronoun is an inherent part of the verb in this use
**Lexeme 2: haver**, AUX
- grammar: conjugation 2; irregular True
- said: /a.ˈveɾ/ (pt-BR), /ɐ.ˈveɾ/ (pt-PT), /a.ˈve/ (pt-BR, casual)
- forms: hei [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈej/ /ˈɐj/; hás [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈas/ /ˈaʃ/; há [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈa/ /ˈa/; havemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /a.ˈve.mus/ /ɐ.ˈve.muʃ/; hemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /ˈe.mus/ /ˈe.muʃ/ (usually used with de and an infinitive); heis [Mood=Ind, Tense=Pres, Person=2, Number=Plur, VerbForm=Fin] /ˈejs/ /ˈɐjʃ/ (usually used with de and an infinitive); hão [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈɐ̃w/ /ˈɐ̃w/; houve [Mood=Ind, Tense=Past, Person=1,3, Number=Sing, VerbForm=Fin] /ˈo.vi/ /ˈo.vɨ/; haja [Mood=Sub, Tense=Pres, Person=1,3, Number=Sing, VerbForm=Fin] /ˈa.ʒɐ/ /ˈa.ʒɐ/; havido [VerbForm=Part, Tense=Past] /a.ˈvi.du/ /ɐ.ˈvi.du/
  1. [B1] formar tempos compostos que apresentam uma ação ou situação anterior
     - example: Eu já havia fechado a janela quando começou a chover.
     - frames: haver + particípio
     - grammar: note Most common in the imperfect, especially in writing
  2. [B2] indicar que algo é pretendido, esperado ou tido como necessário
     - example: Hei de voltar antes que a noite caia.
     - frames: haver de + inf

### 43. avô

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

### 44. cidadão

**Lexeme 1: cidadão**, NOUN
- grammar: gender Masc; countability Count; note the feminine is cidadã
- said: /si.da.ˈdɐ̃w/ (pt-BR), /si.dɐ.ˈdɐ̃w/ (pt-PT)
- forms: cidadãos [Number=Plur] /si.da.ˈdɐ̃ws/ /si.dɐ.ˈdɐ̃wʃ/
  1. [B1] pessoa que pertence a um Estado e tem nele direitos e deveres
     - example: Todo cidadão tem o direito de votar nas eleições.
     - frames: cidadão de + lugar
     - collocations: cidadão comum; cidadão de bem; cidadão do mundo; cidadão honorário; cidadão estrangeiro; cidadão brasileiro; direitos do cidadão
  2. [C1] pessoa qualquer de quem se fala, em geral um homem
     - example: Não conheço aquele cidadão que está sentado ali na frente.
     - labels: formality informal
- relations: derived_from cidade (NOUN)
**Lexeme 2: cidadão**, ADJ
- grammar: position Attr; comparable False
- said: /si.da.ˈdɐ̃w/ (pt-BR), /si.dɐ.ˈdɐ̃w/ (pt-PT)
- forms: cidadã [Gender=Fem, Number=Sing] /si.da.ˈdɐ̃/ /si.dɐ.ˈdɐ̃/; cidadãos [Gender=Masc, Number=Plur] /si.da.ˈdɐ̃ws/ /si.dɐ.ˈdɐ̃wʃ/; cidadãs [Gender=Fem, Number=Plur] /si.da.ˈdɐ̃s/ /si.dɐ.ˈdɐ̃ʃ/
  1. [C1] que respeita os direitos e deveres de quem vive em sociedade
     - example: A escola quer formar jovens com uma atitude cidadã.
     - collocations: atitude cidadã; consciência cidadã; participação cidadã; comportamento cidadão
     - regions: pt-BR mainly
- relations: derived_from cidadão (NOUN)
