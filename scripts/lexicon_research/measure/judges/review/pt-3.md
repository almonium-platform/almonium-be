# Portuguese: entries to check (3 of 3)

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

### 21. lua

**Lexeme 1: lua**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈlu.ɐ/ (pt-BR), /ˈlu.ɐ/ (pt-PT)
  1. [A1] corpo celeste que gira em torno da Terra e brilha à noite
     - example: Hoje a lua está tão clara que nem precisamos de lanterna.
     - collocations: lua cheia; lua nova; lua crescente; lua minguante; luz da lua; noite de lua; eclipse da lua
     - grammar: number Sing, mainly; note often written Lua, with a capital, in astronomy
  2. [B1] corpo celeste natural que gira em torno de um planeta
     - example: Alguns planetas do sistema solar têm dezenas de luas.

### 22. qual

**Lexeme 1: qual**, PRON
- grammar: note same form for masculine and feminine
- said: /ˈkwaw/ (pt-BR), /ˈkwal/ (pt-PT)
- forms: quais [Number=Plur] /ˈkwajs/ /ˈkwajʃ/
  1. [A1] usado para perguntar por um ou mais elementos entre vários possíveis
     - example: Não sei bem qual destes casacos fica melhor em mim.
     - frames: qual de algo; qual é algo
     - grammar: note also in indirect questions: não sei qual escolher
  2. [B1] usado para retomar um nome já mencionado e introduzir uma oração sobre ele
     - example: Esta é a empresa para a qual trabalho há dez anos.
     - collocations: o qual; a qual; no qual; do qual; pelo qual
     - grammar: note always after the definite article (o qual, a qual, os quais, as quais), often with a preposition
**Lexeme 2: qual**, CONJ
- grammar: invariable True
- said: /ˈkwaw/ (pt-BR), /ˈkwal/ (pt-PT)
  1. [C1] usado para comparar, com o sentido de como ou do mesmo modo que
     - example: O menino corria pela praia qual pássaro livre ao vento.
     - collocations: tal qual; tal e qual
     - labels: style literary
**Lexeme 3: qual**, INTJ
- said: /ˈkwaw/ (pt-BR), /ˈkwal/ (pt-PT)
  1. [B2] usado para negar ou mostrar que não se acredita no que foi dito
     - example: Qual nada, ele nunca pediu desculpa a ninguém!
     - collocations: qual nada; qual o quê
     - labels: formality informal

### 23. turismo

**Lexeme 1: turismo**, NOUN
- grammar: gender Masc; countability Mass
- said: /tu.ˈɾiz.mu/ (pt-BR), /tu.ˈɾiʒ.mu/ (pt-PT)
  1. [A2] atividade de viajar e visitar outros lugares por prazer ou lazer
     - example: Muitos estrangeiros vêm fazer turismo nesta região durante o verão.
     - collocations: fazer turismo; turismo rural; turismo de massa; turismo sustentável; turismo de negócios; turismo cultural
  2. [B1] setor da economia que oferece serviços a quem viaja e visita lugares
     - example: O turismo é a principal fonte de emprego da ilha.
     - collocations: setor do turismo; indústria do turismo; agência de turismo; posto de turismo; secretaria de turismo; ministério do turismo

### 24. vitória

**Lexeme 1: vitória**, NOUN
- grammar: gender Fem; countability Count
- said: /vi.ˈtɔ.ɾjɐ/ (pt-BR), /vi.ˈtɔ.ɾjɐ/ (pt-PT)
  1. [A2] resultado de vencer um jogo, uma batalha ou uma disputa
     - example: Os torcedores comemoraram a vitória nas ruas da cidade até de manhã.
     - frames: vitória sobre alguém/algo; vitória contra alguém/algo
     - collocations: pequena vitória; vitória pessoal
     - opposites: derrota
  2. [B1] sucesso alcançado depois de superar uma dificuldade ou um problema
     - example: Sair do hospital sem ajuda já é uma grande vitória para ela.
     - frames: vitória sobre algo
     - collocations: conquistar uma vitória; obter uma vitória; cantar vitória; garantir a vitória; comemorar a vitória; vitória esmagadora; vitória apertada; vitória fácil
     - labels: figurative True

### 25. policial

**Lexeme 1: policial**, ADJ
- grammar: comparable False
- said: /po.li.ˈsjaw/ (pt-BR), /pu.li.ˈsjal/ (pt-PT)
  1. [B1] das forças que mantêm a ordem pública e combatem o crime
     - example: Houve uma operação policial no bairro durante a noite.
  2. [B1] que conta ou desenvolve uma história de crime e investigação
     - example: Adoro ler romances policiais antes de dormir.
- relations: adjective_of polícia (NOUN)
**Lexeme 2: policial**, NOUN
- grammar: gender Com; countability Count
- said: /po.li.ˈsjaw/ (pt-BR), /pu.li.ˈsjal/ (pt-PT)
  1. [A2] agente encarregado de manter a ordem pública e combater o crime
     - example: Uma policial nos ajudou a encontrar a estação.
     - regions: pt-BR mainly
- relations: derived_from polícia (NOUN); confusable polícia (NOUN): in Portugal a police officer is usually called 'um polícia', while Brazil says 'um policial'
**Lexeme 3: policial**, NOUN
- grammar: gender Masc; countability Count
- said: /po.li.ˈsjaw/ (pt-BR), /pu.li.ˈsjal/ (pt-PT)
  1. [B2] obra de ficção que acompanha um crime e a sua investigação
     - example: Li um policial e só descobri o culpado na última página.

### 26. doente

**Lexeme 1: doente**, ADJ
- grammar: note same form for masculine and feminine
- said: /do.ˈẽ.tʃi/ (pt-BR), /du.ˈẽ.tɨ/ (pt-PT)
  1. [A1] que tem uma doença ou não se sente bem de saúde
     - example: Hoje não vou à escola porque estou doente.
     - frames: doente de algo
     - collocations: ficar doente; estar doente; cair doente; gravemente doente; doente do coração
     - opposites: saudável
  2. [B2] que gosta tanto de algo que chega ao exagero
     - example: O meu irmão é doente por futebol e não perde nenhum jogo.
     - frames: doente por algo/alguém
     - labels: formality formal, figurative True
**Lexeme 2: doente**, NOUN
- grammar: gender Com; countability Count
- said: /do.ˈẽ.tʃi/ (pt-BR), /du.ˈẽ.tɨ/ (pt-PT)
  1. [A2] pessoa que tem uma doença, sobretudo a que está em tratamento
     - example: A enfermeira passa a noite a cuidar dos doentes da enfermaria.
     - collocations: doente terminal; doente mental; tratar um doente; visitar um doente
- relations: confusable paciente (NOUN): in Portugal a patient in hospital is usually 'um doente', while Brazil more often says 'um paciente'

### 27. verão

**Lexeme 1: verão**, NOUN
- grammar: gender Masc; countability Count
- said: /ve.ˈɾɐ̃w/ (pt-BR), /vɨ.ˈɾɐ̃w/ (pt-PT)
- forms: verãos [Number=Plur]
  1. [A1] estação mais quente do ano, entre a primavera e o outono
     - example: Todos os anos passamos o verão numa casa perto da praia.
     - collocations: férias de verão; horário de verão; em pleno verão; passar o verão; verão passado; roupa de verão
     - opposites: inverno

### 28. vaga

**Lexeme 1: vaga**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈva.ɡɐ/ (pt-BR), /ˈva.ɡɐ/ (pt-PT)
  1. [B1] lugar ainda livre num emprego, curso ou grupo, que alguém pode ocupar
     - example: A empresa abriu uma vaga para engenheiro no mês passado.
     - frames: vaga para alguém/algo; vaga de algo; vaga em algo
     - collocations: abrir uma vaga; preencher uma vaga; candidatar-se a uma vaga; concorrer a uma vaga; vaga de emprego; ocupar uma vaga; disputar uma vaga; não há vagas
  2. [B1] espaço marcado onde se pode estacionar um carro
     - example: Demorei vinte minutos para achar uma vaga perto do mercado.
     - collocations: vaga de estacionamento; vaga de garagem; achar uma vaga; procurar uma vaga
     - regions: pt-PT mainly
  3. [B2] aumento súbito de algo que aparece em grande quantidade durante algum tempo
     - example: Uma vaga de calor vai atingir todo o país esta semana.
     - frames: vaga de algo
     - collocations: vaga de calor; vaga de frio; vaga de assaltos; vaga de protestos; vaga de fundo
     - labels: figurative True
     - regions: pt-PT mainly
  4. [C1] onda grande e forte do mar
     - example: As vagas batiam com força contra as rochas do cais.
     - labels: style literary
- relations: derived_from vago (ADJ), for sense 1, 2 only

### 29. chocolate

**Lexeme 1: chocolate**, NOUN
- grammar: gender Masc
- said: /ʃo.ko.ˈla.tʃi/ (pt-BR), /ʃu.ku.ˈla.tɨ/ (pt-PT)
  1. [A1] alimento doce feito de cacau e açúcar, muitas vezes com leite
     - example: Depois do almoço, como sempre um quadradinho de chocolate amargo.
     - collocations: chocolate quente; tomar um chocolate; chávena de chocolate; xícara de chocolate
     - grammar: countability Mass, mainly
  2. [A2] bebida feita com cacau e leite, geralmente servida quente
     - example: Nas tardes frias, gosto de tomar um chocolate bem quente.
     - collocations: chocolate ao leite; chocolate amargo; chocolate branco; chocolate negro; chocolate meio amargo; barra de chocolate; tablete de chocolate; bolo de chocolate; caixa de chocolates
     - grammar: countability Both

### 30. bonito

**Lexeme 1: bonito**, ADJ
- said: /bo.ˈni.tu/ (pt-BR), /bu.ˈni.tu/ (pt-PT)
  1. [A1] que é agradável de ver ou de ouvir
     - example: Hoje está um dia bonito para passear no parque.
     - collocations: dia bonito; rapaz bonito; menina bonita; paisagem bonita; voz bonita; achar bonito
     - opposites: feio
  2. [B1] moralmente bom, generoso e digno de admiração
     - example: Foi um gesto muito bonito ajudar a vizinha doente.
     - collocations: gesto bonito; atitude bonita; bonita amizade
     - opposites: feio
  3. [B2] usado para mostrar desaprovação de algo que alguém fez
     - example: Muito bonito, chegaste outra vez atrasado ao jantar!
     - labels: attitude ironic
     - grammar: position Pred, mainly; note often in exclamations: que bonito!, muito bonito!
  4. [B2] de tamanho ou valor considerável
     - example: Ela ganhou uma bonita soma com a venda da casa.
     - collocations: bonita soma; bonita quantia
     - grammar: position Attr; note usually before the noun
**Lexeme 2: bonito**, ADV
- said: /bo.ˈni.tu/ (pt-BR), /bu.ˈni.tu/ (pt-PT)
  1. [B1] de modo agradável de ver ou ouvir; muito bem
     - example: O time jogou bonito e venceu com facilidade.
     - collocations: jogar bonito; fazer bonito; cantar bonito
     - labels: formality informal
     - regions: pt-BR mainly
**Lexeme 3: bonito**, NOUN
- grammar: gender Masc; countability Count
- said: /bo.ˈni.tu/ (pt-BR), /bu.ˈni.tu/ (pt-PT)
  1. [C1] peixe do mar parecido com um atum pequeno, de dorso listrado
     - example: Os pescadores trouxeram vários bonitos no barco esta manhã.
