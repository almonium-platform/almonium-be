# Spanish: entries to check (5 of 6)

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

### 45. soler

**Lexeme 1: soler**, VERB
- grammar: conjugation 2; irregular True; valency Intr; note Defective verb used chiefly in the present and imperfect
- said: /so.ˈleɾ/ (es-ES), /so.ˈleɾ/ (es-MX)
- forms: suelo [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=1, Number=Sing]; sueles [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=2, Number=Sing]; suele [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=3, Number=Sing]; solemos [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=1, Number=Plur]; suelen [VerbForm=Fin, Mood=Ind, Tense=Pres, Person=3, Number=Plur]; suela [VerbForm=Fin, Mood=Sub, Tense=Pres, Person=1,3, Number=Sing]; solido [VerbForm=Part] (Used with haber in compound tenses); soliendo [VerbForm=Ger]
  1. [B1] hacer algo habitualmente o suceder con frecuencia
     - example: Suelo leer un rato antes de apagar la luz.
     - frames: soler + inf

### 46. gustar

**Lexeme 1: gustar**, VERB
- grammar: conjugation 1; irregular False
- said: /ɡus.ˈtaɾ/ (es-ES), /ɡus.ˈtaɾ/ (es-MX)
  1. [A1] resultar agradable, bueno o atractivo para alguien
     - example: A mis amigos les gusta mucho escuchar música en directo.
     - frames: gustar a alguien; gustar + inf; gustar que + subj
     - collocations: no gustar nada; no gustar un pelo; gustar con locura; gustar de verdad; gustar especialmente
     - grammar: valency Intr; note usually with an indirect object; what is liked is the grammatical subject
     - opposites: desagradar
  2. [B2] querer o desear algo, o tener la voluntad de hacerlo
     - example: ¿Gusta usted tomar asiento mientras preparamos su habitación?
     - frames: gustar + inf; gustar algo
     - labels: formality formal
     - grammar: valency Both; note mostly used in polite offers and courteous expressions
  3. [C1] sentir afición por algo o disfrutar al hacerlo
     - example: Mi abuelo siempre gustaba de pasear en silencio al amanecer.
     - frames: gustar de algo; gustar de + inf
     - labels: formality formal
     - grammar: valency Intr
  4. [C1] percibir y apreciar el sabor de una comida o bebida
     - example: Cerró los ojos para gustar despacio aquel vino tinto.
     - frames: gustar algo
     - labels: style literary
     - grammar: valency Tr

### 47. ordenador

**Lexeme 1: ordenador**, NOUN
- grammar: gender Masc; countability Count
- said: /oɾ.de.na.ˈdoɾ/ (es-ES), /oɾ.de.na.ˈdoɾ/ (es-MX)
  1. [A1] máquina electrónica que guarda y procesa información siguiendo programas
     - example: Necesito un ordenador nuevo porque el mío ya va muy lento.
     - collocations: ordenador portátil; ordenador de sobremesa; encender el ordenador; apagar el ordenador; trabajar con el ordenador; delante del ordenador
     - regions: es-ES mainly
- relations: derived_from ordenar (VERB)
**Lexeme 2: ordenador**, ADJ
- grammar: position Attr, mainly; comparable False; note feminine ordenadora; plural ordenadores, ordenadoras
- said: /oɾ.de.na.ˈdoɾ/ (es-ES), /oɾ.de.na.ˈdoɾ/ (es-MX)
  1. [C1] que pone en orden o da una organización a algo
     - example: La justicia es el principio ordenador de toda nuestra sociedad.
     - collocations: principio ordenador; criterio ordenador; eje ordenador
     - labels: style elevated
- relations: derived_from ordenar (VERB)

### 48. cura

**Lexeme 1: cura**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈku.ɾa/ (es-ES), /ˈku.ɾa/ (es-MX)
  1. [B1] sacerdote católico, especialmente el encargado de una parroquia
     - example: Hablamos con el cura antes de organizar el bautizo del niño.
     - collocations: cura párroco; hacerse cura
**Lexeme 2: cura**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈku.ɾa/ (es-ES), /ˈku.ɾa/ (es-MX)
  1. [B1] remedio o tratamiento que hace desaparecer una enfermedad o un problema
     - example: Los científicos buscan con urgencia una cura para esa enfermedad rara.
     - frames: cura para algo; cura contra algo
     - collocations: encontrar una cura; tener cura; sin cura; cura milagrosa; cura definitiva
  2. [B2] limpieza y aplicación de medicamentos sobre una herida para que sane
     - example: Cada mañana voy al centro de salud para que me hagan la cura.
     - collocations: hacer una cura; hacerse una cura
  3. [B2] tratamiento que se sigue durante un tiempo para recuperar la salud
     - example: El médico le recomendó una cura de reposo tras tanto estrés laboral.
     - collocations: cura de reposo; cura de sueño; cura de adelgazamiento; cura de desintoxicación

### 49. vos

**Lexeme 1: vos**, PRON
- grammar: invariable True
- said: /ˈbos/ (es-ES), /ˈbos/ (es-MX)
  1. [B1] palabra con la que se nombra a la persona a quien se habla, con confianza
     - example: ¿Y vos qué pensás hacer este fin de semana?
     - collocations: con vos
     - labels: politeness familiar
     - regions: es-419 only
     - grammar: note chiefly Argentina, Uruguay, Paraguay and Central America; own verb forms (vos tenés, vos sos); con vos, not contigo
  2. [C2] palabra de gran respeto con la que se nombraba a quien se hablaba
     - example: Vos, majestad, sabéis bien lo que el reino necesita.
     - labels: time archaic, politeness polite
     - grammar: note said to one person but with second-person plural verb forms (vos sois); object form os
- relations: confusable voz (NOUN): sounds the same wherever z is said as s, as in Latin America

### 50. vino

**Lexeme 1: vino**, NOUN
- grammar: gender Masc; countability Mass, mainly
- said: /ˈbi.no/ (es-ES), /ˈbi.no/ (es-MX)
  1. [A1] bebida alcohólica que se hace con el jugo fermentado de las uvas
     - example: Pedimos una botella de vino tinto para acompañar la cena.
     - collocations: vino tinto; vino blanco; vino rosado; copa de vino; botella de vino; vino de la casa; vino de mesa; vino espumoso; vino dulce; catar un vino

### 51. problema

**Lexeme 1: problema**, NOUN
- grammar: gender Masc; countability Count
- said: /pɾo.ˈble.ma/ (es-ES), /pɾo.ˈble.ma/ (es-MX)
  1. [A1] situación que presenta una dificultad o es motivo de preocupación
     - example: Tenemos un problema con la calefacción desde el lunes.
     - frames: problema con algo/alguien; problema para + inf; el problema es que + ind
     - collocations: dar problemas; meterse en problemas; tener un problema; causar problemas; resolver un problema; problema de salud; problemas económicos; problema grave
  2. [A2] ejercicio en el que se debe hallar una respuesta mediante cálculos o razonamientos
     - example: Resolvimos dos problemas de fracciones sin usar la calculadora.
     - collocations: resolver un problema; problema de matemáticas; problema de lógica; enunciado de un problema
  3. [B2] cuestión que se estudia para aclararla o encontrar una respuesta
     - example: El ensayo aborda el problema del origen del lenguaje.
     - frames: problema de algo
     - collocations: plantear un problema; abordar un problema; problema filosófico

### 52. tío

**Lexeme 1: tío**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈti.o/ (es-ES), /ˈti.o/ (es-MX)
  1. [A1] hermano de uno de los padres o marido de un hermano o hermana de estos
     - example: Mi tío materno y mi madre son gemelos.
     - frames: tío de alguien
     - collocations: tío materno; tío paterno; tío carnal; tío político
  2. [B1] hombre o muchacho del que se habla de manera informal
     - example: Un tío con una guitarra se puso a cantar en el tren.
     - collocations: un tío majo; un tío raro; un buen tío
     - labels: formality informal
     - regions: es-ES mainly
  3. [B1] forma de dirigirse con confianza a un amigo o compañero
     - example: Oye, tío, ¿te vienes al cine con nosotros?
     - labels: formality informal
     - regions: es-ES mainly

### 53. coger

**Lexeme 1: coger**, VERB
- grammar: conjugation 2; irregular True; note spelling change g to j before o and a
- said: /ko.ˈxeɾ/ (es-ES), /ko.ˈxeɾ/ (es-MX)
- forms: cojo [Mood=Ind, Number=Sing, Person=1, Tense=Pres, VerbForm=Fin]; coges [Mood=Ind, Number=Sing, Person=2, Tense=Pres, VerbForm=Fin]; coge [Mood=Ind, Number=Sing, Person=3, Tense=Pres, VerbForm=Fin]; cogemos [Mood=Ind, Number=Plur, Person=1, Tense=Pres, VerbForm=Fin]; cogen [Mood=Ind, Number=Plur, Person=3, Tense=Pres, VerbForm=Fin]; cogí [Mood=Ind, Number=Sing, Person=1, Tense=Past, VerbForm=Fin]; cogió [Mood=Ind, Number=Sing, Person=3, Tense=Past, VerbForm=Fin]; cogeré [Mood=Ind, Number=Sing, Person=1, Tense=Fut, VerbForm=Fin]; coja [Mood=Sub, Number=Sing, Person=1,3, Tense=Pres, VerbForm=Fin]; cogido [Tense=Past, VerbForm=Part]; cogiendo [VerbForm=Ger]
  1. [A1] tomar o sujetar algo o a alguien con la mano
     - example: Coge el paraguas antes de salir porque está lloviendo mucho.
     - collocations: coger de la mano; coger en brazos; coger el teléfono; coger al vuelo
     - regions: es-ES mainly
     - grammar: valency Tr
     - opposites: soltar
  2. [A1] subir a un medio de transporte o seguir un camino para desplazarse
     - example: Cada mañana cojo el autobús en la esquina de mi calle.
     - collocations: coger el autobús; coger el tren; coger un taxi; coger el metro; coger un avión
     - regions: es-ES mainly
     - grammar: valency Tr
  3. [A2] contraer una enfermedad o adquirir una costumbre, un hábito o un estado
     - example: Si sales sin abrigo con este frío vas a coger un resfriado.
     - collocations: coger un resfriado; coger frío; coger sueño; coger confianza; coger cariño; coger fuerzas
     - regions: es-ES mainly
     - grammar: valency Tr
  4. [B1] atrapar o alcanzar a una persona o a un animal, o sorprenderlo haciendo algo
     - example: La policía consiguió coger al ladrón cerca de la estación.
     - collocations: coger desprevenido; coger por sorpresa; coger con las manos en la masa
     - regions: es-ES mainly
     - grammar: valency Tr
  5. [B1] comprender o captar el sentido de lo que alguien dice o hace
     - example: No he cogido bien el chiste que acabas de contar.
     - collocations: coger el truco; coger la indirecta; coger un chiste
     - labels: formality informal
     - regions: es-ES mainly
     - grammar: valency Tr
  6. [B1] cortar o arrancar frutos, flores o plantas del campo cuando están maduros
     - example: En otoño vamos al pueblo a coger aceitunas con mis abuelos.
     - collocations: coger flores; coger fruta; coger setas
     - grammar: valency Tr
  7. [B1] sujetarse con firmeza a algo o a alguien para mantener el equilibrio
     - example: Cógete fuerte a la barandilla porque el suelo está muy resbaladizo.
     - frames: cogerse a algo; cogerse de algo/alguien
     - regions: es-ES mainly
     - grammar: valency Refl; reflexive True
  8. [B2] tener relaciones sexuales con otra persona
     - example: Apenas se conocieron en la fiesta y ya querían coger esa noche.
     - labels: formality informal, attitude vulgar
     - regions: es-419 mainly
     - grammar: valency Both

### 54. capital

**Lexeme 1: capital**, NOUN
- grammar: gender Fem; countability Count
- said: /ka.pi.ˈtal/ (es-ES), /ka.pi.ˈtal/ (es-MX)
  1. [A1] ciudad principal de un país o una región, donde suele estar su gobierno
     - example: Mis primos se mudaron a la capital del país para buscar trabajo.
     - frames: capital de algo
     - collocations: la capital del país; capital de provincia; capital federal
  2. [B2] ciudad o lugar que destaca como centro principal de una actividad
     - example: Esta pequeña ciudad costera se ha convertido en la capital del turismo cultural.
     - frames: capital de algo
     - collocations: capital cultural; capital financiera; capital mundial
     - labels: figurative True
**Lexeme 2: capital**, NOUN
- grammar: gender Masc; countability Both
- said: /ka.pi.ˈtal/ (es-ES), /ka.pi.ˈtal/ (es-MX)
  1. [B1] dinero o conjunto de bienes que posee una persona o empresa, especialmente para invertir
     - example: Necesitamos reunir más capital antes de abrir nuestra propia tienda en el centro.
     - collocations: invertir capital; reunir capital; acumular capital; fuga de capitales; capital social; capital privado; capital extranjero; mercado de capitales
  2. [C1] conjunto de recursos, conocimientos o influencia valiosos con los que cuenta alguien
     - example: Con ese escándalo perdió todo el capital político que había ganado en años.
     - collocations: capital humano; capital político; capital cultural
     - labels: figurative True
     - grammar: countability Mass
**Lexeme 3: capital**, ADJ
- grammar: note same form for masculine and feminine
- said: /ka.pi.ˈtal/ (es-ES), /ka.pi.ˈtal/ (es-MX)
  1. [B2] fundamental, esencial o de la mayor importancia posible
     - example: Cometiste un error capital al firmar ese contrato sin leer todas las cláusulas.
     - collocations: importancia capital; cuestión capital; error capital; papel capital; interés capital
  2. [B2] que implica la muerte como castigo legal para una persona condenada
     - example: Muchos países abolieron la pena capital durante la segunda mitad del siglo pasado.
     - collocations: pena capital; castigo capital
     - grammar: position Attr; comparable False

### 55. agua

**Lexeme 1: agua**, NOUN
- grammar: gender Fem; note The stressed initial a takes el directly before the singular noun, as in el agua fría.
- said: /ˈa.ɡwa/ (es-ES), /ˈa.ɡwa/ (es-MX)
  1. [A1] líquido que forma los ríos y los mares y que necesitamos para vivir
     - example: El agua del grifo sale fría incluso en verano.
     - collocations: agua del grifo; agua potable; agua corriente; agua dulce; agua salada; agua mineral; agua con gas; cortar el agua
     - grammar: countability Mass
  2. [B2] extensión de mar, río o lago situada en una zona determinada
     - example: El barco ya había salido de aguas territoriales cuando amaneció.
     - collocations: aguas territoriales; aguas internacionales; aguas costeras
     - grammar: number Plur
  3. [B1] lluvia que cae sobre un lugar
     - example: Después de tantos meses de sequía, por fin cayó algo de agua.
     - collocations: caer un agua torrencial; las aguas de abril
     - grammar: countability Mass
  4. [B1] preparado líquido que recibe su sabor o su aroma de otros ingredientes
     - example: Para acompañar la comida, preparamos agua de limón con unas hojas de menta.
     - frames: agua de algo
     - collocations: agua de limón; agua de rosas; agua de azahar
  5. [B2] líquido que rodea y protege al bebé durante el embarazo
     - example: Rompí aguas unas horas antes de que empezaran las contracciones.
     - collocations: romper aguas; bolsa de aguas
     - grammar: number Plur, mainly
  6. [C1] cada una de las superficies inclinadas de un tejado
     - example: El tejado a dos aguas deja caer la nieve a ambos lados.
     - collocations: tejado a dos aguas; cubierta a un agua
     - grammar: countability Count
