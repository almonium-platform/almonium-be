# Spanish: entries to check (6 of 6)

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

### 56. soler

**Lexeme 1: soler**, VERB
- grammar: conjugation 2; irregular True; valency Intr; note defective: used mainly in the present and imperfect; lacks future, conditional and imperative
- said: /so.ˈleɾ/ (es-ES), /so.ˈleɾ/ (es-MX)
- forms: suelo [Mood=Ind, Number=Sing, Person=1, Tense=Pres, VerbForm=Fin]; sueles [Mood=Ind, Number=Sing, Person=2, Tense=Pres, VerbForm=Fin]; suele [Mood=Ind, Number=Sing, Person=3, Tense=Pres, VerbForm=Fin]; solemos [Mood=Ind, Number=Plur, Person=1, Tense=Pres, VerbForm=Fin]; suelen [Mood=Ind, Number=Plur, Person=3, Tense=Pres, VerbForm=Fin]; suela [Mood=Sub, Number=Sing, Person=1, Tense=Pres, VerbForm=Fin]; solido [Tense=Past, VerbForm=Part] (only in compound tenses, rare)
  1. [A2] tener la costumbre de hacer algo con frecuencia o regularidad
     - example: Suelo tomar una taza de té caliente después de comer.
     - frames: soler + inf
  2. [B1] ocurrir algo de manera frecuente o en la mayoría de los casos
     - example: Antes solía llover mucho más durante los meses de otoño.
     - frames: soler + inf
     - collocations: soler pasar; soler ocurrir
     - grammar: note used with event or thing subjects, or impersonal verbs

### 57. agua

**Lexeme 1: agua**, NOUN
- grammar: gender Fem; note The singular definite article is el directly before the noun. Adjectives agree in the feminine.
- said: /ˈa.ɡwa/ (es-ES), /ˈa.ɡwa/ (es-MX)
  1. [A1] líquido normalmente transparente, necesario para la vida y abundante en la naturaleza
     - example: Llena la botella con agua antes de salir de casa.
     - collocations: agua del grifo; agua corriente; agua potable; agua mineral; agua con gas; agua dulce; agua salada; aguas residuales
     - grammar: countability Mass, mainly
  2. [B2] extensiones de mar, río o lago consideradas como zonas geográficas
     - example: El barco pesquero entró en aguas internacionales al amanecer.
     - collocations: aguas internacionales; aguas territoriales; aguas costeras; aguas abiertas
     - grammar: number Plur
  3. [B1] líquido preparado con ingredientes añadidos para darle sabor, aroma u otras propiedades
     - example: Nos sirvieron agua de jamaica con la comida.
     - frames: agua de algo
     - collocations: agua de colonia; agua de rosas; agua de azahar; agua de jamaica; agua de horchata
  4. [B1] lluvia que cae de las nubes en forma de gotas
     - example: El agua de anoche dejó los caminos llenos de barro.
     - collocations: caer agua
     - grammar: countability Mass
  5. [C1] superficie inclinada de un tejado por la que escurre la lluvia
     - example: La cabaña tiene un tejado a dos aguas.
     - collocations: tejado a dos aguas; cubierta a un agua; tejado a cuatro aguas
     - grammar: countability Count
  6. [C2] ondas o cambios de brillo visibles en la superficie de algunos materiales
     - example: La luz de la ventana resaltaba las aguas de la seda.
     - collocations: las aguas de la seda; las aguas del mármol
     - grammar: number Plur, mainly

### 58. tío

**Lexeme 1: tío**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈti.o/ (es-ES), /ˈti.o/ (es-MX)
  1. [A1] hermano de uno de los padres o marido de una hermana o hermano suyo
     - example: El tío de mi vecina nos enseñó a pescar.
     - frames: tío de alguien
     - collocations: tío materno; tío paterno; tío político; tío carnal
  2. [B1] hombre o chico del que se habla
     - example: Un tío que no conocía me preguntó por la estación.
     - collocations: un buen tío; un tío majo; un tío raro
     - labels: formality informal
     - regions: es-ES mainly
  3. [B1] forma de dirigirse a alguien en un tono de confianza
     - example: Escucha, tío, que esto te va a interesar.
     - labels: formality informal, politeness familiar
     - regions: es-ES mainly
  4. [B2] hombre cercano a la familia al que se trata como pariente
     - example: Desde pequeña llamo tío al mejor amigo de mi madre.
     - labels: attitude endearing

### 59. problema

**Lexeme 1: problema**, NOUN
- grammar: gender Masc; countability Count; note masculine despite ending in -a: el problema
- said: /pɾo.ˈble.ma/ (es-ES), /pɾo.ˈble.ma/ (es-MX)
  1. [A1] situación difícil o inconveniente que causa preocupación o necesita una solución
     - example: Tenemos un problema grave con la calefacción desde la semana pasada.
     - frames: problema con algo/alguien; problema de algo; problema para + inf
     - collocations: sin problema; no hay problema; meterse en problemas; plantear un problema; resolver un problema; solucionar un problema; causar problemas; problema grave
  2. [A2] ejercicio en el que se calcula o deduce una respuesta a partir de datos
     - example: Todavía no he podido resolver el último problema de matemáticas.
     - frames: problema de algo
     - collocations: resolver un problema; problema de matemáticas

### 60. vos

**Lexeme 1: vos**, PRON
- grammar: note Used as a subject, in direct address and after prepositions
- said: /ˈbos/ (es-ES), /ˈbos/ (es-MX)
  1. [A1] la persona a quien se habla con confianza
     - example: Si vos querés, te acompaño hasta la estación.
     - collocations: con vos; a vos; para vos
     - labels: politeness familiar
     - regions: es-419 mainly
     - grammar: note Often takes distinctive verb forms such as sos, tenés and querés
  2. [C1] la persona a quien se habla con respeto y solemnidad
     - example: Solo vos, señor, podéis concederme el perdón que os pido.
     - labels: politeness polite, style elevated
     - grammar: note Takes a second-person plural verb when addressing one person

### 61. coger

**Lexeme 1: coger**, VERB
- grammar: conjugation 2; irregular False; note g becomes j before a and o: cojo, coja; in much of Latin America tomar or agarrar is preferred
- said: /ko.ˈxeɾ/ (es-ES), /ko.ˈxeɾ/ (es-MX)
- forms: cojo [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin]; coja [Mood=Sub, Tense=Pres, Person=1,3, Number=Sing, VerbForm=Fin]
  1. [A2] tomar o sujetar algo o a alguien con la mano
     - example: Coge la bolsa, que yo llevo las llaves y el paraguas.
     - frames: coger algo; coger a alguien de algo
     - collocations: coger de la mano; coger en brazos; coger el teléfono; coger fruta
     - regions: es-ES mainly
     - grammar: valency Tr
  2. [A2] subir a un medio de transporte para viajar en él
     - example: Mañana cogemos el tren de las ocho para llegar a tiempo.
     - frames: coger algo
     - collocations: coger el autobús; coger un taxi; coger el metro; coger un avión; coger el tren
     - regions: es-ES mainly
     - grammar: valency Tr
  3. [B1] alcanzar o atrapar a una persona o un animal que huye
     - example: Los perros no consiguieron coger al zorro en el bosque.
     - frames: coger a alguien
     - grammar: valency Tr
  4. [B1] empezar a tener una enfermedad, un sentimiento o una costumbre
     - example: Si sales sin abrigo, vas a coger un resfriado.
     - frames: coger algo
     - collocations: coger frío; coger un resfriado; coger cariño; coger miedo; coger la costumbre; coger el gusto
     - grammar: valency Tr
  5. [B2] encontrar a alguien en un momento o una situación inesperados
     - example: La tormenta nos cogió en mitad del camino de vuelta.
     - frames: coger a alguien
     - collocations: coger desprevenido; coger por sorpresa; coger con las manos en la masa
     - grammar: valency Tr
  6. [B2] entender el sentido de lo que alguien dice o hace
     - example: Perdona, no he cogido bien lo que acabas de decir.
     - frames: coger algo
     - collocations: coger el chiste; coger la idea
     - labels: formality informal
     - regions: es-ES mainly
     - grammar: valency Tr
  7. [C1] tener relaciones sexuales con una persona
     - example: En esa película los personajes solo piensan en coger.
     - labels: attitude vulgar
     - regions: es-MX mainly, es-AR mainly, es-VE mainly, es-013 mainly
     - grammar: valency Both

### 62. cura

**Lexeme 1: cura**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈku.ɾa/ (es-ES), /ˈku.ɾa/ (es-MX)
  1. [B1] sacerdote de la Iglesia católica, sobre todo el que atiende una parroquia
     - example: El cura del pueblo celebra la misa todos los domingos.
     - collocations: cura párroco; el cura del pueblo; hacerse cura
**Lexeme 2: cura**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈku.ɾa/ (es-ES), /ˈku.ɾa/ (es-MX)
  1. [B1] remedio o tratamiento que hace desaparecer una enfermedad o un problema
     - example: Los científicos siguen buscando una cura para esta enfermedad.
     - frames: cura para algo; cura contra algo
     - collocations: no tener cura; tener cura; encontrar una cura; buscar una cura; cura de sueño; cura de reposo
  2. [B2] limpieza y tratamiento de una herida para que sane
     - example: La enfermera me hace la cura de la pierna cada mañana.
     - collocations: hacer una cura; hacer las curas

### 63. gustar

**Lexeme 1: gustar**, VERB
- grammar: conjugation 1; irregular False
- said: /ɡus.ˈtaɾ/ (es-ES), /ɡus.ˈtaɾ/ (es-MX)
  1. [A1] resultar agradable o producir placer o satisfacción a una persona
     - example: Me gusta mucho escuchar música tranquila mientras preparo la cena.
     - frames: gustar a alguien; gustar + inf; gustar que + subj
     - grammar: valency Intr; note usually with an indirect object pronoun; the thing liked is the subject
     - opposites: desagradar
  2. [A2] despertar atracción física o sentimental en una persona
     - example: Creo que le gustas mucho a tu compañero de clase.
     - frames: gustar a alguien
     - grammar: valency Intr; note with an indirect object pronoun; the person admired is the subject
  3. [B2] querer o aceptar con agrado algo que se ofrece
     - example: ¿Gusta pasar a la sala mientras preparo un poco de té?
     - frames: gustar algo; gustar + inf
     - labels: formality formal, politeness polite
     - grammar: valency Tr; note the person who wants or accepts is the subject
  4. [C1] sentir afición o preferencia por una actividad o una cosa
     - example: Mi abuelo siempre gustó de caminar solo por el bosque.
     - frames: gustar de algo; gustar de + inf
     - labels: formality formal
     - grammar: valency Intr; note the person who likes something is the subject

### 64. vino

**Lexeme 1: vino**, NOUN
- grammar: gender Masc
- said: /ˈbi.no/ (es-ES), /ˈbi.no/ (es-MX)
  1. [A1] bebida alcohólica que se obtiene al fermentar el jugo de las uvas
     - example: Pedimos una copa de vino tinto para acompañar la cena.
     - collocations: vino tinto; vino blanco; vino rosado; vino espumoso; vino de la casa; una copa de vino; una botella de vino; cata de vinos
     - grammar: countability Mass, mainly
  2. [B2] bebida alcohólica obtenida al fermentar otros frutos o productos vegetales
     - example: En esta isla preparan vino de palma para las fiestas.
     - collocations: vino de palma; vino de arroz
     - grammar: countability Mass
  3. [B1] color rojo oscuro que puede tener un tono morado
     - example: Para el sofá prefiero el color vino al gris.
     - collocations: color vino
- relations: confusable venir (VERB): vino is also the third-person singular preterite of venir
**Lexeme 2: vino**, ADJ
- grammar: invariable True
- said: /ˈbi.no/ (es-ES), /ˈbi.no/ (es-MX)
  1. [B1] de un rojo oscuro que puede tirar a morado
     - example: Combinó una falda vino con una blusa blanca.
- relations: derived_from vino (NOUN)

### 65. ordenador

**Lexeme 1: ordenador**, NOUN
- grammar: gender Masc; countability Count
- said: /oɾ.de.na.ˈdoɾ/ (es-ES), /oɾ.de.na.ˈdoɾ/ (es-MX)
  1. [A1] máquina electrónica que guarda y trata información por medio de programas
     - example: Paso muchas horas delante del ordenador por mi trabajo.
     - collocations: ordenador portátil; ordenador de sobremesa; ordenador personal; encender el ordenador; apagar el ordenador; juego de ordenador; pantalla del ordenador; diseño por ordenador
     - regions: es-ES only
**Lexeme 2: ordenador**, ADJ
- grammar: comparable False; position Attr; note feminine ordenadora; plural ordenadores, ordenadoras
- said: /oɾ.de.na.ˈdoɾ/ (es-ES), /oɾ.de.na.ˈdoɾ/ (es-MX)
  1. [C1] que da a las cosas una organización o un lugar adecuado
     - example: Falta un criterio ordenador que dé sentido a todos estos datos.
     - collocations: principio ordenador; criterio ordenador
     - labels: formality formal
- relations: derived_from ordenar (VERB)

### 66. capital

**Lexeme 1: capital**, NOUN
- grammar: gender Fem; countability Count
- said: /ka.pi.ˈtal/ (es-ES), /ka.pi.ˈtal/ (es-MX)
  1. [A1] ciudad donde está la sede del gobierno de un país o una región
     - example: El tren rápido llega a la capital en menos de dos horas.
     - collocations: capital del país; capital de provincia; capital federal
  2. [B1] ciudad que destaca como centro más importante de una actividad o un ámbito
     - example: Consideran esta ciudad la capital mundial del cine y la música.
     - collocations: capital cultural; capital financiera; capital mundial
     - labels: figurative True
**Lexeme 2: capital**, NOUN
- grammar: gender Masc; countability Both
- said: /ka.pi.ˈtal/ (es-ES), /ka.pi.ˈtal/ (es-MX)
  1. [B1] dinero y bienes que posee una persona o una empresa para invertir o producir
     - example: Necesitamos reunir suficiente capital inicial para abrir el negocio este año.
     - collocations: capital social; capital inicial; capital extranjero; capital privado; invertir capital; aportar capital; fuga de capitales
  2. [B2] cantidad muy grande de dinero que cuesta algo o que alguien posee
     - example: La reparación del tejado nos va a costar un capital.
     - collocations: costar un capital; valer un capital
     - labels: formality informal
     - grammar: countability Count; number Sing
  3. [B2] conjunto de conocimientos, habilidades o recursos valiosos que posee una persona o un grupo
     - example: Debes valorar el capital humano por encima de cualquier máquina.
     - collocations: capital humano; capital político; capital cultural
     - labels: figurative True
     - grammar: countability Mass
**Lexeme 3: capital**, ADJ
- grammar: note same form for masculine and feminine; plural capitales
- said: /ka.pi.ˈtal/ (es-ES), /ka.pi.ˈtal/ (es-MX)
  1. [B2] fundamental, muy importante o decisivo para algo
     - example: Tomaste una decisión de importancia capital para el futuro del proyecto.
     - collocations: importancia capital; cuestión capital; error capital; pecado capital
  2. [C1] que implica la muerte como castigo legal por un delito grave
     - example: Varios países abolieron la pena capital durante el siglo pasado.
     - collocations: pena capital; castigo capital; delito capital
     - grammar: position Attr
