# Spanish: entries to check (2 of 3)

These are entries of a learner's dictionary of Spanish, written by a model. Do not correct them and do
not rank them. For each entry say which of the faults below it has, if any. Most entries of a good
dictionary have none: report a fault only when you could show it from a dictionary of Spanish.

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
  sense, or an example is not natural Spanish.
- **collocation**: a collocation that is not said that way in Spanish; or one that does not belong
  among the ten a learner is shown for the sense, because anyone would build it from the meanings
  or because it is rare; or a list that lacks the commonest partner of the sense while it has
  rarer ones. Quote the collocation in "what". A frame with the wrong preposition or case is a
  fact, not this.

Do not report: the order of senses, a CEFR level off by one step, how syllables are divided, a
definition you would have worded differently when the given one is true, or anything about style.

These are this dictionary's own definitions, not faults:

- valency Refl stands for every use with a reflexive pronoun, whatever a grammar of Spanish calls it
  (reflexive, reciprocal, pronominal); Tr means the verb takes a direct object, so a verb whose
  object needs a preposition or the dative is Intr.
- a grammar value (countability, valency, position, number) says how the word is ordinarily used, as
  a learner's dictionary of Spanish prints it: "Mass" is "uncountable" in that sense, although kinds
  of the thing can be counted. Followed by "mainly", the other use is common too. Report a value
  only when a learner's dictionary would not print it for this word or sense.
- position Attr means the adjective is used joined to a noun and not after a verb such as "be",
  wherever Spanish puts it (before the noun in English, mostly after it in French); Pred means only
  after such a verb. Neither says on which side of the noun the adjective stands.
- a lexeme is one word with one way of saying and inflecting it. Two homonyms that are said and
  inflected alike are senses of one lexeme here, although dictionaries of Spanish number them apart.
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

### 11. cuadro

**Lexeme 1: cuadro**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈkwa.dɾo/ (es-ES), /ˈkwa.dɾo/ (es-MX)
  1. [A2] pintura o dibujo hecho sobre tela, papel o madera, normalmente con marco
     - example: En el salón tenemos un cuadro antiguo de un paisaje marino.
     - collocations: colgar un cuadro; pintar un cuadro; cuadro al óleo; marco del cuadro
  2. [A2] figura de cuatro lados iguales y ángulos rectos, a menudo repetida en un dibujo
     - example: Me encanta esa camisa de cuadros azules y blancos.
     - collocations: a cuadros; de cuadros; cuadros escoceses
  3. [B1] tabla o gráfico que presenta datos o ideas de forma ordenada
     - example: El profesor nos pidió un cuadro con las fechas más importantes.
     - collocations: cuadro sinóptico; cuadro comparativo; hacer un cuadro
  4. [B2] escena o situación que se ve y que impresiona por algo
     - example: Al llegar al pueblo después del incendio encontramos un cuadro desolador.
     - collocations: un cuadro desolador; ¡menudo cuadro!
     - labels: figurative True
  5. [B2] conjunto de síntomas que presenta un enfermo
     - example: El paciente llegó al hospital con un cuadro de fiebre alta.
     - frames: cuadro de algo
     - collocations: cuadro clínico; presentar un cuadro; cuadro de ansiedad
     - labels: domain medicine
  6. [B2] tablero donde están los mandos o los aparatos de control de algo
     - example: Revisa el cuadro eléctrico antes de llamar al técnico.
     - collocations: cuadro de mandos; cuadro eléctrico; cuadro de luces
  7. [C1] conjunto de personas que dirigen o forman el personal de una organización
     - example: El club ha renovado todo su cuadro técnico esta temporada.
     - collocations: cuadro técnico; cuadro médico; cuadros medios; cuadro directivo
     - grammar: note often plural: los cuadros, the managers or officials

### 12. caza

**Lexeme 1: caza**, NOUN
- grammar: gender Fem
- said: /ˈka.θa/ (es-ES), /ˈka.sa/ (es-MX)
  1. [B1] actividad de buscar y perseguir animales salvajes para atraparlos o matarlos
     - example: Mi abuelo salía de caza todos los domingos de otoño.
     - collocations: ir de caza; temporada de caza; caza mayor; caza menor; coto de caza; licencia de caza; caza furtiva; perro de caza
     - grammar: countability Mass
  2. [B2] animales salvajes que se persiguen para matarlos, y su carne
     - example: En estos montes abunda la caza durante el invierno.
     - collocations: carne de caza; abundar la caza
     - grammar: countability Mass
  3. [B2] búsqueda o persecución insistente de una persona o una cosa
     - example: La policía ha iniciado la caza de los ladrones del banco.
     - frames: la caza de algo/alguien; a la caza de algo/alguien
     - collocations: caza de brujas; caza de talentos; andar a la caza de algo; caza del tesoro
     - labels: figurative True
     - grammar: countability Count
- relations: derived_from cazar (VERB)
**Lexeme 2: caza**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈka.θa/ (es-ES), /ˈka.sa/ (es-MX)
  1. [B2] avión militar pequeño y rápido, preparado para combatir con otros aviones
     - example: Dos cazas sobrevolaron la ciudad durante el desfile militar.
     - collocations: piloto de caza; derribar un caza; escuadrilla de cazas; caza de combate

### 13. asamblea

**Lexeme 1: asamblea**, NOUN
- grammar: gender Fem; countability Count
- said: /a.sa.ˈble.a/ (es-ES), /a.sa.ˈble.a/ (es-MX)
  1. [B1] reunión de los miembros de un grupo para hablar de asuntos comunes y decidir
     - example: Mañana celebramos una asamblea de vecinos para hablar del ascensor.
     - collocations: convocar una asamblea; celebrar una asamblea; asamblea general; asamblea de vecinos; asamblea extraordinaria; en asamblea
  2. [B2] conjunto de personas elegidas que forman un órgano político y hacen leyes o toman decisiones
     - example: La asamblea aprobó la nueva ley por amplia mayoría.
     - collocations: asamblea legislativa; asamblea nacional; asamblea constituyente; miembro de la asamblea
     - labels: domain politics

### 14. raro

**Lexeme 1: raro**, ADJ
- grammar: comparable True
- said: /ˈra.ro/ (es-ES), /ˈra.ro/ (es-MX)
  1. [A2] distinto de lo normal o de lo esperado, que sorprende o no se entiende
     - example: Esta mañana el coche hacía un ruido muy raro al arrancar.
     - frames: es raro que + subj; raro en alguien
     - collocations: qué raro; algo raro; sentirse raro; encontrarse raro; ponerse raro; mirar raro
     - opposites: normal
  2. [B1] que ocurre, aparece o se encuentra pocas veces
     - example: Es una enfermedad rara que afecta a muy pocas personas.
     - collocations: rara vez; raras veces; enfermedad rara; especie rara; caso raro
     - opposites: frecuente, común
**Lexeme 2: raro**, NOUN
- grammar: gender Masc; countability Count; note feminine rara for a woman
- said: /ˈra.ro/ (es-ES), /ˈra.ro/ (es-MX)
- forms: rara [Gender=Fem, Number=Sing]
  1. [B1] persona de costumbres, gustos o comportamiento poco habituales
     - example: En el instituto todos me llamaban el raro de la clase.
     - labels: formality informal

### 15. software

**Lexeme 1: software**, NOUN
- grammar: gender Masc; countability Mass, mainly; note English loanword; the plural is rare and usually the same form, softwares in speech
- said: /ˈsof.weɾ/ (es-ES), /ˈsof.weɾ/ (es-MX)
  1. [B1] conjunto de programas que permiten a un aparato electrónico realizar tareas
     - example: Necesitamos instalar un software nuevo para editar los vídeos del curso.
     - collocations: software libre; instalar un software; actualizar el software; desarrollo de software; software de código abierto; software malicioso

### 16. adquisición

**Lexeme 1: adquisición**, NOUN
- grammar: gender Fem; countability Both
- said: /ad.ki.θi.ˈθjon/ (es-ES), /ad.ki.si.ˈsjon/ (es-MX)
- forms: adquisiciones [Number=Plur]
  1. [B2] obtención de algo comprándolo, consiguiéndolo con esfuerzo o aprendiéndolo
     - example: El ayuntamiento ofrece ayudas para la adquisición de vivienda.
     - frames: adquisición de algo
     - collocations: adquisición de vivienda; adquisición de conocimientos; adquisición de una lengua; adquisición de acciones; fusiones y adquisiciones; costo de adquisición
     - grammar: countability Mass, mainly
  2. [B2] cosa o persona que se ha comprado o conseguido, sobre todo si es valiosa
     - example: Este cuadro es la última adquisición del museo de la ciudad.
     - collocations: última adquisición; nueva adquisición; gran adquisición
     - grammar: countability Count
- relations: verbal_noun_of adquirir (VERB)

### 17. internet

**Lexeme 1: internet**, NOUN
- grammar: gender Fem; number Sing; countability Mass; note gender varies (la internet, el internet); in Spain mostly used without an article; by_variety {"es-MX": {"gender": "Masc"}, "es-CO": {"gender": "Masc"}}
- said: /in.teɾ.ˈnet/ (es-ES), /in.teɾ.ˈnet/ (es-MX)
- spellings: internet (es-ES, es-MX, es-AR, es-CO); Internet (es-ES, es-MX, es-AR, es-CO)
  1. [A2] red informática mundial que conecta millones de dispositivos para compartir información
     - example: Busqué la receta en internet y me salió muy bien.
     - collocations: navegar por internet; buscar en internet; conexión a internet; acceso a internet; conectarse a internet; tener internet; comprar por internet; subir a internet

### 18. rosa

**Lexeme 1: rosa**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈro.sa/ (es-ES), /ˈro.sa/ (es-MX)
  1. [A2] flor de un arbusto con espinas, de muchos pétalos y olor agradable
     - example: Le regalé un ramo de rosas rojas por su cumpleaños.
     - collocations: ramo de rosas; rosa roja; rosa blanca; pétalos de rosa; agua de rosas; no hay rosa sin espinas
**Lexeme 2: rosa**, NOUN
- grammar: gender Masc; countability Mass, mainly
- said: /ˈro.sa/ (es-ES), /ˈro.sa/ (es-MX)
  1. [A1] color rojo pálido, como el que resulta de mezclar rojo y blanco
     - example: El rosa es el color favorito de mi sobrina.
     - collocations: rosa palo; rosa chicle; rosa fucsia; vestido de rosa
**Lexeme 3: rosa**, ADJ
- grammar: note same form for both genders; plural rosa or rosas
- said: /ˈro.sa/ (es-ES), /ˈro.sa/ (es-MX)
- forms: rosa [Number=Plur]; rosas [Number=Plur]
  1. [A1] de color rojo pálido, como el que resulta de mezclar rojo y blanco
     - example: Compramos unas toallas rosa para el cuarto de baño.
     - collocations: camisa rosa; color rosa
  2. [B2] que trata de amores felices o de la vida privada de los famosos
     - example: Mi abuela lee una novela rosa cada semana.
     - collocations: novela rosa; prensa rosa; revista rosa; crónica rosa
     - grammar: position Attr

### 19. chihuahua

**Lexeme 1: chihuahua**, NOUN
- grammar: gender Masc; countability Count
- said: /tʃi.ˈwa.wa/ (es-ES), /tʃi.ˈwa.wa/ (es-MX)
  1. [B2] perro de raza muy pequeña, con orejas grandes y ojos saltones
     - example: Mi vecina pasea a su chihuahua todas las mañanas por el parque.
- relations: derived_from Chihuahua (PROPN)
**Lexeme 2: Chihuahua**, PROPN
- said: /tʃi.ˈwa.wa/ (es-ES), /tʃi.ˈwa.wa/ (es-MX)
  1. [B2] estado del norte de México, el más extenso del país
     - example: El desierto ocupa gran parte del estado de Chihuahua.
  2. [B2] ciudad del norte de México, capital del estado del mismo nombre
     - example: Viajamos en tren desde la ciudad de Chihuahua hasta la costa.
**Lexeme 3: chihuahua**, INTJ
- grammar: invariable True
- said: /tʃi.ˈwa.wa/ (es-ES), /tʃi.ˈwa.wa/ (es-MX)
  1. [C1] se usa para expresar sorpresa, asombro o disgusto
     - example: Ah, chihuahua, ya se me volvió a hacer tarde.
     - collocations: ¡ah, chihuahua!
     - labels: formality informal
     - regions: es-MX only

### 20. short

**Lexeme 1: short**, NOUN
- grammar: gender Masc; countability Count; note borrowed from English; one garment is also often called unos shorts
- said: /ˈtʃoɾt/ (es-ES), /ˈtʃoɾt/ (es-MX), /ˈtʃoɾ/ (es-MX, casual)
- forms: shorts [Number=Plur]
  1. [B1] pantalón corto que llega más o menos a la mitad del muslo
     - example: Para correr por el parque prefiero ponerme un short cómodo.
     - collocations: short de baño; short deportivo; short de mezclilla; ponerse un short
