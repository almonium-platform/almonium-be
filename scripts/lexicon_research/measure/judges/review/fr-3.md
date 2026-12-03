# French: entries to check (3 of 4)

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

### 21. revenu

**Lexeme 1: revenu**, NOUN
- grammar: gender Masc; countability Mass
- said: /ʁə.və.ˈny/ (fr-FR)
  1. [B1] argent qu'une personne ou une collectivité reçoit régulièrement pour son travail ou ses biens
     - example: Avec leurs deux revenus, ils peuvent enfin acheter un appartement.
     - collocations: impôt sur le revenu; déclaration de revenus; revenu annuel; revenu mensuel; revenus modestes; faibles revenus; revenus élevés; revenu fixe; revenu net
- relations: derived_from revenir (VERB)

### 22. trouvé

**Lexeme 1: trouvé**, ADJ
- said: /tʁu.ˈvɛ/ (fr-FR)
  1. [B1] découvert par hasard après avoir été perdu ou abandonné
     - example: J'ai rapporté ce portefeuille au bureau des objets trouvés.
     - collocations: objets trouvés; bureau des objets trouvés; enfant trouvé
     - grammar: position Attr; comparable False
  2. [B2] original et juste, qui convient parfaitement à la situation
     - example: Ton titre est vraiment bien trouvé, il résume tout le livre.
     - collocations: bien trouvé; une formule bien trouvée; un nom bien trouvé
     - grammar: note usually with bien: bien trouvé
  3. [B2] qui se présente de lui-même, sans qu'on ait besoin de le chercher
     - example: Avec cette pluie, nous avons une excuse toute trouvée pour rester.
     - collocations: tout trouvé; une excuse toute trouvée; une solution toute trouvée
     - grammar: note usually in tout trouvé
- relations: derived_from trouver (VERB)

### 23. historique

**Lexeme 1: historique**, ADJ
- said: /is.tɔ.ˈʁik/ (fr-FR)
  1. [B1] qui présente ou étudie les événements et les sociétés du passé
     - example: Nous préparons une exposition historique sur la vie du village.
  2. [B1] assez marquant pour rester longtemps dans la mémoire collective
     - example: Cette victoire historique marque un tournant pour toute l’équipe.
  3. [B2] dont la réalité est établie, contrairement aux récits inventés
     - example: Ce personnage est historique, même si ses aventures sont inventées.
     - opposites: imaginaire
  4. [B2] jamais atteint auparavant, au point de marquer les esprits
     - example: Le chômage atteint un niveau historique dans cette région.
  5. [B2] présent depuis les débuts d’une organisation ou d’une activité
     - example: Le dirigeant historique du mouvement annonce enfin son départ.
- relations: adjective_of histoire (NOUN)
**Lexeme 2: historique**, NOUN
- grammar: gender Masc; countability Count
- said: /is.tɔ.ˈʁik/ (fr-FR)
  1. [B1] liste enregistrée des pages visitées ou des actions faites sur un appareil
     - example: Pense à effacer l'historique de ton navigateur sur cet ordinateur.
     - labels: domain computing
  2. [B2] récit, dans l'ordre du temps, des faits passés concernant une chose
     - example: Pouvez-vous faire un bref historique du projet pour nos nouveaux collègues ?
     - frames: historique de qqch
     - collocations: faire l’historique
- relations: derived_from historique (ADJ)

### 24. prouver

**Lexeme 1: prouver**, VERB
- grammar: conjugation 1; valency Tr; auxiliary be
- said: /pʁu.ˈve/ (fr-FR)
  1. [B1] montrer qu'une chose est vraie à l'aide de faits ou de raisonnements
     - example: L'avocat devra prouver que son client était absent ce soir-là.
     - frames: prouver qqch à qqn; prouver que + ind; prouver à qqn que + ind
     - collocations: prouver son innocence; prouver le contraire; prouver scientifiquement; reste à prouver; il est prouvé que; n'avoir plus rien à prouver
     - opposites: réfuter
  2. [B1] faire voir clairement un sentiment ou une qualité par ses actes
     - example: Je veux te prouver mon amour autrement qu'avec des mots.
     - frames: prouver qqch à qqn
     - collocations: prouver son amour; prouver sa reconnaissance; prouver sa valeur; prouver son courage

### 25. acteur

**Lexeme 1: acteur**, NOUN
- grammar: gender Masc; countability Count
- said: /ak.ˈtœʁ/ (fr-FR)
  1. [A1] personne dont le métier est de jouer des rôles au théâtre ou au cinéma
     - example: Cet acteur a tourné dans plus de cinquante films.
     - collocations: acteur principal; acteur de cinéma; acteur de théâtre; acteur comique; un mauvais acteur; un acteur célèbre
  2. [B2] personne ou groupe qui prend une part active à une action ou un domaine
     - example: Tous les acteurs locaux participent à ce projet de rénovation.
     - frames: acteur de qqch
     - collocations: acteur économique; acteurs sociaux; acteur majeur; acteur clé; être acteur de son destin

### 26. une

**Lexeme 1: une**, NOUN
- grammar: gender Masc; countability Count; note the article is not elided: la une, not l'une
- said: /ˈyn/ (fr-FR)
  1. [B2] première page d'un journal, où paraissent les informations les plus importantes
     - example: Ce scandale fait la une de tous les journaux ce matin.
     - frames: faire la une de qqch
     - collocations: faire la une; à la une; en une; titre à la une; faire les gros titres à la une
- relations: derived_from un (NUM)

### 27. portrait

**Lexeme 1: portrait**, NOUN
- grammar: gender Masc; countability Count
- said: /pɔʁ.ˈtʁɛ/ (fr-FR)
  1. [A2] image d'une personne, surtout de son visage, peinte, dessinée ou photographiée
     - example: Au salon, un grand portrait de mon arrière-grand-mère domine la cheminée.
     - frames: portrait de qqn
     - collocations: peindre un portrait; se faire tirer le portrait; un portrait en pied; un portrait de famille; poser pour un portrait
  2. [B1] description d'une personne ou d'une chose faite avec des mots
     - example: Ce documentaire dresse un portrait inquiétant de la situation économique.
     - frames: portrait de qqn/qqch
     - collocations: dresser un portrait; brosser un portrait; faire le portrait; un portrait fidèle; un portrait sans complaisance
  3. [B2] personne qui ressemble beaucoup à une autre, surtout de sa famille
     - example: Avec ses yeux et son sourire, tu es tout le portrait de ton père.
     - frames: être le portrait de qqn
     - collocations: le portrait craché; tout le portrait
  4. [B2] disposition d'une page ou d'un écran plus haute que large
     - example: Tiens ton téléphone en mode portrait pour mieux lire le texte.
     - collocations: en mode portrait; en format portrait
     - grammar: note often after a noun, unchanged: format portrait, mode portrait
     - opposites: paysage
  5. [C1] visage d'une personne
     - example: S'il continue à m'insulter, il va se faire abîmer le portrait.
     - collocations: abîmer le portrait
     - labels: formality formal

### 28. shit

**Lexeme 1: shit**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈʃit/ (fr-FR)
  1. [B2] drogue tirée de la résine du cannabis, que l'on fume généralement
     - example: Les policiers ont saisi plusieurs kilos de shit dans la voiture.
     - collocations: fumer du shit; une barrette de shit
     - labels: formality slang

### 29. couple

**Lexeme 1: couple**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈkupl/ (fr-FR)
  1. [A2] deux personnes unies par une relation amoureuse ou par le mariage
     - example: Nos voisins forment un couple très uni depuis trente ans.
     - collocations: être en couple; vivre en couple; former un couple
  2. [B1] ensemble de deux personnes, animaux ou choses associés
     - example: Les danseurs se répartissent par couples avant le début du cours.
     - frames: un couple de + nom pluriel
     - collocations: par couples
- relations: confusable paire (NOUN): paire often denotes two matching or complementary items; couple emphasizes an association, especially a romantic relationship
**Lexeme 2: couple**, NOUN
- grammar: gender Fem; countability Count; note mostly in une couple de + plural noun
- said: /ˈkupl/ (fr-FR)
  1. [B2] groupe de deux ou de quelques personnes ou choses
     - example: Attends-moi ici, je reviens dans une couple de minutes.
     - frames: une couple de + nom pluriel
     - labels: formality informal
     - regions: fr-CA mainly

### 30. relativement

**Lexeme 1: relativement**, ADV
- said: /ʁə.la.tiv.ˈmɑ̃/ (fr-FR)
  1. [B1] jusqu'à un certain point, dans une mesure moyenne
     - example: Cet exercice est relativement facile pour un débutant motivé.
     - collocations: relativement facile; relativement peu; relativement bien; relativement rare; relativement simple
  2. [C1] en comparaison avec une autre chose, ou en ce qui la concerne
     - example: Ce salaire reste modeste relativement au coût de la vie.
     - frames: relativement à qqch
     - labels: formality formal
- relations: adverb_of relatif (ADJ)
