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

### 11. milhão

**Lexeme 1: milhão**, NOUN
- grammar: gender Masc; countability Count; note followed by de before a noun: um milhão de pessoas
- said: /mi.ˈʎɐ̃w/ (pt-BR), /mi.ˈʎɐ̃w/ (pt-PT)
- forms: milhãos [Number=Plur]
  1. [A2] número que se escreve com um seguido de seis zeros
     - example: A cidade já tem mais de um milhão de habitantes.
     - frames: milhão de algo/alguém
     - collocations: meio milhão; milhões de pessoas; milhões de euros; milhões de reais; um milhão de habitantes
  2. [B1] quantidade muito grande e sem número exato
     - example: Já te pedi um milhão de vezes para fechar a porta.
     - frames: milhão de algo
     - collocations: um milhão de vezes; milhões de coisas
     - labels: figurative True, formality informal

### 12. voto

**Lexeme 1: voto**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈvɔ.tu/ (pt-BR), /ˈvɔ.tu/ (pt-PT)
  1. [B1] desejo de coisas boas que se exprime a alguém
     - example: Deixo aqui os meus votos de um feliz ano novo.
     - frames: votos de algo; fazer votos de que + subj
     - collocations: votos de felicidades; votos de boas festas; votos de melhoras; fazer votos
     - grammar: number Plur
  2. [B2] promessa solene feita a Deus ou ao entrar numa ordem religiosa
     - example: Os monges daquele mosteiro fazem voto de silêncio.
     - collocations: fazer um voto; voto de silêncio; voto de pobreza; voto de castidade; cumprir um voto; quebrar um voto

### 13. entretanto

**Lexeme 1: entretanto**, CONJ
- grammar: invariable True; note often set off by commas, at the start of a clause or after its first word
- said: /ẽ.tɾi.ˈtɐ̃.tu/ (pt-BR), /ẽ.tɾɨ.ˈtɐ̃.tu/ (pt-PT)
- parts: entre (entre) + tanto (tanto)
  1. [B1] usado para introduzir uma ideia que se opõe à anterior ou a limita
     - example: O plano parecia bom; entretanto, ninguém quis investir nele.
**Lexeme 2: entretanto**, NOUN
- grammar: gender Masc; number Sing; countability Count; note used almost only after no, neste or nesse
- said: /ẽ.tɾi.ˈtɐ̃.tu/ (pt-BR), /ẽ.tɾɨ.ˈtɐ̃.tu/ (pt-PT)
- parts: entre (entre) + tanto (tanto)
  1. [C1] tempo que passa entre dois acontecimentos
     - example: Nesse entretanto, a cidade mudou muito e quase não a reconheci.
     - collocations: nesse entretanto; neste entretanto; no entretanto

### 14. web

**Lexeme 1: web**, NOUN
- grammar: gender Fem; number Sing; countability Count; note often written Web; also used invariably after a noun as a modifier (página web)
- said: /ˈwɛ.bi/ (pt-BR), /ˈwɛb/ (pt-BR), /ˈwɛb/ (pt-PT)
  1. [B1] rede mundial de páginas e documentos ligados entre si e acessíveis pela internet
     - example: Hoje encontramos quase tudo na web em poucos segundos.
     - collocations: página web; navegar na web; na web; site na web
     - labels: domain computing
- relations: confusable internet (NOUN): the web is the system of linked pages that runs on the internet, though everyday speech often uses the two words as if they meant the same thing

### 15. computador

**Lexeme 1: computador**, NOUN
- grammar: gender Masc; countability Count
- said: /kõ.pu.ta.ˈdoɾ/ (pt-BR), /kõ.pu.tɐ.ˈdoɾ/ (pt-PT)
  1. [A1] máquina que guarda e processa dados e executa programas
     - example: Preciso de um computador novo para trabalhar em casa.
- relations: derived_from computar (VERB)

### 16. mostra

**Lexeme 1: mostra**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈmos.tɾɐ/ (pt-BR), /ˈmoʃ.tɾɐ/ (pt-PT)
  1. [B1] exposição ou festival em que se apresentam obras ao público
     - example: Todos os anos a cidade recebe uma mostra de cinema independente.
     - frames: mostra de algo
     - collocations: mostra de cinema; mostra de arte; mostra internacional; organizar uma mostra; inaugurar uma mostra; visitar uma mostra
  2. [B2] sinal visível que revela um sentimento, um estado ou uma qualidade
     - example: Depois de tantos anos, o velho motor já dá mostras de cansaço.
     - frames: dar mostras de algo; mostra de algo
     - collocations: mostra de coragem; mostra de boa vontade
     - grammar: note often plural in the phrase dar mostras de
- relations: derived_from mostrar (VERB); confusable amostra (NOUN): amostra is a sample of a product or material, while mostra is usually an exhibition

### 17. juventude

**Lexeme 1: juventude**, NOUN
- grammar: gender Fem; countability Count; number Sing, mainly
- said: /ʒu.vẽ.ˈtu.dʒi/ (pt-BR), /ʒu.vẽ.ˈtu.dɨ/ (pt-PT)
  1. [B1] período da vida entre a infância e a idade adulta
     - example: Passei a minha juventude numa pequena cidade do interior.
     - collocations: amigo de juventude; amor de juventude; desde a juventude; recordações da juventude; primeira juventude
     - opposites: velhice
  2. [B1] conjunto das pessoas que já não são crianças mas ainda não são adultas
     - example: A juventude de hoje passa muito tempo nas redes sociais.
     - collocations: a juventude de hoje; juventude universitária; juventude partidária; pousada da juventude; albergue da juventude
  3. [B2] aspeto, energia e vigor de quem tem pouca idade
     - example: Apesar dos anos, ela conserva uma juventude surpreendente.
     - collocations: eterna juventude; fonte da juventude

### 18. inverno

**Lexeme 1: inverno**, NOUN
- grammar: gender Masc; countability Count
- said: /ĩ.ˈvɛʁ.nu/ (pt-BR), /ĩ.ˈvɛɾ.nu/ (pt-PT)
  1. [A1] estação mais fria do ano, entre o outono e a primavera
     - example: Aqui faz tanto frio no inverno que a neve cobre as ruas.
     - collocations: inverno rigoroso; roupa de inverno; férias de inverno; passar o inverno; inverno frio; inverno chuvoso
     - opposites: verão

### 19. índia

**Lexeme 1: Índia**, PROPN
- grammar: gender Fem; note used with the definite article: a Índia, na Índia
- said: /ĩ.ˈdʒjɐ/ (pt-BR), /ĩ.ˈdjɐ/ (pt-PT)
  1. [A2] país do sul da Ásia, um dos mais populosos do mundo
     - example: Na Índia fala-se uma enorme variedade de línguas.
**Lexeme 2: índia**, NOUN
- grammar: gender Fem; countability Count; note in Brazil many now prefer indígena
- said: /ˈĩ.dʒjɐ/ (pt-BR), /ˈĩ.djɐ/ (pt-PT)
  1. [B1] mulher que pertence a um dos povos nativos das Américas
     - example: A índia ensinou às crianças os nomes das plantas da floresta.
- relations: feminine_of índio (NOUN)

### 20. boa

**Lexeme 1: boa**, INTJ
- said: /ˈbo.ɐ/ (pt-BR), /ˈbo.ɐ/ (pt-PT)
  1. [A2] usado para mostrar aprovação ou alegria com algo bem feito ou bem conseguido
     - example: Boa, você acertou todas as perguntas do teste!
     - labels: formality formal
- relations: derived_from bom (ADJ)
**Lexeme 2: boa**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈbo.ɐ/ (pt-BR), /ˈbo.ɐ/ (pt-PT)
  1. [C1] grande serpente sem veneno que mata as presas apertando-as com o corpo
     - example: No zoológico, a boa dormia enrolada num tronco grosso.
