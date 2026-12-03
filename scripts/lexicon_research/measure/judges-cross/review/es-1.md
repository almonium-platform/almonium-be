# Spanish: entries to check (1 of 6)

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

### 1. tío

**Lexeme 1: tío**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈti.o/ (es-ES), /ˈti.o/ (es-MX)
  1. [A1] hermano de uno de los padres, o marido de alguno de sus hermanos
     - example: Este verano vamos a pasar una semana en casa de mi tío.
     - collocations: tío carnal; tío político; tío paterno; tío materno
     - grammar: note in the plural, los tíos often means uncle and aunt
  2. [B1] hombre adulto o joven al que alguien se refiere en una conversación
     - example: Ayer conocí a un tío muy simpático en el curso de fotografía.
     - collocations: tío duro; menudo tío; vaya tío
     - labels: formality informal
     - regions: es-ES mainly
  3. [B1] amigo o compañero con el que se tiene confianza en el trato
     - example: Oye, tío, ¿me ayudas a subir estas cajas al tercer piso?
     - labels: formality informal
     - regions: es-ES mainly
     - grammar: note usually used as a form of address

### 2. coger

**Lexeme 1: coger**, VERB
- grammar: conjugation 2; irregular False; note spelling change only: g becomes j before a and o (cojo, coja)
- said: /ko.ˈxeɾ/ (es-ES), /ko.ˈxeɾ/ (es-MX)
- forms: cojo [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin]; coja [Mood=Sub, Tense=Pres, Person=1,3, Number=Sing, VerbForm=Fin]
  1. [A2] tomar algo o a alguien con la mano y sujetarlo
     - example: Coge el paraguas, que parece que va a llover.
     - frames: coger algo; coger a alguien de algo; coger a alguien por algo
     - collocations: coger de la mano; coger en brazos; coger del brazo; coger el teléfono
     - regions: es-ES mainly, es-029 mainly, es-CO mainly
     - grammar: valency Tr
     - opposites: soltar
  2. [A2] subir a un medio de transporte para viajar en él
     - example: Cada mañana cojo el autobús para ir al trabajo.
     - collocations: coger el autobús; coger el tren; coger un taxi; coger un avión; coger el metro
     - regions: es-ES mainly, es-029 mainly, es-CO mainly
     - grammar: valency Tr
  3. [B1] empezar a tener una enfermedad, un sentimiento o un estado
     - example: Abrígate bien o cogerás un resfriado con este frío.
     - collocations: coger un resfriado; coger frío; coger cariño; coger miedo; coger manía; coger el sueño; coger fuerzas; coger velocidad; coger la costumbre; coger una borrachera
     - regions: es-ES mainly, es-029 mainly, es-CO mainly
     - grammar: valency Tr
  4. [B1] alcanzar y atrapar a una persona o un animal que escapa
     - example: La policía cogió al ladrón a dos calles del banco.
     - frames: coger a alguien
     - regions: es-ES mainly, es-029 mainly, es-CO mainly
     - grammar: valency Tr
  5. [B1] empezar a ir por un camino o en una dirección
     - example: Coja usted la segunda calle a la derecha y siga recto.
     - collocations: coger una calle; coger un camino; coger la autopista; coger un atajo
     - regions: es-ES mainly, es-029 mainly, es-CO mainly
     - grammar: valency Tr
  6. [B1] separar de la planta frutos, flores u otros productos del campo
     - example: En otoño vamos al bosque a coger setas y castañas.
     - collocations: coger flores; coger setas; coger fruta
     - regions: es-ES mainly, es-029 mainly, es-CO mainly
     - grammar: valency Tr
  7. [B2] encontrar a alguien en cierta situación, sin que lo espere
     - example: Mi madre me cogió comiendo chocolate antes de la cena.
     - frames: coger a alguien + ger
     - collocations: coger por sorpresa; coger desprevenido; coger con las manos en la masa; coger in fraganti
     - regions: es-ES mainly, es-029 mainly, es-CO mainly
     - grammar: valency Tr
  8. [B2] entender el sentido de algo que se dice o se explica
     - example: Lo explicó dos veces, pero no cogí la idea.
     - collocations: coger un chiste; coger la idea; coger el truco; coger la indirecta; cogerlo al vuelo
     - regions: es-ES mainly, es-029 mainly, es-CO mainly
     - grammar: valency Tr
  9. [C1] tener relaciones sexuales con una persona
     - example: En esa novela los personajes hablan de coger sin ningún pudor.
     - frames: coger con alguien; coger a alguien
     - labels: attitude vulgar
     - regions: es-419 only
     - grammar: valency Both

### 3. agua

**Lexeme 1: agua**, NOUN
- grammar: gender Fem; countability Mass, mainly; note takes el and un immediately before it in the singular: el agua fría
- said: /ˈa.ɡwa/ (es-ES), /ˈa.ɡwa/ (es-MX)
  1. [A1] líquido transparente, sin olor, color ni sabor, necesario para la vida
     - example: Siempre llevo una botella de agua fría cuando salgo a caminar.
     - collocations: agua dulce; agua corriente; agua potable; agua con gas; agua sin gas; agua mineral; agua salada; un vaso de agua
  2. [B1] masa líquida de un mar, un río o un lago, o zona marítima
     - example: Durante el invierno, muchas ballenas viajan hacia aguas más cálidas.
     - collocations: aguas internacionales; aguas territoriales; aguas profundas
     - grammar: number Plur
  3. [B1] lluvia que cae desde las nubes sobre la tierra
     - example: Con esas nubes tan oscuras, seguro que esta tarde cae mucha agua.
     - grammar: countability Mass

### 4. vos

**Lexeme 1: vos**, PRON
- said: /ˈbos/ (es-ES), /ˈbos/ (es-MX)
  1. [A2] forma de trato de confianza para una sola persona
     - example: Vos sabés dónde dejé las llaves de casa.
     - collocations: con vos
     - labels: politeness familiar
     - regions: es-419 only
     - grammar: note Verb forms vary by region. The object clitic is te and the possessives are tu and tuyo.
  2. [C1] forma de dirigirse con respeto a una sola persona
     - example: Señor, solo vos podéis poner fin a esta disputa.
     - labels: time dated, style elevated, politeness polite
     - grammar: note Takes second-person plural verb forms, with os as the object clitic and vuestro as the possessive.

### 5. cura

**Lexeme 1: cura**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈku.ɾa/ (es-ES), /ˈku.ɾa/ (es-MX)
  1. [B1] hombre que celebra la misa y otros actos religiosos en la Iglesia católica
     - example: El cura del pueblo casó a mis padres hace treinta años.
     - collocations: cura párroco; el cura del pueblo; señor cura; meterse a cura
**Lexeme 2: cura**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈku.ɾa/ (es-ES), /ˈku.ɾa/ (es-MX)
  1. [B1] remedio o tratamiento que hace desaparecer una enfermedad o un mal
     - example: Todavía no existe una cura para esta enfermedad tan grave.
     - frames: cura para algo; cura contra algo
     - collocations: no tener cura; encontrar una cura; buscar una cura; cura milagrosa
  2. [B2] limpieza y cuidado de una herida para que sane bien
     - example: La enfermera viene cada mañana a hacerme la cura.
     - collocations: hacer una cura; primera cura; cura de urgencia
  3. [B2] tratamiento especial que se sigue durante un tiempo para mejorar la salud
     - example: El médico le recomendó una cura de reposo en la montaña.
     - frames: cura de algo
     - collocations: cura de reposo; cura de sueño; cura de adelgazamiento; cura termal

### 6. soler

**Lexeme 1: soler**, VERB
- grammar: conjugation 2; irregular True; valency Intr; note defective verb, used mostly in the present and imperfect, followed by an infinitive
- said: /so.ˈleɾ/ (es-ES), /so.ˈleɾ/ (es-MX)
- forms: suelo [Mood=Ind, Number=Sing, Person=1, Tense=Pres, VerbForm=Fin]; sueles [Mood=Ind, Number=Sing, Person=2, Tense=Pres, VerbForm=Fin]; suele [Mood=Ind, Number=Sing, Person=3, Tense=Pres, VerbForm=Fin]; solemos [Mood=Ind, Number=Plur, Person=1, Tense=Pres, VerbForm=Fin]; suelen [Mood=Ind, Number=Plur, Person=3, Tense=Pres, VerbForm=Fin]; solí [Mood=Ind, Number=Sing, Person=1, Tense=Past, VerbForm=Fin] (rare); solió [Mood=Ind, Number=Sing, Person=3, Tense=Past, VerbForm=Fin] (rare); suela [Mood=Sub, Number=Sing, Person=1,3, Tense=Pres, VerbForm=Fin]; solido [Tense=Past, VerbForm=Part]; soliendo [VerbForm=Ger] (rare)
  1. [A2] tener la costumbre de hacer algo con frecuencia
     - example: Los domingos suelo levantarme tarde y preparar un desayuno tranquilo.
     - frames: soler + inf
  2. [B1] ocurrir o ser de cierta manera con frecuencia
     - example: En invierno suele hacer bastante frío por las noches aquí.
     - frames: soler + inf

### 7. ordenador

**Lexeme 1: ordenador**, NOUN
- grammar: gender Masc; countability Count
- said: /oɾ.de.na.ˈdoɾ/ (es-ES), /oɾ.de.na.ˈdoɾ/ (es-MX)
  1. [A1] máquina electrónica que guarda y procesa información siguiendo las instrucciones de un programa
     - example: Uso el ordenador para escribir y guardar mis fotos.
     - collocations: ordenador de sobremesa; ordenador portátil; encender el ordenador; apagar el ordenador; reiniciar el ordenador; escribir a ordenador
     - regions: es-ES mainly
  2. [C2] persona encargada de autorizar los gastos o pagos de una institución
     - example: El ordenador de pagos firmó la autorización para pagar las facturas.
     - collocations: ordenador de pagos; ordenador del gasto
     - labels: style official
     - grammar: note the feminine form is ordenadora
**Lexeme 2: ordenador**, ADJ
- grammar: comparable False
- said: /oɾ.de.na.ˈdoɾ/ (es-ES), /oɾ.de.na.ˈdoɾ/ (es-MX)
  1. [C1] que organiza los elementos de un conjunto según un criterio
     - example: El paso de las estaciones es el principio ordenador del relato.
     - collocations: principio ordenador; función ordenadora
- relations: derived_from ordenar (VERB)

### 8. capital

**Lexeme 1: capital**, NOUN
- grammar: gender Fem; countability Count
- said: /ka.pi.ˈtal/ (es-ES), /ka.pi.ˈtal/ (es-MX)
  1. [A2] ciudad donde están el gobierno de un país o de una región
     - example: Mis abuelos se mudaron a la capital cuando eran muy jóvenes.
     - frames: capital de algo
     - collocations: capital de provincia; capital del país; capital federal
  2. [B2] ciudad o lugar más importante en una actividad determinada
     - example: Durante una semana, esta ciudad se convierte en la capital mundial del cine.
     - frames: capital de algo
     - collocations: capital mundial; capital europea
     - labels: figurative True
**Lexeme 2: capital**, NOUN
- grammar: gender Masc; countability Mass, mainly
- said: /ka.pi.ˈtal/ (es-ES), /ka.pi.ˈtal/ (es-MX)
  1. [B2] dinero o bienes que se tienen o se invierten para obtener ganancias
     - example: Necesitamos más capital para abrir una segunda tienda el año próximo.
     - collocations: invertir capital; capital inicial; capital social; fuga de capitales; ampliación de capital; capital riesgo; capital privado
  2. [C1] conjunto de personas y empresas que poseen el dinero y los medios de producción
     - example: Aquel conflicto enfrentó durante años al capital y a los trabajadores.
     - labels: domain economics
     - grammar: number Sing
  3. [C1] conjunto de recursos o cualidades valiosas que tiene una persona o un grupo
     - example: La empresa considera que su mayor riqueza es el capital humano.
     - collocations: capital humano; capital político; capital cultural
     - labels: figurative True
     - grammar: countability Mass
**Lexeme 3: capital**, ADJ
- grammar: comparable False; note same form for masculine and feminine; plural capitales
- said: /ka.pi.ˈtal/ (es-ES), /ka.pi.ˈtal/ (es-MX)
  1. [C1] principal, de mucha importancia para algo
     - example: Este acuerdo tiene una importancia capital para el futuro de la región.
     - collocations: de capital importancia; pecado capital; papel capital
  2. [C1] que se castiga con la muerte o que la impone como castigo
     - example: En muchos países ya no existe la pena capital.
     - collocations: pena capital; delito capital
     - labels: domain law
     - grammar: position Attr

### 9. problema

**Lexeme 1: problema**, NOUN
- grammar: gender Masc; countability Count
- said: /pɾo.ˈble.ma/ (es-ES), /pɾo.ˈble.ma/ (es-MX)
  1. [A1] situación o asunto difícil que hay que resolver o superar
     - example: Tenemos un problema con la calefacción desde ayer por la noche.
     - frames: problema con algo/alguien; problema de algo; problema para + inf
     - collocations: sin problema; no hay problema; resolver un problema; solucionar un problema; plantear un problema; causar un problema; problema grave; meterse en problemas
  2. [A2] ejercicio o cuestión que se resuelve mediante cálculos o razonamiento
     - example: Resolví todos los problemas de matemáticas antes de cenar.
     - collocations: problema de matemáticas; resolver un problema; plantear un problema

### 10. vino

**Lexeme 1: vino**, NOUN
- grammar: gender Masc; countability Mass, mainly
- said: /ˈbi.no/ (es-ES), /ˈbi.no/ (es-MX)
  1. [A1] bebida alcohólica que se obtiene al fermentar el jugo de la uva
     - example: Para acompañar el pescado, pedimos una botella de vino blanco.
     - collocations: vino tinto; vino blanco; vino rosado; vino espumoso; vino de mesa; copa de vino; cata de vinos
  2. [B2] bebida alcohólica similar a la de uva, elaborada por fermentación de otros vegetales
     - example: Para esta receta necesito dos cucharadas de vino de arroz.
     - collocations: vino de arroz; vino de frutas
  3. [B2] color rojo oscuro con un ligero tono morado
     - example: Para las cortinas, el vino combina mejor con el gris.
     - regions: es-419 mainly
     - grammar: countability Mass
**Lexeme 2: vino**, ADJ
- grammar: invariable True; comparable False
- said: /ˈbi.no/ (es-ES), /ˈbi.no/ (es-MX)
  1. [B2] de color rojo oscuro con un ligero tono morado
     - example: Me probé una falda vino y una chaqueta gris.
     - regions: es-419 mainly
- relations: derived_from vino (NOUN)

### 11. gustar

**Lexeme 1: gustar**, VERB
- grammar: conjugation 1; irregular False; note the thing liked is the subject and the person is an indirect object: me gusta, te gustan
- said: /ɡus.ˈtaɾ/ (es-ES), /ɡus.ˈtaɾ/ (es-MX)
  1. [A1] causar placer o agrado a una persona
     - example: A mis hijos les gusta mucho jugar en la playa.
     - frames: gustar a alguien; gustar + inf; gustar que + subj
     - collocations: gustar mucho; gustar más; no gustar nada; gustar muchísimo
     - grammar: valency Intr
     - opposites: desagradar
  2. [A2] provocar en una persona atracción física o amorosa
     - example: Creo que le gustas a mi prima desde hace tiempo.
     - frames: gustar a alguien
     - grammar: valency Intr
  3. [C1] tener afición a algo o disfrutar haciéndolo
     - example: Mi abuelo gustaba de pasear por el campo cada tarde.
     - frames: gustar de algo; gustar de + inf
     - labels: style literary
     - grammar: valency Intr; note the person who enjoys is the subject
  4. [B2] querer o desear algo, dicho para ofrecer o invitar con cortesía
     - example: Si usted gusta, puede esperar aquí sentado un momento.
     - collocations: si gusta; como guste
     - labels: formality formal
     - grammar: valency Both; note mostly in offers and in si gusta, como guste
