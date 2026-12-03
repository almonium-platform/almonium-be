# Spanish: entries to check (4 of 6)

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

### 34. problema

**Lexeme 1: problema**, NOUN
- grammar: gender Masc; countability Count
- said: /pɾo.ˈble.ma/ (es-ES), /pɾo.ˈble.ma/ (es-MX)
  1. [A1] dificultad que causa preocupación o impide hacer algo con normalidad
     - example: Tenemos un problema con la llave y no podemos entrar.
     - frames: problema con algo/alguien; problema de algo; tener problemas para + inf
     - collocations: dar problemas; meterse en problemas; no hay problema; sin problema; resolver un problema; problema de salud; problema técnico
  2. [A2] ejercicio que pide encontrar una respuesta a partir de ciertos datos
     - example: Para resolver este problema, primero suma los precios de los tres productos.
     - collocations: resolver un problema; plantear un problema; enunciado del problema; problema de matemáticas
  3. [B2] cuestión que se estudia o se discute para intentar aclararla
     - example: Los filósofos llevan siglos debatiendo el problema de la libertad.
     - frames: el problema de algo
     - collocations: abordar un problema; formular un problema; problema filosófico

### 35. soler

**Lexeme 1: soler**, AUX
- grammar: conjugation 2; irregular True; note defective verb used chiefly in the present and imperfect
- said: /so.ˈleɾ/ (es-ES), /so.ˈleɾ/ (es-MX)
- forms: suelo [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=1, Number=Sing]; sueles [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=2, Number=Sing]; solés [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=2, Number=Sing] (es-AR, es-CO) (with vos); suele [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=3, Number=Sing]; solemos [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=1, Number=Plur]; suelen [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=3, Number=Plur]; suela [VerbForm=Fin, Mood=Sub, Tense=Pres, Person=1,3, Number=Sing]; solido [VerbForm=Part]; soliendo [VerbForm=Ger]
  1. [A2] indicar que alguien hace algo habitualmente o que algo ocurre con frecuencia
     - example: Suelo ir al trabajo en bicicleta cuando hace buen tiempo.
     - frames: soler + inf
     - collocations: como suele ocurrir; como suele decirse

### 36. cura

**Lexeme 1: cura**, NOUN
- grammar: gender Masc; countability Count; note masculine despite ending in -a: el cura, los curas
- said: /ˈku.ɾa/ (es-ES), /ˈku.ɾa/ (es-MX)
  1. [B1] sacerdote de la religión católica que celebra la misa y atiende a los creyentes
     - example: Hablamos con el cura del pueblo para organizar la boda en otoño.
     - collocations: cura párroco; hacerse cura; meterse a cura
**Lexeme 2: cura**, NOUN
- grammar: gender Fem; countability Both
- said: /ˈku.ɾa/ (es-ES), /ˈku.ɾa/ (es-MX)
  1. [B1] tratamiento o remedio que elimina una enfermedad o permite recuperar la salud
     - example: Todavía buscan una cura para esa enfermedad tan poco frecuente.
     - frames: cura para algo; cura contra algo
     - collocations: no tener cura; encontrar una cura; buscar una cura; cura de reposo; cura de sueño
  2. [B2] limpieza, desinfección y vendaje que se aplican a una herida o lesión
     - example: Mañana debo volver al hospital para que me hagan otra cura.
     - collocations: hacer una cura; sala de curas; material de cura
     - grammar: countability Count

### 37. gustar

**Lexeme 1: gustar**, VERB
- grammar: conjugation 1; irregular False
- said: /ɡus.ˈtaɾ/ (es-ES), /ɡus.ˈtaɾ/ (es-MX)
  1. [A1] resultar agradable a alguien o darle placer o satisfacción
     - example: A mis hermanos les gustan mucho las películas de miedo.
     - frames: a alguien le gusta algo; a alguien le gusta + inf; a alguien le gusta que + subj; gustar de algo; gustar de + inf
     - collocations: gustar un montón; gustar cada vez más; gustar a todo el mundo
     - grammar: valency Intr; note With an indirect object, the verb agrees with what is liked.
     - opposites: desagradar
  2. [A2] despertar en alguien interés romántico o atracción física
     - example: Me gusta un chico de mi clase, pero me da vergüenza decírselo.
     - frames: a alguien le gusta alguien; gustar de alguien
     - grammar: valency Intr
  3. [B1] querer algo o tener ganas de hacer lo que se propone
     - example: ¿Gusta pasar al comedor mientras preparo un poco de café?
     - frames: gustar + inf; gustar algo
     - grammar: valency Both; note Often used in polite offers, with a direct object especially in Mexico.
  4. [C1] percibir el sabor de un alimento o una bebida al probarlo
     - example: Los invitados pudieron gustar el vino antes de la cena.
     - frames: gustar algo
     - labels: style literary
     - grammar: valency Tr

### 38. ordenador

**Lexeme 1: ordenador**, NOUN
- grammar: gender Masc; countability Count
- said: /oɾ.de.na.ˈdoɾ/ (es-ES), /oɾ.de.na.ˈdoɾ/ (es-MX)
  1. [A1] máquina electrónica capaz de almacenar y procesar gran cantidad de información
     - example: Trabajo todo el día delante del ordenador en la oficina.
     - collocations: ordenador portátil; ordenador de sobremesa; ordenador personal; encender el ordenador; apagar el ordenador; reiniciar el ordenador; pantalla del ordenador
     - regions: es-ES mainly
- relations: derived_from ordenar (VERB)
**Lexeme 2: ordenador**, ADJ
- grammar: comparable False
- said: /oɾ.de.na.ˈdoɾ/ (es-ES), /oɾ.de.na.ˈdoɾ/ (es-MX)
  1. [C1] que organiza, clasifica o dispone cosas siguiendo un criterio determinado
     - example: Necesitamos un criterio ordenador para clasificar todos estos documentos antiguos.
     - collocations: criterio ordenador; principio ordenador; función ordenadora
- relations: derived_from ordenar (VERB)

### 39. agua

**Lexeme 1: agua**, NOUN
- grammar: gender Fem; countability Mass; note feminine, but takes el and un in the singular: el agua fría, un agua muy pura, las aguas
- said: /ˈa.ɡwa/ (es-ES), /ˈa.ɡwa/ (es-MX)
  1. [A1] líquido transparente, sin color ni sabor, que forma los ríos y los mares
     - example: Bebo dos litros de agua al día cuando hace calor.
     - collocations: agua potable; agua del grifo; agua mineral; agua con gas; agua dulce; agua salada; agua corriente; agua de lluvia; beber agua; un vaso de agua
  2. [B2] zona del mar, de un río o de un lago que pertenece a un lugar
     - example: El barco fue detenido en aguas internacionales hace dos días.
     - collocations: aguas internacionales; aguas territoriales; aguas profundas
     - grammar: number Plur
  3. [B2] líquido preparado con flores, plantas o frutos disueltos o cocidos
     - example: Mi abuela usa agua de rosas para limpiarse la cara.
     - frames: agua de algo
     - collocations: agua de colonia; agua de rosas; agua de azahar

### 40. vos

**Lexeme 1: vos**, PRON
- grammar: invariable True; note used as subject and after prepositions; object pronoun te, possessive tu
- said: /ˈbos/ (es-ES), /ˈbos/ (es-MX)
  1. [A2] pronombre de segunda persona del singular, usado para hablar a alguien con confianza
     - example: Vos sabés muy bien lo que pasó anoche en la fiesta.
     - collocations: con vos; para vos
     - labels: politeness familiar
     - regions: es-AR only, es-UY only, es-PY only, es-013 only, es-CO only, es-BO only
     - grammar: note takes its own verb forms: vos tenés, vos sos, vos vivís
  2. [C1] pronombre usado antiguamente para dirigirse con respeto a una persona
     - example: Señor, vos sois mi única esperanza en este mundo.
     - labels: time archaic, style literary, politeness polite
     - grammar: note takes second-person plural verb forms: vos sois, vos tenéis

### 41. tío

**Lexeme 1: tío**, NOUN
- grammar: gender Masc; countability Count; note feminine tía; the plural tíos often means an uncle and an aunt together
- said: /ˈti.o/ (es-ES), /ˈti.o/ (es-MX)
  1. [A1] hermano o cuñado del padre o de la madre de alguien
     - example: Mi tío nos lleva al campo todos los domingos.
     - collocations: tío abuelo; tío carnal; tío político; tío segundo
  2. [B1] hombre cualquiera, del que no se dice el nombre
     - example: Ese tío de la barra no deja de mirarnos.
     - collocations: un tío majo; un tío raro; un tío legal; tío bueno
     - labels: formality informal
     - regions: es-ES only
  3. [B1] se usa para dirigirse a un amigo o a alguien de confianza
     - example: No te preocupes, tío, mañana lo arreglamos entre todos.
     - labels: formality informal
     - regions: es-ES only
     - grammar: note used as a form of address, set off by commas

### 42. capital

**Lexeme 1: capital**, NOUN
- grammar: gender Fem; countability Count
- said: /ka.pi.ˈtal/ (es-ES), /ka.pi.ˈtal/ (es-MX)
  1. [A2] ciudad principal de un territorio por su función política o administrativa
     - example: Nuestra casa queda a media hora de la capital.
     - frames: capital de algo
     - collocations: capital del país; capital de provincia; capital regional; trasladar la capital
  2. [B2] ciudad considerada el centro más importante de una actividad
     - example: El festival convirtió a la ciudad en la capital del jazz.
     - frames: capital de algo
     - collocations: capital cultural; capital gastronómica
     - labels: figurative True
- relations: derived_from capital (ADJ)
**Lexeme 2: capital**, NOUN
- grammar: gender Masc; countability Both
- said: /ka.pi.ˈtal/ (es-ES), /ka.pi.ˈtal/ (es-MX)
  1. [B2] dinero y bienes que se emplean o pueden emplearse para producir más riqueza
     - example: Este año necesitamos más capital para ampliar la fábrica.
     - collocations: captar capital; aportar capital; invertir capital; acumular capital; capital inicial; capital extranjero
  2. [B2] cantidad de dinero prestada o invertida, sin contar los intereses
     - example: Cada cuota reduce el capital pendiente y cubre los intereses del mes.
     - collocations: amortizar el capital; capital pendiente; capital e intereses
  3. [C1] conjunto de recursos no materiales que pueden dar ventaja a alguien
     - example: La alcaldesa gastó su capital político en sacar adelante la reforma.
     - collocations: capital político; capital humano; capital cultural; capital simbólico
     - labels: figurative True
  4. [C1] conjunto de personas y empresas que poseen los medios de producción
     - example: El capital se opuso a que subieran los salarios.
     - collocations: el gran capital; el capital y el trabajo
     - grammar: countability Mass
  5. [B2] una cantidad de dinero que se considera muy grande
     - example: Reparar el tejado nos ha costado un capital este invierno.
     - collocations: costar un capital; gastarse un capital
     - labels: formality informal
     - grammar: countability Count
**Lexeme 3: capital**, ADJ
- grammar: comparable False
- said: /ka.pi.ˈtal/ (es-ES), /ka.pi.ˈtal/ (es-MX)
  1. [B2] principal por su importancia o por sus posibles consecuencias
     - example: Tu apoyo fue capital para que el proyecto saliera adelante.
     - frames: capital para algo; capital para + inf; capital para que + subj
     - collocations: importancia capital; cuestión capital; error capital; papel capital
     - opposites: secundario
  2. [B2] consistente en la muerte del condenado o castigable con ella
     - example: El tribunal impuso la pena capital por aquel delito.
     - collocations: pena capital; delito capital
     - grammar: position Attr
  3. [B1] principal como sede política o administrativa de un territorio
     - example: Muchas oficinas del gobierno siguen abiertas en la ciudad capital.
     - collocations: ciudad capital
     - grammar: position Attr
  4. [B2] principal por ser origen de otros pecados o malas acciones
     - example: La envidia se considera un pecado capital en la tradición cristiana.
     - collocations: pecado capital; vicio capital
     - labels: domain religion
     - grammar: position Attr
  5. [C1] mayúscula por su forma, como la letra inicial de un nombre propio
     - example: En la portada, el título aparece en letras capitales.
     - collocations: letra capital
     - grammar: position Attr
     - opposites: minúsculo

### 43. vino

**Lexeme 1: vino**, NOUN
- grammar: gender Masc; countability Mass, mainly; note counted for a glass or a kind: un vino, vinos chilenos
- said: /ˈbi.no/ (es-ES), /ˈbi.no/ (es-MX)
  1. [A1] bebida alcohólica que se hace con el jugo de uvas fermentado
     - example: Para la cena de hoy compramos una botella de vino tinto.
     - collocations: vino tinto; vino blanco; vino rosado; copa de vino; botella de vino; vino de la casa; vino espumoso; catar un vino; tomar un vino

### 44. coger

**Lexeme 1: coger**, VERB
- grammar: conjugation 2; irregular False; note written with j before o and a: cojo, coja
- said: /ko.ˈxeɾ/ (es-ES), /ko.ˈxeɾ/ (es-MX)
  1. [A1] agarrar o sujetar algo o a alguien, o tomarlo para llevarlo consigo
     - example: Cruza despacio la avenida y coge al niño de la mano.
     - frames: coger algo; coger a alguien; coger a alguien de algo
     - collocations: coger de la mano; coger en brazos; coger del brazo; coger el teléfono
     - regions: es-ES mainly, es-029 mainly
     - grammar: valency Tr
     - opposites: soltar
  2. [A1] subir a un medio de transporte para ir de un lugar a otro
     - example: Todas las mañanas cojo el autobús de las ocho para ir a trabajar.
     - frames: coger algo
     - collocations: coger el autobús; coger el tren; coger el metro; coger un taxi; coger un avión
     - regions: es-ES mainly, es-029 mainly
     - grammar: valency Tr
  3. [A2] contraer una enfermedad o empezar a sufrir un malestar físico
     - example: Con tantos cambios de temperatura hemos cogido un fuerte catarro en casa.
     - frames: coger algo
     - collocations: coger un resfriado; coger un catarro; coger la gripe; coger frío
     - regions: es-ES mainly, es-029 mainly
     - grammar: valency Tr
  4. [B1] atrapar a quien escapa o sorprender a alguien cuando no lo espera
     - example: La tormenta nos cogió a mitad del camino sin ningún lugar donde refugiarnos.
     - frames: coger a alguien; coger algo
     - collocations: coger por sorpresa; coger desprevenido; coger con las manos en la masa
     - regions: es-ES mainly, es-029 mainly
     - grammar: valency Tr
  5. [B2] mantener relaciones sexuales con alguien o dos personas entre sí
     - example: Cerraron la puerta del dormitorio con llave para coger sin interrupciones.
     - frames: coger con alguien; coger a alguien
     - labels: attitude vulgar
     - regions: es-419 only
     - grammar: valency Both
