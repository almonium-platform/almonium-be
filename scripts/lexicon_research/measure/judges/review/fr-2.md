# French: entries to check (2 of 4)

These are entries of a learner's dictionary of French, written by a model. Do not correct them and do
not rank them. For each entry say which of the faults below it has, if any. Most entries of a good
dictionary have none: report a fault only when you could show it from a dictionary of French.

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
  sense, or an example is not natural French.
- **collocation**: a collocation that is not said that way in French; or one that does not belong
  among the ten a learner is shown for the sense, because anyone would build it from the meanings
  or because it is rare; or a list that lacks the commonest partner of the sense while it has
  rarer ones. Quote the collocation in "what". A frame with the wrong preposition or case is a
  fact, not this.

Do not report: the order of senses, a CEFR level off by one step, how syllables are divided, a
definition you would have worded differently when the given one is true, or anything about style.

These are this dictionary's own definitions, not faults:

- valency Refl stands for every use with a reflexive pronoun, whatever a grammar of French calls it
  (reflexive, reciprocal, pronominal); Tr means the verb takes a direct object, so a verb whose
  object needs a preposition or the dative is Intr.
- a grammar value (countability, valency, position, number) says how the word is ordinarily used, as
  a learner's dictionary of French prints it: "Mass" is "uncountable" in that sense, although kinds
  of the thing can be counted. Followed by "mainly", the other use is common too. Report a value
  only when a learner's dictionary would not print it for this word or sense.
- position Attr means the adjective is used joined to a noun and not after a verb such as "be",
  wherever French puts it (before the noun in English, mostly after it in French); Pred means only
  after such a verb. Neither says on which side of the noun the adjective stands.
- a lexeme is one word with one way of saying and inflecting it. Two homonyms that are said and
  inflected alike are senses of one lexeme here, although dictionaries of French number them apart.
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

### 11. canal

**Lexeme 1: canal**, NOUN
- grammar: gender Masc; countability Count
- said: /ka.ˈnal/ (fr-FR)
- forms: canals [Number=Plur]
  1. [A2] cours d'eau artificiel creusé pour la navigation ou pour amener l'eau
     - example: Le dimanche, nous nous promenons à vélo le long du canal.
     - collocations: le long du canal; creuser un canal; canal d'irrigation; les écluses du canal; naviguer sur un canal
  2. [B2] moyen ou intermédiaire par lequel passe une chose, une information
     - example: Les plaintes doivent passer par le canal officiel de la direction.
     - frames: par le canal de qqn/qqch
     - collocations: canal de communication; canal de distribution; canaux diplomatiques; par les canaux habituels
  3. [B2] voie ou fréquence servant à transmettre des émissions, des signaux ou des données
     - example: Cette radio utilise un canal réservé aux services de secours.
     - collocations: changer de canal; canal de transmission
  4. [C1] conduit étroit du corps par lequel passe un liquide, de l'air ou un nerf
     - example: Le dentiste doit soigner le canal de cette dent abîmée.
     - collocations: canal lacrymal; canal auditif; canal biliaire; canal carpien
     - labels: domain anatomy
- relations: confusable chaîne (NOUN): a TV channel is usually une chaîne in France; canal is used for transmission frequencies

### 12. malgré

**Lexeme 1: malgré**, ADP
- said: /mal.ˈɡʁe/ (fr-FR)
  1. [A2] sans être arrêté par un obstacle, une difficulté ou une opposition
     - example: Malgré la fatigue, elle a terminé son travail avant minuit.
     - frames: malgré qqch
     - collocations: malgré lui; malgré moi; malgré elle
  2. [B1] contre la volonté ou sans l'intention de la personne
     - example: J'ai entendu leur conversation malgré moi, à travers le mur.
     - frames: malgré qqn
     - collocations: malgré tout; malgré cela; malgré les apparences

### 13. condition

**Lexeme 1: condition**, NOUN
- grammar: gender Fem
- said: /kɔ̃.di.ˈsjɔ̃/ (fr-FR)
  1. [B1] ensemble des circonstances dans lesquelles une chose se passe
     - example: Les conditions de travail se sont beaucoup améliorées dans cette usine.
     - collocations: dans ces conditions; dans de bonnes conditions; conditions de travail; conditions de vie; conditions météorologiques; conditions climatiques
     - grammar: countability Count; number Plur, mainly
  2. [B1] état du corps ou forme d'une personne à un moment donné
     - example: Il faut être en bonne condition physique pour faire cette randonnée.
     - collocations: condition physique; en bonne condition; en mauvaise condition; être en condition; mettre en condition
     - grammar: countability Mass
  3. [B2] situation d'une personne dans la société, selon son rang ou son sort
     - example: Ce roman décrit la condition des ouvriers au siècle dernier.
     - collocations: la condition humaine; la condition féminine; condition sociale; de condition modeste; améliorer la condition
     - grammar: countability Mass
  4. [B2] règles et prix fixés dans un accord, un contrat ou une vente
     - example: Lisez attentivement les conditions générales avant de signer le contrat.
     - collocations: conditions générales de vente; conditions de paiement; conditions avantageuses; aux mêmes conditions; accepter les conditions
     - grammar: countability Count; number Plur

### 14. régler

**Lexeme 1: régler**, VERB
- grammar: conjugation 1; valency Tr; auxiliary be; irregular False; note é becomes è before a silent final syllable: je règle, ils règlent
- said: /ʁe.ˈɡle/ (fr-FR)
- forms: règle [Mood=Ind, Tense=Pres, Number=Sing, Person=1,3] /ˈʁɛɡl/; réglons [Mood=Ind, Tense=Pres, Number=Plur, Person=1] /ʁe.ˈɡlɔ̃/; règlent [Mood=Ind, Tense=Pres, Number=Plur, Person=3] /ˈʁɛɡl/; réglé [VerbForm=Part, Tense=Past] /ʁe.ˈɡle/; régla [Mood=Ind, Tense=Past, Number=Sing, Person=3] /ʁe.ˈɡla/; réglerai [Mood=Ind, Tense=Fut, Number=Sing, Person=1] /ʁe.ɡlə.ˈʁe/ (traditional spelling of the future and conditional); règlerai [Mood=Ind, Tense=Fut, Number=Sing, Person=1] /ʁɛ.ɡlə.ˈʁe/ (1990 rectified spelling of the future and conditional); règle [Mood=Sub, Tense=Pres, Number=Sing, Person=1] /ˈʁɛɡl/
  1. [A2] donner l'argent que l'on doit pour un achat, un service ou une dette
     - example: Vous pouvez régler par carte ou en espèces à la caisse.
     - frames: régler qqch; régler qqn
     - collocations: régler l'addition; régler la facture; régler en espèces; régler par carte; régler par chèque; régler la note
  2. [B1] trouver une solution définitive à une difficulté ou à un désaccord
     - example: Il faut régler ce problème avant la fin de la semaine.
     - collocations: régler un problème; régler un conflit; régler un litige; régler une affaire; régler ses comptes; régler la question
  3. [B1] mettre un appareil ou un mécanisme dans la position qui convient
     - example: Je règle toujours mon réveil sur six heures et demie.
     - frames: régler qqch sur qqch
     - collocations: régler le réveil; régler le volume; régler le chauffage; régler la température; régler le rétroviseur
  4. [B2] décider de façon précise comment une chose doit se faire
     - example: Nous devons encore régler les derniers détails du voyage.
     - collocations: régler les détails; tout est réglé; réglé comme du papier à musique
  5. [C1] faire suivre à sa conduite un modèle choisi
     - example: Le jeune apprenti réglait sa conduite sur celle de son maître.
     - frames: régler qqch sur qqn/qqch
     - labels: style literary
- relations: derived_from règle (NOUN)

### 15. agriculture

**Lexeme 1: agriculture**, NOUN
- grammar: gender Fem; countability Mass
- said: /a.ɡʁi.kyl.ˈtyʁ/ (fr-FR)
  1. [A2] travail de la terre et élevage des animaux pour produire de la nourriture
     - example: Dans cette région, l'agriculture fait vivre la plupart des familles.
     - collocations: agriculture biologique; agriculture intensive; agriculture durable; agriculture extensive; travailler dans l'agriculture; le ministère de l'Agriculture

### 16. alain

**Lexeme 1: Alain**, PROPN
- grammar: gender Masc
- said: /a.ˈlɛ̃/ (fr-FR)
  1. [A2] prénom masculin, porté surtout dans les pays de langue française
     - example: Mon oncle s'appelle Alain, comme son grand-père paternel.
**Lexeme 2: alain**, NOUN
- grammar: gender Masc; countability Count
- said: /a.ˈlɛ̃/ (fr-FR)
  1. [C2] grand chien puissant d'autrefois, utilisé pour la chasse et la garde
     - example: Au Moyen Âge, les seigneurs chassaient le sanglier avec des alains.
     - labels: time historical, rare True
**Lexeme 3: Alain**, NOUN
- grammar: gender Masc; countability Count; number Plur, mainly
- said: /a.ˈlɛ̃/ (fr-FR)
  1. [C2] membre d'un ancien peuple nomade venu des steppes, au nord du Caucase
     - example: Les Alains traversèrent la Gaule au début du cinquième siècle.
     - labels: time historical

### 17. normal

**Lexeme 1: normal**, ADJ
- grammar: comparable True
- said: /nɔʁ.ˈmal/ (fr-FR)
- forms: normaux [Gender=Masc, Number=Plur] /nɔʁ.ˈmo/
  1. [A2] conforme à ce qui arrive le plus souvent, sans rien de particulier
     - example: Aujourd'hui, les températures restent normales pour la saison.
     - opposites: anormal
  2. [A2] qui ne surprend pas, que l'on peut facilement comprendre ou accepter
     - example: Il est normal que tu sois inquiet avant l'examen.
     - frames: il est normal que + subj; c'est normal de + inf
  3. [B1] qui fonctionne ou se développe sans problème particulier
     - example: Depuis sa réparation, le moteur retrouve un fonctionnement normal.
     - opposites: anormal
- relations: adjective_of norme (NOUN)

### 18. calvados

**Lexeme 1: calvados**, NOUN
- grammar: gender Masc; countability Count
- said: /kal.va.ˈdos/ (fr-FR)
  1. [B2] alcool fort obtenu en distillant du cidre, fabriqué en Normandie
     - example: Après le repas, mon grand-père nous sert toujours un petit calvados.
     - collocations: un verre de calvados; un vieux calvados
- relations: derived_from Calvados (PROPN)
**Lexeme 2: Calvados**, PROPN
- grammar: gender Masc; number Sing
- said: /kal.va.ˈdos/ (fr-FR)
  1. [B2] département du nord-ouest de la France, en Normandie, au bord de la Manche
     - example: Nous passons chaque été quelques semaines dans le Calvados.

### 19. hôpital

**Lexeme 1: hôpital**, NOUN
- grammar: gender Masc; countability Count
- said: /ɔ.pi.ˈtal/ (fr-FR)
- forms: hôpitaux [Number=Plur] /ɔ.pi.ˈto/
  1. [A1] établissement où des médecins soignent les malades et les blessés
     - example: Après l'accident, on l'a transporté d'urgence à l'hôpital le plus proche.
     - collocations: à l'hôpital; être hospitalisé à l'hôpital

### 20. canadien

**Lexeme 1: canadien**, ADJ
- grammar: comparable False
- said: /ka.ˈna.djɛ̃/ (fr-FR)
- forms: canadienne [Gender=Fem, Number=Sing] /ka.na.ˈdjɛn/
  1. [A1] du Canada, de ses habitants ou de sa culture
     - example: Nous avons passé tout l'hiver dans une petite ville canadienne.
     - collocations: la frontière canadienne; le gouvernement canadien; la nationalité canadienne; le dollar canadien
- relations: adjective_of Canada (PROPN)
**Lexeme 2: Canadien**, NOUN
- grammar: gender Masc; countability Count
- said: /ka.na.ˈdjɛ̃/ (fr-FR)
- forms: Canadienne [Gender=Fem, Number=Sing] /ka.na.ˈdjɛn/
  1. [A1] personne née au Canada ou qui a la nationalité de ce pays
     - example: Beaucoup de Canadiens parlent à la fois l'anglais et le français.
- relations: derived_from canadien (ADJ)
