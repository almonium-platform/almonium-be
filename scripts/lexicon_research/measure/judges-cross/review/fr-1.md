# French: entries to check (1 of 6)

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

### 1. plus

**Lexeme 1: plus**, ADV
- said: /ˈply/ (fr-FR: before a consonant or in negative uses), /ˈplys/ (fr-FR: in positive uses at the end of a phrase or before que)
  1. [A1] à un degré supérieur, par comparaison avec un autre élément
     - example: Ce nouveau train est beaucoup plus rapide que l'ancien modèle.
     - frames: plus + adj; plus + adv; plus que qqn/qqch
     - collocations: de plus en plus
     - opposites: moins
  2. [A1] en quantité supérieure ou en nombre supérieur à une référence
     - example: Nous aurons besoin de plus de temps pour terminer ce projet.
     - frames: plus de + nom; plus que qqch
     - opposites: moins
  3. [A1] au degré maximal parmi tous les éléments d'un ensemble donné
     - example: Choisis le chemin le plus court pour rentrer avant la nuit.
     - frames: le plus + adj; le plus + adv
     - grammar: note preceded by le, la, or les
     - opposites: moins
  4. [A1] sert à indiquer qu'une action ou un état a cessé
     - example: Je ne travaille plus dans cette entreprise depuis le mois dernier.
     - frames: plus de + nom
     - collocations: non plus; plus jamais; plus rien; plus personne
     - grammar: note used with ne, which is often omitted in casual speech
     - opposites: encore
**Lexeme 2: plus**, NOUN
- grammar: gender Masc; countability Count; invariable True
- said: /ˈplys/ (fr-FR)
  1. [B1] avantage ou élément positif qui s'ajoute à un ensemble
     - example: Parler deux langues étrangères représente un vrai plus pour ce poste.
     - collocations: un vrai plus; être un plus; apporter un plus
     - opposites: moins
  2. [A2] signe mathématique indiquant une addition ou une valeur supérieure à zéro
     - example: Écris un plus devant ce chiffre pour indiquer une valeur positive.
     - collocations: le signe plus
     - labels: domain mathematics
     - opposites: moins
**Lexeme 3: plus**, CONJ
- said: /ˈplys/ (fr-FR)
  1. [A1] sert à additionner deux nombres ou à ajouter un élément à un autre
     - example: Le loyer coûte huit cents euros par mois, plus les charges.

### 2. été

**Lexeme 1: été**, NOUN
- grammar: gender Masc; countability Count
- said: /e.ˈte/ (fr-FR)
  1. [A1] saison la plus chaude de l'année, entre le printemps et l'automne
     - example: En été, nous aimons dîner dehors sur la terrasse quand il fait doux.
     - collocations: en été; en plein été; vacances d'été; heure d'été; passer l'été

### 3. septante

**Lexeme 1: septante**, NUM
- grammar: invariable True
- said: /sɛp.ˈtɑ̃t/ (fr-FR)
  1. [A2] en nombre égal à la somme de soixante et dix
     - example: Nous avons parcouru septante kilomètres à vélo ce matin.
     - collocations: les années septante
     - regions: fr-BE mainly, fr-CH mainly, fr-CD mainly
**Lexeme 2: septante**, NOUN
- grammar: gender Masc; countability Count; invariable True
- said: /sɛp.ˈtɑ̃t/ (fr-FR)
  1. [A2] nombre entier qui vient juste après soixante-neuf
     - example: Le septante est sorti deux fois de suite au tirage.
     - regions: fr-BE mainly, fr-CH mainly, fr-CD mainly

### 4. œil

**Lexeme 1: œil**, NOUN
- grammar: gender Masc; countability Count; irregular True
- said: /ˈœj/ (fr-FR)
- forms: yeux [Number=Plur] /ˈjø/
  1. [A1] organe qui permet aux humains et aux animaux de voir
     - example: J'ai une poussière dans l'œil gauche et ça me pique.
     - collocations: ouvrir les yeux; fermer les yeux; lever les yeux; baisser les yeux; cligner des yeux; se frotter les yeux; à l'œil nu; un clin d'œil
  2. [B1] regard ou attention que l'on porte à quelqu'un ou quelque chose
     - example: Peux-tu garder un œil sur ma valise pendant que j'achète un billet ?
     - frames: jeter un œil à qqch; garder un œil sur qqn/qqch; sous les yeux de qqn
     - collocations: jeter un œil; avoir l'œil; avoir bon œil; de ses propres yeux
  3. [B2] manière de juger, d'apprécier ou de considérer quelqu'un ou quelque chose
     - example: Aux yeux de ses collègues, cette décision semble totalement injuste.
     - frames: aux yeux de qqn
     - collocations: voir d'un bon œil; voir d'un mauvais œil; regarder d'un mauvais œil
     - labels: figurative True

### 5. con

**Lexeme 1: con**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈkɔ̃/ (fr-FR)
  1. [B1] personne qui manque d'intelligence ou qui agit de façon désagréable
     - example: N'écoute pas ses insultes, ce type est vraiment un pauvre con.
     - collocations: faire le con; un pauvre con; un petit con; un vieux con; une bande de cons
     - labels: formality informal, attitude vulgar, derogatory
  2. [C1] partie du corps de la femme qui forme ses organes génitaux
     - example: Sur cette toile audacieuse, le peintre dévoile le con d'une femme nue.
     - labels: attitude vulgar
**Lexeme 2: con**, ADJ
- grammar: comparable True
- said: /ˈkɔ̃/ (fr-FR)
- forms: conne [Gender=Fem, Number=Sing] /ˈkɔn/
  1. [B1] qui manque d'intelligence, de jugement ou de bon sens
     - example: Excuse-moi d'avoir posé une question aussi conne devant tout le groupe.
     - collocations: avoir l'air con; con comme ses pieds; une question conne
     - labels: formality informal, attitude vulgar, derogatory
     - opposites: intelligent
  2. [B2] qui cause de la déception, du regret ou de la contrariété
     - example: C'est vraiment con d'avoir oublié nos billets sur la table.
     - frames: c'est con de + inf; c'est con que + subj
     - labels: formality informal, attitude vulgar
- relations: derived_from con (NOUN)

### 6. tour

**Lexeme 1: tour**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈtuʁ/ (fr-FR)
  1. [A2] moment où une personne doit agir, après ou avant les autres
     - example: Attends ton tour, la dame était là avant toi.
     - collocations: à tour de rôle; chacun son tour; attendre son tour; à mon tour; c'est ton tour
  2. [A2] courte sortie à pied ou en véhicule, pour se détendre
     - example: Après le dîner, nous allons souvent faire un tour au parc.
     - collocations: faire un tour; faire un petit tour; un tour à vélo; un tour en voiture
  3. [A2] parcours complet autour d'un lieu ou à travers tout un espace
     - example: Mon rêve est de faire le tour du monde en bateau.
     - frames: faire le tour de qqch
     - collocations: faire le tour du monde; faire le tour de la question; faire le tour du propriétaire
  4. [B1] mouvement complet d'un objet autour de son axe
     - example: Donne encore un tour de clé avant de partir.
     - collocations: un tour de clé; tours par minute; un tour sur soi-même; un tour de vis
  5. [B1] action habile ou rusée faite pour amuser ou pour tromper quelqu'un
     - example: Les enfants adorent les tours de magie de leur grand-père.
     - frames: jouer un tour à qqn
     - collocations: un tour de magie; jouer un tour; un sale tour; un tour de passe-passe; un tour de cartes
  6. [B1] chacune des étapes successives d'une élection ou d'une compétition
     - example: Aucun candidat n'a obtenu la majorité au premier tour.
     - collocations: premier tour; second tour; au premier tour; élu au second tour; passer le premier tour
  7. [B2] mesure de la longueur autour d'une partie du corps ou d'un objet
     - example: Le tailleur prend mon tour de taille pour ajuster le pantalon.
     - collocations: tour de taille; tour de poitrine; tour de cou; tour de hanches
  8. [C1] manière dont une situation ou une affaire évolue
     - example: La discussion a pris un tour inquiétant en fin de soirée.
     - collocations: prendre un mauvais tour; prendre un tour inattendu
     - grammar: note mostly with prendre
  9. [C1] machine qui fait pivoter une pièce pour lui donner une forme
     - example: Elle façonne ses vases sur un vieux tour de potier.
     - collocations: tour de potier
     - labels: domain technology
**Lexeme 2: tour**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈtuʁ/ (fr-FR)
  1. [A2] construction très haute et étroite, ou grand immeuble à nombreux étages
     - example: Depuis le sommet de la tour, on voit toute la ville.
     - collocations: la tour Eiffel; tour de contrôle; tour d'habitation; tour de bureaux; s'enfermer dans sa tour d'ivoire
  2. [B2] pièce du jeu d'échecs qui se déplace en ligne droite
     - example: Avec sa tour, il menace maintenant mon roi.
     - labels: domain sport

### 7. falloir

**Lexeme 1: falloir**, VERB
- grammar: conjugation 3; irregular True; valency Impers; note impersonal: used only with il, in the third person singular
- said: /fa.ˈlwaʁ/ (fr-FR)
- forms: faut [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=3, Number=Sing] /ˈfo/; fallu [VerbForm=Part, Tense=Past] /fa.ˈly/; fallut [VerbForm=Fin, Mood=Ind, Tense=Past, Person=3, Number=Sing] /fa.ˈly/; faudra [VerbForm=Fin, Mood=Ind, Tense=Fut, Person=3, Number=Sing] /fo.ˈdʁa/; faille [VerbForm=Fin, Mood=Sub, Tense=Pres, Person=3, Number=Sing] /ˈfaj/
  1. [A1] être nécessaire ou obligatoire, devoir être fait
     - example: Il faut que tu partes maintenant si tu veux attraper ton train.
     - frames: il faut + inf; il faut que + subj
     - collocations: il le faut; s'il le faut; il faut absolument; il fallait y penser
     - grammar: auxiliary have
  2. [A2] être la chose dont on a besoin pour un but précis
     - example: Il me faut encore deux heures pour terminer ce travail.
     - frames: il faut qqch; il faut qqch à qqn; il faut qqch pour + inf
     - collocations: il faut du temps; il faut du courage; il faut de la patience
     - grammar: auxiliary have
  3. [C1] manquer, en parlant d'une quantité, pour qu'une chose se produise
     - example: Il s'en est fallu de peu que nous manquions notre avion.
     - frames: il s'en faut de qqch; il s'en faut de qqch que + subj
     - collocations: il s'en faut de peu; peu s'en faut; tant s'en faut; il s'en faut de beaucoup
     - grammar: reflexive True; auxiliary be; note always with en; the pronoun se has no meaning of its own

### 8. gens

**Lexeme 1: gens**, NOUN
- grammar: gender Masc; number Plur; note an adjective placed just before it is feminine (les vieilles gens); not counted with numbers
- said: /ˈʒɑ̃/ (fr-FR)
  1. [A1] personnes dont on ne précise ni le nombre ni l'identité
     - example: Beaucoup de gens attendent le bus devant la gare ce matin.
     - collocations: la plupart des gens; beaucoup de gens; les gens disent que; des gens bien; les braves gens; les petites gens; les jeunes gens
  2. [B2] personnes qui ont le même métier ou le même mode de vie
     - example: Les gens de mer connaissent bien les dangers de cette côte.
     - frames: gens de + nom
     - collocations: les gens du voyage; les gens de lettres; les gens de mer; les gens du métier; les gens de maison

### 9. couvent

**Lexeme 1: couvent**, NOUN
- grammar: gender Masc; countability Count
- said: /ku.ˈvɑ̃/ (fr-FR)
  1. [B1] maison où des religieuses ou des religieux vivent en communauté
     - example: On aperçoit le clocher du couvent depuis la place du village.
     - collocations: entrer au couvent; se retirer dans un couvent; un couvent de religieuses; un couvent de moines
  2. [B2] ensemble des religieuses ou des religieux qui vivent dans une même maison
     - example: Tout le couvent se réunit pour la prière du soir.
  3. [C1] établissement où des religieuses assuraient l’éducation des jeunes filles
     - example: Sa grand-mère avait appris à lire et à broder au couvent.
     - collocations: être élevée au couvent
     - labels: time historical

### 10. fils

**Lexeme 1: fils**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfis/ (fr-FR)
  1. [A1] garçon ou homme considéré par rapport à son père ou à sa mère
     - example: Leur fils aîné commence ses études de médecine cette année.
     - frames: fils de qqn
     - collocations: fils unique; fils aîné; fils cadet; fils adoptif; de père en fils; tel père, tel fils; fils à papa
  2. [C1] homme considéré par rapport au lieu ou au milieu dont il vient
     - example: Ce fils du pays est revenu ouvrir une boulangerie au village.
     - frames: fils de qqch
     - collocations: fils du pays; fils du peuple
     - labels: figurative True
- relations: confusable fil (NOUN): the plural of fil (thread) is also written fils but is pronounced /fil/, without the final s

### 11. est

**Lexeme 1: est**, NOUN
- grammar: gender Masc; number Sing
- said: /ˈɛst/ (fr-FR)
  1. [A1] direction du côté de l’horizon où le soleil se lève
     - example: Le village se trouve à l’est de la rivière.
     - frames: à l’est de qqch
     - collocations: plein est; d’est en ouest; vent d’est; mettre le cap à l’est
     - opposites: ouest
  2. [A2] partie d’un lieu ou d’un territoire du côté du soleil levant
     - example: Dans l’est du pays, la neige tient encore en avril.
     - frames: l’est de qqch
     - grammar: note Often capitalized when naming a geographic region
     - opposites: ouest
**Lexeme 2: est**, ADJ
- grammar: invariable True; position Attr; comparable False
- said: /ˈɛst/ (fr-FR)
  1. [A2] situé du côté du soleil levant ou tourné vers lui
     - example: Sur la côte est, on trouve surtout de petites plages.
     - collocations: côte est; façade est; versant est; aile est
     - opposites: ouest
- relations: adjective_of est (NOUN)
**Lexeme 3: Est**, PROPN
- grammar: gender Masc; number Sing
- said: /ˈɛst/ (fr-FR)
  1. [B2] ensemble formé par l’Union soviétique et ses alliés communistes pendant la guerre froide
     - example: Ce traité a marqué le rapprochement entre l’Est et l’Ouest.
     - collocations: bloc de l’Est; pays de l’Est
     - labels: time historical
     - opposites: Ouest

### 12. monter

**Lexeme 1: monter**, VERB
- grammar: conjugation 1; valency Both; auxiliary both
- said: /mɔ̃.ˈte/ (fr-FR)
  1. [A1] aller d’un endroit vers un autre situé plus haut
     - example: Nous sommes montés au dernier étage par l’escalier.
     - frames: monter à qqch; monter sur qqch; monter qqch
     - collocations: monter les escaliers; monter une côte; monter à pied; monter en ascenseur; monter sur scène; monter à l’échelle
     - grammar: valency Both; auxiliary both; note Use avoir with a direct object such as les escaliers and usually être otherwise.
     - opposites: descendre
  2. [A1] prendre place dans un véhicule ou sur un moyen de transport
     - example: Monte dans le bus pendant que je prends les billets.
     - frames: monter dans qqch; monter sur qqch; monter à bord de qqch
     - collocations: monter en voiture; monter dans le train; monter à bord; monter à vélo
     - grammar: valency Intr; auxiliary be
     - opposites: descendre
  3. [A2] atteindre une valeur plus élevée ou devenir plus intense
     - example: La température est montée de cinq degrés en une heure.
     - frames: monter à qqch; monter de qqch; monter jusqu’à qqch
     - collocations: les prix montent; la fièvre monte; la tension monte; le ton monte; monter en flèche; monter en puissance
     - grammar: valency Intr; auxiliary both
     - opposites: baisser
  4. [A2] porter ou déplacer une personne ou une chose vers un endroit plus élevé
     - example: Je te monte ta valise pendant que tu fermes la voiture.
     - frames: monter qqn/qqch; monter qqn/qqch à qqch; monter qqch à qqn
     - collocations: monter les bagages; monter le petit déjeuner
     - grammar: valency Tr; auxiliary have
     - opposites: descendre
  5. [A2] assembler les différentes pièces d’un objet pour pouvoir s’en servir
     - example: Il manque deux vis pour monter cette étagère.
     - frames: monter qqch
     - collocations: monter un meuble en kit; monter une tente; monter un échafaudage
     - grammar: valency Tr; auxiliary have
     - opposites: démonter
  6. [A2] augmenter la valeur ou l’intensité de ce que l’on règle
     - example: Tu peux monter le son pour que tout le monde entende.
     - frames: monter qqch
     - collocations: monter le son; monter le volume; monter le chauffage
     - grammar: valency Tr; auxiliary have
     - opposites: baisser
  7. [B1] réunir et organiser ce qu’il faut pour réaliser un projet
     - example: Avec deux amis, elle a monté une petite entreprise de transport.
     - frames: monter qqch
     - collocations: monter sa boîte; monter un dossier; monter un projet; monter une entreprise; monter un spectacle; monter une opération; monter un coup
     - grammar: valency Tr; auxiliary have
  8. [A2] présenter une pente qui mène vers un endroit plus élevé
     - example: Après le pont, la route monte doucement jusqu’au village.
     - frames: monter vers qqch; monter jusqu’à qqch
     - collocations: une rue qui monte; monter en pente douce
     - grammar: valency Intr; auxiliary be
     - opposites: descendre
  9. [A2] se tenir sur le dos d’un animal et le diriger
     - example: Elle monte le même cheval depuis le début des cours.
     - frames: monter qqch
     - collocations: monter à cheval; monter un cheval; monter à cru
     - grammar: valency Both; auxiliary have
  10. [B1] passer à un rang supérieur dans un groupe ou un classement
     - example: Grâce à cette victoire, notre équipe monte en première division.
     - frames: monter dans qqch; monter en qqch
     - collocations: monter en grade; monter dans la hiérarchie; monter au classement
     - labels: figurative True
     - grammar: valency Intr; auxiliary be
  11. [B2] atteindre une certaine somme quand on fait le total
     - example: Les frais de livraison se montent à douze euros.
     - frames: se monter à qqch
     - grammar: valency Refl; auxiliary be; note Se is part of the verb when stating a total.
  12. [B1] mettre une pièce en place sur un objet pour la fixer
     - example: Le garagiste a monté deux pneus neufs sur ma voiture.
     - frames: monter qqch sur qqch
     - collocations: monter un pneu; monter une pierre sur une bague
     - grammar: valency Tr; auxiliary have
     - opposites: démonter
  13. [B2] choisir et assembler des images ou des sons enregistrés dans un certain ordre
     - example: On a filmé le concert hier et on monte la vidéo aujourd’hui.
     - frames: monter qqch
     - collocations: monter un film; monter une vidéo; monter un reportage
     - grammar: valency Tr; auxiliary have
  14. [B1] battre une préparation pour lui donner du volume ou la rendre ferme
     - example: Montez les blancs en neige avant de les incorporer au chocolat.
     - frames: monter qqch
     - collocations: monter les blancs en neige; monter la crème en chantilly; monter une mayonnaise
     - labels: domain cooking
     - grammar: valency Tr; auxiliary have
  15. [B2] amener quelqu’un à se tourner contre une personne ou un groupe
     - example: Il cherche à monter les voisins les uns contre les autres.
     - frames: monter qqn contre qqn
     - collocations: monter les gens les uns contre les autres
     - labels: figurative True
     - grammar: valency Tr; auxiliary have
