# French: entries to check (6 of 6)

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

### 61. gens

**Lexeme 1: gens**, NOUN
- grammar: gender Masc; number Plur; note adjectives immediately before gens take the feminine form (de vieilles gens, bonnes gens)
- said: /ˈʒɑ̃/ (fr-FR)
  1. [A1] personnes en nombre indéterminé, considérées ensemble ou en général
     - example: Beaucoup de gens préfèrent voyager en train plutôt qu'en voiture.
     - collocations: beaucoup de gens; peu de gens; la plupart des gens; les jeunes gens; les vieilles gens; les bonnes gens; les gens du coin
  2. [B1] personnes appartenant à un même milieu, une profession ou une catégorie sociale
     - example: Ce quartier accueille surtout des gens d'affaires venus de plusieurs pays.
     - frames: gens de + nom
     - collocations: gens d'affaires; gens de lettres; gens de mer; gens de maison; gens du voyage; gens du monde
  3. [C1] personnes employées au service d'une maison ou d'une famille
     - example: Autrefois, les grandes familles logeaient leurs gens sous les toits.
     - labels: time dated
- relations: confusable personne (NOUN): personne is used with exact numbers (trois personnes), whereas gens is plural-only and used for an indefinite number

### 62. est

**Lexeme 1: est**, NOUN
- grammar: gender Masc; number Sing
- said: /ˈɛst/ (fr-FR)
  1. [A2] point cardinal du côté où le soleil se lève
     - example: Pour rejoindre la côte, nous mettons le cap à l’est.
     - frames: à l’est de qqch
     - collocations: plein est; un vent d’est; d’est en ouest; mettre le cap à l’est
     - opposites: ouest
  2. [A2] partie d’un territoire située du côté où le soleil se lève
     - example: De fortes pluies sont attendues dans l’est du pays.
     - frames: l’est de qqch
     - opposites: ouest
**Lexeme 2: est**, ADJ
- grammar: invariable True; position Attr; comparable False
- said: /ˈɛst/ (fr-FR)
  1. [A2] situé ou tourné du côté où le soleil se lève
     - example: La façade est reçoit la lumière dès le matin.
     - collocations: la côte est; la façade est; l’aile est
     - opposites: ouest
- relations: derived_from est (NOUN)
**Lexeme 3: Est**, PROPN
- grammar: gender Masc; number Sing
- said: /ˈɛst/ (fr-FR)
  1. [B2] ensemble des pays d’Europe orientale, en particulier ceux de l’ancien bloc communiste
     - example: Après la chute du rideau de fer, elle a parcouru les pays de l’Est.
     - collocations: les pays de l’Est; le bloc de l’Est

### 63. septante

**Lexeme 1: septante**, NUM
- grammar: invariable True
- said: /sɛp.ˈtɑ̃t/ (fr-FR)
  1. [A1] en quantité égale à soixante plus dix
     - example: Nous avons vendu septante billets pour le concert de samedi.
     - frames: septante + nom pluriel
     - collocations: les années septante
     - regions: fr-BE mainly, fr-CH mainly, fr-002 mainly
**Lexeme 2: septante**, NOUN
- grammar: gender Masc; invariable True
- said: /sɛp.ˈtɑ̃t/ (fr-FR)
  1. [A1] nombre qui suit immédiatement soixante-neuf, ou signe qui le représente
     - example: Au loto, le septante est le dernier numéro sorti.
     - regions: fr-BE mainly, fr-CH mainly, fr-002 mainly
- relations: derived_from septante (NUM)
**Lexeme 3: Septante**, PROPN
- grammar: gender Fem; number Sing
- said: /sɛp.ˈtɑ̃t/ (fr-FR)
  1. [C2] ancienne traduction en grec des textes de la Bible juive
     - example: Cette édition cite la Septante à côté du texte hébreu.
     - labels: domain religion
**Lexeme 4: Septante**, PROPN
- grammar: gender Masc; number Plur
- said: /sɛp.ˈtɑ̃t/ (fr-FR)
  1. [C2] traducteurs auxquels la tradition attribue la première version grecque de la Bible juive
     - example: La préface raconte comment les Septante auraient traduit le texte.
     - collocations: la version des Septante
     - labels: domain religion

### 64. con

**Lexeme 1: con**, ADJ
- grammar: comparable True; note Sometimes invariable, especially when describing things.
- said: /ˈkɔ̃/ (fr-FR)
- forms: conne [Gender=Fem, Number=Sing] /ˈkɔn/
  1. [B1] qui manque de bon sens ou qui révèle un mauvais jugement
     - example: J’ai été con de lui prêter mes clés sans réfléchir.
     - collocations: con comme ses pieds; con comme la lune; pas con; une idée conne; une remarque conne
     - labels: formality informal, attitude vulgar
  2. [B1] regrettable et de nature à causer une déception ou un désagrément
     - example: C’est con qu’on ne puisse pas se voir avant ton départ.
     - frames: c’est con que + subj; c’est con de + inf
     - labels: formality informal, attitude vulgar
  3. [B2] très simple à comprendre ou à faire
     - example: Le réglage est tout con, il suffit de tourner la molette.
     - collocations: tout con
     - labels: formality informal, attitude vulgar
**Lexeme 2: con**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈkɔ̃/ (fr-FR)
  1. [B1] personne jugée stupide ou dont on désapprouve fortement le comportement
     - example: Ce con a encore bloqué la sortie avec sa voiture.
     - collocations: faire le con; un sale con; un gros con; un pauvre con; un vieux con; le roi des cons; comme un con
     - labels: formality informal, attitude derogatory, vulgar
  2. [C2] ensemble des parties externes du sexe d’une femme
     - example: Elle remonta sa jupe pour lui montrer son con.
     - labels: attitude vulgar, time dated, rare True

### 65. fils

**Lexeme 1: fils**, NOUN
- grammar: gender Masc; countability Count; invariable True
- said: /ˈfis/ (fr-FR)
  1. [A1] enfant de sexe masculin, par rapport à son père ou à sa mère
     - example: Leur fils aîné vient de commencer ses études de médecine.
     - frames: fils de qqn
     - collocations: fils unique; fils aîné; fils cadet; fils adoptif; de père en fils
     - opposites: fille
  2. [C1] homme considéré comme issu d'un pays, d'un milieu ou d'une époque
     - example: Ce poète, fils du peuple, n'a jamais oublié ses origines modestes.
     - frames: fils de qqch
     - labels: style literary, figurative True
  3. [B2] Jésus-Christ, deuxième personne de la Trinité chrétienne
     - example: Le prêtre bénit l'assemblée au nom du Père, du Fils et du Saint-Esprit.
     - collocations: le Fils de Dieu
     - labels: domain religion
     - grammar: note written with a capital: le Fils
- relations: confusable fil (NOUN): the plural of fil (thread, wire) is also spelled fils but is said /fil/

### 66. été

**Lexeme 1: été**, NOUN
- grammar: gender Masc; countability Count
- said: /e.ˈte/ (fr-FR)
- spellings: été (fr-FR, fr-CA, fr-BE, fr-CH); esté [older books only]
  1. [A1] saison la plus chaude de l’année, entre le printemps et l’automne
     - example: Cet été, nous passerons deux semaines au bord de la mer.
     - collocations: les vacances d’été; passer l’été; au cœur de l’été; un été caniculaire; le solstice d’été

### 67. tour

**Lexeme 1: tour**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈtuʁ/ (fr-FR)
  1. [A2] courte promenade ou petit déplacement fait pour se détendre ou découvrir un lieu
     - example: Nous allons faire un tour au marché avant que la pluie arrive.
     - collocations: faire un tour; faire un petit tour; un tour en ville; un tour à vélo
  2. [A2] moment où vient la place de quelqu'un dans un ordre établi
     - example: Attends patiemment ton tour avant de poser ta question au professeur.
     - collocations: attendre son tour; chacun son tour; passer son tour; à tour de rôle
  3. [A2] mouvement circulaire complet ou parcours fermé qui ramène au point de départ
     - example: Les athlètes ont fait le tour du stade en moins d'une minute.
     - frames: faire le tour de qqch
     - collocations: tour de piste; tour de clé; tour du monde; faire un tour complet
  4. [B1] étape d'une élection ou d'une compétition qui permet de sélectionner des participants
     - example: Deux candidats restent en lice pour le second tour de l'élection.
     - collocations: premier tour; second tour; deuxième tour; tour suivant; tour préliminaire
  5. [B1] bord extérieur d'un objet ou d'une partie du corps, et sa mesure
     - example: Le tailleur mesure mon tour de taille avant de couper le tissu.
     - frames: tour de qqch
     - collocations: tour de taille; tour de tête; tour de cou; tour de poitrine
  6. [B1] action habile ou ruse destinée à surprendre, amuser ou tromper quelqu'un
     - example: Il a joué un mauvais tour à son frère pendant la fête.
     - frames: jouer un tour à qqn
     - collocations: tour de magie; tour de cartes; tour de passe-passe; jouer un mauvais tour
  7. [B2] manière dont une situation, une affaire ou une conversation évolue
     - example: Soudain, la discussion a pris un tour beaucoup plus sérieux.
     - collocations: prendre un mauvais tour; prendre un tour inattendu; prendre un tour sérieux
**Lexeme 2: tour**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈtuʁ/ (fr-FR)
  1. [A2] bâtiment très haut et relativement étroit, isolé ou intégré à un édifice
     - example: Depuis le sommet de cette vieille tour, on aperçoit toute la vallée.
     - collocations: tour de contrôle; tour de guet; tour d'habitation; tour de bureaux; tour médiévale
  2. [B1] pièce du jeu d'échecs qui se déplace en ligne droite
     - example: En fin de partie, j'ai déplacé ma tour pour protéger mon roi.

### 68. couvent

**Lexeme 1: couvent**, NOUN
- grammar: gender Masc; countability Count
- said: /ku.ˈvɑ̃/ (fr-FR)
  1. [B1] maison où des religieux ou des religieuses vivent en communauté
     - example: Les sœurs de ce couvent cultivent un grand jardin potager.
     - collocations: entrer au couvent; se retirer dans un couvent; un couvent de religieuses; un ancien couvent; fonder un couvent
  2. [C1] école tenue par des religieuses, où des jeunes filles étaient logées
     - example: Ses parents l'avaient mise au couvent jusqu'à ses dix-huit ans.
     - collocations: être élevée au couvent; sortir du couvent; mettre sa fille au couvent
     - labels: time dated

### 69. monter

**Lexeme 1: monter**, VERB
- grammar: conjugation 1; valency Both; auxiliary both
- said: /mɔ̃.ˈte/ (fr-FR)
  1. [A1] aller vers un endroit plus haut que celui où l'on est
     - example: Nous montons au troisième étage par l'escalier.
     - frames: monter à qqch; monter sur qqch; monter dans qqch; monter + inf
     - collocations: monter à l'étage; monter sur une chaise; monter à l'échelle; monter sur scène; monter se coucher
     - grammar: valency Intr; auxiliary be
     - opposites: descendre
  2. [A2] prendre place dans un véhicule ou sur un animal pour se déplacer
     - example: Dépêchez-vous de monter dans le train avant le départ.
     - frames: monter dans qqch; monter sur qqch
     - collocations: monter en voiture; monter à bord; monter à cheval; monter dans le bus; monter à vélo
     - grammar: valency Intr; auxiliary be
     - opposites: descendre
  3. [B1] atteindre un niveau, un prix ou une valeur plus élevés
     - example: Les prix de l'essence ont encore monté cette semaine.
     - collocations: monter en flèche; faire monter les prix; le ton monte; la tension monte
     - grammar: valency Intr; auxiliary have; note also with être, especially for a level that has risen
     - opposites: baisser
  4. [A2] parcourir un lieu en pente en allant vers le haut
     - example: Je monte les escaliers à pied pour faire un peu d'exercice.
     - frames: monter qqch
     - collocations: monter l'escalier; monter les marches; monter une côte; monter la rue
     - grammar: valency Tr; auxiliary have
     - opposites: descendre
  5. [A2] porter ou mettre quelque chose dans un endroit plus haut
     - example: Peux-tu monter ces cartons au grenier avant ce soir ?
     - frames: monter qqch; monter qqch à qqn
     - collocations: monter les valises; monter les bagages; monter le courrier
     - grammar: valency Tr; auxiliary have
     - opposites: descendre
  6. [B1] assembler les différentes pièces d'un objet pour qu'il soit prêt à servir
     - example: Il nous a fallu deux heures pour monter cette armoire.
     - frames: monter qqch
     - collocations: monter un meuble; monter une tente; monter une étagère
     - grammar: valency Tr; auxiliary have
     - opposites: démonter
  7. [B2] préparer et organiser un projet, une affaire ou un spectacle
     - example: Elle veut monter sa propre entreprise après ses études.
     - frames: monter qqch
     - collocations: monter un projet; monter une entreprise; monter un spectacle; monter une pièce de théâtre; monter un dossier; monter un coup; monter une affaire
     - grammar: valency Tr; auxiliary have
  8. [B2] choisir et assembler les images et les sons d'un film
     - example: La réalisatrice passe trois mois à monter son nouveau film.
     - frames: monter qqch
     - collocations: monter un film; monter une vidéo
     - grammar: valency Tr; auxiliary have
  9. [B2] atteindre une somme ou un nombre total
     - example: Les frais de réparation se montent à huit cents euros.
     - frames: se monter à qqch
     - grammar: valency Refl; reflexive True; auxiliary be; note the pronoun has no meaning of its own
  10. [C1] pousser quelqu'un à devenir hostile envers une autre personne
     - example: Arrête de monter les enfants contre leur père.
     - frames: monter qqn contre qqn
     - grammar: valency Tr; auxiliary have

### 70. plus

**Lexeme 1: plus**, ADV
- said: /ˈply/ (fr-FR: in negation, or before an adjective, adverb or participle), /ˈplys/ (fr-FR: in positive senses at the end of a phrase, alone, or often before de or que)
  1. [A1] à un degré supérieur ou en quantité supérieure
     - example: Avec ce nouveau train, vous arriverez plus vite que par la route.
     - frames: plus + adj; plus + adv; plus de qqn/qqch; plus que qqn/qqch
     - collocations: beaucoup plus; bien plus; encore plus; un peu plus; plus que jamais; une fois de plus
     - opposites: moins
  2. [A1] sans se poursuivre, après avoir existé ou eu lieu auparavant
     - example: Nous n'avons plus de pain pour le repas de ce soir.
     - frames: ne plus + inf; plus de qqch
     - collocations: plus du tout; plus jamais; plus rien; plus personne; plus maintenant
     - grammar: note usually with ne before the verb; ne is often dropped in informal speech
     - opposites: encore
  3. [A2] au degré ou au niveau supérieur à tous les autres
     - example: Quel est le monument le plus ancien de cette ville ?
     - frames: le plus + adj; le plus + adv; le plus de qqch
     - collocations: le plus souvent; le plus tôt possible; le plus vite possible
     - grammar: note preceded by le, la, les or a possessive determiner
     - opposites: moins
**Lexeme 2: plus**, CONJ
- said: /ˈplys/ (fr-FR)
  1. [A2] sert à marquer l'addition de nombres ou l'ajout d'un élément
     - example: Pour ce voyage, comptez cent euros de train, plus le repas.
- relations: derived_from plus (ADV)
**Lexeme 3: plus**, NOUN
- grammar: gender Masc; countability Count; invariable True
- said: /ˈplys/ (fr-FR)
  1. [B1] avantage ou élément positif qui améliore une situation ou une chose
     - example: Parler une troisième langue représente un vrai plus pour cet emploi.
     - collocations: un vrai plus; un petit plus; apporter un plus
  2. [A2] signe en forme de croix qui marque une addition ou une valeur positive
     - example: Mettez le signe plus entre ces deux nombres sur la feuille.
     - collocations: le signe plus
     - opposites: moins
- relations: derived_from plus (ADV)

### 71. falloir

**Lexeme 1: falloir**, VERB
- grammar: conjugation 3; irregular True; valency Impers; note used only in the third person singular, with the subject il
- said: /fa.ˈlwaʁ/ (fr-FR)
- forms: faut [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈfo/; fallu [VerbForm=Part, Tense=Past] /fa.ˈly/; fallut [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] /fa.ˈly/; faudra [Mood=Ind, Tense=Fut, Person=3, Number=Sing, VerbForm=Fin] /fo.ˈdʁa/; faille [Mood=Sub, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin] /ˈfaj/; fallait [Mood=Ind, Tense=Imp, Person=3, Number=Sing, VerbForm=Fin] /fa.ˈlɛ/
  1. [A1] être obligatoire ou nécessaire de faire une chose
     - example: Il faut que tu finisses tes devoirs avant de sortir.
     - frames: il faut + inf; il faut que + subj; il faut à qqn + inf
     - collocations: comme il faut; s'il le faut; il faut bien; il le faut
     - grammar: auxiliary have
  2. [A2] être nécessaire à quelqu'un ou pour obtenir un résultat
     - example: Il me faut encore deux semaines pour terminer ce travail.
     - frames: il faut qqch à qqn; il faut qqch pour + inf
     - collocations: il faut du temps; tout ce qu'il faut; il en faut
     - grammar: auxiliary have
  3. [B2] être sûrement le cas, d'après ce que l'on constate
     - example: Il faut être bien naïf pour croire une histoire pareille.
     - frames: il faut + inf
     - grammar: auxiliary have
  4. [C1] manquer pour qu'une chose soit complète ou se réalise
     - example: Il s'en est fallu de peu que nous manquions le dernier train.
     - frames: il s'en faut de qqch; il s'en faut de peu que + subj
     - collocations: il s'en est fallu de peu; peu s'en faut; tant s'en faut
     - grammar: reflexive True; valency Impers; auxiliary be; note always with en: s'en falloir; the pronoun has no reflexive meaning

### 72. œil

**Lexeme 1: œil**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈœj/ (fr-FR)
- forms: yeux [Number=Plur] /ˈjø/
  1. [A1] organe de la vue chez l'être humain et chez les animaux
     - example: Ferme les yeux quelques secondes et écoute le bruit des vagues.
     - collocations: à l'œil nu; cligner des yeux; lever les yeux; baisser les yeux; ouvrir les yeux; fermer les yeux
  2. [A2] regard ou attention que l'on porte sur quelqu'un ou quelque chose
     - example: Peux-tu garder un œil sur mes valises pendant une minute ?
     - frames: jeter un œil à qqch; jeter un œil sur qqch; garder un œil sur qqn/qqch; sous les yeux de qqn
     - collocations: jeter un œil; du coin de l'œil; ouvrir l'œil; avoir l'œil à tout
  3. [B1] manière de considérer, de juger ou d'apprécier quelqu'un ou quelque chose
     - example: Aux yeux de ses collègues, cette proposition paraît tout à fait raisonnable.
     - frames: aux yeux de qqn
     - collocations: d'un bon œil; d'un mauvais œil; d'un œil critique; d'un œil neuf
     - labels: figurative True
