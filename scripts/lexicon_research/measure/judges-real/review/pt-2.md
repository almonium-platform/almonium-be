# Portuguese: entries to check (2 of 3)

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

### 11. beira

**Lexeme 1: beira**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈbej.ɾɐ/ (pt-BR), /ˈbɐj.ɾɐ/ (pt-PT)
  1. [B1] parte de um lugar ou objeto junto ao seu limite
     - example: Gostamos de passear à beira do rio ao fim da tarde.
     - frames: beira de algo; à beira de algo
     - collocations: beira do rio; beira da estrada; beira da cama; beira do precipício; beira da piscina
  2. [B2] ponto muito próximo de uma situação, geralmente má
     - example: A empresa está à beira da falência há meses.
     - frames: à beira de algo; à beira de + inf
     - collocations: à beira da morte; à beira da falência; à beira das lágrimas; à beira de um ataque de nervos; à beira do abismo
     - labels: figurative True
     - grammar: note used in the phrase à beira de

### 12. amanhã

**Lexeme 1: amanhã**, ADV
- said: /a.mɐ̃.ˈɲɐ̃/ (pt-BR), /ɐ.mɐ.ˈɲɐ̃/ (pt-PT)
  1. [A1] no dia que vem logo depois de hoje
     - example: Amanhã vou acordar cedo para ir ao médico.
     - collocations: depois de amanhã; amanhã de manhã; amanhã à noite; amanhã cedo; até amanhã; deixar para amanhã
     - opposites: ontem
  2. [B1] num tempo futuro, próximo ou ainda indefinido
     - example: Hoje estudamos para que amanhã possamos ter mais escolhas.
     - labels: figurative True
**Lexeme 2: amanhã**, NOUN
- grammar: gender Masc; number Sing; countability Mass
- said: /a.mɐ̃.ˈɲɐ̃/ (pt-BR), /ɐ.mɐ.ˈɲɐ̃/ (pt-PT)
  1. [B2] o tempo que ainda está para vir
     - example: Ninguém sabe o que o amanhã nos reserva.
     - collocations: o dia de amanhã; pensar no amanhã; um amanhã melhor

### 13. férias

**Lexeme 1: férias**, NOUN
- grammar: gender Fem; number Plur
- said: /ˈfɛ.ɾjas/ (pt-BR), /ˈfɛ.ɾjɐʃ/ (pt-PT)
  1. [A1] período em que se interrompe o trabalho ou as aulas para descansar
     - example: Este ano vamos passar as férias numa pequena aldeia na serra.
     - collocations: estar de férias; tirar férias; entrar de férias; sair de férias; ir de férias; passar as férias; boas férias; férias de verão; férias escolares; férias grandes

### 14. shopping

**Lexeme 1: shopping**, NOUN
- grammar: gender Masc; note English loanword; plural shoppings
- said: /ˈʃɔ.pĩ/ (pt-BR), /ˈʃɔ.pĩ/ (pt-PT)
  1. [A2] grande edifício fechado com muitas lojas, restaurantes e serviços
     - example: Vamos encontrar os amigos no shopping depois da aula.
     - collocations: ir ao shopping; passear no shopping; praça de alimentação do shopping
     - regions: pt-BR mainly
     - grammar: countability Count
  2. [B1] atividade de percorrer lojas para ver e comprar coisas
     - example: No sábado, costumo fazer shopping com a minha irmã.
     - collocations: fazer shopping; ir de shopping
     - labels: formality informal
     - regions: pt-PT mainly
     - grammar: countability Mass

### 15. atualização

**Lexeme 1: atualização**, NOUN
- grammar: gender Fem; countability Both
- said: /a.tu.a.li.za.ˈsɐ̃w/ (pt-BR), /a.tu.ɐ.li.zɐ.ˈsɐ̃w/ (pt-PT)
- spellings: atualização (pt-BR, pt-PT); actualização (pt-PT) [older books only]
  1. [B1] mudança que põe algo de acordo com a informação ou a situação mais recente
     - example: Precisamos fazer a atualização dos dados de todos os clientes.
     - frames: atualização de algo
     - collocations: fazer a atualização; atualização de dados; curso de atualização; atualização monetária; atualização salarial; atualização constante
  2. [B1] nova versão de um programa que corrige ou melhora a anterior
     - example: Instale a atualização para corrigir as falhas de segurança.
     - collocations: instalar uma atualização; atualização de software; atualização automática; baixar uma atualização; descarregar uma atualização; atualização de segurança
     - grammar: countability Count
- relations: verbal_noun_of atualizar (VERB)

### 16. apoiar

**Lexeme 1: apoiar**, VERB
- grammar: conjugation 1; irregular False; note stressed o is open /ɔ/ in apoio, apoia, apoie
- said: /a.po.ˈjaɾ/ (pt-BR), /ɐ.pu.ˈjaɾ/ (pt-PT)
- forms: apoio [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /a.ˈpɔ.ju/ /ɐ.ˈpɔ.ju/; apoias [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /a.ˈpɔ.jɐs/ /ɐ.ˈpɔ.jɐʃ/; apoia [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /a.ˈpɔ.jɐ/ /ɐ.ˈpɔ.jɐ/; apoiamos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /a.po.ˈjɐ̃.mus/ /ɐ.pu.ˈjɐ.muʃ/; apoiam [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /a.ˈpɔ.jɐ̃w/ /ɐ.ˈpɔ.jɐ̃w/; apoiei [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] /a.po.ˈjej/ /ɐ.pu.ˈjɐj/; apoiou [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] /a.po.ˈjo/ /ɐ.pu.ˈjo/; apoie [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /a.ˈpɔ.ji/ /ɐ.ˈpɔ.jɨ/; apoiado [VerbForm=Part, Tense=Past] /a.po.ˈja.du/ /ɐ.pu.ˈja.du/
  1. [A2] dar ajuda, incentivo ou concordância a uma pessoa, ideia ou causa
     - example: Os meus pais sempre me apoiaram quando decidi mudar de curso.
     - frames: apoiar alguém; apoiar algo; apoiar alguém em algo
     - collocations: apoiar uma proposta; apoiar um candidato; apoiar uma decisão; apoiar uma causa; apoiar financeiramente; apoiar incondicionalmente; apoiar totalmente
     - grammar: valency Tr
  2. [B1] pôr uma coisa sobre outra para que fique firme ou descanse
     - example: Não apoies os cotovelos na mesa durante o jantar.
     - frames: apoiar algo em algo; apoiar algo sobre algo; apoiar algo contra algo
     - collocations: apoiar a cabeça; apoiar os cotovelos; apoiar os pés
     - grammar: valency Tr
  3. [B1] segurar-se ou encostar o corpo em algo para não cair
     - example: O velhinho apoiava-se numa bengala para atravessar a rua.
     - frames: apoiar-se em algo/alguém
     - grammar: valency Refl
  4. [B2] ter algo como base ou fundamento
     - example: A conclusão do relatório apoia-se em dados recolhidos durante anos.
     - frames: apoiar-se em algo
     - labels: figurative True
     - grammar: valency Refl

### 17. porquê

**Lexeme 1: porquê**, NOUN
- grammar: gender Masc; countability Count; note usually with the article: o porquê
- said: /poɾ.ˈke/ (pt-BR), /puɾ.ˈke/ (pt-PT)
  1. [B1] razão ou causa pela qual algo acontece ou se faz
     - example: Ninguém conseguiu explicar o porquê da sua decisão.
     - frames: o porquê de algo
     - collocations: explicar o porquê; saber o porquê; entender o porquê; perguntar o porquê; os porquês
- relations: confusable porque (CONJ): porque (because) and o porquê (the reason) sound alike and differ only in the accent and stress
**Lexeme 2: porquê**, ADV
- grammar: note used at the end of a question or alone; elsewhere in a question pt-PT writes porque
- said: /puɾ.ˈke/ (pt-PT), /poɾ.ˈke/ (pt-BR)
- spellings: porquê (pt-PT); por quê (pt-BR)
  1. [A1] usado para perguntar a razão ou o motivo de algo
     - example: Disseste que não vinhas à festa, mas não explicaste porquê.
- relations: confusable porque (CONJ): the question word at the end of a sentence has an accent (porquê), while the conjunction because (porque) has none

### 18. cura

**Lexeme 1: cura**, NOUN
- grammar: gender Fem; countability Both
- said: /ˈku.ɾɐ/ (pt-BR), /ˈku.ɾɐ/ (pt-PT)
  1. [B1] recuperação da saúde ou meio que acaba com uma doença
     - example: Os cientistas ainda procuram a cura para esta doença rara.
     - frames: cura de algo; cura para algo
     - collocations: encontrar a cura; descobrir a cura; não ter cura; cura definitiva; cura milagrosa
  2. [C1] processo de secar, salgar ou deixar amadurecer um alimento para o conservar
     - example: Este queijo precisa de seis meses de cura numa cave fresca.
     - collocations: tempo de cura
     - grammar: countability Mass
- relations: derived_from curar (VERB)
**Lexeme 2: cura**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈku.ɾɐ/ (pt-BR), /ˈku.ɾɐ/ (pt-PT)
  1. [C1] padre responsável pelos fiéis de uma paróquia
     - example: Todos os domingos, o cura da aldeia celebrava a missa cedo.
- relations: confusable cura (NOUN): o cura (the priest) is masculine, while a cura (the cure) is feminine

### 19. esposa

**Lexeme 1: esposa**, NOUN
- grammar: gender Fem; countability Count
- said: /is.ˈpo.zɐ/ (pt-BR), /iʃ.ˈpo.zɐ/ (pt-PT)
  1. [A2] mulher unida a outra pessoa pelo casamento
     - example: Vou jantar fora com a minha esposa no sábado.
     - frames: esposa de alguém
     - collocations: futura esposa; primeira esposa; esposa dedicada; esposa fiel
     - grammar: note in Portugal 'mulher' is the more usual word, 'esposa' sounds more formal
- relations: feminine_of esposo (NOUN); confusable algemas (NOUN): Spanish 'esposas' also means handcuffs, but Portuguese 'esposas' means only wives; handcuffs are 'algemas'

### 20. qualquer

**Lexeme 1: qualquer**, DET
- grammar: irregular True; note same form for masculine and feminine; plural quaisquer
- said: /kwaw.ˈkɛɾ/ (pt-BR), /kwal.ˈkɛɾ/ (pt-PT)
- forms: quaisquer [Number=Plur] /kwajs.ˈkɛɾ/ /kwajʃ.ˈkɛɾ/
  1. [A2] indica uma pessoa ou coisa, sem importar qual, entre todas as possíveis
     - example: Pode me ligar a qualquer hora do dia ou da noite.
     - collocations: qualquer coisa; qualquer pessoa; a qualquer hora; a qualquer momento; em qualquer lugar; de qualquer forma; de qualquer maneira; qualquer dia
  2. [B1] indica algo não especificado, comum e sem importância especial
     - example: Hoje não é um dia qualquer, é o nosso aniversário.
     - frames: um + nome + qualquer
     - collocations: um dia qualquer; uma coisa qualquer; um lugar qualquer
     - grammar: note after the noun, usually with um or uma
  3. [B1] usado em frases negativas com o sentido de nenhum
     - example: Ele saiu da reunião sem dar qualquer explicação.
     - collocations: sem qualquer dúvida; sem qualquer problema
     - grammar: note after sem or a negative verb
**Lexeme 2: qualquer**, PRON
- grammar: irregular True; note same form for masculine and feminine; plural quaisquer
- said: /kwaw.ˈkɛɾ/ (pt-BR), /kwal.ˈkɛɾ/ (pt-PT)
- forms: quaisquer [Number=Plur] /kwajs.ˈkɛɾ/ /kwajʃ.ˈkɛɾ/
  1. [B1] uma pessoa ou coisa, sem importar qual, entre várias
     - example: Qualquer dos dois caminhos leva ao centro da cidade.
     - frames: qualquer de algo/alguém
**Lexeme 3: qualquer**, NOUN
- grammar: gender Com; countability Count; irregular True
- said: /kwaw.ˈkɛɾ/ (pt-BR), /kwal.ˈkɛɾ/ (pt-PT)
- forms: quaisquer [Number=Plur] /kwajs.ˈkɛɾ/ /kwajʃ.ˈkɛɾ/
  1. [C1] pessoa sem importância, valor ou posição social
     - example: Não me trate como se eu fosse um qualquer.
     - labels: attitude derogatory, formality informal
     - grammar: note usually with um or uma
