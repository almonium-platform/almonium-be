# French: entries to check (5 of 6)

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

### 49. con

**Lexeme 1: con**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈkɔ̃/ (fr-FR)
  1. [B1] personne que l’on juge stupide ou qui se comporte mal
     - example: Il me prend pour un con avec ses excuses bidon.
     - frames: prendre qqn pour un con; traiter qqn de con
     - collocations: faire le con; passer pour un con; un pauvre con; un sale con; une bande de cons
     - labels: formality informal, attitude derogatory, vulgar
     - grammar: note The feminine noun is conne.
  2. [C2] partie extérieure des organes sexuels de la femme
     - example: Dans ces vers, la poétesse célèbre le con de son amante.
     - labels: attitude vulgar, rare True
**Lexeme 2: con**, ADJ
- grammar: comparable True
- said: /ˈkɔ̃/ (fr-FR)
- forms: conne [Gender=Fem, Number=Sing] /ˈkɔn/
  1. [B1] qui manque d’intelligence ou de bon sens
     - example: J’ai été con de croire que personne ne vérifierait.
     - frames: être con de + inf
     - collocations: con comme la lune; con comme un balai; une question con
     - labels: formality informal, attitude vulgar, derogatory
  2. [B1] regrettable parce que les choses auraient pu mieux se passer
     - example: C’est con de rater le dernier bus à une minute près.
     - frames: c’est con de + inf; c’est con que + subj
     - labels: formality informal, attitude vulgar
  3. [B2] très simple à faire ou à comprendre
     - example: Pour ouvrir ce tiroir, il y a un truc tout con.
     - collocations: tout con
     - labels: formality informal, attitude vulgar
  4. [B2] embarrassé au point de ne savoir comment réagir
     - example: Personne n’a ri et je suis resté tout con.
     - collocations: rester tout con; se sentir con
     - labels: formality informal, attitude vulgar
- relations: derived_from con (NOUN)

### 50. gens

**Lexeme 1: gens**, NOUN
- grammar: gender Masc; number Plur; note adjectives directly before it with a distinct feminine form usually take the feminine
- said: /ˈʒɑ̃/ (fr-FR)
  1. [A1] personnes prises dans leur ensemble ou en nombre non précisé
     - example: Dans ce quartier vivant, nous croisons toujours des gens très accueillants.
     - collocations: des gens bien; de braves gens; les jeunes gens; les petites gens; se moquer des gens; rencontrer des gens
  2. [C1] personnes travaillant comme domestiques au service d'un maître
     - example: Avant le bal, la comtesse a donné des ordres précis à ses gens.
     - labels: time dated, style literary
     - grammar: note usually with a possessive determiner
- relations: confusable personne (NOUN), for sense 1 only: personne is countable and used after numbers (trois personnes, never trois gens) and in the singular

### 51. plus

**Lexeme 1: plus**, ADV
- said: /ˈply/ (fr-FR: in negation, in paired clauses or before a compared adjective or adverb), /ˈplys/ (fr-FR: at the end of an affirmative comparison or often before de in quantities)
  1. [A1] en quantité ou à un degré supérieur à ce qu’on prend pour repère
     - example: Depuis notre déménagement, nous avons plus de place pour travailler.
     - frames: plus + adj; plus + adv; plus de + nom; plus de + nombre; plus que qqn/qqch
     - collocations: de plus en plus; toujours plus; bien plus; un peu plus
     - opposites: moins
  2. [A2] indique que ce qui était vrai auparavant a cessé de l’être
     - example: Depuis mon déménagement, je ne prends plus le bus.
     - frames: ne + verbe plus; ne plus + inf; ne + verbe plus de + nom
     - collocations: plus du tout; plus jamais
     - grammar: note Used with ne, which is often dropped in informal speech
     - opposites: encore
  3. [A2] au degré maximal ou en quantité maximale dans la comparaison
     - example: De toute la famille, c’est toi qui habites le plus loin.
     - frames: le plus + adj; la plus + adj; les plus + adj; le plus + adv; le plus de + nom
     - collocations: le plus tôt possible; le plus souvent possible
     - opposites: moins
  4. [B1] sert à indiquer qu’une chose change à mesure qu’une autre change
     - example: Plus tu t’entraînes, plus tu joues avec assurance.
     - frames: plus + proposition, plus + proposition; plus + proposition, moins + proposition
**Lexeme 2: plus**, ADP
- said: /ˈplys/ (fr-FR)
  1. [A2] sert à introduire ce qui s’ajoute à un élément déjà nommé
     - example: Il faut prévoir vingt euros, plus les frais de livraison.
     - frames: qqch plus qqch
     - opposites: moins
**Lexeme 3: plus**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈplys/ (fr-FR)
  1. [B1] élément qui apporte un avantage ou donne davantage de valeur
     - example: Pour ce poste, parler deux langues est un vrai plus.
     - collocations: un petit plus; un vrai plus; un plus indéniable; apporter un plus; les plus et les moins
     - opposites: moins
  2. [A2] signe qui indique une addition, une valeur positive ou un degré supérieur
     - example: Sur cette fiche, écris un plus entre les deux nombres.
     - collocations: le signe plus
     - opposites: moins

### 52. est

**Lexeme 1: est**, NOUN
- grammar: gender Masc; number Sing
- said: /ˈɛst/ (fr-FR)
  1. [A2] point cardinal situé du côté où le soleil se lève
     - example: Le soleil se lève à l'est et se couche à l'ouest.
     - frames: à l'est de qqch
     - collocations: vers l'est; plein est; un vent d'est; d'est en ouest; exposé à l'est
     - opposites: ouest
  2. [B1] partie d'un territoire qui se trouve du côté du soleil levant
     - example: Mes grands-parents habitent dans l'est du pays, près de la frontière.
     - frames: l'est de qqch
     - collocations: dans l'est; l'Europe de l'Est; les pays de l'Est
     - grammar: note often written with a capital letter: l'Est
     - opposites: ouest
- relations: confusable être (VERB): est, the third person singular present of être, is spelled the same but pronounced /ɛ/, without the final st
**Lexeme 2: est**, ADJ
- grammar: invariable True; comparable False; position Attr; note always placed after the noun
- said: /ˈɛst/ (fr-FR)
  1. [B1] qui se trouve du côté où le soleil se lève
     - example: Nous longerons la côte est de l'île pendant deux jours.
     - collocations: la côte est; la banlieue est; la rive est; la façade est
     - opposites: ouest
- relations: derived_from est (NOUN)

### 53. fils

**Lexeme 1: fils**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfis/ (fr-FR)
  1. [A1] enfant de sexe masculin, par rapport à ses parents
     - example: Mon fils aîné commence ses études de médecine cet automne.
     - collocations: fils unique; fils aîné; fils cadet; fils adoptif; de père en fils
  2. [C1] homme originaire d'un pays, d'une région ou d'un milieu particulier
     - example: Ce poète reste l'un des fils les plus célèbres de sa région.
     - frames: fils de qqch
     - labels: style literary, figurative True
- relations: confusable fil (NOUN): spelled like the plural of fil (thread, wire), which is pronounced /fil/

### 54. été

**Lexeme 1: été**, NOUN
- grammar: gender Masc; countability Count
- said: /e.ˈte/ (fr-FR)
  1. [A1] saison la plus chaude de l’année, entre le printemps et l’automne
     - example: En été, nous mangeons souvent dehors le soir.
     - collocations: en plein été; passer l’été; les vacances d’été; l’heure d’été; une soirée d’été; un été caniculaire
     - opposites: hiver

### 55. falloir

**Lexeme 1: falloir**, VERB
- grammar: conjugation 3; valency Impers; irregular True; note defective; used only in the third person singular with il
- said: /fa.ˈlwaʁ/ (fr-FR)
- forms: faut [Mood=Ind, Number=Sing, Person=3, Tense=Pres, VerbForm=Fin] /ˈfo/; fallait [Mood=Ind, Number=Sing, Person=3, Tense=Imp, VerbForm=Fin] /fa.ˈlɛ/; fallu [Tense=Past, VerbForm=Part] /fa.ˈly/; fallut [Mood=Ind, Number=Sing, Person=3, Tense=Past, VerbForm=Fin] /fa.ˈly/; faudra [Mood=Ind, Number=Sing, Person=3, Tense=Fut, VerbForm=Fin] /fo.ˈdʁa/; faille [Mood=Sub, Number=Sing, Person=3, Tense=Pres, VerbForm=Fin] /ˈfaj/
  1. [A1] être nécessaire, obligatoire ou recommandé qu'une action se fasse
     - example: Il faut absolument que tu prennes ton passeport avant de partir.
     - frames: il faut + inf; il faut que + subj
     - collocations: comme il faut; s'il le faut; il faut bien
     - grammar: auxiliary have
  2. [A2] être nécessaire à quelqu'un ou indispensable pour obtenir ou réaliser quelque chose
     - example: Pour préparer cette recette, il nous faut trois œufs et du lait.
     - frames: il faut qqch; il faut qqch à qqn; il faut qqch pour + inf
     - collocations: il faut du temps; il faut du courage; ce qu'il faut; tout ce qu'il faut
     - grammar: auxiliary have
  3. [C1] manquer d'une certaine quantité ou d'un certain degré pour atteindre un résultat
     - example: Il s'en est fallu de peu pour que notre équipe perde le match.
     - frames: il s'en faut de qqch; il s'en faut de qqch pour que + subj
     - collocations: il s'en faut de peu; il s'en faut de beaucoup; tant s'en faut; peu s'en faut
     - grammar: valency Impers; reflexive True; auxiliary be; note pronominal impersonal use with en (il s'en faut)
- relations: confusable valoir (VERB): similar spelling and sound; valoir means to be worth, whereas falloir means to be necessary; confusable faillir (VERB): similar stem and past forms; faillir means to almost do something, whereas falloir means to be necessary

### 56. monter

**Lexeme 1: monter**, VERB
- grammar: conjugation 1; valency Both; auxiliary both
- said: /mɔ̃.ˈte/ (fr-FR)
  1. [A1] se déplacer vers un endroit plus haut que celui où l'on est
     - example: Je monte au grenier chercher les vieilles photos de famille.
     - frames: monter à qqch; monter sur qqch; monter + inf
     - collocations: monter à l'étage; monter au grenier; monter sur une chaise; monter à Paris; monter se coucher
     - grammar: valency Intr; auxiliary be
     - opposites: descendre
  2. [A1] prendre place dans un véhicule ou sur un animal
     - example: Dépêche-toi de monter dans le train, il va partir !
     - frames: monter dans qqch; monter sur qqch; monter à qqch
     - collocations: monter dans le train; monter en voiture; monter à cheval; monter à vélo; monter à bord
     - grammar: valency Intr; auxiliary be
     - opposites: descendre
  3. [A2] devenir plus élevé en valeur, en niveau ou en intensité
     - example: Depuis le début de l'année, les prix de l'essence montent sans cesse.
     - collocations: monter en flèche; les prix montent; la température monte; le ton monte; la tension monte
     - grammar: valency Intr; auxiliary be
     - opposites: baisser
  4. [A2] parcourir quelque chose en allant du bas vers le haut
     - example: Avec ses courses, elle a monté l'escalier très lentement.
     - collocations: monter l'escalier; monter les marches; monter la côte
     - grammar: valency Tr; auxiliary have
     - opposites: descendre
  5. [A2] porter, placer ou régler quelque chose plus haut
     - example: Tu peux monter le son ? On n'entend rien au fond.
     - collocations: monter les valises; monter le son; monter le volume; monter le chauffage
     - grammar: valency Tr; auxiliary have
  6. [B1] assembler les différentes pièces d'un objet pour le rendre utilisable
     - example: Il nous a fallu deux heures pour monter cette armoire.
     - collocations: monter un meuble; monter une tente; monter un film; monter une vidéo
     - grammar: valency Tr; auxiliary have
     - opposites: démonter
  7. [B1] organiser et mettre en place une activité, un projet ou une action
     - example: Avec deux amis, nous voulons monter notre propre entreprise.
     - collocations: monter une entreprise; monter un projet; monter un spectacle; monter une pièce; monter un coup
     - grammar: valency Tr; auxiliary have
  8. [B2] atteindre au total une certaine somme ou quantité
     - example: Les frais de réparation se montent à plus de mille euros.
     - frames: se monter à qqch
     - grammar: valency Refl; reflexive True; auxiliary be
  9. [C1] pousser quelqu'un à devenir hostile envers une autre personne
     - example: Elle essaie de monter les enfants contre leur père.
     - frames: monter qqn contre qqn
     - grammar: valency Tr; auxiliary have

### 57. tour

**Lexeme 1: tour**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈtuʁ/ (fr-FR)
  1. [A2] mouvement complet décrit en cercle par quelqu'un ou par quelque chose
     - example: Nous avons fait le tour du lac à vélo en une heure.
     - frames: tour de qqch
     - collocations: faire le tour; fermer à double tour; un tour de clé; un tour de piste
  2. [A2] moment où une personne doit agir ou parler dans un ordre établi
     - example: Patiente encore quelques minutes, ce sera bientôt ton tour de passer.
     - frames: tour de + inf; au tour de qqn
     - collocations: attendre son tour; passer son tour; chacun son tour; à son tour; à tour de rôle
  3. [A2] courte sortie ou promenade faite pour se détendre ou voir un endroit
     - example: Après le dîner, je sors souvent faire un petit tour dans le quartier.
     - collocations: faire un tour; aller faire un tour; un petit tour
  4. [B1] chacune des étapes successives d'une élection, d'une compétition ou d'un jeu
     - example: Aucun candidat n'a obtenu la majorité absolue au premier tour de l'élection.
     - collocations: le premier tour; le second tour; le deuxième tour; dès le premier tour; passer au tour suivant
  5. [B1] action habile ou ruse destinée à amuser, à surprendre ou à tromper
     - example: Pendant la fête, sa sœur lui a joué un drôle de tour.
     - collocations: un tour de magie; jouer un tour; un mauvais tour; un tour de passe-passe; un tour de force
**Lexeme 2: tour**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈtuʁ/ (fr-FR)
  1. [A2] bâtiment ou élément d'architecture très élevé, beaucoup plus haut que large
     - example: Du sommet de la vieille tour, on aperçoit toute la vallée environnante.
     - collocations: une tour de contrôle; une tour de guet; une tour de bureaux; une tour d'habitation
  2. [B2] pièce du jeu d'échecs qui se déplace horizontalement ou verticalement
     - example: En fin de partie, tu peux déplacer ta tour sur toute la colonne.

### 58. septante

**Lexeme 1: septante**, NUM
- grammar: invariable True
- said: /sɛp.ˈtɑ̃t/ (fr-FR)
  1. [A2] nombre égal à soixante plus dix, écrit 70 en chiffres
     - example: Ma grand-mère fêtera ses septante ans au mois de juin.
     - collocations: les années septante; septante ans; septante pour cent
     - regions: fr-BE only, fr-CH only, fr-CD only
**Lexeme 2: Septante**, PROPN
- grammar: gender Fem; number Sing
- said: /sɛp.ˈtɑ̃t/ (fr-FR)
  1. [C2] ancienne traduction en grec des livres saints du judaïsme
     - example: Ce passage de la Septante diffère nettement du texte hébreu.
     - labels: domain religion

### 59. œil

**Lexeme 1: œil**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈœj/ (fr-FR)
- forms: yeux [Number=Plur] /ˈjø/
  1. [A1] organe de la vue qui reçoit la lumière
     - example: J’ai fermé les yeux pour les protéger de la poussière.
     - collocations: à l’œil nu; un œil au beurre noir; cligner des yeux; écarquiller les yeux; plisser les yeux; se frotter les yeux; avoir les yeux cernés
  2. [A2] regard dirigé vers quelqu’un ou quelque chose, parfois révélateur d’un sentiment
     - example: J’ai jeté un œil sur le calendrier avant de répondre.
     - frames: jeter un œil sur qqch; jeter un œil à qqch; poser les yeux sur qqn/qqch
     - collocations: du coin de l’œil; lever les yeux; baisser les yeux; détourner les yeux; des yeux rieurs
  3. [B1] manière de voir ou de juger une personne ou une situation
     - example: Elle voit cette proposition d’un autre œil depuis leur discussion.
     - frames: aux yeux de qqn; voir qqn/qqch d’un bon œil; voir qqn/qqch d’un mauvais œil; voir qqn/qqch d’un autre œil
     - collocations: à mes yeux; d’un œil critique; d’un œil neuf
     - labels: figurative True
  4. [B1] attention portée à quelqu’un ou à quelque chose pour le surveiller
     - example: Pendant mon absence, garde un œil sur le lait qui chauffe.
     - frames: garder un œil sur qqn/qqch; avoir l’œil sur qqn/qqch; sous l’œil vigilant de qqn
     - labels: figurative True
  5. [B2] capacité à remarquer des détails ou à apprécier ce qu’on voit
     - example: Tu as l’œil pour repérer les défauts que personne ne remarque.
     - frames: avoir l’œil pour + inf
     - collocations: avoir l’œil; un œil exercé; un œil averti; un œil de lynx
     - labels: figurative True
  6. [B2] zone centrale d’un cyclone où le vent est beaucoup plus faible
     - example: Les vents ont faibli lorsque l’œil du cyclone a atteint la côte.
     - collocations: l’œil du cyclone; l’œil de l’ouragan
  7. [C1] petit bourgeon d’où peut se développer une nouvelle tige
     - example: Chaque morceau de pomme de terre doit porter au moins un œil.
     - collocations: enlever les yeux des pommes de terre

### 60. couvent

**Lexeme 1: couvent**, NOUN
- grammar: gender Masc; countability Count
- said: /ku.ˈvɑ̃/ (fr-FR)
  1. [B1] maison où des religieux ou des religieuses vivent ensemble selon une règle
     - example: Elle a décidé d'entrer au couvent à vingt ans.
     - collocations: entrer au couvent; mettre au couvent; un ancien couvent; les murs du couvent; la vie au couvent
  2. [C1] école tenue par des religieuses, où les élèves logent souvent
     - example: Ma grand-mère a été élevée au couvent jusqu'à quinze ans.
     - collocations: élevée au couvent
     - labels: time dated
- relations: confusable couver (VERB): ils couvent, a form of couver (to brood), is spelled the same but said /kuv/
