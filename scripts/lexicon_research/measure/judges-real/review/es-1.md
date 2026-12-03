# Spanish: entries to check (1 of 3)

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

### 1. locura

**Lexeme 1: locura**, NOUN
- grammar: gender Fem; countability Both
- said: /lo.ˈku.ɾa/ (es-ES), /lo.ˈku.ɾa/ (es-MX)
  1. [B1] pérdida o trastorno grave de la razón y del juicio
     - example: En la novela, el protagonista va cayendo poco a poco en la locura.
     - collocations: caer en la locura; ataque de locura; rozar la locura; al borde de la locura
     - grammar: countability Mass
     - opposites: cordura
  2. [B1] acción o idea sin sentido, muy imprudente o arriesgada
     - example: Salir a la montaña con esta tormenta sería una locura.
     - frames: es una locura + inf; es una locura que + subj
     - collocations: hacer locuras; cometer una locura; hacer una locura; una auténtica locura
     - grammar: countability Count
  3. [B2] cariño o entusiasmo muy grande que se siente por alguien o algo
     - example: Mis hijos quieren con locura a su abuela.
     - frames: locura por alguien/algo
     - collocations: querer con locura; con locura; tener locura por
     - grammar: countability Mass
  4. [B2] cosa o situación exagerada, desordenada o fuera de lo normal
     - example: El tráfico de esta ciudad en Navidad es una locura.
     - collocations: de locura; una locura de; ¡qué locura!
     - labels: formality informal
     - grammar: countability Count
- relations: abstract_noun_of loco (ADJ)

### 2. huerta

**Lexeme 1: huerta**, NOUN
- grammar: gender Fem
- said: /ˈweɾ.ta/ (es-ES), /ˈweɾ.ta/ (es-MX)
  1. [B1] terreno de regadío donde se cultivan verduras, legumbres y árboles frutales
     - example: Mis abuelos cultivan tomates y lechugas en su huerta.
     - collocations: cultivar la huerta; regar la huerta; productos de la huerta; huerta familiar
     - grammar: countability Count
  2. [C1] conjunto de tierras de regadío de una zona, dedicadas al cultivo
     - example: La huerta valenciana produce naranjas y hortalizas todo el año.
     - collocations: huerta valenciana; huerta murciana
     - regions: es-ES mainly
     - grammar: countability Mass

### 3. reserva

**Lexeme 1: reserva**, NOUN
- grammar: gender Fem
- said: /re.ˈseɾ.ba/ (es-ES), /re.ˈseɾ.ba/ (es-MX)
  1. [A2] encargo que se hace con antelación para asegurar una plaza, una mesa o una habitación
     - example: Tenemos una reserva para cuatro personas a las nueve.
     - frames: reserva de algo; reserva para algo
     - collocations: hacer una reserva; cancelar una reserva; confirmar la reserva; tener una reserva; anular la reserva; reserva de hotel
     - grammar: countability Count
  2. [B1] cantidad de algo que se guarda para cuando haga falta
     - example: El país tiene grandes reservas de petróleo y gas natural.
     - frames: reserva de algo
     - collocations: de reserva; en reserva; reservas de agua; reservas de petróleo; agotar las reservas; reservas de divisas
     - grammar: countability Count; number Plur, mainly
  3. [B1] territorio protegido por la ley para conservar su naturaleza o a sus habitantes
     - example: En esta reserva viven osos, lobos y muchas especies de aves.
     - collocations: reserva natural; reserva de la biosfera; reserva india; reserva marina
     - grammar: countability Count
  4. [B2] duda o desconfianza que impide aceptar algo por completo
     - example: Todavía tengo algunas reservas sobre el nuevo proyecto de la empresa.
     - frames: reservas sobre algo; reservas ante algo
     - collocations: sin reservas; con reservas; tener reservas; expresar reservas
     - grammar: countability Count; number Plur, mainly
  5. [C1] discreción y cuidado para no contar lo que se sabe o se piensa
     - example: El médico trató el asunto con la máxima reserva.
     - collocations: guardar reserva; con la máxima reserva; con reserva
     - grammar: countability Mass
  6. [C1] parte del ejército que no está en servicio activo pero puede ser llamada
     - example: Tras dejar el servicio activo, pasó a la reserva.
     - collocations: pasar a la reserva; oficial de la reserva
     - labels: domain military
     - grammar: countability Mass
- relations: derived_from reservar (VERB)
**Lexeme 2: reserva**, NOUN
- grammar: gender Com; countability Count
- said: /re.ˈseɾ.ba/ (es-ES), /re.ˈseɾ.ba/ (es-MX)
  1. [B2] jugador que no forma parte del equipo que empieza el partido
     - example: Este año el joven delantero ha jugado casi siempre como reserva.
     - collocations: salir de reserva; banquillo de reservas
     - labels: domain sport
**Lexeme 3: reserva**, NOUN
- grammar: gender Masc; countability Count
- said: /re.ˈseɾ.ba/ (es-ES), /re.ˈseɾ.ba/ (es-MX)
  1. [C1] vino que ha envejecido en barrica y botella al menos tres años
     - example: Para la cena de Navidad compramos un reserva de La Rioja.
     - collocations: gran reserva

### 4. foro

**Lexeme 1: foro**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈfo.ɾo/ (es-ES), /ˈfo.ɾo/ (es-MX)
  1. [B2] reunión de personas para hablar y discutir sobre asuntos de interés común
     - example: La ciudad organiza cada año un foro sobre el cambio climático.
     - frames: foro sobre algo
     - collocations: foro de debate; celebrar un foro; foro internacional; foro económico; participar en un foro
  2. [B1] espacio de internet donde los usuarios publican mensajes y conversan sobre un tema
     - example: Encontré la solución a mi problema en un foro de informática.
     - frames: foro de algo; foro sobre algo
     - collocations: foro de internet; foro de discusión; publicar en un foro; escribir en un foro
  3. [C1] plaza principal de las ciudades romanas, donde se trataban los asuntos públicos
     - example: Todavía se conservan algunas columnas del antiguo foro de la ciudad.
     - collocations: foro romano
     - labels: time historical
  4. [C2] parte del escenario más alejada del público
     - example: El actor salió de escena por una puerta situada en el foro.
     - labels: domain theatre

### 5. misión

**Lexeme 1: misión**, NOUN
- grammar: gender Fem; countability Count
- said: /mi.ˈsjon/ (es-ES), /mi.ˈsjon/ (es-MX)
  1. [B1] tarea importante que se encarga a una persona o un grupo para que la realice
     - example: Los soldados volvieron a la base después de cumplir su misión.
     - collocations: cumplir una misión; encomendar una misión; llevar a cabo una misión; misión imposible; misión espacial; en misión
  2. [B2] fin o deber principal que tiene una persona, un grupo o una cosa
     - example: La misión de esta fundación es ayudar a los niños sin hogar.
     - frames: la misión de + inf
     - collocations: misión en la vida; tener la misión de
  3. [B2] grupo de personas enviadas a un lugar para hacer un trabajo determinado
     - example: Una misión de observadores llegará al país la semana próxima.
     - collocations: misión diplomática; misión de paz; misión humanitaria; misión militar
  4. [C1] trabajo de los religiosos que enseñan su fe en otras tierras, y lugar donde viven
     - example: En la selva todavía se conservan las ruinas de una antigua misión.
     - collocations: misión jesuita; ir de misiones
     - labels: domain religion

### 6. excepto

**Lexeme 1: excepto**, ADP
- grammar: invariable True; note takes subject pronouns: excepto yo, excepto tú
- said: /eks.ˈθep.to/ (es-ES), /eks.ˈsep.to/ (es-MX)
  1. [B1] sin contar o sin incluir a la persona o cosa que se nombra
     - example: La tienda abre todos los días excepto los domingos.
     - frames: excepto algo/alguien; excepto si + ind; excepto cuando + ind; excepto que + subj
     - collocations: todos excepto; todo excepto
- relations: derived_from exceptuar (VERB)

### 7. con

**Lexeme 1: con**, ADP
- grammar: invariable True; note with mí, ti and sí it forms conmigo, contigo and consigo
- said: /ˈkon/ (es-ES), /ˈkon/ (es-MX)
  1. [A1] indica que una persona o cosa acompaña a otra o está junto a ella
     - example: Los domingos como con mis abuelos en su casa del pueblo.
     - frames: con alguien; con algo
     - collocations: vivir con; ir con; hablar con; casarse con
     - opposites: sin
  2. [A1] indica el instrumento o el medio que se usa para hacer algo
     - example: Corta el pan con este cuchillo, que está más afilado.
     - frames: con algo
     - collocations: pagar con tarjeta; escribir con lápiz
  3. [A2] indica la manera en que se hace algo o en que alguien actúa
     - example: Conduce con cuidado, que la carretera está mojada.
     - frames: con algo
     - collocations: con cuidado; con calma; con prisa; con gusto; con paciencia; con frecuencia
  4. [A1] indica algo que una persona o cosa tiene, lleva o contiene
     - example: Buscamos un piso con terraza y dos dormitorios.
     - frames: con algo
     - collocations: café con leche; habitación con baño; agua con gas
     - opposites: sin
  5. [A2] indica la persona o cosa hacia la que se dirige un trato o sentimiento
     - example: Siempre has sido muy generosa con todos nosotros.
     - frames: amable con alguien; enfadado con alguien; con respecto a algo
     - collocations: portarse bien con; ser amable con; estar enfadado con
  6. [B2] indica que basta una acción o condición para que algo ocurra
     - example: Con estudiar un poco cada día, aprobarás sin problemas.
     - frames: con + inf; con que + subj
     - collocations: basta con; con tal de que

### 8. huevo

**Lexeme 1: huevo**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈwe.bo/ (es-ES), /ˈwe.bo/ (es-MX)
  1. [A1] cuerpo redondeado con cáscara que ponen las aves y otros animales, y que se come
     - example: Para la tortilla necesitamos seis huevos y dos patatas grandes.
     - collocations: poner un huevo; huevo frito; huevo duro; huevos revueltos; huevo pasado por agua; huevo cocido; clara de huevo; yema de huevo; cascar un huevo; huevo de gallina
  2. [C1] cada una de las dos glándulas sexuales masculinas que hay bajo el pene
     - example: El jugador recibió un golpe en los huevos y cayó al suelo.
     - labels: formality slang, attitude vulgar
     - grammar: number Plur, mainly
  3. [C1] valor y decisión para hacer algo difícil o peligroso
     - example: Hay que tener huevos para decirle eso al jefe.
     - collocations: tener huevos; echarle huevos
     - labels: formality slang, attitude vulgar, figurative True
     - grammar: number Plur

### 9. extensión

**Lexeme 1: extensión**, NOUN
- grammar: gender Fem
- said: /eks.ten.ˈsjon/ (es-ES), /eks.ten.ˈsjon/ (es-MX)
  1. [B1] tamaño, superficie o longitud que ocupa algo
     - example: Esta finca tiene una extensión de casi cien hectáreas.
     - frames: extensión de algo
     - collocations: gran extensión; extensión de terreno; en toda su extensión; extensión del texto; extensión máxima
     - grammar: countability Both
  2. [B2] aumento del tamaño, la duración o el alcance de algo
     - example: Hemos pedido una extensión del plazo para entregar el proyecto.
     - frames: extensión de algo; extensión a algo
     - collocations: extensión del plazo; por extensión; extensión de la garantía
     - grammar: countability Count
  3. [B1] línea de teléfono interna de una empresa, con su propio número
     - example: Para hablar con contabilidad, marque la extensión doscientos tres.
     - collocations: marcar la extensión; número de extensión
     - grammar: countability Count
  4. [B2] letras al final del nombre de un archivo que indican su tipo
     - example: Guarda el documento con la extensión que te pidió el profesor.
     - collocations: extensión del archivo
     - labels: domain computing
     - grammar: countability Count
  5. [B2] mechón de pelo postizo que se une al propio para alargarlo
     - example: Se puso extensiones para llevar el pelo largo en la boda.
     - collocations: extensiones de pelo; ponerse extensiones
     - grammar: countability Count; number Plur, mainly
  6. [B1] cable largo con enchufe para conectar aparatos lejos de la toma de corriente
     - example: Necesito una extensión porque el enchufe queda muy lejos del sofá.
     - collocations: extensión eléctrica
     - regions: es-419 mainly
     - grammar: countability Count
- relations: verbal_noun_of extender (VERB), for sense 2 only

### 10. crianza

**Lexeme 1: crianza**, NOUN
- grammar: gender Fem; countability Mass
- said: /kɾi.ˈan.θa/ (es-ES), /ˈkɾjan.θa/ (es-ES), /kɾi.ˈan.sa/ (es-MX), /ˈkɾjan.sa/ (es-MX)
  1. [B2] cuidado, alimentación y educación que se da a los hijos mientras crecen
     - example: La crianza de un bebé exige mucha paciencia y mucho tiempo.
     - frames: crianza de alguien
     - collocations: crianza de los hijos; crianza compartida; crianza respetuosa
  2. [B2] actividad de cuidar y alimentar animales para que se reproduzcan y aprovecharlos
     - example: En esta región la crianza de ovejas sigue siendo muy importante.
     - frames: crianza de algo
     - collocations: crianza de ganado; crianza de animales; crianza de cerdos
  3. [C1] período en que el vino envejece en barricas y en botella antes de venderse
     - example: Este vino pasa doce meses de crianza en barricas de roble.
     - collocations: vino de crianza; crianza en barrica
- relations: verbal_noun_of criar (VERB), for sense 1, 2 only
**Lexeme 2: crianza**, NOUN
- grammar: gender Masc; countability Count
- said: /kɾi.ˈan.θa/ (es-ES), /ˈkɾjan.θa/ (es-ES), /kɾi.ˈan.sa/ (es-MX), /ˈkɾjan.sa/ (es-MX)
  1. [C1] vino que ha envejecido un tiempo mínimo en barrica y en botella
     - example: Para la cena pedimos un crianza que nos recomendó el camarero.
