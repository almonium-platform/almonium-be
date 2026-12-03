# French: entries to check (2 of 6)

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

### 13. été

**Lexeme 1: été**, NOUN
- grammar: gender Masc; countability Count
- said: /e.ˈte/ (fr-FR)
  1. [A1] saison la plus chaude de l'année, située entre le printemps et l'automne
     - example: Cet été, nous partons deux semaines au bord de la mer.
     - collocations: en été; en plein été; passer l'été; vacances d'été; heure d'été; été indien
     - opposites: hiver
- relations: confusable être (VERB): identical in spelling and pronunciation to été, the past participle of être

### 14. est

**Lexeme 1: est**, NOUN
- grammar: gender Masc; number Sing; invariable True
- said: /ˈɛst/ (fr-FR)
  1. [A2] point cardinal situé du côté où le soleil se lève
     - example: Notre village se trouve à dix kilomètres à l'est de la gare.
     - frames: à l'est de qqch
     - collocations: à l'est; plein est; vent d'est; d'est en ouest
     - opposites: ouest
  2. [A2] partie d'un pays ou d'un continent située du côté du soleil levant
     - example: De nombreuses usines textiles se sont installées dans l'est du pays.
     - frames: l'est de qqch
     - collocations: pays de l'Est; bloc de l'Est
     - grammar: note capitalized as Est when used alone to name a region
     - opposites: ouest
**Lexeme 2: est**, ADJ
- grammar: invariable True; position Attr; comparable False; note placed after the noun
- said: /ˈɛst/ (fr-FR)
  1. [B1] situé du côté où le soleil se lève, tourné vers ce point cardinal
     - example: Nous préférons longer la côte est de l'île pour éviter le vent.
     - collocations: la côte est; le versant est; la façade est; la banlieue est
     - opposites: ouest
- relations: derived_from est (NOUN)

### 15. œil

**Lexeme 1: œil**, NOUN
- grammar: gender Masc; countability Count; irregular True
- said: /ˈœj/ (fr-FR)
- forms: yeux [Number=Plur] /ˈjø/
  1. [A1] organe de la vue, placé dans le visage chez l'homme et les animaux
     - example: J'ai une poussière dans l'œil depuis ce matin, ça me gêne.
     - collocations: ouvrir les yeux; fermer les yeux; lever les yeux; baisser les yeux; cligner des yeux; avoir les yeux bleus; à l'œil nu; en un clin d'œil
  2. [B1] regard que l'on porte sur quelqu'un ou quelque chose, avec attention ou jugement
     - example: Garde un œil sur ton petit frère pendant que je travaille.
     - frames: garder un œil sur qqn/qqch; avoir l'œil sur qqn/qqch; sous l'œil de qqn
     - collocations: jeter un coup d'œil; avoir l'œil; voir d'un bon œil; voir d'un mauvais œil; d'un œil attentif
  3. [C1] petit trou par lequel on fait passer un fil, une corde ou un manche
     - example: Elle a du mal à passer le fil dans l'œil de l'aiguille.

### 16. plus

**Lexeme 1: plus**, ADV
- grammar: invariable True
- said: /ˈply/ (fr-FR: in negation, and before an adjective or an adverb), /ˈplys/ (fr-FR: meaning more, after a verb or at the end of a phrase)
  1. [A1] à un degré supérieur, dans une comparaison avec autre chose
     - example: Mon frère est plus grand que moi depuis l'année dernière.
     - frames: plus + adj + que qqn/qqch; plus + adv + que qqn/qqch
     - collocations: de plus en plus; plus ou moins; beaucoup plus; bien plus
     - opposites: moins
  2. [A1] marque qu'une action ou un état qui existait avant a cessé
     - example: Nous n'habitons plus dans ce quartier depuis cinq ans.
     - frames: ne + verbe + plus
     - collocations: plus jamais; ne plus rien; plus personne; non plus
     - grammar: note with ne in standard French; ne is often dropped in speech
  3. [A2] en plus grande quantité, en plus grand nombre ou plus souvent
     - example: Tu devrais dormir plus si tu veux être en forme.
     - frames: plus de + nom; plus que qqn/qqch
     - collocations: plus de la moitié; de plus; sans plus; travailler plus
     - opposites: moins
  4. [A2] au degré le plus haut parmi plusieurs personnes ou choses
     - example: C'est la plus belle plage que j'aie jamais vue.
     - frames: le plus + adj; le plus + adv; le plus de + nom
     - collocations: le plus possible; au plus tard; tout au plus; au plus vite
     - opposites: moins
**Lexeme 2: plus**, NOUN
- grammar: gender Masc; countability Count; invariable True
- said: /ˈplys/ (fr-FR)
  1. [B1] élément positif qui donne un avantage supplémentaire
     - example: Parler anglais est un vrai plus pour ce poste.
     - collocations: un vrai plus; un petit plus; apporter un plus
     - labels: formality informal
  2. [B1] signe d'une croix qui indique une addition ou un nombre positif
     - example: N'oublie pas d'écrire le plus entre les deux nombres.
     - collocations: le signe plus
     - opposites: moins
- relations: derived_from plus (ADV)
**Lexeme 3: plus**, CONJ
- grammar: invariable True
- said: /ˈplys/ (fr-FR)
  1. [A1] sert à indiquer qu'on ajoute un nombre ou un élément à un autre
     - example: Trois plus quatre font sept, c'est facile à calculer.
     - frames: qqch plus qqch

### 17. monter

**Lexeme 1: monter**, VERB
- grammar: conjugation 1; valency Both; auxiliary both
- said: /mɔ̃.ˈte/ (fr-FR)
  1. [A1] se déplacer du bas vers le haut ou vers un endroit plus élevé
     - example: Nous sommes montés au grenier pour chercher les décorations.
     - frames: monter à qqch; monter dans qqch; monter sur qqch; monter qqch
     - collocations: monter à l'étage; monter l'escalier; monter les marches quatre à quatre; monter sur le toit; monter sur scène
     - grammar: valency Both; auxiliary both; note Takes avoir with a direct object and usually être otherwise.
     - opposites: descendre
  2. [A1] prendre place dans un véhicule ou sur un moyen de transport
     - example: Nous sommes montés dans le bus juste avant son départ.
     - frames: monter dans qqch; monter sur qqch
     - collocations: monter à bord; monter en voiture; monter dans le train; monter sur un vélo
     - grammar: valency Intr; auxiliary be
     - opposites: descendre
  3. [A2] augmenter en quantité, en valeur, en hauteur ou en intensité
     - example: Le prix du pain est monté de quelques centimes.
     - frames: monter de qqch; monter à qqch; monter jusqu'à qqch
     - collocations: monter en flèche; le ton monte; la tension monte; la marée monte; les prix montent; monter en puissance
     - grammar: valency Intr; auxiliary both
     - opposites: baisser
  4. [A2] assembler des pièces ou mettre un élément en place
     - example: Tu peux monter la tente pendant que je prépare le repas.
     - frames: monter qqch; monter qqch sur qqch
     - collocations: monter une tente; monter un meuble; monter un pneu; monter un moteur; monter une cloison
     - grammar: valency Tr; auxiliary have
     - opposites: démonter
  5. [A2] transporter une personne ou une chose vers un endroit plus haut
     - example: Peux-tu monter les courses pendant que je gare la voiture ?
     - frames: monter qqn/qqch; monter qqn/qqch à qqch; monter qqn/qqch dans qqch
     - collocations: monter les courses; monter les bagages
     - grammar: valency Tr; auxiliary have
     - opposites: descendre
  6. [B1] réunir et organiser les éléments nécessaires pour préparer ou lancer quelque chose
     - example: Avec deux collègues, je monte un projet pour le quartier.
     - frames: monter qqch
     - collocations: monter un dossier; monter un projet; monter une entreprise; monter un spectacle; monter une opération; monter un coup
     - grammar: valency Tr; auxiliary have
  7. [A2] faire passer une valeur ou un réglage à un niveau plus élevé
     - example: Monte un peu le son, je n'entends pas les paroles.
     - frames: monter qqch
     - collocations: monter le son; monter le chauffage; monter les prix
     - grammar: valency Tr; auxiliary have
     - opposites: baisser
  8. [A2] présenter une pente dans le sens où l'on regarde ou avance
     - example: La rue monte doucement jusqu'à la place du village.
     - frames: monter jusqu'à qqch
     - collocations: monter à pic; monter en pente douce
     - grammar: valency Intr; auxiliary have
     - opposites: descendre
  9. [B1] sélectionner et assembler des images ou des sons pour former un ensemble
     - example: Je monte une vidéo avec les images prises pendant nos vacances.
     - frames: monter qqch
     - collocations: monter un film; monter une vidéo; monter un reportage
     - grammar: valency Tr; auxiliary have
  10. [B1] progresser dans un classement, dans une hiérarchie ou dans l'estime du public
     - example: Après sa victoire, notre équipe monte en première division.
     - frames: monter dans qqch; monter de qqch
     - collocations: monter en grade; monter au classement; monter en première division
     - labels: figurative True
     - grammar: valency Intr; auxiliary be
  11. [B1] se déplacer sur le dos d'un cheval ou d'un autre animal
     - example: Depuis quelques semaines, je monte un cheval gris très calme.
     - frames: monter qqch
     - collocations: monter à cheval; monter à cru
     - grammar: valency Both; auxiliary have
  12. [B2] aller vers le nord ou vers un lieu considéré comme plus important
     - example: Ma sœur monte à la capitale pour passer un concours.
     - frames: monter à qqch; monter vers qqch
     - collocations: monter à la capitale
     - grammar: valency Intr; auxiliary be
  13. [B2] pousser quelqu'un à éprouver de l'hostilité envers une autre personne
     - example: Il essaie de monter les voisins contre la nouvelle gardienne.
     - frames: monter qqn contre qqn
     - collocations: monter les uns contre les autres
     - labels: figurative True
     - grammar: valency Tr; auxiliary have
  14. [B2] donner du volume ou de la tenue à une préparation en la battant
     - example: Monte les blancs en neige avant de les ajouter au chocolat.
     - frames: monter qqch
     - collocations: monter des blancs en neige; monter une mayonnaise; monter une crème en chantilly
     - labels: domain cooking
     - grammar: valency Tr; auxiliary have
  15. [B2] atteindre une certaine somme ou un certain total
     - example: Les frais de réparation se montent à trois cents euros.
     - frames: se monter à qqch
     - grammar: valency Refl; auxiliary be; note The pronoun marks the expression of a total.

### 18. septante

**Lexeme 1: septante**, NUM
- grammar: invariable True
- said: /sɛp.ˈtɑ̃t/ (fr-FR)
  1. [A2] nombre égal à soixante plus dix, qui vient juste après soixante-neuf
     - example: Nous attendons environ septante personnes pour le repas de samedi soir.
     - collocations: les années septante
     - regions: fr-BE mainly, fr-CH mainly

### 19. falloir

**Lexeme 1: falloir**, VERB
- grammar: irregular True; conjugation 3; auxiliary both; note Finite forms take the impersonal subject il.
- said: /fa.ˈlwaʁ/ (fr-FR)
- forms: faut [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=3, Number=Sing] /ˈfo/; fallu [VerbForm=Part, Tense=Past] /fa.ˈly/; fallut [VerbForm=Fin, Mood=Ind, Tense=Past, Person=3, Number=Sing] /fa.ˈly/; faudra [VerbForm=Fin, Mood=Ind, Tense=Fut, Person=3, Number=Sing] /fo.ˈdʁa/; faille [VerbForm=Fin, Mood=Sub, Tense=Pres, Person=3, Number=Sing] /ˈfaj/; fallait [VerbForm=Fin, Mood=Ind, Tense=Imp, Person=3, Number=Sing] /fa.ˈlɛ/
  1. [A1] être nécessaire ou souhaitable de faire quelque chose
     - example: Il faut que tu signes au bas de la page.
     - frames: il faut + inf; il faut que + subj
     - grammar: valency Impers; auxiliary have
  2. [A1] être nécessaire à quelqu’un ou à la réalisation de quelque chose
     - example: Il nous faut deux chaises de plus pour le dîner.
     - frames: il faut qqch; il faut qqch à qqn; il faut qqch pour + inf
     - collocations: il faut du temps; il faut de la patience; tout ce qu’il faut
     - grammar: valency Impers; auxiliary have
  3. [B2] manquer quelque chose pour atteindre un résultat ou pour qu’un événement se produise
     - example: Il s’en est fallu de peu que je rate le dernier train.
     - frames: il s’en faut de peu que + subj; il s’en faut de qqch que + subj
     - collocations: il s’en faut de peu; loin s’en faut; peu s’en faut
     - grammar: valency Refl; reflexive True; auxiliary be; note Se and en are fixed parts of this impersonal construction.
  4. [B2] présenter une explication comme la seule qui paraisse possible
     - example: Il faut qu’il ait vraiment mal pour demander de l’aide.
     - frames: il faut que + subj
     - grammar: valency Impers; auxiliary have

### 20. couvent

**Lexeme 1: couvent**, NOUN
- grammar: gender Masc; countability Count
- said: /ku.ˈvɑ̃/ (fr-FR)
  1. [B2] maison où des religieux ou des religieuses vivent ensemble
     - example: À vingt ans, ma tante est entrée au couvent.
     - collocations: entrer au couvent; se retirer dans un couvent; quitter le couvent; la chapelle du couvent

### 21. gens

**Lexeme 1: gens**, NOUN
- grammar: gender Masc; number Plur; note an adjective placed just before it is feminine (de vieilles gens); not used after a number
- said: /ˈʒɑ̃/ (fr-FR)
  1. [A1] ensemble de personnes dont on ne précise ni le nombre ni l'identité
     - example: Beaucoup de gens prennent le train pour aller travailler.
     - collocations: les jeunes gens; la plupart des gens; beaucoup de gens; peu de gens; des gens bien; les braves gens; les gens du coin; les vieilles gens
  2. [B2] personnes qui ont le même métier ou appartiennent au même milieu
     - example: Ce salon réunit chaque année des gens de lettres et des éditeurs.
     - frames: gens de + nom
     - collocations: gens de lettres; gens du voyage; gens de mer; gens d'affaires; gens de maison; gens d'Église; gens du monde
  3. [C2] personnes employées au service d'une maison ou d'un maître
     - example: Le comte ordonna à ses gens de préparer la voiture.
     - labels: time dated
- relations: confusable personne (NOUN): gens cannot be counted with a number; say trois personnes, not trois gens

### 22. tour

**Lexeme 1: tour**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈtuʁ/ (fr-FR)
  1. [A2] moment où une personne doit agir, avant ou après les autres
     - example: Attends un peu, ce sera bientôt ton tour de jouer.
     - frames: c'est au tour de qqn; c'est le tour de qqn; c'est au tour de qqn de + inf
     - collocations: attendre son tour; à tour de rôle; chacun son tour; passer son tour; tour à tour; à mon tour
  2. [A2] trajet qui longe le bord d'un lieu ou en parcourt les différentes parties
     - example: Nous avons fait le tour du lac à vélo en deux heures.
     - frames: faire le tour de qqch; le tour de qqch
     - collocations: faire le tour; tour du monde; tour de piste; tour d'honneur; faire le tour de la question
  3. [A2] petite sortie à pied ou en véhicule, sans but précis
     - example: Après le dîner, on va faire un tour dans le quartier.
     - collocations: faire un tour; aller faire un tour; un petit tour; un tour en ville; un tour en voiture
  4. [B1] chacune des étapes d'une élection ou d'une compétition
     - example: Le candidat a été éliminé dès le premier tour de l'élection.
     - collocations: premier tour; second tour; tour de scrutin; tour préliminaire; tour de qualification
  5. [B1] exercice habile ou surprenant présenté pour étonner ceux qui regardent
     - example: Mon oncle connaît des tours de magie qui amusent les enfants.
     - collocations: tour de magie; tour de cartes; tour de passe-passe; faire un tour; avoir plus d'un tour dans son sac
  6. [B2] action faite pour tromper quelqu'un ou se moquer de lui
     - example: Mes cousins m'ont joué un tour en cachant mes chaussures.
     - frames: jouer un tour à qqn
     - collocations: jouer un tour; jouer un mauvais tour; un sale tour
  7. [B1] mouvement complet d'une chose qui pivote sur elle-même
     - example: Donne deux tours de clé avant de quitter la maison.
     - collocations: tour de clé; fermer à double tour; tour de vis; tours par minute; faire un tour sur soi-même
  8. [B1] longueur de la ligne qui limite un objet ou une partie du corps
     - example: La vendeuse a mesuré mon tour de taille avant de choisir la jupe.
     - frames: tour de qqch
     - collocations: tour de taille; tour de poitrine; tour de hanches; tour de tête; tour de cou
  9. [C1] manière dont une situation évolue ou dont une idée est exprimée
     - example: La discussion a pris un tour inattendu en fin de soirée.
     - frames: prendre un tour + adj
     - collocations: tour de phrase
  10. [C1] machine qui fait pivoter une pièce pendant qu'on lui donne sa forme
     - example: Le potier pose l'argile au centre de son tour.
     - collocations: tour de potier; tour à bois
- relations: derived_from tourner (VERB), for sense 1, 2, 3, 4, 5, 6, 7, 8, 9 only
**Lexeme 2: tour**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈtuʁ/ (fr-FR)
  1. [A2] construction haute et étroite, isolée ou faisant partie d'un château ou d'une église
     - example: Du haut de la tour du château, on voit toute la vallée.
     - collocations: tour de guet; tour de contrôle; tour du château
  2. [B1] immeuble moderne très haut, avec de nombreux étages
     - example: Ils habitent au vingtième étage d'une tour en banlieue.
     - collocations: tour de bureaux; tour d'habitation
  3. [B2] pièce du jeu d'échecs qui avance en ligne droite
     - example: Elle a déplacé sa tour pour protéger le roi.

### 23. con

**Lexeme 1: con**, ADJ
- grammar: comparable True
- said: /ˈkɔ̃/ (fr-FR)
- forms: conne [Gender=Fem, Number=Sing] /ˈkɔn/
  1. [B2] qui manque d'intelligence ou de bon sens, jugé stupide
     - example: Franchement, il faut être vraiment con pour croire cette histoire.
     - collocations: avoir l'air con; se sentir con; rester con; con comme un balai; con comme la lune
     - labels: formality informal, attitude vulgar, derogatory
     - opposites: intelligent
  2. [B2] fâcheux, regrettable ou ennuyeux dans une situation donnée
     - example: C'est vraiment con que le train soit parti sans nous.
     - frames: c'est con de + inf; c'est con que + subj
     - labels: formality informal, attitude vulgar
- relations: derived_from con (NOUN)
**Lexeme 2: con**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈkɔ̃/ (fr-FR)
- forms: conne [Gender=Fem, Number=Sing] /ˈkɔn/
  1. [B2] personne jugée stupide, bête ou particulièrement désagréable
     - example: Ce voisin est un vrai con qui se plaint tout le temps.
     - collocations: faire le con; pauvre con; vieux con; petit con; gros con; sale con; espèce de con
     - labels: formality informal, attitude vulgar, derogatory, offensive
  2. [C1] partie extérieure de l'organe génital de la femme
     - example: Il glissa doucement sa main entre ses cuisses jusqu'au con.
     - labels: formality informal, attitude vulgar

### 24. fils

**Lexeme 1: fils**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfis/ (fr-FR)
  1. [A1] enfant de sexe masculin, quel que soit son âge, par rapport à ses parents
     - example: Mon fils aîné vient de devenir père à son tour.
     - frames: fils de qqn
     - collocations: de père en fils; tel père, tel fils; fils unique; fils aîné; fils cadet; fils adoptif
  2. [B2] homme que ses origines ou sa manière de vivre rattachent à un milieu
     - example: Même après trente ans d’absence, il reste un fils du pays.
     - frames: fils de qqch
     - collocations: un fils du pays; un fils de son temps
     - labels: figurative True
- relations: confusable fil (NOUN): The plural of fil is also written fils. It is pronounced /ˈfil/, while the family noun is pronounced /ˈfis/ in both numbers.
**Lexeme 2: Fils**, NOUN
- grammar: gender Masc; number Sing
- said: /ˈfis/ (fr-FR)
  1. [B2] deuxième personne de la Trinité, que les chrétiens reconnaissent en Jésus-Christ
     - example: Dans cette prière, les fidèles s’adressent au Fils.
     - labels: domain religion
**Lexeme 3: fils**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfils/ (fr-FR)
  1. [C2] unité valant une fraction de la monnaie principale dans plusieurs pays arabes
     - example: On m’a rendu la monnaie avec une pièce de cinquante fils.
