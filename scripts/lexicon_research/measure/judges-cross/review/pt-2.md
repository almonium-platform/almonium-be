# Portuguese: entries to check (2 of 6)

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

### 12. avô

**Lexeme 1: avô**, NOUN
- grammar: gender Masc; countability Count; note plural avôs for grandfathers; os avós for grandparents
- said: /a.ˈvo/ (pt-BR), /ɐ.ˈvo/ (pt-PT)
  1. [A1] pai do pai ou da mãe de alguém
     - example: Visito o meu avô materno todos os domingos à tarde.
     - collocations: avô paterno; avô materno
- relations: confusable avó (NOUN): avô has a closed /o/ and means grandfather, while avó has an open /ɔ/ and means grandmother

### 13. rapariga

**Lexeme 1: rapariga**, NOUN
- grammar: gender Fem; countability Count
- said: /ʁa.pa.ˈɾi.ɡɐ/ (pt-BR), /ʁɐ.pɐ.ˈɾi.ɡɐ/ (pt-PT)
  1. [A1] pessoa do sexo feminino na infância, na adolescência ou no início da idade adulta
     - example: Quando era rapariga, passava as férias em casa dos avós.
     - collocations: grupo de raparigas; rapariga nova; desde rapariga
     - regions: pt-PT mainly, pt-002 mainly
  2. [B2] mulher que oferece serviços sexuais em troca de dinheiro
     - example: No romance, a rapariga escolhe os clientes com muito cuidado.
     - labels: attitude derogatory
     - regions: pt-BR mainly
  3. [C1] mulher com quem alguém mantém uma relação amorosa fora do casamento
     - example: Ele tinha uma rapariga e escondia isso da esposa.
     - labels: attitude derogatory
     - regions: pt-BR mainly
  4. [B2] mulher com quem alguém tem uma relação amorosa de namoro
     - example: A minha rapariga e eu fazemos dois anos de namoro amanhã.
     - labels: formality informal
     - regions: pt-PT mainly
- relations: feminine_of raparigo (NOUN), for sense 1 only

### 14. haver

**Lexeme 1: haver**, VERB
- grammar: conjugation 2; irregular True; note impersonal senses are used only in the third person singular: há, havia, houve
- said: /a.ˈveɾ/ (pt-BR), /ɐ.ˈveɾ/ (pt-PT), /a.ˈve/ (pt-BR, casual)
- forms: hei [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈej/ /ˈɐj/; hás [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈas/ /ˈaʃ/; há [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈa/ /ˈa/; havemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /a.ˈve.mus/ /ɐ.ˈve.muʃ/; hão [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈɐ̃w/ /ˈɐ̃w/; houve [Mood=Ind, Tense=Past, Person=1,3, Number=Sing, VerbForm=Fin] /ˈo.vi/ /ˈo.vɨ/; haja [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈa.ʒɐ/ /ˈa.ʒɐ/; havido [VerbForm=Part, Tense=Past] /a.ˈvi.du/ /ɐ.ˈvi.du/
  1. [A1] existir ou estar presente em algum lugar ou situação
     - example: Há três quartos e uma cozinha grande neste apartamento.
     - frames: haver algo/alguém
     - collocations: não há dúvida; não há problema; não há remédio; há quem diga; haver necessidade; haver possibilidade
     - grammar: valency Impers
  2. [A2] ter passado certo tempo desde que algo aconteceu ou começou
     - example: Moramos nesta rua há mais de vinte anos.
     - frames: haver algo; haver algo que + ind
     - collocations: há muito tempo; há pouco tempo; há anos; há tempos; há quanto tempo
     - grammar: valency Impers; note usually in the present (há) or the imperfect (havia)
  3. [A2] acontecer ou realizar-se em certo lugar ou momento
     - example: Amanhã não haverá aulas por causa da greve.
     - frames: haver algo
     - collocations: haver um acidente; haver aula; haver festa; haver reunião; haja o que houver
     - grammar: valency Impers
  4. [B2] ser necessário ou obrigatório fazer alguma coisa
     - example: Há que ter paciência com quem está a aprender.
     - frames: haver que + inf
     - regions: pt-PT mainly
     - grammar: valency Impers
  5. [C1] prestar contas a alguém ou enfrentar a reação dessa pessoa
     - example: Quem estragar o trabalho terá de se haver comigo.
     - frames: haver-se com alguém
     - grammar: valency Refl; reflexive True; note conjugated in every person in this sense
- relations: confusable ter (VERB), for sense 1, 3 only: in Brazilian speech 'ter' usually replaces 'haver' for 'there is' (tem muita gente), which formal writing avoids
**Lexeme 2: haver**, AUX
- grammar: conjugation 2; irregular True
- said: /a.ˈveɾ/ (pt-BR), /ɐ.ˈveɾ/ (pt-PT), /a.ˈve/ (pt-BR, casual)
- forms: hei [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈej/ /ˈɐj/; hás [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈas/ /ˈaʃ/; há [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈa/ /ˈa/; havemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /a.ˈve.mus/ /ɐ.ˈve.muʃ/; hão [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈɐ̃w/ /ˈɐ̃w/; houve [Mood=Ind, Tense=Past, Person=1,3, Number=Sing, VerbForm=Fin] /ˈo.vi/ /ˈo.vɨ/; haja [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈa.ʒɐ/ /ˈa.ʒɐ/; havido [VerbForm=Part, Tense=Past] /a.ˈvi.du/ /ɐ.ˈvi.du/
  1. [B1] usa-se com o particípio de outro verbo para formar tempos compostos
     - example: Eles já haviam saído quando o telefone tocou.
     - frames: haver + particípio
     - labels: formality formal
     - grammar: note mostly in the imperfect (havia feito); ter is the usual auxiliary in speech
  2. [B2] usa-se para exprimir intenção, certeza ou dever em relação ao futuro
     - example: Um dia hei de voltar a esta cidade.
     - frames: haver de + inf
- relations: confusable ter (AUX), for sense 1 only: ter is the everyday auxiliary of compound tenses (tinha feito); haver in this use is formal or written
**Lexeme 3: haver**, NOUN
- grammar: gender Masc; countability Count
- said: /a.ˈveɾ/ (pt-BR), /ɐ.ˈveɾ/ (pt-PT)
  1. [C1] conjunto dos bens e do dinheiro que uma pessoa possui
     - example: A família vendeu todos os seus haveres para pagar as dívidas.
     - collocations: bens e haveres
     - labels: formality formal
     - grammar: number Plur
  2. [C1] parte de uma conta onde se anota o que se recebe
     - example: Anote esse pagamento na coluna do haver, não na do deve.
     - collocations: deve e haver
     - labels: domain finance
     - opposites: deve
- relations: derived_from haver (VERB)

### 15. colher

**Lexeme 1: colher**, NOUN
- grammar: gender Fem; countability Count
- said: /ko.ˈʎɛɾ/ (pt-BR), /ku.ˈʎɛɾ/ (pt-PT)
  1. [A1] utensílio com cabo e ponta côncava usado para comer, servir ou mexer alimentos
     - example: Mexa o creme com uma colher de pau.
     - collocations: colher de pau; colher de sopa; colher de chá; colher de sobremesa; colher de café; colher de servir
  2. [A2] quantidade de um ingrediente que cabe nesse utensílio
     - example: Junte duas colheres de sopa de farinha à massa.
     - frames: colher de algo
     - collocations: uma colher rasa; uma colher cheia
  3. [C1] ferramenta de lâmina larga e cabo curto usada para espalhar argamassa
     - example: O pedreiro espalhou a massa com a colher antes de assentar o tijolo.
     - collocations: colher de pedreiro
**Lexeme 2: colher**, VERB
- grammar: conjugation 2; irregular False; note stressed o alternates between /o/ in colho and /ɔ/ in colhe
- said: /ko.ˈʎeɾ/ (pt-BR), /ku.ˈʎeɾ/ (pt-PT), /ko.ˈʎe/ (pt-BR, casual)
- forms: colho [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin] /ˈko.ʎu/ /ˈko.ʎu/; colhes [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin] /ˈkɔ.ʎis/ /ˈkɔ.ʎɨʃ/; colhe [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈkɔ.ʎi/ /ˈkɔ.ʎɨ/; colhemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin] /ko.ˈʎe.mus/ /ku.ˈʎe.muʃ/; colhem [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin] /ˈkɔ.ʎẽj/ /ˈkɔ.ʎɐ̃j/; colhi [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] /ko.ˈʎi/ /ku.ˈʎi/; colheu [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] /ko.ˈʎew/ /ku.ˈʎew/; colha [Mood=Sub, Tense=Pres, Person=1,3, Number=Sing, VerbForm=Fin] /ˈko.ʎɐ/ /ˈko.ʎɐ/; colhido [VerbForm=Part, Tense=Past] /ko.ˈʎi.du/ /ku.ˈʎi.du/
  1. [A2] tirar da terra ou das plantas aquilo que se quer aproveitar
     - example: Vamos colher as uvas antes que comece a chover.
     - frames: colher algo; colher algo de algo
     - collocations: colher flores; colher frutos; colher café; colher uvas; colher à mão
     - grammar: valency Tr
  2. [B2] obter informações ou amostras diretamente de uma fonte
     - example: A repórter colheu depoimentos dos moradores que viram o acidente.
     - frames: colher algo; colher algo de alguém/algo
     - collocations: colher depoimentos; colher informações; colher assinaturas; colher amostras; colher sangue
     - grammar: valency Tr
  3. [B2] receber os resultados de algo que se fez
     - example: Começamos agora a colher os frutos de tantos anos de estudo.
     - frames: colher algo
     - collocations: colher os frutos; colher os benefícios; colher bons resultados; colher o que se semeia
     - labels: figurative True
     - grammar: valency Tr
  4. [C1] atingir alguém ou algo com força ao passar
     - example: O carro saiu da estrada e colheu dois ciclistas.
     - frames: colher alguém/algo
     - grammar: valency Tr
  5. [C1] atingir alguém num momento em que não está preparado
     - example: A notícia do encerramento da fábrica colheu todos de surpresa.
     - frames: colher alguém de surpresa; colher alguém desprevenido
     - collocations: colher de surpresa; colher de improviso
     - labels: figurative True
     - grammar: valency Tr
  6. [C2] ter força suficiente para convencer quem ouve
     - example: Esse argumento não colhe diante das provas apresentadas.
     - grammar: valency Intr; note often used in the negative about an argument or explanation

### 16. óculos

**Lexeme 1: óculos**, NOUN
- grammar: gender Masc; number Plur; countability Count; note plural agreement even for one pair (os meus óculos); 'o óculos' is heard in Brazil but is nonstandard
- said: /ˈɔ.ku.lus/ (pt-BR), /ˈɔ.ku.luʃ/ (pt-PT)
  1. [A2] par de lentes presas numa armação, usado diante dos olhos para ver melhor ou protegê-los
     - example: Esqueci os meus óculos em casa e não consigo ler nada.
     - collocations: usar óculos; pôr os óculos; tirar os óculos; óculos de sol; óculos escuros; óculos de grau; óculos graduados; óculos de leitura; óculos de proteção; armação dos óculos

### 17. ônibus

**Lexeme 1: ônibus**, NOUN
- grammar: gender Masc; countability Count; invariable True
- said: /ˈõ.ni.bus/ (pt-BR), /ˈɔ.ni.buʃ/ (pt-PT)
- spellings: ônibus (pt-BR); ónibus (pt-PT)
  1. [A1] veículo grande com motor que transporta muitos passageiros por ruas ou estradas
     - example: Se corrermos um pouco, ainda conseguimos pegar o último ônibus para casa.
     - collocations: de ônibus; pegar o ônibus; perder o ônibus; subir no ônibus; descer do ônibus; esperar o ônibus; ônibus urbano; ônibus escolar
     - regions: pt-BR only
  2. [C1] carruagem grande puxada por cavalos usada para transportar muitos passageiros
     - example: Dois cavalos puxavam lentamente o ônibus cheio de passageiros pela avenida.
     - labels: time historical

### 18. sede

**Lexeme 1: sede**, NOUN
- grammar: gender Fem; countability Mass; note stressed e is close /e/; sede 'headquarters' has open /ɛ/
- said: /ˈse.dʒi/ (pt-BR), /ˈse.dɨ/ (pt-PT)
  1. [A1] necessidade ou vontade de beber água ou outro líquido
     - example: Depois da corrida, estávamos todos com muita sede.
     - collocations: estar com sede; ter sede; matar a sede; morrer de sede; passar sede; saciar a sede; dar sede
  2. [B2] desejo muito forte de ter ou conseguir alguma coisa
     - example: A sede de vingança não o deixava dormir em paz.
     - frames: sede de algo
     - collocations: sede de vingança; sede de poder; sede de justiça; sede de conhecimento; sede de sangue
     - labels: figurative True
**Lexeme 2: sede**, NOUN
- grammar: gender Fem; countability Count; note stressed e is open /ɛ/; sede 'thirst' has close /e/
- said: /ˈsɛ.dʒi/ (pt-BR), /ˈsɛ.dɨ/ (pt-PT)
  1. [B1] lugar onde funciona a direção principal de uma organização ou empresa
     - example: Trabalhamos para uma organização com sede na capital do país.
     - frames: sede de algo; com sede em + lugar
     - collocations: sede social; sede própria; sede do governo; sede do partido; sede do clube; sede mundial; mudar a sede
  2. [B2] lugar escolhido para receber um grande evento ou competição
     - example: O país foi escolhido como sede do próximo campeonato mundial.
     - frames: sede de algo

### 19. cidadão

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

### 20. fato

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

### 21. ficar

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

### 22. meio

**Lexeme 1: meio**, NOUN
- grammar: gender Masc
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [A1] parte central de um espaço, de um período ou de uma sequência
     - example: A ponte fica no meio do caminho entre as duas aldeias.
     - frames: meio de algo
     - collocations: cortar ao meio; dobrar ao meio; ficar pelo meio; do princípio ao meio
  2. [A2] maneira de fazer algo ou recurso que permite atingir um objetivo
     - example: A bicicleta é o meu principal meio de transporte.
     - frames: meio de + inf; meio para + inf; por meio de algo/alguém
     - collocations: meio de transporte; meio de comunicação; meio de pagamento; meio de prova; por meios próprios; os fins justificam os meios
     - grammar: countability Count
  3. [A2] espaço entre as pessoas ou coisas que formam um conjunto
     - example: Reconheci a tua voz no meio da multidão.
     - frames: no meio de algo/alguém
  4. [B1] ambiente em que se vive ou em que algo acontece
     - example: Estas plantas crescem melhor num meio húmido.
     - collocations: meio natural; meio aquático; meio rural; meio urbano
     - grammar: countability Count
  5. [B2] grupo de pessoas ligadas pela atividade ou pelas condições de vida
     - example: A notícia depressa se espalhou pelo meio artístico.
     - collocations: meio familiar; meio académico; meio artístico; meios políticos
     - grammar: countability Count
  6. [B2] dinheiro ou outros recursos de que alguém dispõe
     - example: A família não tinha meios para pagar a viagem.
     - frames: ter meios para + inf; dispor de meios para + inf
     - collocations: falta de meios; meios de subsistência; meios financeiros; viver acima dos seus meios
     - grammar: number Plur
**Lexeme 2: meio**, NUM
- grammar: note Agrees with the noun in gender, including when the noun is understood.
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [A1] uma das duas partes iguais de um todo
     - example: A reunião durou duas horas e meia.
     - collocations: meia hora; meio litro; meio quilo; meia dúzia; um ano e meio
**Lexeme 3: meio**, ADV
- grammar: invariable True
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [A2] em parte ou com pouca intensidade
     - example: As crianças ainda estavam meio sonolentas quando chegámos.
     - frames: meio + adj
     - collocations: meio aberto; meio escondido; meio sem jeito
**Lexeme 4: meio**, ADJ
- grammar: position Attr; comparable False
- said: /ˈmej.u/ (pt-BR), /ˈmɐj.u/ (pt-PT)
  1. [B2] incompleto naquilo que exprime ou deixa perceber
     - example: Deu um meio sorriso e mudou de assunto.
     - collocations: meias palavras; meia verdade; meio sorriso; sem meias medidas
