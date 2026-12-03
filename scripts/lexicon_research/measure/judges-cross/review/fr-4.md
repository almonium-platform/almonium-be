# French: entries to check (4 of 6)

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

### 37. tour

**Lexeme 1: tour**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈtuʁ/ (fr-FR)
  1. [A2] sortie que l’on fait pour se promener ou passer quelque part
     - example: Je vais faire un tour au marché avant le déjeuner.
     - collocations: faire un tour; aller faire un tour; faire un tour en ville; faire un tour à pied
  2. [A2] moment où une personne peut ou doit agir selon un ordre établi
     - example: Quand viendra mon tour, je lirai le texte à voix haute.
     - frames: le tour de qqn; c’est au tour de qqn de + inf
     - collocations: attendre son tour; passer son tour; chacun son tour; à tour de rôle; à son tour; tour de parole
  3. [B1] phase d’une compétition ou d’une procédure qui se déroule en plusieurs étapes
     - example: Aucun candidat n’a obtenu la majorité au premier tour.
     - collocations: tour de scrutin; passer le premier tour; se qualifier pour le deuxième tour; être éliminé au premier tour; remporter le second tour; tour préliminaire; tour de négociations
  4. [A2] trajet qui passe autour d’un lieu ou en traverse les différentes parties
     - example: Nous avons fait le tour du lac en deux heures.
     - frames: faire le tour de qqch
     - collocations: faire le tour du propriétaire; faire le tour du monde; tour de piste; tour de reconnaissance; tour d’honneur
  5. [B1] mouvement complet autour d’un axe, jusqu’au retour à la position de départ
     - example: Pour fermer l’arrivée d’eau, donne deux tours à la poignée.
     - collocations: tour de clé; tour de vis; un tour sur soi-même; tours par minute
  6. [B1] action faite pour tromper quelqu’un, par jeu ou pour lui nuire
     - example: On lui a joué un tour en cachant ses chaussures.
     - frames: jouer un tour à qqn
     - collocations: jouer un mauvais tour; jouer un sale tour
  7. [B1] action habile présentée pour surprendre ou divertir un public
     - example: La magicienne nous a montré un tour avec des cartes.
     - collocations: tour de magie; tour de passe-passe; tour d’adresse; réussir un tour
  8. [B1] ligne qui entoure une chose, ou longueur de cette ligne
     - example: Prends ton tour de taille avant de commander le pantalon.
     - frames: le tour de qqch
     - collocations: tour de taille; tour de poitrine; tour de tête; tour de hanches
  9. [B2] manière dont une situation évolue ou commence à se présenter
     - example: La discussion a pris un tour plus personnel après cette remarque.
     - frames: prendre un tour + adj
     - collocations: prendre un tour inattendu; prendre un tour inquiétant; prendre un tour dramatique
     - labels: figurative True
  10. [B2] examen des différents aspects d’un sujet ou d’une situation
     - example: Nous avons fait le tour des solutions possibles avant de voter.
     - frames: faire le tour de qqch
     - collocations: faire le tour de la question; faire le tour du sujet; tour d’horizon
     - labels: figurative True
  11. [C1] manière de construire une expression ou de présenter une idée
     - example: Cette phrase a un tour un peu vieilli.
     - collocations: tour de phrase; tour idiomatique
  12. [B2] course sportive en plusieurs étapes qui traversent un territoire
     - example: Les coureurs du tour cycliste arriveront demain dans notre ville.
     - collocations: tour cycliste; les grands tours
  13. [C1] machine qui fait pivoter la matière pendant qu’on lui donne forme
     - example: Le potier centre l’argile sur le tour avant de façonner son bol.
     - collocations: tour de potier; tour à bois; tour à métaux; travailler au tour
**Lexeme 2: tour**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈtuʁ/ (fr-FR)
  1. [A2] construction plus haute que large, indépendante ou intégrée à un bâtiment
     - example: Du haut de la tour, on aperçoit tout le port.
     - collocations: tour de contrôle; tour de guet; tour d’habitation; tour de bureaux; tour fortifiée
  2. [B2] pièce du jeu d’échecs qui se déplace horizontalement ou verticalement
     - example: J’ai pris sa tour avec mon fou au coup suivant.
  3. [B2] boîtier vertical qui contient les principaux éléments d’un ordinateur de bureau
     - example: J’ai branché l’écran et le clavier à la tour.
     - collocations: tour d’ordinateur
     - labels: domain computing

### 38. septante

**Lexeme 1: septante**, NUM
- grammar: invariable True
- said: /sɛp.ˈtɑ̃t/ (fr-FR)
  1. [A2] nombre égal à soixante plus dix
     - example: Ma grand-mère vient de fêter ses septante ans en famille.
     - collocations: septante et un; septante ans
     - regions: fr-BE only, fr-CH only, fr-CD only

### 39. monter

**Lexeme 1: monter**, VERB
- grammar: conjugation 1; valency Both; auxiliary both
- said: /mɔ̃.ˈte/ (fr-FR)
  1. [A1] se déplacer vers un endroit situé plus haut
     - example: Nous sommes montés à pied jusqu'au dernier étage de l'immeuble.
     - frames: monter qqch; monter sur qqch; monter à qqch
     - collocations: monter les escaliers; monter à pied; monter au sommet; monter sur scène; monter une côte
     - grammar: valency Both; auxiliary both; note takes être when intransitive and avoir with a direct object
     - opposites: descendre
  2. [A1] prendre place à l'intérieur d'un véhicule ou sur un animal
     - example: Dépêche-toi de monter dans le train avant que les portes ne ferment.
     - frames: monter dans qqch; monter en qqch; monter à qqch
     - collocations: monter dans le train; monter en voiture; monter à bord; monter à cheval; monter à vélo
     - grammar: valency Intr, mainly; auxiliary be; note takes avoir when transitive, as with a horse
     - opposites: descendre
  3. [A2] devenir plus élevé en quantité, en niveau ou en intensité
     - example: Les prix de l'énergie montent fortement depuis le début de l'hiver.
     - collocations: les prix montent; la température monte; la tension monte; la pression monte; monter en flèche; monter en puissance
     - grammar: valency Intr; auxiliary be
     - opposites: baisser
  4. [A2] porter ou déplacer quelque chose vers un endroit situé plus haut
     - example: Peux-tu m'aider à monter ces cartons lourds jusqu'au grenier ?
     - frames: monter qqch; monter qqch à qqn
     - collocations: monter les valises; monter les bagages; monter les courses
     - grammar: valency Tr; auxiliary have
     - opposites: descendre
  5. [A2] augmenter le niveau ou l'intensité du réglage d'un appareil
     - example: J'ai monté le chauffage parce qu'il faisait vraiment froid dans le salon.
     - frames: monter qqch
     - collocations: monter le son; monter le volume; monter le chauffage
     - grammar: valency Tr; auxiliary have
     - opposites: baisser
  6. [B1] assembler les différentes pièces d'un objet ou installer une structure
     - example: Il nous a fallu deux heures pour monter cette grande armoire.
     - frames: monter qqch
     - collocations: monter un meuble; monter une tente; monter un décor
     - grammar: valency Tr; auxiliary have
     - opposites: démonter
  7. [B1] créer, organiser et mettre en place une activité ou un projet
     - example: Après ses études, elle a décidé de monter sa propre entreprise.
     - frames: monter qqch
     - collocations: monter une entreprise; monter un projet; monter un spectacle; monter un dossier; monter une affaire
     - grammar: valency Tr; auxiliary have
  8. [B2] assembler et ordonner les images et les sons d'un film
     - example: Le réalisateur passe plusieurs semaines à monter son nouveau documentaire.
     - frames: monter qqch
     - collocations: monter un film; monter une vidéo; monter un reportage
     - grammar: valency Tr; auxiliary have
  9. [B2] atteindre un certain total ou une somme précise
     - example: Les frais de réparation se montent à plus de cinq cents euros.
     - frames: se monter à qqch
     - grammar: valency Refl; auxiliary be; note used as se monter à; pronoun is not reflexive
- relations: confusable montrer (VERB): similar spelling and sound, but montrer means to show

### 40. œil

**Lexeme 1: œil**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈœj/ (fr-FR)
- forms: yeux [Number=Plur] /ˈjø/
  1. [A1] organe qui permet à une personne ou à un animal de voir
     - example: Un grain de sable m’est entré dans l’œil gauche.
     - collocations: à l’œil nu; faire un clin d’œil; ouvrir les yeux; fermer les yeux; se frotter les yeux; avoir les larmes aux yeux; le blanc de l’œil
  2. [A2] regard que l’on porte sur quelqu’un ou sur quelque chose
     - example: Je garde un œil sur la casserole pendant que tu cuisines.
     - frames: jeter un coup d’œil à qqn/qqch; garder un œil sur qqn/qqch; suivre qqn/qqch des yeux; ne pas quitter qqn/qqch des yeux
     - collocations: jeter un coup d’œil; lever les yeux; baisser les yeux; détourner les yeux
  3. [B1] manière de considérer ou de juger quelqu’un ou quelque chose
     - example: Depuis notre discussion, je vois ce projet d’un autre œil.
     - frames: aux yeux de qqn; voir qqn/qqch d’un bon œil; voir qqn/qqch d’un mauvais œil
     - collocations: d’un autre œil; d’un œil neuf; d’un œil critique
     - labels: figurative True
  4. [B2] capacité à remarquer des détails qui échappent aux autres
     - example: Tu as l’œil, cette signature est bien une copie.
     - collocations: avoir l’œil; un œil exercé; avoir l’œil pour les détails
     - labels: figurative True
  5. [B2] zone de calme au centre d’un cyclone
     - example: Le vent est tombé au passage de l’œil du cyclone.
     - collocations: l’œil du cyclone; l’œil de l’ouragan
  6. [C1] bourgeon à partir duquel une nouvelle pousse peut se développer
     - example: Chaque morceau de pomme de terre à planter doit porter un œil.
     - collocations: les yeux d’une pomme de terre; tailler à deux yeux

### 41. couvent

**Lexeme 1: couvent**, NOUN
- grammar: gender Masc; countability Count
- said: /ku.ˈvɑ̃/ (fr-FR)
  1. [B2] établissement où vivent en communauté des religieux ou des religieuses
     - example: Elle a décidé d'entrer au couvent pour se consacrer à la prière.
     - collocations: entrer au couvent; se retirer au couvent; quitter le couvent; vivre au couvent
  2. [C1] école ou pensionnat dirigé par des religieuses pour les jeunes filles
     - example: Autrefois, de nombreuses jeunes filles recevaient toute leur instruction au couvent.
     - labels: time dated
- relations: confusable couver (VERB): spelled like couvent (/ˈkuv/), the third-person plural present of couver

### 42. falloir

**Lexeme 1: falloir**, VERB
- grammar: conjugation 3; irregular True; valency Impers; auxiliary have; note defective: conjugated only in the 3rd person singular; impersonal il is often dropped in informal speech
- said: /fa.ˈlwaʁ/ (fr-FR)
- forms: faut [Mood=Ind, Number=Sing, Person=3, Tense=Pres, VerbForm=Fin] /ˈfo/; fallait [Mood=Ind, Number=Sing, Person=3, Tense=Imp, VerbForm=Fin] /fa.ˈlɛ/; fallut [Mood=Ind, Number=Sing, Person=3, Tense=Past, VerbForm=Fin] /fa.ˈly/; faudra [Mood=Ind, Number=Sing, Person=3, Tense=Fut, VerbForm=Fin] /fo.ˈdʁa/; faudrait [Mood=Cnd, Number=Sing, Person=3, Tense=Pres, VerbForm=Fin] /fo.ˈdʁɛ/; faille [Mood=Sub, Number=Sing, Person=3, Tense=Pres, VerbForm=Fin] /ˈfaj/; fallu [Tense=Past, VerbForm=Part] /fa.ˈly/
  1. [A1] être obligatoire, indispensable ou souhaitable selon les règles ou les circonstances
     - example: Pour réussir cet examen, il faut travailler régulièrement toute l'année.
     - frames: il faut + inf; il faut que + subj
     - collocations: comme il faut; s'il le faut; faire ce qu'il faut; quand il le faut; il fallait s'y attendre
  2. [A2] être nécessaire à une personne ou indispensable pour faire quelque chose
     - example: Il me faudrait deux jours de plus pour terminer ce dossier.
     - frames: il faut qqch; il faut qqch à qqn; il faut qqch pour + inf
     - collocations: avoir tout ce qu'il faut; plus qu'il n'en faut
- relations: confusable valoir (VERB): similar spelling and pronunciation, especially il faut (it is necessary) and il vaut mieux (it is better); confusable faillir (VERB): similar spelling, and falloir has the subjunctive faille; faillir + infinitive means to almost do something

### 43. est

**Lexeme 1: est**, NOUN
- grammar: gender Masc; number Sing
- said: /ˈɛst/ (fr-FR)
  1. [A2] point cardinal situé du côté où le soleil se lève
     - example: Le vent souffle de l'est depuis plusieurs jours.
     - frames: à l'est de qqch
     - collocations: vers l'est; plein est; vent d'est; orienté à l'est; exposé à l'est
     - opposites: ouest
  2. [B1] partie d'un pays ou d'un territoire située du côté où le soleil se lève
     - example: Mes grands-parents habitent dans l'Est, près de la frontière allemande.
     - collocations: les pays de l'Est; l'Europe de l'Est; dans l'Est
     - grammar: note usually capitalised: l'Est
     - opposites: ouest
**Lexeme 2: est**, ADJ
- grammar: invariable True; position Attr; comparable False
- said: /ˈɛst/ (fr-FR)
  1. [B1] situé du côté où le soleil se lève
     - example: Nous avons garé la voiture près de l'entrée est du parc.
     - collocations: la côte est; la façade est; longitude est
     - grammar: note always after the noun
     - opposites: ouest
- relations: derived_from est (NOUN)

### 44. con

**Lexeme 1: con**, ADJ
- grammar: comparable True; note in casual speech often left unchanged for a woman: elle est con
- said: /ˈkɔ̃/ (fr-FR)
- forms: conne [Gender=Fem, Number=Sing] /ˈkɔn/
  1. [B2] qui manque d'intelligence ou agit sans réfléchir
     - example: Je ne suis pas assez con pour croire à cette histoire.
     - collocations: con comme un balai; con comme la lune; con comme ses pieds; complètement con; avoir l'air con
     - labels: formality informal, attitude vulgar
     - opposites: intelligent
  2. [B2] que l'on regrette parce que cela aurait pu se passer autrement
     - example: C'est con que tu ne puisses pas venir samedi soir.
     - frames: c'est con que + subj; c'est con de + inf
     - collocations: c'est con; c'est trop con
     - labels: formality informal, attitude vulgar
- relations: derived_from con (NOUN)
**Lexeme 2: con**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈkɔ̃/ (fr-FR)
  1. [B2] personne que l'on juge stupide ou méprisable
     - example: Arrête de faire le con et descends de ce mur.
     - collocations: faire le con; jouer au con; pauvre con; sale con; gros con; petit con; bande de cons
     - labels: formality informal, attitude vulgar, offensive
  2. [C2] sexe de la femme, dans sa partie extérieure
     - example: Ce poème ancien parle du con avec une grande liberté.
     - labels: attitude vulgar, time dated

### 45. plus

**Lexeme 1: plus**, ADV
- said: /ˈply/ (fr-FR: usually before an adjective or adverb beginning with a consonant sound), /ˈplys/ (fr-FR: usually when it ends a phrase or expresses a greater quantity before de)
  1. [A1] en quantité supérieure ou à un degré supérieur
     - example: Ce sac est plus lourd que le mien.
     - frames: plus + adj; plus + adv; plus de + nom; plus de + numéral; plus que qqn/qqch
     - collocations: de plus en plus; bien plus; un peu plus; encore plus; une fois de plus
     - opposites: moins
  2. [A2] au degré maximal ou en quantité maximale dans un ensemble donné
     - example: C'est au printemps que ce jardin attire le plus de visiteurs.
     - frames: le plus + adj; le plus + adv; le plus de + nom
     - opposites: moins
  3. [B1] sert à montrer que deux changements sont liés
     - example: Plus je relis cette lettre, plus elle m'intrigue.
     - grammar: note Often repeated at the start of two successive clauses.
**Lexeme 2: plus**, ADV
- said: /ˈply/ (fr-FR)
  1. [A2] sert à indiquer que ce qui était vrai auparavant a cessé de l’être
     - example: Depuis notre déménagement, nous ne prenons plus le bus.
     - frames: ne plus + inf; ne plus avoir de qqch
     - collocations: plus du tout; plus jamais; plus rien; plus personne; plus un seul
     - grammar: note Usually paired with ne in writing. Ne is often dropped in conversation.
     - opposites: encore
**Lexeme 3: plus**, ADP
- said: /ˈplys/ (fr-FR)
  1. [A1] sert à ajouter une quantité ou un élément à un autre
     - example: Nous serons douze adultes plus les trois enfants de ma sœur.
     - frames: qqch plus qqch
     - collocations: deux plus deux
     - opposites: moins
  2. [A2] sert à indiquer qu’un nombre est supérieur à zéro
     - example: La température remonte à plus trois degrés cet après-midi.
     - frames: plus + numéral
     - opposites: moins
**Lexeme 4: plus**, NOUN
- grammar: gender Masc; countability Count; invariable True
- said: /ˈplys/ (fr-FR)
  1. [B1] avantage qui s’ajoute à ce que l’on a déjà
     - example: Pour ce poste, savoir conduire serait un vrai plus.
     - collocations: apporter un plus; un vrai plus; un petit plus; les plus et les moins
  2. [A2] signe en forme de croix qui indique une addition ou un nombre positif
     - example: Tu as oublié le plus entre les deux nombres.
     - collocations: le signe plus
     - opposites: moins

### 46. fils

**Lexeme 1: fils**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfis/ (fr-FR)
  1. [A1] garçon ou homme considéré par rapport à ses parents
     - example: Nous accompagnons notre fils aîné à la gare demain matin.
     - collocations: de père en fils; fils unique; fils aîné; fils cadet; fils adoptif
  2. [C1] homme issu d'un pays, d'un peuple ou marqué par une époque
     - example: Par ses idées, cet artiste reste un vrai fils de son siècle.
     - frames: fils de qqch
     - collocations: fils du pays; fils de son temps
     - labels: figurative True, style literary
- relations: confusable fil (NOUN): the plural of fil (thread, wire) is also spelled fils, but pronounced with an l and a silent s

### 47. gens

**Lexeme 1: gens**, NOUN
- grammar: gender Masc; number Plur; note An adjective directly before gens usually takes the feminine if it has a distinct feminine form.
- said: /ˈʒɑ̃/ (fr-FR)
  1. [A1] personnes considérées ensemble, qu’elles aient ou non un lien entre elles
     - example: Les gens du quartier se retrouvent au marché le samedi.
     - collocations: les gens du coin; les gens du voyage; les petites gens; les gens de passage; les gens du métier; les gens de lettres
  2. [C1] personnes au service de quelqu’un ou placées sous ses ordres
     - example: Le maître appela ses gens pour préparer les chambres des invités.
     - labels: time dated
     - grammar: note Often used with a possessive.
**Lexeme 2: gens**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈʒɛns/ (fr-FR)
  1. [C2] groupe de familles romaines partageant un nom et se réclamant d’un ancêtre commun
     - example: Cette gens romaine comptait plusieurs familles influentes dans la ville.
     - labels: time historical, rare True

### 48. été

**Lexeme 1: été**, NOUN
- grammar: gender Masc; countability Count
- said: /e.ˈte/ (fr-FR)
  1. [A1] saison la plus chaude de l'année, entre le printemps et l'automne
     - example: Chaque été, nous passons deux semaines au bord de la mer.
     - collocations: en été; en plein été; l'été dernier; l'été prochain; les vacances d'été; l'heure d'été; un job d'été; l'été indien
