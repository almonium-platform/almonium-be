# French: entries to check (1 of 4)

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

### 1. département

**Lexeme 1: département**, NOUN
- grammar: gender Masc; countability Count
- said: /de.paʁ.tə.ˈmɑ̃/ (fr-FR)
  1. [A2] division administrative du territoire, en France et dans quelques autres pays
     - example: Ma grand-mère a passé toute sa vie dans le même département.
     - collocations: département d'outre-mer; chef-lieu du département; le numéro du département; dans le département
  2. [B1] partie d'une entreprise, d'une université ou d'une administration chargée d'un domaine précis
     - example: Mon frère travaille au département des ventes depuis trois ans.
     - frames: département de qqch
     - collocations: chef de département; directeur du département; département des ressources humaines
  3. [C1] ensemble des services d'un gouvernement placés sous l'autorité d'un ministre
     - example: Le département fédéral des finances présentera bientôt son nouveau budget.
     - collocations: département fédéral; chef du département
     - regions: fr-CA mainly

### 2. animal

**Lexeme 1: animal**, NOUN
- grammar: gender Masc; countability Count
- said: /a.ni.ˈmal/ (fr-FR)
- forms: animals [Number=Plur]
  1. [A1] être vivant qui peut se déplacer et sentir, autre que l'homme
     - example: Mes enfants voudraient un animal, mais notre appartement est trop petit.
     - collocations: animal de compagnie; animal domestique; animal sauvage; animaux de la ferme; nourrir un animal; protection des animaux
  2. [B2] tout être vivant capable de se déplacer et de se nourrir d'autres êtres, homme compris
     - example: Les biologistes classent l'homme parmi les animaux, comme le singe.
     - collocations: animal social
     - labels: domain biology
  3. [B2] personne grossière, brutale ou stupide
     - example: Espèce d'animal, tu aurais pu frapper avant d'entrer !
     - collocations: espèce d'animal
     - labels: formality informal, attitude derogatory, figurative True
**Lexeme 2: animal**, ADJ
- said: /a.ni.ˈmal/ (fr-FR)
- forms: animaux [Gender=Masc, Number=Plur] /a.ni.ˈmo/
  1. [B1] qui concerne les bêtes ou qui vient d'elles
     - example: Ce plat ne contient aucune graisse animale, il convient aux végétariens.
     - collocations: règne animal; origine animale; espèce animale; protéines animales; graisse animale
     - grammar: comparable False; position Attr
     - opposites: végétal
  2. [C1] qui vient de l'instinct et du corps, et non de la raison
     - example: Il ressentait une peur animale en entendant ces cris dans la nuit.
     - collocations: instinct animal; peur animale

### 3. réduit

**Lexeme 1: réduit**, ADJ
- said: /ʁe.ˈdɥi/ (fr-FR)
  1. [B1] diminué par rapport au prix, à la taille ou à la quantité habituels
     - example: Les étudiants peuvent voyager à tarif réduit toute l'année.
     - collocations: un nombre réduit; en comité réduit; à mobilité réduite; effectif réduit; espace réduit
     - grammar: comparable False
  2. [B2] petit, limité en nombre, en dimensions ou en importance
     - example: Nous travaillons dans un espace réduit, sans aucune fenêtre.
     - frames: un nombre réduit de + nom pluriel
     - collocations: tarif réduit; à prix réduit; modèle réduit; à vitesse réduite; taux réduit; à échelle réduite
     - grammar: comparable True
- relations: derived_from réduire (VERB)
**Lexeme 2: réduit**, NOUN
- grammar: gender Masc; countability Count
- said: /ʁe.ˈdɥi/ (fr-FR)
  1. [C1] petite pièce étroite et souvent sombre, servant surtout de rangement
     - example: Elle range les balais et l'aspirateur dans le réduit sous l'escalier.
     - collocations: un petit réduit; un réduit obscur

### 4. bienvenue

**Lexeme 1: bienvenue**, NOUN
- grammar: gender Fem; countability Mass; number Sing
- said: /bjɛ̃v.ˈny/ (fr-FR), /bjɛ̃.və.ˈny/ (fr-FR, careful)
  1. [A2] accueil aimable réservé à une personne qui arrive quelque part
     - example: Le directeur nous a souhaité la bienvenue dès notre arrivée.
     - frames: souhaiter la bienvenue à qqn
     - collocations: souhaiter la bienvenue; discours de bienvenue; pot de bienvenue; message de bienvenue; cadeau de bienvenue; mot de bienvenue
- relations: derived_from bienvenu (ADJ)

### 5. magasin

**Lexeme 1: magasin**, NOUN
- grammar: gender Masc; countability Count
- said: /ma.ɡa.ˈzɑ̃/ (fr-FR)
  1. [A1] lieu où l'on vend des marchandises au public
     - example: Ce petit magasin de jouets ouvre tous les jours à neuf heures.
     - collocations: grand magasin; faire les magasins; magasin de vêtements; tenir un magasin; ouvrir un magasin; disponible en magasin; vendeur en magasin
  2. [B2] lieu où l'on garde des marchandises ou du matériel en réserve
     - example: Les pièces de rechange sont rangées dans le magasin de l'usine.
     - collocations: avoir en magasin; en magasin
  3. [C1] partie d'une arme qui contient les cartouches avant le tir
     - example: Le chasseur glisse deux cartouches dans le magasin de son fusil.
     - labels: domain military
- relations: confusable magazine (NOUN): English 'magazine' is a periodical, French 'magazine'; 'magasin' is a shop

### 6. humanité

**Lexeme 1: humanité**, NOUN
- grammar: gender Fem
- said: /y.ma.ni.ˈte/ (fr-FR)
  1. [B1] ensemble de toutes les personnes qui vivent ou ont vécu sur la Terre
     - example: Cette découverte a changé le cours de l'histoire de l'humanité.
     - collocations: crime contre l'humanité; patrimoine de l'humanité; l'histoire de l'humanité; le bien de l'humanité; l'avenir de l'humanité
     - grammar: countability Mass; number Sing
  2. [B2] bonté et compassion que l'on montre envers les autres personnes
     - example: Les soignants ont traité les réfugiés avec beaucoup d'humanité.
     - collocations: faire preuve d'humanité; avec humanité; manquer d'humanité; un geste d'humanité
     - grammar: countability Mass
     - opposites: inhumanité
  3. [C1] nature propre aux personnes, avec leurs qualités et leurs faiblesses
     - example: Ce roman montre toute l'humanité de ses personnages, même les pires.
     - grammar: countability Mass
  4. [C2] études des langues et des littératures grecques et latines
     - example: Il avait fait de solides humanités avant d'entrer à l'université.
     - collocations: faire ses humanités
     - labels: time dated
     - grammar: number Plur
  5. [C1] enseignement secondaire, des années après l'école primaire jusqu'au diplôme
     - example: Ma fille termine ses humanités dans un athénée de la ville.
     - regions: fr-CA only
     - grammar: number Plur
- relations: abstract_noun_of humain (ADJ)

### 7. continuer

**Lexeme 1: continuer**, VERB
- grammar: conjugation 1; valency Both; auxiliary have
- said: /kɔ̃.ti.ˈnɥe/ (fr-FR)
  1. [A2] poursuivre une activité déjà commencée, sans s’arrêter ou après une pause
     - example: Malgré la pluie, nous avons continué à marcher jusqu'au village.
     - frames: continuer qqch; continuer à + inf; continuer de + inf
     - grammar: valency Both
     - opposites: arrêter
  2. [A2] se prolonger dans le temps ou dans l’espace
     - example: La pluie continue depuis ce matin sans aucune interruption.
     - grammar: valency Intr

### 8. technologie

**Lexeme 1: technologie**, NOUN
- grammar: gender Fem; countability Both
- said: /tɛk.nɔ.lɔ.ˈʒi/ (fr-FR)
  1. [B1] méthodes, outils et machines modernes issus des progrès de la science
     - example: Au collège, nous avons deux heures de technologie par semaine.
     - collocations: les nouvelles technologies; technologie de pointe; haute technologie; les technologies de l'information; technologie numérique; développer une technologie; une avancée de la technologie
     - grammar: countability Both
  2. [B1] étude des outils, des machines et des procédés de fabrication
     - example: Cette entreprise investit beaucoup dans les nouvelles technologies pour rester compétitive.
     - collocations: cours de technologie; professeur de technologie
     - grammar: countability Mass

### 9. enceinte

**Lexeme 1: enceinte**, ADJ
- grammar: comparable False; note used of a woman or female animal; has no masculine form
- said: /ɑ̃.ˈsɛ̃t/ (fr-FR)
  1. [A2] qui porte un bébé dans son ventre, en attendant sa naissance
     - example: Ma sœur est enceinte de son deuxième enfant depuis trois mois.
     - frames: enceinte de + nom
     - collocations: tomber enceinte; une femme enceinte; enceinte de trois mois; être enceinte jusqu'aux yeux
**Lexeme 2: enceinte**, NOUN
- grammar: gender Fem; countability Count
- said: /ɑ̃.ˈsɛ̃t/ (fr-FR)
  1. [B2] espace intérieur d'un lieu fermé ou délimité
     - example: Il est interdit de fumer dans l'enceinte de l'établissement.
     - frames: dans l'enceinte de qqch
     - collocations: dans l'enceinte du stade; dans l'enceinte du tribunal
  2. [B1] boîtier qui contient un ou plusieurs haut-parleurs pour diffuser le son
     - example: Branche ton téléphone sur l'enceinte pour qu'on entende la musique.
     - collocations: enceinte acoustique; enceinte Bluetooth; enceinte portable; une paire d'enceintes
  3. [C1] mur ou ensemble de murs qui entoure et protège un lieu
     - example: Les remparts formaient une enceinte autour de la vieille ville.
     - collocations: mur d'enceinte; enceinte fortifiée

### 10. passe

**Lexeme 1: passe**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈpas/ (fr-FR), /ˈpɑs/ (fr-FR, older)
  1. [B1] envoi du ballon par un joueur à un joueur de son équipe
     - example: Son excellente passe a permis à l'attaquant de marquer facilement.
     - frames: passe à qqn
     - collocations: faire une passe; une passe décisive; rater une passe; une passe en retrait; une longue passe
  2. [B2] période de la vie, considérée comme favorable ou difficile
     - example: Depuis son licenciement, elle traverse une mauvaise passe.
     - collocations: une mauvaise passe; traverser une mauvaise passe; être dans une bonne passe; une passe difficile
  3. [C1] chenal étroit où les bateaux peuvent naviguer entre des obstacles
     - example: Les bateaux de pêche entrent dans le port par une passe étroite.
     - labels: domain nautical
  4. [C1] rapport sexuel rapide et payé entre une prostituée et un client
     - example: Ce vieil hôtel servait autrefois de maison de passe.
     - collocations: faire une passe; maison de passe
     - labels: formality formal
- relations: derived_from passer (VERB); confusable passé (NOUN): passé (the past) differs only by the accent and the final /e/ sound
**Lexeme 2: passe**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈpas/ (fr-FR), /ˈpɑs/ (fr-FR, older)
  1. [C1] clé qui permet d'ouvrir plusieurs serrures différentes
     - example: Le gardien garde toujours son passe dans la poche de sa veste.
- relations: derived_from passe-partout (NOUN)
