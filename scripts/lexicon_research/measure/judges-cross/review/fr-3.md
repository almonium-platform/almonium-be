# French: entries to check (3 of 6)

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

### 25. con

**Lexeme 1: con**, NOUN
- grammar: gender Masc; countability Count; note for a woman, the feminine conne in the insulting sense
- said: /ˈkɔ̃/ (fr-FR)
- forms: conne [Gender=Fem, Number=Sing] /ˈkɔn/; connes [Gender=Fem, Number=Plur] /ˈkɔn/
  1. [B2] personne stupide ou qui se conduit de façon désagréable
     - example: Arrête de faire le con, tu vas finir par te blesser.
     - collocations: faire le con; pauvre con; espèce de con; petit con; sale con; à la con; jouer au con
     - labels: formality informal, attitude vulgar, derogatory
  2. [C2] organes génitaux externes de la femme
     - example: Les vieilles chansons paillardes parlent souvent du con sans détour.
     - labels: attitude vulgar
**Lexeme 2: con**, ADJ
- grammar: comparable True
- said: /ˈkɔ̃/ (fr-FR)
- forms: conne [Gender=Fem, Number=Sing] /ˈkɔn/; connes [Gender=Fem, Number=Plur] /ˈkɔn/
  1. [B2] qui manque d'intelligence ou de bon sens
     - example: Je suis vraiment con, j'ai encore oublié mes clés.
     - collocations: con comme un balai; con comme la lune; complètement con; pas si con
     - labels: formality informal, attitude vulgar
     - opposites: intelligent
  2. [B2] regrettable, qui cause de la déception
     - example: C'est con que tu ne puisses pas venir ce soir.
     - frames: c'est con que + subj; c'est con de + inf
     - collocations: c'est con
     - labels: formality informal
     - grammar: position Pred

### 26. œil

**Lexeme 1: œil**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈœj/ (fr-FR)
- forms: yeux [Number=Plur] /ˈjø/
  1. [A1] organe qui permet aux personnes et aux animaux de voir
     - example: Ferme un œil et regarde dans le microscope avec l'autre.
     - collocations: cligner de l'œil; à l'œil nu; lever les yeux; baisser les yeux; se frotter les yeux; ouvrir les yeux; fermer les yeux; avoir les yeux bleus
  2. [B2] manière de voir et de juger une personne ou une chose
     - example: Les habitants voient d'un mauvais œil la construction de cette route.
     - frames: aux yeux de qqn
     - collocations: voir d'un bon œil; voir d'un mauvais œil; d'un œil critique; d'un œil neuf; d'un autre œil
     - labels: figurative True
  3. [B1] attention que l'on porte à quelqu'un ou à quelque chose
     - example: Garde un œil sur les enfants pendant que je cuisine.
     - frames: garder un œil sur qqn/qqch; avoir l'œil sur qqn/qqch
     - collocations: jeter un œil; avoir l'œil; ouvrir l'œil; avoir à l'œil
     - labels: figurative True
  4. [C1] zone calme au centre d'une très forte tempête tournante
     - example: Dans l'œil du cyclone, le vent tombe soudain et le ciel s'éclaircit.
     - collocations: l'œil du cyclone; l'œil de la tempête

### 27. couvent

**Lexeme 1: couvent**, NOUN
- grammar: gender Masc; countability Count
- said: /ku.ˈvɑ̃/ (fr-FR)
  1. [B1] établissement où des religieux ou des religieuses vivent en communauté
     - example: Depuis dix ans, plusieurs religieuses vivent ensemble dans ce petit couvent de montagne.
     - collocations: entrer au couvent; se retirer au couvent; vivre au couvent; un couvent de religieuses
  2. [C1] internat de jeunes filles dirigé par des religieuses
     - example: Autrefois, beaucoup de familles aisées envoyaient leurs filles étudier au couvent.
     - collocations: être élevée au couvent; sortir du couvent
     - labels: time dated
- relations: confusable couver (VERB): its third-person plural form couvent has the same spelling, with a silent -ent

### 28. fils

**Lexeme 1: fils**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfis/ (fr-FR)
  1. [A1] garçon ou homme considéré par rapport à l’un de ses parents
     - example: Nous emmenons notre fils chez ses grands-parents pour le week-end.
     - frames: fils de qqn
     - collocations: de père en fils; fils unique; fils aîné; fils cadet; fils adoptif
     - grammar: note After a surname, fils can distinguish a son from his father.
  2. [B2] homme considéré par rapport au lieu ou au groupe dont il est issu
     - example: Devenu célèbre, ce fils du pays revient souvent au village.
     - frames: fils de qqch
     - collocations: fils du pays; fils du peuple
     - labels: figurative True
  3. [C1] homme qui suit la voie ouverte par un maître ou une tradition
     - example: Il se disait le fils spirituel de son ancien professeur.
     - frames: fils spirituel de qqn
     - collocations: fils spirituel
     - labels: figurative True
  4. [C1] terme affectueux adressé à un garçon ou à un homme comme à son enfant
     - example: « Entre, mon fils », murmure le prêtre en ouvrant la porte.
     - collocations: mon fils
     - labels: figurative True
- relations: confusable fil (NOUN): The plural of fil is also spelled fils and is pronounced /ˈfil/.
**Lexeme 2: Fils**, PROPN
- grammar: gender Masc; number Sing
- said: /ˈfis/ (fr-FR)
  1. [C1] deuxième personne de la Trinité, incarnée en Jésus-Christ selon la foi chrétienne
     - example: Sur le vitrail, le Fils porte une couronne d’épines.
     - collocations: le Fils de Dieu
     - labels: domain religion

### 29. monter

**Lexeme 1: monter**, VERB
- grammar: conjugation 1; valency Both; auxiliary both
- said: /mɔ̃.ˈte/ (fr-FR)
  1. [A1] aller ou se déplacer d'un lieu vers un endroit situé plus haut
     - example: Je suis monté au troisième étage à pied pour prévenir ma voisine.
     - frames: monter à qqch; monter sur qqch; monter + inf
     - collocations: monter sur scène; monter à l'étage; monter à pied; monter au sommet
     - grammar: valency Intr; auxiliary be
     - opposites: descendre
  2. [A1] prendre place à bord d'un véhicule ou sur le dos d'un animal
     - example: Dépêchez-vous de monter dans le train avant la fermeture automatique des portes.
     - frames: monter dans qqch; monter sur qqch
     - collocations: monter en voiture; monter à cheval; monter à bord; monter dans le train; monter dans le bus; monter dans un avion
     - grammar: valency Intr; auxiliary be
     - opposites: descendre
  3. [A2] augmenter en niveau, en valeur ou en intensité
     - example: Avec la chaleur de cet été, la température monte rapidement dans les bureaux.
     - collocations: monter en flèche; monter en puissance; faire monter les prix; faire monter la pression; faire monter les enchères
     - grammar: valency Intr; auxiliary both; note usually takes avoir, sometimes être for the resulting state
     - opposites: baisser
  4. [A2] parcourir un passage ou une pente en allant du bas vers le haut
     - example: Tu montes toujours les escaliers quatre à quatre malgré ton sac très lourd.
     - collocations: monter l'escalier; monter les marches; monter une côte; monter une pente
     - grammar: valency Tr; auxiliary have
     - opposites: descendre
  5. [A2] porter ou transporter quelque chose vers un lieu plus élevé
     - example: Mon frère a monté une tasse de thé chaud à notre grand-mère.
     - frames: monter qqch; monter qqch à qqn
     - collocations: monter les valises; monter les bagages; monter les courses
     - grammar: valency Tr; auxiliary have
     - opposites: descendre
  6. [B1] assembler et fixer les différentes pièces d'un objet ou d'un équipement
     - example: Sans notice claire, il faudra au moins deux heures pour monter cette armoire.
     - collocations: monter un meuble; monter une tente; monter une étagère
     - grammar: valency Tr; auxiliary have
     - opposites: démonter
  7. [B1] créer, organiser et mettre en place un projet, une activité ou un spectacle
     - example: Après ses études, ma sœur souhaite monter sa propre entreprise de menuiserie.
     - collocations: monter une entreprise; monter un projet; monter un spectacle; monter une pièce; monter un dossier
     - grammar: valency Tr; auxiliary have
- relations: confusable montrer (VERB): similar spelling and pronunciation; montrer means to show

### 30. tour

**Lexeme 1: tour**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈtuʁ/ (fr-FR)
  1. [A2] moment où il revient à une personne d’agir dans une suite
     - example: Attends ton tour, deux personnes sont arrivées avant toi.
     - frames: c’est au tour de qqn de + inf
     - collocations: attendre son tour; à tour de rôle; chacun son tour; passer son tour; à son tour; tour à tour; un tour de parole
  2. [A2] promenade ou sortie que l’on fait dans les environs
     - example: Après le dîner, nous irons faire un tour à vélo.
     - collocations: aller faire un tour; faire un petit tour; un tour en voiture; un tour de manège
  3. [A2] parcours qui suit les limites d’un lieu ou en traverse les différentes parties
     - example: Chaque matin, elle fait deux tours de piste avant son entraînement.
     - frames: faire le tour de qqch
     - collocations: faire le tour du monde; faire le tour du propriétaire; un tour de piste; un tour de circuit; un tour d’honneur
  4. [B1] mouvement complet d’un objet ou d’un corps sur son axe
     - example: La clé fait deux tours dans la serrure.
     - collocations: un tour complet; un quart de tour; un tour de clé; un tour de manivelle; tours par minute
  5. [B1] étape d’une élection ou d’une compétition qui peut en compter plusieurs
     - example: Seules quatre équipes se qualifient pour le prochain tour.
     - collocations: au premier tour; le second tour; passer au tour suivant; un tour de scrutin; un tour préliminaire
  6. [B1] geste ou suite de gestes habiles qui étonnent le public
     - example: Pour son dernier tour, elle fait disparaître une pièce.
     - collocations: un tour de magie; un tour de cartes; un tour de passe-passe; un tour d’adresse; un tour de force
  7. [B1] action destinée à tromper quelqu’un pour rire ou pour lui nuire
     - example: Les enfants lui ont joué un tour en cachant ses chaussures.
     - frames: jouer un tour à qqn
     - collocations: jouer un mauvais tour; jouer un sale tour; un vilain tour
  8. [B1] longueur mesurée en suivant la ligne qui entoure une chose
     - example: Mesurez votre tour de tête avant de choisir un casque.
     - frames: le tour de qqch
     - collocations: le tour de taille; le tour de poitrine; le tour de tête; le tour de cou
  9. [B2] direction que prend une affaire ou manière dont elle évolue
     - example: Avec cette nouvelle preuve, l’enquête prend un tour inattendu.
     - collocations: prendre un tour inattendu; prendre un tour inquiétant; prendre un autre tour
     - labels: figurative True
  10. [B2] machine qui fait pivoter une pièce pendant qu’on lui donne sa forme
     - example: Le potier façonne un bol sur son tour.
     - collocations: un tour de potier; un tour à bois; un tour à métaux; travailler au tour
  11. [C1] manière particulière de disposer les mots pour exprimer une idée
     - example: Ce tour de phrase donne au récit un ton familier.
     - collocations: un tour de phrase; un tour familier; un tour impersonnel
**Lexeme 2: tour**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈtuʁ/ (fr-FR)
  1. [A2] construction beaucoup plus haute que large, isolée ou intégrée à un bâtiment
     - example: Du sommet de la tour, on aperçoit les remparts du château.
     - collocations: une tour de guet; une tour de contrôle; une tour fortifiée; une tour de garde; une tour d’observation
  2. [A2] immeuble de grande hauteur qui compte de nombreux étages
     - example: J’habite au vingtième étage d’une tour près de la gare.
     - collocations: une tour de bureaux; une tour d’habitation
  3. [B1] pièce du jeu d’échecs qui se déplace en ligne droite, horizontalement ou verticalement
     - example: J’avance ma tour de trois cases pour protéger mon roi.
     - collocations: une finale de tours
  4. [B2] boîtier vertical qui contient les principaux éléments d’un ordinateur de bureau
     - example: Il a ouvert la tour pour y installer un nouveau disque.
     - collocations: un ordinateur en tour
     - labels: domain computing

### 31. gens

**Lexeme 1: gens**, NOUN
- grammar: gender Masc; number Plur; note Adjectives immediately before gens often take feminine agreement, as in de vieilles gens.
- said: /ˈʒɑ̃/ (fr-FR)
  1. [A1] personnes considérées ensemble, sans distinguer chacune des autres
     - example: Il y avait déjà beaucoup de gens devant la gare.
     - collocations: beaucoup de gens; la plupart des gens; bien des gens; les gens ordinaires; de braves gens
  2. [A2] personnes qui appartiennent à un même groupe
     - example: Les gens du quartier se retrouvent au marché le samedi.
     - frames: les gens de qqch
     - collocations: les gens du coin; les gens du pays; les gens de lettres; les gens de mer
  3. [C1] personnes au service de quelqu’un ou placées sous ses ordres
     - example: Le comte envoya ses gens chercher les chevaux.
     - frames: les gens de qqn
     - labels: time dated
**Lexeme 2: gens**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈɡɛns/ (fr-FR)
- forms: gentes [Number=Plur] /ɡɛn.ˈtɛs/
  1. [C2] ensemble de familles romaines portant le même nom et se réclamant d’un ancêtre commun
     - example: Ces deux familles patriciennes appartenaient à la même gens.
     - labels: domain history, time historical

### 32. plus

**Lexeme 1: plus**, ADV
- said: /ˈply/ (fr-FR: in ne ... plus; in comparison before an adjective or adverb), /ˈplys/ (fr-FR: meaning 'more' after a verb or at the end of a phrase)
  1. [A1] à un degré supérieur, dans une comparaison exprimée ou non
     - example: Ma sœur est plus grande que moi depuis l'an dernier.
     - frames: plus + adj; plus + adv; plus + adj que qqn/qqch; plus + adv que qqn/qqch
     - collocations: de plus en plus; bien plus; encore plus; beaucoup plus; un peu plus; plus ou moins
     - opposites: moins
  2. [A1] sert à dire qu'une action ou un état a cessé
     - example: Je ne fume plus depuis la naissance de ma fille.
     - frames: ne plus + inf
     - collocations: plus jamais; plus rien; plus personne; plus du tout; plus maintenant
     - grammar: note used with ne, which is often dropped in speech; the final s is never pronounced
  3. [A1] en quantité ou en nombre supérieur à ce qui est comparé
     - example: Nous avons besoin de plus de temps pour finir ce travail.
     - frames: plus de + nom; plus que qqn/qqch; plus de + nom que qqn/qqch
     - collocations: une fois de plus; rien de plus; pas plus; tout au plus; en plus
     - grammar: note the final s is usually pronounced in this sense
     - opposites: moins
  4. [A2] au degré supérieur à celui de tous les autres
     - example: C'est le plus beau jardin que j'aie jamais vu.
     - frames: le plus + adj; le plus + adv; le plus de + nom
     - collocations: le plus possible; le plus souvent; au plus tard; au plus tôt; au plus vite
     - grammar: note used after le, la, les or a possessive
     - opposites: moins
**Lexeme 2: plus**, CONJ
- said: /ˈplys/ (fr-FR)
  1. [A2] sert à indiquer qu'on ajoute un nombre ou une chose à une autre
     - example: Le loyer coûte six cents euros, plus les charges.
     - frames: qqch plus qqch
  2. [B1] sert à indiquer qu'une valeur est au-dessus de zéro
     - example: Il fait plus deux degrés ce matin dans la vallée.
     - frames: plus + nombre
**Lexeme 3: plus**, NOUN
- grammar: gender Masc; countability Count; invariable True
- said: /ˈplys/ (fr-FR)
  1. [B1] élément supplémentaire qui apporte un avantage
     - example: Parler plusieurs langues est un vrai plus pour ce poste.
     - collocations: être un plus; apporter un plus; un vrai plus
  2. [B1] signe en forme de croix qui indique une addition
     - example: N'oublie pas d'écrire le plus entre les deux nombres.
     - opposites: moins
- relations: derived_from plus (ADV)

### 33. falloir

**Lexeme 1: falloir**, VERB
- grammar: irregular True; conjugation 3
- said: /fa.ˈlwaʁ/ (fr-FR)
- forms: faut [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=3, Number=Sing] /ˈfo/; fallu [VerbForm=Part, Tense=Past] /fa.ˈly/; fallut [VerbForm=Fin, Mood=Ind, Tense=Past, Person=3, Number=Sing] /fa.ˈly/; faudra [VerbForm=Fin, Mood=Ind, Tense=Fut, Person=3, Number=Sing] /fo.ˈdʁa/; faille [VerbForm=Fin, Mood=Sub, Tense=Pres, Person=3, Number=Sing] /ˈfaj/; fallait [VerbForm=Fin, Mood=Ind, Tense=Imp, Person=3, Number=Sing] /fa.ˈlɛ/
  1. [A2] être nécessaire ou obligatoire dans une situation donnée
     - example: Pour entrer dans la salle, il faut présenter son billet.
     - frames: il faut + inf; il faut que + subj; il faut qqn/qqch; il faut qqch à qqn
     - collocations: s’il le faut; comme il faut; il faut ce qu’il faut; il faut du temps; il faut du courage
     - grammar: auxiliary have; valency Impers
  2. [B2] être la conclusion qui s’impose d’après ce que l’on constate
     - example: Il faut qu’elle soit bien fatiguée pour s’endormir si vite.
     - frames: il faut que + subj
     - grammar: auxiliary have; valency Impers
  3. [C1] manquer plus ou moins pour atteindre un résultat
     - example: Il s’en est fallu de peu que je rate mon train.
     - frames: il s’en faut de qqch; il s’en faut de qqch que + subj
     - collocations: il s’en faut de peu; peu s’en faut; il s’en faut de beaucoup; tant s’en faut
     - grammar: valency Refl; reflexive True; auxiliary be; note Used impersonally with fixed se and en.

### 34. été

**Lexeme 1: été**, NOUN
- grammar: gender Masc; countability Count
- said: /e.ˈte/ (fr-FR)
  1. [A1] saison la plus chaude de l'année, entre le printemps et l'automne
     - example: Chaque été, nous partons camper au bord de la mer.
     - collocations: en été; cet été; l'été dernier; pendant l'été; les vacances d'été; l'heure d'été; un été indien; en plein été

### 35. est

**Lexeme 1: est**, NOUN
- grammar: gender Masc; number Sing; invariable True
- said: /ˈɛst/ (fr-FR)
  1. [A1] point cardinal situé du côté où le soleil se lève
     - example: Nous marchons vers l'est depuis une heure pour rejoindre la côte.
     - frames: à l'est de qqch
     - collocations: à l'est; vers l'est; vent d'est; plein est; cap à l'est
     - opposites: ouest
  2. [A2] partie d'un territoire située du côté où le soleil se lève
     - example: Les hivers sont généralement plus froids dans l'est du pays.
     - frames: l'est de qqch
     - collocations: les pays de l'Est
     - grammar: note often capitalized when referring to a geographic region
     - opposites: ouest
- relations: confusable être (VERB): spelled the same as the third-person singular present of être, which is pronounced /ɛ/
**Lexeme 2: est**, ADJ
- grammar: invariable True; position Attr; comparable False; note always placed after the noun
- said: /ˈɛst/ (fr-FR)
  1. [A2] situé ou orienté du côté où le soleil se lève
     - example: Un violent orage a frappé toute la côte est pendant la nuit.
     - collocations: côte est; façade est; frontière est; partie est; côté est
     - opposites: ouest
- relations: derived_from est (NOUN)

### 36. septante

**Lexeme 1: septante**, NUM
- grammar: invariable True
- said: /sɛp.ˈtɑ̃t/ (fr-FR)
  1. [B1] quantité égale à soixante plus dix, qui suit immédiatement soixante-neuf
     - example: Il reste encore septante kilomètres à parcourir avant d'arriver au village.
     - collocations: les années septante
     - regions: fr-BE mainly, fr-CH mainly
**Lexeme 2: septante**, NOUN
- grammar: gender Masc; invariable True
- said: /sɛp.ˈtɑ̃t/ (fr-FR)
  1. [B1] nombre qui suit immédiatement soixante-neuf, ou numéro correspondant dans une série
     - example: Au tirage de ce soir, le septante est sorti en premier.
     - regions: fr-BE mainly, fr-CH mainly
- relations: derived_from septante (NUM)
