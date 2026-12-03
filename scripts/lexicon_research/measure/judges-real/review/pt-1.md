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

### 1. design

**Lexeme 1: design**, NOUN
- grammar: gender Masc; countability Both; note loanword from English; plural designs
- said: /dʒi.ˈzajn/ (pt-BR), /di.ˈzajn/ (pt-PT)
  1. [B1] atividade de criar a forma e a aparência de produtos, imagens ou espaços
     - example: Ela estudou design e hoje trabalha numa empresa de móveis.
     - collocations: design gráfico; design de interiores; design de moda; design industrial; curso de design
     - grammar: countability Mass
  2. [B1] forma e aspeto de um objeto, tal como foram pensados e desenhados
     - example: Gosto muito do design deste carro, é simples e elegante.
     - frames: design de algo
     - collocations: design moderno; design elegante; design arrojado; design inovador
     - grammar: countability Count, mainly

### 2. físico

**Lexeme 1: físico**, ADJ
- said: /ˈfi.zi.ku/ (pt-BR), /ˈfi.zi.ku/ (pt-PT)
- spellings: físico (pt-BR, pt-PT); physico (pt-BR, pt-PT) [older books only]
  1. [A2] do corpo humano, e não da mente ou dos sentimentos
     - example: Os médicos recomendam meia hora de exercício físico todos os dias.
     - collocations: exercício físico; atividade física; educação física; aspecto físico; dor física; esforço físico; forma física; contacto físico; condição física
     - opposites: mental
  2. [B2] da matéria, da energia e das leis naturais que as regem
     - example: A água ferve por causa de um processo físico bem conhecido.
     - collocations: fenômeno físico; leis físicas; mundo físico; propriedades físicas; geografia física
  3. [B2] que existe como coisa material, que se pode tocar ou visitar
     - example: Hoje muitas livrarias vendem pela internet e fecham as lojas físicas.
     - collocations: loja física; espaço físico; presença física; suporte físico
     - opposites: virtual
- relations: adjective_of física (NOUN), for sense 2 only
**Lexeme 2: físico**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfi.zi.ku/ (pt-BR), /ˈfi.zi.ku/ (pt-PT)
- spellings: físico (pt-BR, pt-PT); physico (pt-BR, pt-PT) [older books only]
  1. [B1] cientista que estuda a matéria, a energia e as leis da natureza
     - example: Meu irmão quer ser físico e trabalhar num laboratório.
     - collocations: físico nuclear; físico teórico
     - grammar: note a woman is called física
  2. [B2] forma e aspecto do corpo de uma pessoa
     - example: Para esse papel, o ator precisou mudar o físico.
     - collocations: ter bom físico; físico atlético; físico privilegiado
     - grammar: number Sing
- relations: derived_from física (NOUN), for sense 1 only

### 3. colégio

**Lexeme 1: colégio**, NOUN
- grammar: gender Masc; countability Count
- said: /ko.ˈlɛ.ʒju/ (pt-BR), /ku.ˈlɛ.ʒju/ (pt-PT)
  1. [A2] estabelecimento de ensino, geralmente particular, para crianças e adolescentes
     - example: Os meus filhos estudam num colégio perto de casa.
     - collocations: colégio particular; colégio interno; colégio militar; colégio religioso; colégio de freiras; colega de colégio
  2. [C1] grupo de pessoas com o mesmo cargo ou dignidade que decidem em conjunto
     - example: Cabe ao colégio de cardeais eleger o novo papa.
     - collocations: colégio eleitoral; colégio de cardeais; colégio cardinalício
     - labels: formality formal

### 4. alerta

**Lexeme 1: alerta**, NOUN
- grammar: gender Masc
- said: /a.ˈlɛɾ.tɐ/ (pt-BR), /ɐ.ˈlɛɾ.tɐ/ (pt-PT)
  1. [B1] aviso ou sinal de que há perigo ou de que algo exige atenção
     - example: Os meteorologistas emitiram um alerta de tempestade para toda a costa.
     - frames: alerta para algo; alerta sobre algo; alerta de algo
     - collocations: dar o alerta; emitir um alerta; lançar um alerta; sinal de alerta; alerta vermelho; alerta de tempestade
     - grammar: countability Count
  2. [B2] situação de vigilância de quem está preparado para enfrentar um perigo
     - example: Depois do sismo, os hospitais da região ficaram em alerta.
     - collocations: estado de alerta; em alerta; alerta máximo; ficar em alerta; colocar em alerta; manter o alerta
     - grammar: countability Mass
**Lexeme 2: alerta**, ADJ
- grammar: note same form for masculine and feminine; plural alertas, though some speakers keep it invariable
- said: /a.ˈlɛɾ.tɐ/ (pt-BR), /ɐ.ˈlɛɾ.tɐ/ (pt-PT)
  1. [B2] atento e pronto para reagir depressa ao que acontece
     - example: Uma mente alerta percebe os pequenos detalhes que outros ignoram.
     - collocations: mente alerta; espírito alerta; olhar alerta
     - opposites: distraído
**Lexeme 3: alerta**, ADV
- grammar: note used after estar, ficar and manter-se
- said: /a.ˈlɛɾ.tɐ/ (pt-BR), /ɐ.ˈlɛɾ.tɐ/ (pt-PT)
  1. [B1] com atenção e de sobreaviso, à espera de um possível perigo
     - example: Fiquem alerta durante a viagem, porque a estrada é perigosa.
     - frames: alerta a algo; alerta para algo
     - collocations: estar alerta; ficar alerta; manter-se alerta
**Lexeme 4: alerta**, INTJ
- said: /a.ˈlɛɾ.tɐ/ (pt-BR), /ɐ.ˈlɛɾ.tɐ/ (pt-PT)
  1. [C1] usado para avisar de um perigo e pedir atenção imediata
     - example: Alerta, todos para fora do edifício agora mesmo!

### 5. namorada

**Lexeme 1: namorada**, NOUN
- grammar: gender Fem; countability Count
- said: /na.mo.ˈɾa.dɐ/ (pt-BR), /nɐ.mu.ˈɾa.dɐ/ (pt-PT)
  1. [A2] mulher com quem alguém tem uma relação amorosa, sem estarem casados
     - example: Vou apresentar a minha namorada aos meus pais no domingo.
     - frames: namorada de alguém
     - collocations: ter namorada; arranjar namorada; arrumar namorada
- relations: feminine_of namorado (NOUN)

### 6. pra

**Lexeme 1: pra**, ADP
- grammar: invariable True; note reduced form of para, with all its uses; very common in speech, avoided in formal writing
- said: /ˈpɾa/ (pt-BR), /ˈpɾɐ/ (pt-PT)
- spellings: pra (pt-BR, pt-PT); p'ra (pt-PT)
  1. [A2] usado na fala informal no lugar da preposição para
     - example: Ainda tenho muito trabalho pra fazer antes de sair.
     - frames: pra + inf; pra alguém; pra + lugar
     - labels: formality informal
     - standard word: para
**Lexeme 2: pra**, ADP, contraction
- said: /ˈpɾa/ (pt-BR), /ˈpɾa/ (pt-PT)
- parts: pr (para) + a (a)
  1. [A2] junção informal da preposição para com o artigo a, antes de nome feminino
     - example: Amanhã cedo vamos pra praia com as crianças.
     - labels: formality informal
     - standard word: para a

### 7. longa

**Lexeme 1: longa**, NOUN
- grammar: gender Masc; countability Count; note short form of longa-metragem
- said: /ˈlõ.ɡɐ/ (pt-BR), /ˈlõ.ɡɐ/ (pt-PT)
  1. [B2] filme com duração geralmente superior a uma hora
     - example: O diretor está filmando seu primeiro longa no interior do país.
     - collocations: dirigir um longa; longa de animação; longa de estreia; rodar um longa
     - regions: pt-BR mainly
- relations: derived_from longa-metragem (NOUN); confusable longo (ADJ): longa is also the feminine of the adjective longo, but the noun 'o longa' is masculine

### 8. edifício

**Lexeme 1: edifício**, NOUN
- grammar: gender Masc; countability Count
- said: /e.dʒi.ˈfi.sju/ (pt-BR), /i.dɨ.ˈfi.sju/ (pt-PT)
  1. [A2] construção grande de vários andares, feita para morar, trabalhar ou outro uso
     - example: Moramos no último andar de um edifício perto do rio.
     - collocations: construir um edifício; edifício de escritórios; edifício residencial; edifício público; demolir um edifício; fachada do edifício; entrada do edifício
  2. [C1] conjunto organizado de ideias, normas ou instituições que formam um sistema
     - example: Essa decisão abalou todo o edifício jurídico do país.
     - collocations: edifício jurídico; edifício teórico
     - labels: figurative True, style literary

### 9. fundação

**Lexeme 1: fundação**, NOUN
- grammar: gender Fem; countability Count
- said: /fũ.da.ˈsɐ̃w/ (pt-BR), /fũ.dɐ.ˈsɐ̃w/ (pt-PT)
  1. [B1] criação ou estabelecimento de uma cidade, instituição ou organização
     - example: A cidade comemora este ano trezentos anos de fundação.
     - frames: fundação de algo
     - collocations: data de fundação; ano de fundação; desde a fundação; membro fundador da fundação
  2. [B2] instituição sem fins lucrativos que usa os seus bens para objetivos sociais, culturais ou científicos
     - example: Essa fundação oferece bolsas de estudo a jovens sem recursos.
     - collocations: criar uma fundação; fundação privada; fundação pública; presidente da fundação
  3. [C1] base sólida, em geral abaixo do solo, que sustenta uma construção
     - example: Os operários estão a reforçar as fundações do prédio antigo.
     - collocations: lançar as fundações; abrir as fundações
     - grammar: number Plur, mainly
- relations: verbal_noun_of fundar (VERB)

### 10. preocupação

**Lexeme 1: preocupação**, NOUN
- grammar: gender Fem; countability Both
- said: /pɾe.o.ku.pa.ˈsɐ̃w/ (pt-BR), /pɾi.u.ku.pɐ.ˈsɐ̃w/ (pt-PT)
- forms: preocupações [Number=Plur] /pɾe.o.ku.pa.ˈsõjs/ /pɾi.u.ku.pɐ.ˈsõjʃ/
  1. [B1] inquietação de quem teme que algo de mau aconteça
     - example: Os pais esperavam notícias do hospital com muita preocupação.
     - frames: preocupação com algo/alguém
     - collocations: motivo de preocupação; causar preocupação; com preocupação; grande preocupação; sem preocupação
     - grammar: countability Mass
     - opposites: tranquilidade
  2. [B1] assunto ou problema que ocupa o pensamento e inquieta alguém
     - example: Agora a minha maior preocupação é conseguir pagar as contas.
     - collocations: maior preocupação; principal preocupação; ter preocupações; cheio de preocupações
     - grammar: countability Count
  3. [B2] cuidado ou atenção em fazer algo de certa maneira
     - example: Houve sempre a preocupação de ouvir todos os moradores do bairro.
     - frames: preocupação em + inf; preocupação de + inf; preocupação com algo
     - grammar: countability Mass
- relations: verbal_noun_of preocupar (VERB)
