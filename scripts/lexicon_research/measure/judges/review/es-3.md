# Spanish: entries to check (3 of 4)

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

### 21. desastre

**Lexeme 1: desastre**, NOUN
- grammar: gender Masc; countability Count
- said: /de.ˈsas.tɾe/ (es-ES), /de.ˈsas.tɾe/ (es-MX)
  1. [B1] suceso muy grave que causa grandes daños, sufrimiento o muertes
     - example: Las inundaciones del año pasado fueron un desastre para toda la región.
     - collocations: desastre natural; desastre ecológico; desastre humanitario; provocar un desastre; evitar un desastre; zona de desastre
     - opposites: éxito
  2. [B1] cosa que sale muy mal, está muy desordenada o es de muy mala calidad
     - example: La fiesta fue un desastre porque empezó a llover muy pronto.
     - collocations: un auténtico desastre; un desastre total; acabar en desastre; ser un desastre
     - labels: formality formal
     - opposites: éxito
  3. [B1] persona muy torpe, desordenada o que hace mal las cosas
     - example: Soy un desastre con las fechas y siempre olvido los cumpleaños.
     - frames: ser un desastre con algo; ser un desastre para algo
     - collocations: ser un desastre
     - labels: formality informal
     - grammar: note usually after ser, with un: es un desastre, also said of a woman

### 22. crédito

**Lexeme 1: crédito**, NOUN
- grammar: gender Masc
- said: /ˈkɾe.di.to/ (es-ES), /ˈkɾe.di.to/ (es-MX)
  1. [B2] aceptación de que algo es verdad o de que alguien dice la verdad
     - example: No doy crédito a lo que me estás contando.
     - frames: dar crédito a algo/alguien
     - collocations: no dar crédito; merecer crédito
     - grammar: countability Mass
  2. [C1] buena fama y confianza que alguien tiene ante los demás
     - example: Después del escándalo, el partido perdió todo su crédito.
     - collocations: gozar de crédito; perder crédito
     - grammar: countability Mass
  3. [B2] unidad que mide el valor de una asignatura en los estudios
     - example: Este curso vale seis créditos en la carrera de derecho.
     - collocations: obtener créditos; crédito académico
     - grammar: countability Count
  4. [B2] lista de las personas que han participado en una película o un programa
     - example: Siempre me quedo en el cine hasta que terminan los créditos.
     - collocations: créditos finales; créditos iniciales
     - grammar: countability Count; number Plur

### 23. bullying

**Lexeme 1: bullying**, NOUN
- grammar: gender Masc; countability Count; note English loanword; acoso escolar is the recommended Spanish term
- said: /ˈbu.ʝin/ (es-ES), /ˈbu.ʝin/ (es-MX)
  1. [B2] maltrato físico o psicológico que un estudiante sufre de forma repetida por parte de compañeros
     - example: Muchos colegios han puesto en marcha programas contra el bullying.
     - frames: hacer bullying a alguien
     - collocations: sufrir bullying; hacer bullying; víctima de bullying; caso de bullying; bullying escolar

### 24. actuar

**Lexeme 1: actuar**, VERB
- grammar: conjugation 1; irregular False; valency Intr; note stress falls on the ú in actúo, actúas, actúa, actúan and in the present subjunctive
- said: /ak.ˈtwaɾ/ (es-ES), /ak.ˈtwaɾ/ (es-MX)
- forms: actúo [Mood=Ind, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin]; actúas [Mood=Ind, Tense=Pres, Person=2, Number=Sing, VerbForm=Fin]; actúa [Mood=Ind, Tense=Pres, Person=3, Number=Sing, VerbForm=Fin]; actuamos [Mood=Ind, Tense=Pres, Person=1, Number=Plur, VerbForm=Fin]; actúan [Mood=Ind, Tense=Pres, Person=3, Number=Plur, VerbForm=Fin]; actué [Mood=Ind, Tense=Past, Person=1, Number=Sing, VerbForm=Fin]; actuó [Mood=Ind, Tense=Past, Person=3, Number=Sing, VerbForm=Fin]; actuaré [Mood=Ind, Tense=Fut, Person=1, Number=Sing, VerbForm=Fin]; actúe [Mood=Sub, Tense=Pres, Person=1, Number=Sing, VerbForm=Fin]; actuado [VerbForm=Part, Tense=Past]; actuando [VerbForm=Ger]
  1. [A2] representar un papel en el teatro o el cine, o presentar un espectáculo ante el público
     - example: Esta noche actúa en el teatro municipal una compañía muy conocida.
     - frames: actuar en algo
     - collocations: actuar en una película; actuar en directo; actuar en el escenario
  2. [B2] producir un efecto sobre algo o sobre alguien
     - example: Este medicamento actúa directamente sobre el sistema nervioso.
     - frames: actuar sobre algo/alguien
  3. [B2] cumplir una función o un papel determinado en algo
     - example: Un vecino actuó como intermediario entre las dos familias.
     - frames: actuar como + sust; actuar de + sust

### 25. leído

**Lexeme 1: leído**, ADJ
- grammar: comparable True; note said of a person; feminine leída
- said: /le.i.ˈdo/ (es-ES), /le.i.ˈdo/ (es-MX)
  1. [C1] que ha dedicado mucho tiempo a los libros y tiene amplios conocimientos
     - example: Su abuelo era un hombre muy leído y con una memoria prodigiosa.
     - collocations: muy leído; leído y escribido
- relations: derived_from leer (VERB)

### 26. café

**Lexeme 1: café**, NOUN
- grammar: gender Masc; countability Both
- said: /ka.ˈfe/ (es-ES), /ka.ˈfe/ (es-MX)
  1. [A1] bebida oscura preparada con agua y semillas tostadas y molidas de un arbusto tropical
     - example: ¿Quieres tomar un café conmigo esta tarde?
     - collocations: café con leche; café solo
  2. [A2] arbusto tropical y sus semillas, que se tuestan y muelen para preparar una bebida
     - example: En esta tienda venden café en grano y molido.
  3. [A2] local donde se sirven bebidas y comidas ligeras
     - example: Nos vemos en el café de la esquina a las cinco.
     - grammar: countability Count
  4. [A2] color oscuro entre el amarillo y el rojo, parecido al de muchas maderas
     - example: Prefiero el café oscuro para pintar esta puerta.
     - regions: es-419 mainly
     - grammar: countability Both
**Lexeme 2: café**, ADJ
- grammar: note same form for both genders; plural café or cafés
- said: /ka.ˈfe/ (es-ES), /ka.ˈfe/ (es-MX)
- forms: café [Number=Plur]
  1. [A2] de color oscuro parecido al de la tierra o la madera
     - example: Mi hermana tiene los ojos café y el pelo negro.
     - regions: es-419 mainly

### 27. marina

**Lexeme 1: marina**, NOUN
- grammar: gender Fem; countability Mass
- said: /ma.ˈɾi.na/ (es-ES), /ma.ˈɾi.na/ (es-MX)
  1. [B1] conjunto de los barcos de un país y de las personas que sirven en ellos
     - example: Mi abuelo sirvió en la marina durante más de veinte años.
     - collocations: marina de guerra; marina mercante; infantería de marina; oficial de marina; entrar en la marina
     - grammar: number Sing, mainly; note often written Marina for a country's navy
  2. [C1] cuadro o pintura que representa el mar o la costa
     - example: En el salón tienen colgada una marina con barcos de vela.
     - collocations: pintar una marina
     - labels: domain art
  3. [C1] zona de tierra que está junto al mar
     - example: Pasaremos el verano en un pueblo de la marina.
     - labels: rare True
- relations: derived_from marino (ADJ)

### 28. ciudadanía

**Lexeme 1: ciudadanía**, NOUN
- grammar: gender Masc
- said: /θju.da.da.ˈni.a/ (es-ES), /sju.da.da.ˈni.a/ (es-MX)
  1. [B1] condición legal de una persona como miembro de un país, con sus derechos y deberes
     - example: Después de diez años en el país, por fin obtuvo la ciudadanía.
     - collocations: obtener la ciudadanía; solicitar la ciudadanía; doble ciudadanía; adquirir la ciudadanía; perder la ciudadanía; carta de ciudadanía
     - grammar: countability Count
  2. [B2] conjunto de las personas que forman la población de un país o de una ciudad
     - example: El gobierno debe explicar sus decisiones a toda la ciudadanía.
     - collocations: la ciudadanía en general; participación de la ciudadanía
     - grammar: number Sing; countability Mass
  3. [C1] conducta de quien respeta las normas de convivencia y participa en la vida pública
     - example: En la escuela también se enseñan valores de ciudadanía y respeto.
     - collocations: educación para la ciudadanía
     - grammar: countability Mass
- relations: derived_from ciudadano (NOUN)

### 29. cruz

**Lexeme 1: cruz**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈkɾuθ/ (es-ES), /ˈkɾus/ (es-MX)
- forms: cruzes [Number=Plur]
  1. [A2] figura formada por dos líneas que se cortan de forma perpendicular
     - example: Marque con una cruz la respuesta que le parezca correcta.
     - collocations: marcar con una cruz; poner una cruz; brazos en cruz; en forma de cruz
  2. [B1] objeto formado por dos piezas que se cortan, símbolo de los cristianos
     - example: Mi abuela lleva siempre una pequeña cruz de oro al cuello.
     - collocations: la señal de la cruz; cruz de madera; llevar una cruz; hacer la señal de la cruz
  3. [B2] madero vertical con otro atravesado, donde antiguamente se clavaba a los condenados
     - example: Según los evangelios, Jesús murió clavado en la cruz.
     - collocations: morir en la cruz; clavar en la cruz
     - labels: time historical
  4. [C1] sufrimiento o carga pesada que alguien soporta durante mucho tiempo
     - example: Esa enfermedad ha sido su cruz durante muchos años.
     - collocations: llevar su cruz; cargar con la cruz
     - labels: figurative True
  5. [B1] lado de una moneda opuesto al que lleva la figura principal
     - example: Vamos a echarlo a cara o cruz para decidir quién empieza.
     - collocations: cara o cruz; echar a cara o cruz
     - regions: es-ES mainly
     - opposites: cara
  6. [C1] insignia de una orden o distinción que se concede por méritos
     - example: El gobierno le concedió la cruz al mérito civil.
     - collocations: gran cruz; conceder la cruz

### 30. nos

**Lexeme 1: nos**, PRON
- grammar: invariable True; note unstressed; before a finite verb, joined after an infinitive, gerund or imperative (dinos, vámonos)
- said: /ˈnos/ (es-ES), /ˈnos/ (es-MX)
  1. [A1] pronombre que designa a quien habla junto con otras personas, como complemento del verbo
     - example: Mis abuelos nos esperan en la estación a las ocho.
     - collocations: nos vemos
     - grammar: note also reflexive and reciprocal: nos levantamos, nos conocimos
  2. [C2] usado como sujeto por reyes, papas u obispos para referirse a sí mismos
     - example: Nos, el obispo de esta diócesis, ordenamos lo siguiente.
     - labels: style official, elevated, rare True
     - grammar: note stressed form, used with a verb in the first person plural
