# French: entries to check (1 of 3)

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

### 1. mais

**Lexeme 1: mais**, CONJ
- said: /ˈmɛ/ (fr-FR)
  1. [A1] sert à marquer une opposition, une restriction ou une différence entre deux idées
     - example: Cet appartement est petit, mais il est très lumineux.
     - frames: non seulement qqch, mais aussi qqch
     - collocations: mais aussi; mais encore; mais plutôt; non seulement ... mais aussi; mais pourtant
  2. [A2] sert à renforcer une réponse, une exclamation ou à exprimer la surprise
     - example: Mais oui, tu peux venir avec nous ce soir !
     - collocations: mais oui; mais non; mais si; mais enfin; mais bien sûr; mais alors
  3. [B1] sert à passer à une autre idée ou à revenir au sujet
     - example: Mais revenons maintenant à la question qui nous occupe.
**Lexeme 2: mais**, NOUN
- grammar: gender Masc; countability Count; invariable True
- said: /ˈmɛ/ (fr-FR)
  1. [B2] objection ou réserve que l'on oppose à quelque chose
     - example: Tu ranges ta chambre maintenant, et il n'y a pas de mais.
     - collocations: il n'y a pas de mais; pas de mais; des si et des mais
- relations: derived_from mais (CONJ); confusable maïs (NOUN): maïs, the cereal plant, is spelled with a diaeresis and pronounced /ma.is/

### 2. policier

**Lexeme 1: policier**, NOUN
- grammar: gender Masc; countability Count
- said: /pɔ.li.ˈsje/ (fr-FR)
- forms: policière [Gender=Fem, Number=Sing] /pɔ.li.ˈsjɛʁ/
  1. [A2] personne dont le métier est de maintenir l'ordre et de faire respecter la loi
     - example: Deux policiers surveillent l'entrée du stade avant le match.
     - collocations: un policier en civil; un policier en uniforme; policier municipal; un policier armé
  2. [B1] roman ou film qui raconte une enquête sur un crime
     - example: Ce soir, j'ai envie de regarder un bon policier à la télé.
     - grammar: note masculine only in this sense
- relations: derived_from police (NOUN)
**Lexeme 2: policier**, ADJ
- grammar: position Attr; comparable False
- said: /pɔ.li.ˈsje/ (fr-FR)
- forms: policière [Gender=Fem, Number=Sing] /pɔ.li.ˈsjɛʁ/
  1. [B1] qui concerne les forces chargées de maintenir l'ordre public
     - example: L'enquête policière a duré plusieurs mois sans résultat clair.
     - collocations: enquête policière; contrôle policier; État policier; chien policier; violences policières; garde policière
  2. [A2] qui raconte une enquête menée pour découvrir l'auteur d'un crime
     - example: Je lis toujours un roman policier pendant mes vacances.
     - collocations: roman policier; film policier; série policière; intrigue policière
- relations: adjective_of police (NOUN)

### 3. engagement

**Lexeme 1: engagement**, NOUN
- grammar: gender Masc
- said: /ɑ̃.ɡaʒ.ˈmɑ̃/ (fr-FR)
  1. [B1] promesse par laquelle on s'oblige à faire quelque chose
     - example: Le gouvernement doit maintenant tenir ses engagements envers les agriculteurs.
     - frames: engagement à + inf; engagement de + inf; engagement envers qqn
     - collocations: prendre un engagement; tenir ses engagements; respecter ses engagements; honorer ses engagements; sans engagement; un engagement écrit; un engagement ferme
     - grammar: countability Count
  2. [B1] participation active et volontaire à une cause politique, sociale ou morale
     - example: Son engagement pour la protection de l'environnement date de sa jeunesse.
     - frames: engagement dans qqch; engagement pour qqch; engagement en faveur de qqch
     - collocations: engagement politique; engagement militant; engagement associatif; engagement citoyen
     - grammar: countability Mass, mainly
  3. [B2] contrat par lequel une personne est embauchée pour un travail ou un rôle
     - example: Cette jeune actrice vient de signer son premier engagement au théâtre.
     - collocations: engagement volontaire; signer un engagement
     - grammar: countability Count
  4. [C1] combat bref entre des troupes ennemies
     - example: Plusieurs soldats ont été blessés lors d'un engagement près de la frontière.
     - labels: domain military
     - grammar: countability Count
  5. [B2] mise en jeu du ballon au début d'un match ou après un but
     - example: L'équipe adverse marque moins d'une minute après l'engagement.
     - labels: domain sport
     - grammar: countability Count
- relations: verbal_noun_of engager (VERB); confusable fiançailles (NOUN): English engagement (to marry) is fiançailles in French, not engagement

### 4. cinq

**Lexeme 1: cinq**, NUM
- grammar: invariable True
- said: /ˈsɛ̃k/ (fr-FR), /ˈsɛ̃/ (fr-FR, older: before a consonant sound)
  1. [A1] nombre égal à quatre plus un
     - example: J'ai acheté cinq pommes pour faire une tarte ce soir.
     - frames: cinq + nom pluriel
     - collocations: cinq fois; cinq minutes; à cinq heures
**Lexeme 2: cinq**, NOUN
- grammar: gender Masc; countability Count; invariable True
- said: /ˈsɛ̃k/ (fr-FR)
  1. [A1] chiffre ou numéro qui représente le nombre égal à quatre plus un
     - example: Ton cinq ressemble beaucoup trop à un six sur cette feuille.
  2. [A1] le jour du mois qui vient après le quatrième
     - example: Nous partons en vacances le cinq juillet au matin.
     - frames: le cinq + nom de mois
- relations: derived_from cinq (NUM)

### 5. nez

**Lexeme 1: nez**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈne/ (fr-FR)
  1. [A1] partie du visage, au-dessus de la bouche, qui sert à respirer et à sentir
     - example: Mon petit frère a toujours le nez qui coule en hiver.
     - collocations: se moucher le nez; saigner du nez; avoir le nez bouché; le nez qui coule; parler du nez; un nez retroussé; un nez aquilin; sous le nez; fermer la porte au nez
  2. [B2] capacité à deviner ou à prévoir les choses par intuition
     - example: Tu as eu du nez en achetant cette maison avant la hausse des prix.
     - collocations: avoir du nez; avoir le nez fin; avoir le nez creux
     - labels: figurative True
  3. [B2] partie avant et pointue d'un avion ou d'un navire
     - example: Le pilote relève doucement le nez de l'appareil au décollage.
     - frames: le nez de qqch
  4. [C1] spécialiste qui crée des parfums grâce à un odorat très développé
     - example: Cette maison de parfums emploie plusieurs nez réputés dans le monde entier.

### 6. colonel

**Lexeme 1: colonel**, NOUN
- grammar: gender Masc; countability Count
- said: /kɔ.lɔ.ˈnɛl/ (fr-FR)
  1. [B2] officier supérieur qui commande un régiment, au grade juste au-dessous de général
     - example: Ce matin, le colonel a passé ses troupes en revue dans la cour.
     - collocations: le grade de colonel; être promu colonel; colonel de gendarmerie; colonel à la retraite; mon colonel

### 7. discussion

**Lexeme 1: discussion**, NOUN
- grammar: gender Fem
- said: /di.sky.ˈsjɔ̃/ (fr-FR)
  1. [A2] échange de paroles entre des personnes sur un sujet
     - example: Nous avons eu une longue discussion sur nos projets de vacances.
     - frames: discussion sur qqch; discussion avec qqn; discussion entre + nom pluriel
     - collocations: avoir une discussion; engager la discussion; entamer une discussion; une discussion animée; une longue discussion; une discussion houleuse; prendre part à la discussion
     - grammar: countability Count
  2. [B2] examen d'une question ou d'un texte par un échange d'arguments
     - example: Le projet de loi sera soumis à la discussion des députés en mai.
     - frames: discussion de qqch; mettre qqch en discussion
     - collocations: en discussion; soumettre à la discussion; en cours de discussion; ouvrir la discussion
     - grammar: countability Count
  3. [B1] opposition exprimée en paroles contre un ordre ou une décision
     - example: Tu ranges ta chambre tout de suite, et pas de discussion !
     - collocations: pas de discussion; sans discussion; sans discussion possible
     - grammar: countability Mass
- relations: verbal_noun_of discuter (VERB)

### 8. gueules

**Lexeme 1: gueules**, NOUN
- grammar: gender Masc; countability Mass; invariable True; note heraldry; always spelt with a final s; mostly in de gueules
- said: /ˈɡœl/ (fr-FR)
  1. [C2] couleur rouge dans la description des blasons et des armoiries
     - example: Le blason de la ville montre un lion d'or sur fond de gueules.
     - collocations: champ de gueules; de gueules
- relations: confusable gueule (NOUN): looks like the plural of gueule, an animal's mouth, but is a separate heraldic word meaning red

### 9. uni

**Lexeme 1: uni**, ADJ
- said: /y.ˈni/ (fr-FR)
  1. [A2] d'une seule couleur, sans dessin ni motif
     - example: Pour l'entretien, choisis plutôt une chemise unie et sobre.
     - collocations: couleur unie; tissu uni; fond uni; chemise unie
     - grammar: comparable False
  2. [B1] dont les membres s'entendent bien et restent solidaires
     - example: Nous formons une famille très unie malgré la distance.
     - collocations: famille unie; couple uni; front uni; rester unis
     - opposites: désuni
  3. [B2] plat et régulier, sans creux ni bosses
     - example: Le lac était calme, sa surface unie comme un miroir.
     - collocations: surface unie; terrain uni; mer unie
- relations: derived_from unir (VERB)
**Lexeme 2: uni**, NOUN
- grammar: gender Masc; countability Mass
- said: /y.ˈni/ (fr-FR)
  1. [C1] tissu d'une seule couleur, sans dessin ni motif
     - example: Cette saison, je préfère porter de l'uni plutôt que des rayures.
     - collocations: porter de l'uni
- relations: derived_from uni (ADJ)
**Lexeme 3: uni**, NOUN
- grammar: gender Fem; countability Count
- said: /y.ˈni/ (fr-FR)
  1. [B1] établissement d'enseignement supérieur où l'on fait des études après le lycée
     - example: Après le gymnase, elle veut faire des études à l'uni.
     - collocations: à l'uni; aller à l'uni
     - labels: formality informal
     - regions: fr-CH mainly
- relations: derived_from université (NOUN)

### 10. malheureux

**Lexeme 1: malheureux**, ADJ
- grammar: comparable True
- said: /ma.lø.ˈʁø/ (fr-FR)
- forms: malheureuse [Gender=Fem, Number=Sing] /ma.lø.ˈʁøz/; malheureux [Gender=Masc, Number=Plur] /ma.lø.ˈʁø/; malheureuses [Gender=Fem, Number=Plur] /ma.lø.ˈʁøz/
  1. [A2] qui éprouve une grande tristesse, qui souffre dans sa vie
     - example: Depuis le départ de sa fille, elle se sent très malheureuse.
     - frames: rendre qqn malheureux
     - collocations: profondément malheureux; se sentir malheureux; malheureux comme les pierres
     - opposites: heureux
  2. [B1] qui n'a pas de chance, qui ne réussit pas
     - example: Le candidat malheureux a reconnu sa défaite dès dimanche soir.
     - collocations: malheureux en amour; malheureux au jeu; candidat malheureux
     - opposites: heureux
  3. [B1] qui a des conséquences fâcheuses et que l'on regrette
     - example: C'est malheureux de rater le train pour deux minutes.
     - frames: il est malheureux que + subj; c'est malheureux de + inf
     - collocations: un incident malheureux; une erreur malheureuse; un geste malheureux; une remarque malheureuse
  4. [B2] de très peu de valeur ou d'importance
     - example: Ils se sont disputés pour un malheureux billet de cinq euros.
     - grammar: position Attr; note placed before the noun in this sense
- relations: adjective_of malheur (NOUN)
**Lexeme 2: malheureux**, NOUN
- grammar: gender Masc; countability Count
- said: /ma.lø.ˈʁø/ (fr-FR)
- forms: malheureuse [Gender=Fem, Number=Sing] /ma.lø.ˈʁøz/; malheureuses [Gender=Fem, Number=Plur] /ma.lø.ˈʁøz/
  1. [B2] personne qui souffre ou qui vit dans la pauvreté et la détresse
     - example: Cette association distribue des repas chauds aux malheureux de la ville.
     - collocations: le pauvre malheureux; venir en aide aux malheureux
- relations: derived_from malheureux (ADJ)
