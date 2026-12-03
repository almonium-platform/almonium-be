# Spanish: entries to check (2 of 6)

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

### 12. problema

**Lexeme 1: problema**, NOUN
- grammar: gender Masc; countability Count; note masculine although it ends in -a: el problema, los problemas
- said: /pɾo.ˈble.ma/ (es-ES), /pɾo.ˈble.ma/ (es-MX)
  1. [A1] situación difícil o molesta que hay que resolver o que causa preocupación
     - example: Tenemos un problema serio con la calefacción de la casa.
     - frames: problema con algo/alguien; problema para + inf; el problema es que + ind
     - collocations: tener un problema; resolver un problema; solucionar un problema; causar problemas; plantear un problema; meterse en problemas; sin problema; no hay problema; problema grave
  2. [A2] pregunta de matemáticas o de lógica que se resuelve a partir de unos datos
     - example: Nos han puesto diez problemas de matemáticas para mañana.
     - collocations: resolver un problema; problema de matemáticas; plantear un problema

### 13. gustar

**Lexeme 1: gustar**, VERB
- grammar: conjugation 1; irregular False; valency Intr; note what is liked is the subject, the person an indirect object: me gusta, les gustan
- said: /ɡus.ˈtaɾ/ (es-ES), /ɡus.ˈtaɾ/ (es-MX)
  1. [A1] resultar agradable a alguien o parecerle bien
     - example: Me gusta mucho pasear por la playa al atardecer.
     - frames: gustar a alguien; gustar + inf; gustar que + subj
     - collocations: gustar mucho; no gustar nada; gustar más
     - grammar: valency Intr; note in the conditional (me gustaría) it expresses a polite wish
     - opposites: desagradar
  2. [A2] resultar una persona atractiva a otra, física o sentimentalmente
     - example: Creo que le gustas a mi compañero de clase.
     - frames: gustar a alguien
     - grammar: valency Intr
  3. [B2] querer o desear algo la persona a la que se habla
     - example: Puede usted pasar a recogerlo cuando guste.
     - collocations: cuando guste; como guste; si gusta
     - grammar: note used in polite formulas, mostly with usted
  4. [C1] sentir placer o afición al hacer algo o por una cosa
     - example: Mi abuelo gusta de leer el periódico cada mañana.
     - frames: gustar de algo; gustar de + inf
     - labels: formality formal
     - grammar: valency Intr; note here the person who likes is the subject

### 14. soler

**Lexeme 1: soler**, VERB
- grammar: conjugation 2; irregular True; note o > ue; defective: always before an infinitive, mostly present and imperfect, no future or conditional
- said: /so.ˈleɾ/ (es-ES), /so.ˈleɾ/ (es-MX)
- forms: suelo [Person=1, Number=Sing, Tense=Pres, Mood=Ind, VerbForm=Fin]; sueles [Person=2, Number=Sing, Tense=Pres, Mood=Ind, VerbForm=Fin]; suele [Person=3, Number=Sing, Tense=Pres, Mood=Ind, VerbForm=Fin]; solemos [Person=1, Number=Plur, Tense=Pres, Mood=Ind, VerbForm=Fin]; suelen [Person=3, Number=Plur, Tense=Pres, Mood=Ind, VerbForm=Fin]; solí [Person=1, Number=Sing, Tense=Past, Mood=Ind, VerbForm=Fin] (rare; the imperfect solía is used instead); solió [Person=3, Number=Sing, Tense=Past, Mood=Ind, VerbForm=Fin] (rare; the imperfect solía is used instead); suela [Person=1, Number=Sing, Tense=Pres, Mood=Sub, VerbForm=Fin]; solido [VerbForm=Part] (only in compound tenses, rare: he solido); soliendo [VerbForm=Ger] (rare)
  1. [B1] tener la costumbre de hacer algo con frecuencia
     - example: Los domingos suelo desayunar en la terraza con toda mi familia.
     - frames: soler + inf
     - collocations: como suele decirse
  2. [B1] ocurrir algo con frecuencia o de manera habitual
     - example: En esta zona suele llover mucho durante los meses de otoño.
     - frames: soler + inf
     - collocations: como suele ocurrir; como suele pasar

### 15. vino

**Lexeme 1: vino**, NOUN
- grammar: gender Masc; countability Both
- said: /ˈbi.no/ (es-ES), /ˈbi.no/ (es-MX)
  1. [A1] bebida alcohólica que se obtiene del zumo fermentado de la uva
     - example: Voy a abrir una botella de vino tinto para acompañar la cena.
     - collocations: vino tinto; una copa de vino; vino blanco; vino rosado; vino espumoso; vino seco; tomar un vino

### 16. cura

**Lexeme 1: cura**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈku.ɾa/ (es-ES), /ˈku.ɾa/ (es-MX)
  1. [B1] sacerdote de la Iglesia católica, generalmente al servicio de una parroquia
     - example: El cura del pueblo bautizó a mi hermana en esta iglesia.
     - collocations: hacerse cura; cura de pueblo; cura párroco
**Lexeme 2: cura**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈku.ɾa/ (es-ES), /ˈku.ɾa/ (es-MX)
  1. [B1] remedio que permite que una enfermedad desaparezca
     - example: Todavía buscan una cura para esta enfermedad.
     - frames: cura para algo
     - collocations: tener cura; sin cura; buscar una cura; encontrar una cura
  2. [B2] atención que se da a una herida para que cicatrice bien
     - example: La enfermera me hizo la primera cura antes de mandarme a casa.
     - frames: hacer una cura a alguien
     - collocations: hacer una cura; sala de curas; material de cura
  3. [B2] tratamiento que se sigue durante un tiempo para mejorar la salud
     - example: Después de meses sin vacaciones, necesito una cura de reposo.
     - frames: cura de algo
     - collocations: cura de reposo; cura de sueño; cura de desintoxicación
  4. [B2] remedio que ayuda a superar un problema o un malestar emocional
     - example: Para mí, la mejor cura para la nostalgia es volver a casa.
     - frames: cura para algo
     - collocations: cura de humildad
     - labels: figurative True
- relations: verbal_noun_of curar (VERB)

### 17. vos

**Lexeme 1: vos**, PRON
- said: /ˈbos/ (es-ES), /ˈbos/ (es-MX)
  1. [A2] usado para referirse con confianza a la persona con quien se habla
     - example: ¿Vos querés venir con nosotros al cine después de terminar el trabajo?
     - collocations: con vos; para vos; a vos
     - labels: politeness familiar
     - regions: es-005 only, es-013 only
     - grammar: note used as subject and after prepositions (con vos); unstressed object is te
  2. [C1] usado para referirse con profundo respeto a la persona con quien se habla
     - example: Vos sabéis muy bien, señor, que siempre he cumplido vuestras órdenes.
     - labels: time archaic, style elevated, politeness polite
     - grammar: note takes second-person plural verb forms and unstressed os, even for one person
- relations: confusable voz (NOUN): pronounced the same in Latin American Spanish; voz means voice

### 18. tío

**Lexeme 1: tío**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈti.o/ (es-ES), /ˈti.o/ (es-MX)
  1. [A1] hermano del padre o de la madre, o esposo de su hermana
     - example: Todos los domingos comemos en casa de mi tío y sus hijos.
     - collocations: tío político; tío abuelo; tío materno; tío paterno
  2. [B1] hombre o chico cualquiera, sea amigo, conocido o desconocido
     - example: Ayer conocí a un tío muy simpático en el concierto.
     - collocations: buen tío; tío bueno
     - labels: formality informal
     - regions: es-ES mainly

### 19. ordenador

**Lexeme 1: ordenador**, NOUN
- grammar: gender Masc; countability Count
- said: /oɾ.de.na.ˈdoɾ/ (es-ES), /oɾ.de.na.ˈdoɾ/ (es-MX)
  1. [A1] máquina electrónica que procesa datos y ejecuta programas
     - example: Enciendo el ordenador para enviar los deberes por correo.
     - collocations: ordenador de sobremesa; ordenador portátil; ordenador personal; encender el ordenador; apagar el ordenador; reiniciar el ordenador
     - regions: es-ES mainly
**Lexeme 2: ordenador**, ADJ
- said: /oɾ.de.na.ˈdoɾ/ (es-ES), /oɾ.de.na.ˈdoɾ/ (es-MX)
  1. [C1] con la función de disponer elementos o dar estructura a un conjunto
     - example: La simetría es el principio ordenador de todo el edificio.
     - collocations: principio ordenador; criterio ordenador; eje ordenador
- relations: adjective_of ordenar (VERB)

### 20. coger

**Lexeme 1: coger**, VERB
- grammar: conjugation 2; irregular False; note The g changes to j before a or o to preserve the sound, as in coja and cojo.
- said: /ko.ˈxeɾ/ (es-ES), /ko.ˈxeɾ/ (es-MX)
  1. [A1] tomar o sujetar algo o a alguien con las manos
     - example: Coge la taza por el asa para no quemarte.
     - frames: coger algo; coger a alguien; coger algo por algo; coger a alguien de algo; cogerse a algo
     - collocations: coger de la mano; coger en brazos; coger al vuelo; coger con pinzas
     - grammar: valency Tr, mainly
     - opposites: soltar
  2. [A1] subir a un medio de transporte para ir a algún sitio
     - example: Si salimos ahora, todavía podemos coger el último tren.
     - frames: coger algo
     - collocations: coger el autobús; coger un taxi; coger el tren; coger el metro; coger un avión
     - grammar: valency Tr, mainly
  3. [B2] tener relaciones sexuales con otra persona
     - example: En la novela, los dos amigos acaban cogiendo en un hotel.
     - frames: coger con alguien; cogerse a alguien
     - labels: formality slang, attitude vulgar
     - regions: es-419 mainly
     - grammar: valency Both
  4. [A2] ir por un camino o en una dirección determinados
     - example: Al salir del túnel, coge la primera calle a la derecha.
     - frames: coger algo; coger por + lugar
     - collocations: coger un atajo; coger la autopista; coger la salida
     - grammar: valency Both
  5. [A2] alcanzar y atrapar a alguien o algo que se mueve o se escapa
     - example: El perro salió corriendo y nadie consiguió cogerlo.
     - frames: coger a alguien; coger algo
     - collocations: coger al ladrón; coger la pelota
     - grammar: valency Tr, mainly
  6. [A2] pasar a tener una enfermedad o una infección
     - example: Cogí un resfriado y me quedé unos días en casa.
     - frames: coger algo
     - collocations: coger un resfriado; coger la gripe; coger una infección
     - grammar: valency Tr, mainly
  7. [B1] empezar a tener cierta cualidad, costumbre o sentimiento
     - example: Al principio apenas hablaba, pero poco a poco fue cogiendo confianza.
     - frames: coger algo; cogerle algo a alguien; cogerle algo a algo
     - collocations: coger cariño; coger confianza; coger el gusto; coger la costumbre; coger fuerza; coger velocidad; coger forma
     - grammar: valency Tr, mainly
  8. [A2] contestar una llamada cuando suena el teléfono
     - example: Te llamé varias veces, pero nadie cogió el teléfono.
     - frames: coger algo
     - collocations: coger el teléfono; coger una llamada
     - regions: es-ES mainly
     - grammar: valency Tr, mainly
  9. [B1] encontrar a alguien justo cuando está haciendo algo que quería ocultar
     - example: Me cogieron copiando las respuestas de mi compañero.
     - frames: coger a alguien + gerundio
     - collocations: coger con las manos en la masa; coger en flagrante delito
     - grammar: valency Tr, mainly
  10. [B2] encontrar a alguien en cierto lugar o situación cuando algo sucede
     - example: La tormenta nos cogió a medio camino, lejos de cualquier refugio.
     - frames: coger a alguien en + lugar
     - collocations: coger por sorpresa; coger desprevenido; coger de improviso
     - grammar: valency Tr, mainly
  11. [B1] juntar frutos, flores u otros productos del campo en el lugar donde crecen
     - example: Al final del verano salimos a coger moras junto al río.
     - frames: coger algo
     - collocations: coger setas; coger flores; coger aceitunas
     - grammar: valency Tr, mainly
  12. [B2] entender el sentido de algo que se dice o se explica
     - example: Todos se rieron, pero yo no cogí el chiste.
     - frames: coger algo
     - collocations: coger la indirecta; coger el chiste; coger la idea
     - labels: formality informal, figurative True
     - grammar: valency Tr, mainly

### 21. agua

**Lexeme 1: agua**, NOUN
- grammar: gender Fem; note takes el/un directly before it in the singular (el agua fría), but is feminine (las aguas frías)
- said: /ˈa.ɡwa/ (es-ES), /ˈa.ɡwa/ (es-MX)
  1. [A1] sustancia líquida transparente, sin color ni sabor, esencial para la vida
     - example: Siempre llevo una botella de agua fría cuando salgo a correr.
     - collocations: agua potable; agua mineral; agua con gas; agua dulce; agua salada; agua corriente; beber agua; hervir agua
     - grammar: countability Mass, mainly
  2. [B1] lluvia que cae del cielo sobre la tierra
     - example: Según el pronóstico del tiempo, mañana caerá mucha agua por la tarde.
     - grammar: countability Mass
  3. [B1] extensión de un mar, un río o un lago en una zona determinada
     - example: El barco navegó durante horas por aguas tranquilas cerca de la costa.
     - collocations: aguas internacionales; aguas territoriales; aguas termales; aguas tranquilas; aguas profundas
     - grammar: countability Mass, mainly; number Plur
  4. [A2] bebida refrescante preparada con frutas, flores o semillas mezcladas con azúcar
     - example: Pedimos dos aguas frescas de limón para acompañar la comida.
     - collocations: agua fresca; agua de sabor
     - regions: es-MX mainly
     - grammar: countability Both

### 22. capital

**Lexeme 1: capital**, NOUN
- grammar: gender Fem; countability Count
- said: /ka.pi.ˈtal/ (es-ES), /ka.pi.ˈtal/ (es-MX)
  1. [A2] ciudad donde está el gobierno de un país, una región o una provincia
     - example: Vivimos en un pueblo pequeño, bastante lejos de la capital.
     - frames: capital de algo
     - collocations: capital de provincia; capital del país; capital del estado; capital federal
  2. [B2] ciudad que es la más importante en una actividad determinada
     - example: Esta ciudad se considera la capital mundial de la moda.
     - frames: capital de algo
     - collocations: capital mundial; capital europea
**Lexeme 2: capital**, NOUN
- grammar: gender Masc; countability Both
- said: /ka.pi.ˈtal/ (es-ES), /ka.pi.ˈtal/ (es-MX)
  1. [B2] dinero y bienes que alguien posee o invierte para obtener ganancias
     - example: Necesitamos más capital para abrir la segunda tienda.
     - collocations: invertir capital; aportar capital; capital social; capital inicial; capital extranjero; capital humano; fuga de capitales; blanqueo de capitales
  2. [C1] bienes y dinero que se emplean en la producción, junto con el trabajo
     - example: El conflicto entre capital y trabajo marcó todo aquel siglo.
     - labels: domain economics
     - grammar: countability Mass
**Lexeme 3: capital**, ADJ
- grammar: comparable False; position Attr, mainly; note same form for masculine and feminine; plural capitales
- said: /ka.pi.ˈtal/ (es-ES), /ka.pi.ˈtal/ (es-MX)
  1. [B2] muy importante o principal entre las cosas de su clase
     - example: La educación tiene una importancia capital para el futuro del país.
     - collocations: importancia capital; papel capital; pecado capital; obra capital
