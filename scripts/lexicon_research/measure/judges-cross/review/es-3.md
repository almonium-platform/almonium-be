# Spanish: entries to check (3 of 6)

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

### 23. soler

**Lexeme 1: soler**, VERB
- grammar: conjugation 2; irregular True; valency Intr; note defective: used mostly in the present and imperfect, no future or imperative; followed by an infinitive
- said: /so.ˈleɾ/ (es-ES), /so.ˈleɾ/ (es-MX)
- forms: suelo [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin]; sueles [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin]; suele [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin]; solemos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin]; suelen [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin]; solí [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin] (rarely used; the imperfect solía is the usual past); solió [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin] (rarely used; the imperfect solía is the usual past); suela [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin]; solido [VerbForm=Part, Tense=Past]; soliendo [VerbForm=Ger] (rarely used)
  1. [B1] tener la costumbre de hacer algo
     - example: Los domingos solemos comer en casa de mis abuelos.
     - frames: soler + inf
  2. [B1] ocurrir o ser de cierta manera con frecuencia
     - example: En esta zona suele llover mucho durante el otoño.
     - frames: soler + inf
     - collocations: como suele ocurrir; como suele pasar; como suele decirse

### 24. cura

**Lexeme 1: cura**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈku.ɾa/ (es-ES), /ˈku.ɾa/ (es-MX)
  1. [B1] sacerdote de la Iglesia católica, especialmente el encargado de una parroquia
     - example: El cura del pueblo celebró la misa al aire libre.
     - collocations: el señor cura; cura párroco; meterse a cura; cura del pueblo
**Lexeme 2: cura**, NOUN
- grammar: gender Fem; countability Both
- said: /ˈku.ɾa/ (es-ES), /ˈku.ɾa/ (es-MX)
  1. [B1] medio o tratamiento para superar una enfermedad o aliviar un mal
     - example: Todavía no hemos encontrado una cura para esa enfermedad.
     - frames: cura para algo
     - collocations: encontrar una cura; no tener cura; buscar una cura; cura definitiva; cura milagrosa; cura de reposo
  2. [B2] cuidado que se da a una herida para que sane bien
     - example: En casa le hacemos la cura de la herida cada mañana.
     - frames: cura de algo
     - collocations: hacer una cura; material de cura
     - grammar: countability Count
  3. [B2] recuperación de la salud después de una enfermedad o lesión
     - example: Su cura sorprendió a los médicos que habían seguido el caso.
     - collocations: cura completa; cura espontánea

### 25. tío

**Lexeme 1: tío**, NOUN
- grammar: gender Masc; countability Count; note feminine tía; plural tíos can mean uncle and aunt together
- said: /ˈti.o/ (es-ES), /ˈti.o/ (es-MX)
  1. [A1] hermano del padre o de la madre, o marido de la hermana de estos
     - example: Este verano vamos a visitar a mi tío en el pueblo.
     - collocations: tío abuelo; tío segundo; tío político; tío carnal
  2. [B1] hombre o persona cualquiera, sobre todo uno cuyo nombre no se sabe
     - example: En la puerta hay un tío que pregunta por tu hermano.
     - collocations: tío bueno; menudo tío; un tío majo
     - labels: formality informal
     - regions: es-ES mainly
  3. [B1] se usa para dirigirse con confianza a un amigo o para expresar sorpresa
     - example: Oye, tío, déjame tu cargador un momento, que no tengo batería.
     - labels: formality informal
     - regions: es-ES mainly
     - grammar: note used as a form of address, often without an article

### 26. problema

**Lexeme 1: problema**, NOUN
- grammar: gender Masc; countability Count; note masculine although it ends in -a: el problema, un problema serio
- said: /pɾo.ˈble.ma/ (es-ES), /pɾo.ˈble.ma/ (es-MX)
  1. [A1] situación o hecho difícil que hay que resolver o que causa preocupación
     - example: Tenemos un problema con el coche y no podemos salir hoy.
     - frames: problema con algo/alguien; problema para + inf; el problema es que + ind
     - collocations: tener un problema; resolver un problema; solucionar un problema; plantear un problema; dar problemas; causar problemas; meterse en problemas; problema grave; sin problema; no hay problema
  2. [A2] pregunta que se responde calculando o razonando a partir de unos datos
     - example: No pude resolver el último problema del examen de matemáticas.
     - collocations: resolver un problema; problema de matemáticas; plantear un problema

### 27. vos

**Lexeme 1: vos**, PRON
- grammar: invariable True
- said: /ˈbos/ (es-ES), /ˈbos/ (es-MX)
  1. [B1] forma usada para dirigirse con confianza a la persona con quien se habla
     - example: ¿Vos venís a la cena de esta noche con nosotros?
     - labels: politeness familiar
     - regions: es-419 only
     - grammar: note used as subject and after prepositions; takes voseo verb forms
  2. [C1] forma de respeto usada para dirigirse a una persona de alto rango o autoridad
     - example: Como vos mandéis, cumpliré esa orden sin perder un momento.
     - labels: formality formal, time archaic, politeness polite
     - grammar: note takes second-person plural verb forms
- relations: confusable voz (NOUN): pronounced the same in Latin American Spanish

### 28. ordenador

**Lexeme 1: ordenador**, NOUN
- grammar: gender Masc; countability Count
- said: /oɾ.de.na.ˈdoɾ/ (es-ES), /oɾ.de.na.ˈdoɾ/ (es-MX)
  1. [A1] máquina electrónica que almacena y procesa información mediante programas para realizar distintas tareas
     - example: Apaga el ordenador antes de salir de la oficina, por favor.
     - collocations: por ordenador; ordenador portátil; ordenador de sobremesa; ordenador personal; encender el ordenador; apagar el ordenador; reiniciar el ordenador
     - regions: es-ES mainly
- relations: derived_from ordenar (VERB)
**Lexeme 2: ordenador**, ADJ
- grammar: note feminine ordenadora; plural ordenadores, ordenadoras
- said: /oɾ.de.na.ˈdoɾ/ (es-ES), /oɾ.de.na.ˈdoɾ/ (es-MX)
  1. [C1] que sirve para organizar distintos elementos y darles una estructura lógica
     - example: Necesitamos un criterio ordenador para clasificar todos los documentos del archivo.
     - collocations: principio ordenador; criterio ordenador; eje ordenador
     - labels: formality formal
- relations: derived_from ordenar (VERB)

### 29. coger

**Lexeme 1: coger**, VERB
- grammar: conjugation 2; irregular False; note g changes to j before a and o to keep the same sound
- said: /ko.ˈxeɾ/ (es-ES), /ko.ˈxeɾ/ (es-MX)
  1. [A1] tomar o sujetar algo o a alguien con la mano o con un instrumento
     - example: Coge el vaso por la base para no quemarte.
     - frames: coger algo/alguien; coger algo/alguien por algo
     - collocations: coger al bebé en brazos; coger a un niño de la mano; coger el lápiz; coger el teléfono
     - grammar: valency Tr, mainly
     - opposites: soltar
  2. [A1] subir a un medio de transporte para ir a algún lugar
     - example: Si no coges el tren de las ocho, llegarás tarde.
     - collocations: coger el autobús; coger el tren; coger un taxi; coger un vuelo; coger el metro
     - grammar: valency Tr, mainly
  3. [A2] atrapar a una persona o a un animal que puede escapar
     - example: La policía cogió al ladrón cuando intentaba salir del edificio.
     - frames: coger algo/alguien
     - collocations: coger al ladrón; coger un pez; coger al fugitivo
     - grammar: valency Tr, mainly
  4. [B1] sorprender o encontrar a alguien en cierto lugar o situación
     - example: Me cogieron copiando en el examen de la semana pasada.
     - frames: coger a alguien + gerundio; coger a alguien en + lugar
     - collocations: coger por sorpresa; coger con las manos en la masa; coger desprevenido
     - grammar: valency Tr, mainly
  5. [A2] tomar un camino o una dirección para seguir avanzando
     - example: Para evitar el tráfico, cogimos un atajo por el bosque.
     - collocations: coger un atajo; coger la primera salida; coger un desvío; coger la carretera
     - grammar: valency Tr, mainly
  6. [A2] empezar a padecer una enfermedad o un malestar físico
     - example: El año pasado cogí la gripe justo antes de las vacaciones.
     - collocations: coger un resfriado; coger la gripe; coger una infección; coger un catarro
     - grammar: valency Tr, mainly
  7. [B1] elegir o conseguir algo para poder usarlo o disponer de ello
     - example: Cogimos sitio junto a la ventana antes de que llegara el resto.
     - collocations: coger sitio; coger cita; coger entradas; coger vacaciones; coger un día libre
     - grammar: valency Tr, mainly
  8. [B1] adquirir o desarrollar una cualidad, una capacidad o un estado
     - example: Cuando la bici cogió velocidad, dejé de mover los pedales.
     - collocations: cogerle cariño; coger confianza; coger ritmo; coger velocidad; coger impulso; coger forma; coger color
     - grammar: valency Tr, mainly
  9. [A2] sacar del lugar donde crecen los productos de la tierra
     - example: En otoño salimos temprano a coger setas por el monte.
     - collocations: coger setas; coger fruta; coger flores; coger aceitunas
     - grammar: valency Tr, mainly
  10. [B1] entender el sentido de algo que se dice o se muestra
     - example: No cogí la indirecta hasta que me lo explicaste.
     - collocations: coger una indirecta; coger la idea; coger el chiste
     - labels: formality informal
     - grammar: valency Tr, mainly
  11. [B1] captar una señal que permite recibir información o comunicarse
     - example: En este sótano mi móvil apenas coge señal.
     - collocations: coger señal; coger cobertura; coger una emisora
     - grammar: valency Tr, mainly
  12. [B1] sujetarse a algo o a alguien para mantener el equilibrio o evitar separarse
     - example: Me cogí a la barandilla cuando el barco empezó a moverse.
     - frames: cogerse a algo/alguien; cogerse de algo/alguien
     - collocations: cogerse de la mano; cogerse a la barandilla
     - grammar: valency Refl; note The pronoun marks that the subject holds on to someone or something.
  13. [B2] mantener relaciones sexuales con una o más personas
     - example: Le preguntó si quería coger con él esa noche.
     - frames: coger con alguien; coger a alguien
     - labels: attitude vulgar
     - regions: es-419 mainly
     - grammar: valency Both

### 30. vino

**Lexeme 1: vino**, NOUN
- grammar: gender Masc; countability Both
- said: /ˈbi.no/ (es-ES), /ˈbi.no/ (es-MX)
  1. [A1] bebida alcohólica elaborada con el jugo fermentado de las uvas
     - example: Esta noche cenaremos pescado acompañado de una copa de vino blanco.
     - collocations: vino tinto; vino blanco; vino rosado; vino espumoso; vino dulce; vino seco; copa de vino; botella de vino
  2. [B2] bebida alcohólica que se prepara fermentando frutas o plantas distintas de la uva
     - example: Para preparar esta salsa tradicional añadimos un poco de vino de arroz.
     - collocations: vino de arroz; vino de palma
- relations: confusable venir (VERB): same spelling and pronunciation as the third-person singular preterite of venir

### 31. agua

**Lexeme 1: agua**, NOUN
- grammar: gender Fem; note feminine, but takes el and un in the singular: el agua fría, las aguas
- said: /ˈa.ɡwa/ (es-ES), /ˈa.ɡwa/ (es-MX)
  1. [A1] líquido transparente, sin color, olor ni sabor, que forma ríos, mares y lluvia
     - example: Bebe más agua cuando hace tanto calor en verano.
     - collocations: agua potable; agua mineral; agua del grifo; agua con gas; agua dulce; agua salada; un vaso de agua; agua caliente; agua fresca
     - grammar: countability Mass
  2. [B2] parte de un mar, río o lago, o zona del mar que controla un país
     - example: El barco pesquero entró en aguas de otro país sin permiso.
     - collocations: aguas territoriales; aguas internacionales; aguas profundas; aguas tranquilas
     - grammar: number Plur; countability Count

### 32. gustar

**Lexeme 1: gustar**, VERB
- grammar: conjugation 1; irregular False
- said: /ɡus.ˈtaɾ/ (es-ES), /ɡus.ˈtaɾ/ (es-MX)
  1. [A1] resultar agradable a alguien o darle placer
     - example: A mi hermana le gustan las películas de aventuras.
     - frames: gustarle algo a alguien; gustarle a alguien + inf; gustarle a alguien que + subj; gustar de algo; gustar de + inf
     - collocations: gustar mucho; gustar cada vez más; no gustar nada
     - grammar: valency Intr, mainly; note The thing liked is the subject except in the more formal gustar de construction.
     - opposites: desagradar
  2. [A2] despertar en otra persona una atracción física o amorosa
     - example: Me gustas desde hace meses y quiero salir contigo.
     - frames: gustarle a alguien
     - grammar: valency Intr, mainly; note In the reciprocal form se gustan, the two people are attracted to each other.
  3. [B1] querer algo o tener ganas de hacer algo
     - example: Si gustas, puedo acompañarte hasta la estación.
     - frames: gustar + inf; gustar algo
     - collocations: si gustas; cuando gustes; como guste
     - grammar: valency Intr, mainly; note Common in courteous offers and invitations, especially in Latin America.
  4. [C1] probar una comida o bebida para apreciar su sabor
     - example: El viajero gustó el vino antes de comprar una botella.
     - frames: gustar algo
     - labels: style literary
     - grammar: valency Tr

### 33. capital

**Lexeme 1: capital**, NOUN
- grammar: gender Fem; countability Count
- said: /ka.pi.ˈtal/ (es-ES), /ka.pi.ˈtal/ (es-MX)
  1. [A1] ciudad que sirve de sede al gobierno de un país o territorio
     - example: El tren une la capital con varias ciudades de la costa.
     - frames: capital de algo
     - collocations: capital de provincia; capital federal; capital del país; capital regional
  2. [B2] ciudad que destaca entre las demás por una actividad determinada
     - example: Gracias a sus talleres, la ciudad es la capital del calzado.
     - frames: capital de algo
     - collocations: capital de la moda; capital cultural
     - labels: figurative True
  3. [C1] letra mayúscula que suele destacar al comienzo de un texto
     - example: Cada capítulo empieza con una capital dibujada a mano.
     - collocations: capital ornamentada
**Lexeme 2: capital**, NOUN
- grammar: gender Masc
- said: /ka.pi.ˈtal/ (es-ES), /ka.pi.ˈtal/ (es-MX)
  1. [B1] dinero y bienes que alguien posee o destina a una actividad económica
     - example: Reunimos el capital necesario para abrir nuestro primer taller.
     - collocations: aportar capital; invertir capital; ampliación de capital; fuga de capitales; capital inicial; capital social; capital extranjero
     - grammar: countability Both
  2. [B2] cantidad de dinero prestada o invertida, sin contar los intereses
     - example: Esta cuota cubre los intereses y parte del capital del préstamo.
     - collocations: amortizar el capital; devolver el capital; capital pendiente
     - labels: domain finance
  3. [C1] conjunto de recursos sin valor monetario directo que permiten alcanzar un objetivo
     - example: La alcaldesa perdió gran parte de su capital político tras la huelga.
     - collocations: capital humano; capital político; capital cultural
     - labels: figurative True
**Lexeme 3: capital**, ADJ
- grammar: note same form for masculine and feminine
- said: /ka.pi.ˈtal/ (es-ES), /ka.pi.ˈtal/ (es-MX)
  1. [B2] de tanta importancia que resulta decisivo para algo
     - example: El acceso al agua es una cuestión capital para el pueblo.
     - frames: capital para algo/alguien
     - collocations: de importancia capital; cuestión capital; punto capital; pecado capital
     - opposites: secundario
  2. [B2] que implica la muerte como castigo por un delito
     - example: El parlamento votó a favor de abolir la pena capital.
     - collocations: pena capital; delito capital
     - grammar: comparable False; position Attr
  3. [C1] de forma mayúscula, a menudo destacada al comienzo de un texto
     - example: La primera página lleva una letra capital adornada con flores.
     - collocations: letra capital
     - grammar: comparable False; position Attr
