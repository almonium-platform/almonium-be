# Portuguese: entries to check (1 of 3)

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

### 1. escolher

**Lexeme 1: escolher**, VERB
- grammar: conjugation 2; valency Both; irregular False; note stressed o alternates between /o/ in escolho and /ɔ/ in escolhe
- said: /is.ko.ˈʎeɾ/ (pt-BR), /iʃ.ku.ˈʎeɾ/ (pt-PT), /is.ko.ˈʎe/ (pt-BR, casual), /ʃku.ˈʎeɾ/ (pt-PT)
- forms: escolho [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /is.ˈko.ʎu/ /iʃ.ˈko.ʎu/; escolhes [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /is.ˈkɔ.ʎis/ /iʃ.ˈkɔ.ʎɨʃ/; escolhe [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /is.ˈkɔ.ʎi/ /iʃ.ˈkɔ.ʎɨ/; escolhemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /is.ko.ˈʎe.mus/ /iʃ.ku.ˈʎe.muʃ/; escolhem [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /is.ˈkɔ.ʎẽj/ /iʃ.ˈkɔ.ʎɐ̃j/; escolhi [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] /is.ko.ˈʎi/ /iʃ.ku.ˈʎi/; escolheu [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] /is.ko.ˈʎew/ /iʃ.ku.ˈʎew/; escolha [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /is.ˈko.ʎɐ/ /iʃ.ˈko.ʎɐ/; escolhido [VerbForm=Part, Tense=Past] /is.ko.ˈʎi.du/ /iʃ.ku.ˈʎi.du/
  1. [A1] decidir qual das possibilidades se quer ou o que fazer
     - example: Ainda não consegui escolher entre os dois vestidos.
     - frames: escolher algo/alguém; escolher entre algo e algo; escolher + inf
  2. [B2] separar o que se pode aproveitar do que se deve retirar
     - example: Ajuda a escolher o feijão e tira as pedrinhas.
     - frames: escolher algo

### 2. industrial

**Lexeme 1: industrial**, ADJ
- grammar: note same form for masculine and feminine
- said: /ĩ.dus.tɾi.ˈaw/ (pt-BR), /ĩ.duʃ.tɾi.ˈal/ (pt-PT)
  1. [B1] das fábricas e da produção de bens em grande escala
     - example: A cidade cresceu muito depois de abrirem a zona industrial.
     - collocations: zona industrial; setor industrial; produção industrial; revolução industrial; parque industrial; polo industrial; país industrial; resíduos industriais
     - grammar: comparable False
  2. [B2] feito em fábrica, em grande quantidade, e não em casa
     - example: Prefiro o pão da padaria ao pão industrial do supermercado.
     - collocations: pão industrial; produtos industriais; em quantidade industrial
     - opposites: artesanal
- relations: adjective_of indústria (NOUN)
**Lexeme 2: industrial**, NOUN
- grammar: gender Com; countability Count
- said: /ĩ.dus.tɾi.ˈaw/ (pt-BR), /ĩ.duʃ.tɾi.ˈal/ (pt-PT)
  1. [B2] pessoa que é dona ou dirige uma fábrica ou empresa de produção
     - example: Os industriais da região pedem menos impostos ao governo.
     - collocations: grande industrial; industrial têxtil
- relations: derived_from indústria (NOUN); confusable industriário (NOUN): in Brazil an industriário is a factory worker, while an industrial owns or runs the business

### 3. portanto

**Lexeme 1: portanto**, CONJ
- grammar: invariable True
- said: /poɾ.ˈta.tu/ (pt-BR), /puɾ.ˈta.tu/ (pt-PT)
  1. [B1] usado para introduzir uma conclusão ou consequência do que se disse antes
     - example: Choveu a noite toda, portanto a estrada continua fechada.
     - collocations: e portanto

### 4. global

**Lexeme 1: global**, ADJ
- grammar: note same form for masculine and feminine
- said: /ɡlo.ˈbaw/ (pt-BR), /ɡlu.ˈbal/ (pt-PT)
  1. [B1] que tem alcance mundial ou envolve países de vários continentes
     - example: O aquecimento global preocupa cientistas de todos os continentes.
     - opposites: local
  2. [B2] considerado no seu conjunto, sem separar as partes
     - example: Qual é o custo global da obra, com todos os materiais?
     - opposites: parcial
- relations: adjective_of globo (NOUN)

### 5. ciência

**Lexeme 1: ciência**, NOUN
- grammar: gender Fem; countability Both
- said: /si.ˈẽ.sjɐ/ (pt-BR), /ˈsjẽ.sjɐ/ (pt-PT)
- spellings: ciência (pt-BR, pt-PT); sciencia (pt-BR, pt-PT) [older books only]; sciência (pt-PT) [older books only]
  1. [B1] conhecimento construído por meio de observação, estudo e investigação
     - example: A ciência ainda não explica todos os mistérios do universo.
     - grammar: countability Mass
  2. [B1] área de estudo que investiga certas questões com métodos próprios
     - example: A astronomia é a ciência que estuda os astros.
     - grammar: countability Count
  3. [C1] conhecimento ou informação que alguém tem sobre um assunto
     - example: Você tem ciência dos riscos deste tratamento?
     - frames: ciência de algo
     - collocations: ter ciência; tomar ciência; dar ciência
     - labels: formality formal
     - grammar: countability Mass

### 6. marcar

**Lexeme 1: marcar**, VERB
- grammar: conjugation 1; irregular False; note c becomes qu before e (marquei, marque)
- said: /maɾ.ˈkaɾ/ (pt-BR), /mɐɾ.ˈkaɾ/ (pt-PT)
  1. [A2] pôr um sinal em algo para o distinguir ou identificar
     - example: Marque com uma cruz a resposta que considera correta.
     - frames: marcar algo; marcar algo com algo
     - collocations: marcar com uma cruz; marcar a página; marcar a resposta certa
     - grammar: valency Tr
  2. [A2] combinar ou fixar o dia, a hora ou o lugar de algo
     - example: Vou marcar uma consulta com o dentista para a próxima semana.
     - frames: marcar algo; marcar algo com alguém; marcar algo para + data; marcar de + inf
     - collocations: marcar uma consulta; marcar um encontro; marcar uma reunião; marcar a data; marcar hora
     - grammar: valency Tr; note marcar de + inf (marcamos de sair) is mainly Brazilian and informal
  3. [B1] fazer entrar a bola na baliza ou somar pontos num jogo
     - example: Ela marcou três pontos nos últimos segundos da partida.
     - frames: marcar algo
     - collocations: marcar um golo; marcar um gol; marcar pontos; marcar de cabeça
     - grammar: valency Both
  4. [B1] mostrar um valor, uma medida ou a hora, falando de um aparelho
     - example: O relógio da sala marcava meia-noite quando eles chegaram.
     - frames: marcar algo
     - collocations: marcar as horas; marcar o ritmo
     - grammar: valency Tr
  5. [B1] deixar uma impressão forte e duradoura em alguém
     - example: Aquela viagem marcou profundamente a nossa família.
     - frames: marcar alguém/algo
     - collocations: marcar para sempre; marcar profundamente; marcar a vida
     - labels: figurative True
     - grammar: valency Tr
  6. [B2] indicar o início, o fim ou o carácter próprio de um período
     - example: A queda do muro marcou o fim de uma época.
     - frames: marcar algo; ser marcado por algo
     - collocations: marcar o início; marcar o fim; marcar uma época; marcar a história
     - grammar: valency Tr
  7. [B1] introduzir os algarismos de um número de telefone para ligar
     - example: Marquei o número errado e falei com um desconhecido.
     - frames: marcar algo
     - collocations: marcar o número
     - regions: pt-BR mainly
     - grammar: valency Tr
- relations: derived_from marca (NOUN)

### 7. inimigo

**Lexeme 1: inimigo**, NOUN
- grammar: gender Masc; countability Count; note feminine inimiga
- said: /i.ni.ˈmi.ɡu/ (pt-BR), /i.ni.ˈmi.ɡu/ (pt-PT)
- forms: inimiga [Gender=Fem, Number=Sing] /i.ni.ˈmi.ɡɐ/ /i.ni.ˈmi.ɡɐ/
  1. [B1] país, exército ou grupo contra o qual se luta numa guerra
     - example: As tropas resistiram durante semanas aos ataques do inimigo.
     - collocations: atacar o inimigo; derrotar o inimigo; enfrentar o inimigo; render-se ao inimigo
     - grammar: note usually singular with the definite article for the whole opposing side
     - opposites: aliado
  2. [B2] aquilo que prejudica ou se opõe a alguma coisa
     - example: O sedentarismo é um grande inimigo da saúde.
     - frames: inimigo de algo
     - labels: figurative True
**Lexeme 2: inimigo**, ADJ
- said: /i.ni.ˈmi.ɡu/ (pt-BR), /i.ni.ˈmi.ɡu/ (pt-PT)
  1. [B1] que pertence ao lado contrário numa guerra ou num conflito
     - example: Os soldados entraram em território inimigo ao amanhecer.
     - collocations: território inimigo; tropas inimigas; linhas inimigas; fogo inimigo; forças inimigas
     - grammar: comparable False; position Attr, mainly
     - opposites: aliado
  2. [B2] que tem ódio a alguém ou se opõe a alguma coisa
     - example: Os dois países foram inimigos durante quase um século.
     - frames: inimigo de algo/alguém
     - opposites: amigo

### 8. ferreira

**Lexeme 1: ferreira**, NOUN
- grammar: gender Fem; countability Count
- said: /fe.ˈʁej.ɾɐ/ (pt-BR), /fɨ.ˈʁɐj.ɾɐ/ (pt-PT), /fe.ˈʁe.ɾɐ/ (pt-BR, casual)
  1. [C1] mulher que trabalha o metal a quente, fazendo e consertando objetos
     - example: A ferreira da aldeia ainda faz ferraduras para os cavalos.
  2. [C2] peixe do mar, prateado e com riscas escuras verticais
     - example: Comprámos ferreiras frescas no mercado para grelhar ao jantar.
     - labels: rare True
- relations: feminine_of ferreiro (NOUN), for sense 1 only

### 9. gelo

**Lexeme 1: gelo**, NOUN
- grammar: gender Masc; countability Mass
- said: /ˈʒe.lu/ (pt-BR), /ˈʒe.lu/ (pt-PT)
  1. [A2] água que ficou sólida por causa de temperatura muito baixa
     - example: Depois da discussão, ela me deu um gelo a semana inteira.
     - collocations: cubo de gelo; pedra de gelo; com gelo; sem gelo; bloco de gelo; camada de gelo; patinação no gelo; frio como gelo
  2. [B2] atitude fria e distante para com alguém; falta de calor humano
     - example: Coloque mais gelo no copo, porque o refrigerante está quente.
     - collocations: quebrar o gelo; dar um gelo
     - labels: figurative True

### 10. atriz

**Lexeme 1: atriz**, NOUN
- grammar: gender Fem; countability Mass
- said: /a.ˈtɾis/ (pt-BR), /ɐ.ˈtɾiʃ/ (pt-PT)
- spellings: atriz (pt-BR, pt-PT); actriz (pt-PT) [older books only]
  1. [A2] mulher que interpreta papéis no teatro, no cinema ou na televisão
     - example: A minha irmã quer ser atriz desde pequena.
     - collocations: melhor atriz; atriz principal; atriz de cinema; atriz de teatro; atriz de novela
- relations: feminine_of ator (NOUN)
