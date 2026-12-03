# French: entries to check (2 of 3)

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

### 11. écho

**Lexeme 1: écho**, NOUN
- grammar: gender Masc; countability Count
- said: /e.ˈko/ (fr-FR)
  1. [B1] son répété parce qu'un mur ou une montagne le renvoie
     - example: Dans cette grande salle vide, chaque pas produit un écho.
     - collocations: faire écho; renvoyer l'écho; il y a de l'écho; entendre l'écho
  2. [B2] nouvelle ou information qui arrive de façon indirecte
     - example: J'ai eu des échos très positifs de ton nouveau travail.
     - frames: des échos de qqch
     - collocations: avoir des échos; recevoir des échos; de bons échos
     - grammar: number Plur, mainly
  3. [B2] intérêt ou réaction que provoque une idée, un message ou un événement
     - example: Son appel à l'aide a trouvé un large écho dans la population.
     - frames: un écho auprès de qqn
     - collocations: trouver un écho; rencontrer un écho; rester sans écho; un large écho; avoir un écho
  4. [C1] ce qui reprend, répète ou rappelle autre chose
     - example: Ce journal se fait l'écho des inquiétudes des habitants.
     - frames: se faire l'écho de qqch; en écho à qqch
     - collocations: se faire l'écho; en écho
**Lexeme 2: écho**, NOUN
- grammar: gender Fem; countability Count
- said: /e.ˈko/ (fr-FR)
  1. [B2] examen médical qui montre l'intérieur du corps grâce aux ultrasons
     - example: Ma sœur passe sa deuxième écho la semaine prochaine.
     - collocations: passer une écho; faire une écho
     - labels: formality informal
- relations: derived_from échographie (NOUN): clipped form

### 12. capitale

**Lexeme 1: capitale**, NOUN
- grammar: gender Fem; countability Count
- said: /ka.pi.ˈtal/ (fr-FR)
  1. [A1] ville où se trouvent le gouvernement et les principales institutions d'un pays
     - example: Nous visitons la capitale pour la première fois cet été.
     - frames: la capitale de qqch
     - collocations: capitale régionale; capitale européenne; dans la capitale
  2. [B1] ville la plus importante d'une région ou pour une activité
     - example: Cette petite ville est devenue la capitale mondiale du chocolat.
     - frames: la capitale de qqch
     - collocations: capitale de la mode; capitale mondiale; capitale économique; capitale culturelle
     - labels: figurative True
  3. [B1] grande lettre d'imprimerie, de forme différente de la petite lettre ordinaire
     - example: Écrivez votre nom en capitales dans la case prévue.
     - collocations: en capitales; petites capitales
     - opposites: minuscule
- relations: derived_from capital (ADJ); confusable capital (NOUN): le capital (masculine) is money or wealth, la capitale (feminine) is the main city

### 13. plume

**Lexeme 1: plume**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈplym/ (fr-FR)
  1. [A2] chacun des éléments légers et souples qui couvrent le corps des oiseaux
     - example: Le vent faisait voler les plumes blanches au-dessus de la basse-cour.
     - collocations: léger comme une plume; un oreiller en plumes; une plume d'oie; perdre ses plumes; un chapeau à plumes
  2. [B1] petite pointe de métal, ou tige d'oiseau taillée, qui sert à écrire à l'encre
     - example: Mon grand-père écrivait encore ses lettres à la plume.
     - collocations: écrire à la plume; tremper sa plume dans l'encre; une plume d'oie
  3. [B2] manière d'écrire d'un auteur, ou personne qui écrit des textes
     - example: Cette journaliste a une plume vive qui séduit beaucoup de lecteurs.
     - collocations: avoir une belle plume; prendre la plume; une plume talentueuse; un homme de plume; au fil de la plume
     - labels: figurative True
  4. [A2] petit objet à encre, souvent à bille, dont on se sert pour écrire
     - example: Peux-tu me prêter ta plume pour signer ce formulaire ?
     - regions: fr-CA mainly
**Lexeme 2: plume**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈplym/ (fr-FR)
  1. [C2] meuble sur lequel on se couche pour dormir
     - example: Après cette longue journée, je file directement au plume.
     - collocations: aller au plume; se mettre au plume
     - labels: formality slang, time dated

### 14. net

**Lexeme 1: net**, ADJ
- grammar: comparable True
- said: /ˈnɛt/ (fr-FR)
- forms: nette [Gender=Fem, Number=Sing] /ˈnɛt/
  1. [B1] facile à remarquer, qui ne laisse aucun doute
     - example: Les résultats montrent une nette amélioration depuis le début de l'année.
     - collocations: une nette amélioration; une nette différence; une nette préférence; une victoire nette; une réponse nette; en avoir le cœur net
  2. [B1] aux contours bien visibles, sans aucun flou
     - example: Avec ce nouvel appareil, mes photos sont enfin nettes.
     - collocations: une image nette; une photo nette; une vision nette
     - opposites: flou
  3. [B1] qui reste après qu'on a retiré les frais, les taxes ou l'emballage
     - example: Son salaire net a augmenté de cent euros ce mois-ci.
     - frames: net de qqch
     - collocations: un salaire net; le poids net; un bénéfice net; net d'impôt
     - grammar: comparable False
     - opposites: brut
  4. [B2] propre, sans aucune tache ni saleté
     - example: Elle garde toujours sa cuisine nette et bien rangée.
     - collocations: propre et net
     - opposites: sale
  5. [B2] honnête et normal, sans rien de suspect
     - example: Ce type n'est pas net, je ne lui fais pas confiance.
     - collocations: pas net
     - labels: formality informal
     - grammar: position Pred; note usually in the negative: pas net
**Lexeme 2: net**, ADV
- grammar: invariable True
- said: /ˈnɛt/ (fr-FR)
  1. [B2] d'un seul coup, de manière brusque et complète
     - example: En voyant le chien, la petite fille s'est arrêtée net.
     - collocations: s'arrêter net; casser net; tuer net; stopper net
  2. [B2] franchement, sans hésiter et sans détour
     - example: Quand je lui ai proposé l'affaire, il a refusé tout net.
     - collocations: tout net; refuser net; dire tout net
- relations: derived_from net (ADJ)
**Lexeme 3: Net**, NOUN
- grammar: gender Masc; number Sing
- said: /ˈnɛt/ (fr-FR)
  1. [B1] réseau mondial qui relie les ordinateurs et donne accès à des informations
     - example: On trouve presque toutes les recettes sur le Net aujourd'hui.
     - collocations: sur le Net; surfer sur le Net
- relations: confusable net (ADJ): same spelling and sound; the noun means the internet and is usually capitalised

### 15. boston

**Lexeme 1: Boston**, PROPN
- said: /bɔs.ˈtɔn/ (fr-FR)
  1. [A2] grande ville portuaire du nord-est des États-Unis, capitale du Massachusetts
     - example: Elle a fait ses études d'ingénieur à Boston pendant quatre ans.
     - collocations: à Boston
**Lexeme 2: boston**, NOUN
- grammar: gender Masc
- said: /bɔs.ˈtɔn/ (fr-FR)
  1. [C2] danse proche de la valse, au rythme lent
     - example: Au bal, les couples dansaient un boston sous les lustres.
     - collocations: danser un boston
     - labels: time historical
     - grammar: countability Count
  2. [C2] jeu de cartes à quatre joueurs, proche du whist
     - example: Chaque soir, les vieux amis se retrouvaient pour jouer au boston.
     - collocations: jouer au boston
     - labels: time historical
     - grammar: countability Mass

### 16. sixième

**Lexeme 1: sixième**, ADJ
- grammar: comparable False
- said: /si.ˈzjɛm/ (fr-FR)
  1. [A2] qui vient juste après le cinquième dans un ordre ou une série
     - example: Notre équipe a terminé sixième du championnat cette année.
     - collocations: sixième sens; arriver sixième; au sixième rang; pour la sixième fois
- relations: derived_from six (NUM)
**Lexeme 2: sixième**, NOUN
- grammar: gender Masc; countability Count
- said: /si.ˈzjɛm/ (fr-FR)
  1. [B1] chacune des 6 parts égales d'un tout partagé
     - example: Un sixième des habitants a voté contre le nouveau projet.
     - frames: un sixième de qqch
     - labels: domain mathematics
  2. [A2] étage d'un immeuble situé juste au-dessus du cinquième
     - example: Ils habitent au sixième, et l'ascenseur est souvent en panne.
     - collocations: au sixième; au sixième étage
- relations: derived_from sixième (ADJ)
**Lexeme 3: sixième**, NOUN
- grammar: gender Fem; countability Count
- said: /si.ˈzjɛm/ (fr-FR)
  1. [B1] première année du collège, pour les élèves d'environ onze ans
     - example: Ma fille entre en sixième à la rentrée prochaine.
     - collocations: entrer en sixième; être en sixième; passer en sixième; élève de sixième
     - regions: fr-FR mainly
- relations: derived_from sixième (ADJ)

### 17. guide

**Lexeme 1: guide**, NOUN
- grammar: gender Com; countability Count
- said: /ˈɡid/ (fr-FR)
  1. [A2] personne qui accompagne des visiteurs et leur montre un lieu ou un chemin
     - example: Notre guide nous a expliqué l'histoire de chaque salle du château.
     - collocations: guide de montagne; guide touristique; guide-interprète; visite avec un guide; suivre le guide; servir de guide
  2. [B2] personne qui conseille quelqu'un et l'aide à choisir sa conduite
     - example: Pendant toutes ces années, mon vieux professeur a été mon guide.
     - collocations: guide spirituel; servir de guide
**Lexeme 2: guide**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈɡid/ (fr-FR)
  1. [A2] livre ou document qui donne des informations et des conseils pratiques
     - example: Avant de partir, achète un bon guide de la région.
     - frames: guide de qqch
     - collocations: guide touristique; guide de voyage; guide pratique; guide d'utilisation; consulter un guide; guide gastronomique
**Lexeme 3: guide**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈɡid/ (fr-FR)
  1. [C1] jeune fille membre d'un mouvement de scoutisme
     - example: Chaque été, ma fille part camper avec les guides de sa paroisse.

### 18. encontre

**Lexeme 1: encontre**, NOUN
- grammar: gender Fem; number Sing; note used only in à l'encontre de, or à l'encontre on its own
- said: /ɑ̃.ˈkɔ̃tʁ/ (fr-FR)
  1. [B2] en opposition ou en contradiction avec une idée, un usage ou une volonté
     - example: Cette décision va à l'encontre de tous nos principes.
     - frames: aller à l'encontre de qqch
     - collocations: aller à l'encontre
  2. [C1] en visant une personne ou un groupe, par une mesure qui lui est défavorable
     - example: La police a ouvert une enquête à l'encontre du directeur.
     - frames: à l'encontre de qqn
     - labels: formality formal

### 19. dance

**Lexeme 1: dance**, NOUN
- grammar: gender Fem; countability Mass
- said: /ˈdɑns/ (fr-FR)
  1. [B2] style de musique électronique très rythmée, faite pour les boîtes de nuit
     - example: Dans les années quatre-vingt-dix, la dance passait sur toutes les radios.
     - collocations: écouter de la dance; un tube de dance
- relations: confusable danse (NOUN): danse is the ordinary French word for dancing; dance, borrowed from English, names only a style of electronic music
**Lexeme 2: dance**, ADJ
- grammar: invariable True; comparable False
- said: /ˈdɑns/ (fr-FR)
  1. [B2] qui appartient à un style de musique électronique très rythmée
     - example: Ce groupe dance a vendu des millions de disques en Europe.
     - collocations: musique dance; un tube dance
- relations: derived_from dance (NOUN)

### 20. plateforme

**Lexeme 1: plateforme**, NOUN
- grammar: gender Fem; countability Count
- said: /plat.ˈfɔʁm/ (fr-FR), /pla.tə.ˈfɔʁm/ (fr-FR, careful)
- spellings: plate-forme; plateforme
- parts: plate (plat) + forme (forme)
- forms: plates-formes [Number=Plur] /plat.ˈfɔʁm/ (plural of the spelling plate-forme)
  1. [B1] surface plane et horizontale, souvent plus haute que le sol autour
     - example: Du haut de la plateforme, on voit toute la vallée.
     - collocations: plateforme pétrolière; plateforme d'observation; plateforme élévatrice; plateforme de forage
  2. [B1] service en ligne qui met en relation des utilisateurs ou leur offre des contenus
     - example: Je regarde surtout des films sur une plateforme de streaming.
     - frames: plateforme de qqch
     - collocations: plateforme numérique; plateforme en ligne; plateforme de streaming; plateforme collaborative; plateforme de téléchargement
  3. [C1] ensemble d'idées et de demandes sur lesquelles plusieurs groupes se mettent d'accord
     - example: Les syndicats ont adopté une plateforme commune pour les négociations.
     - collocations: plateforme électorale; plateforme commune; plateforme revendicative
     - labels: domain politics
