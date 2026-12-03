# Spanish: entries to check (1 of 4)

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

### 1. genial

**Lexeme 1: genial**, ADJ
- grammar: comparable True; note same form for masculine and feminine
- said: /xe.ˈnjal/ (es-ES), /xe.ˈnjal/ (es-MX)
  1. [A2] muy bueno, estupendo, que gusta mucho
     - example: Tu plan para el fin de semana me parece genial.
     - labels: formality informal
     - opposites: horrible
  2. [B2] que tiene o demuestra un talento o una inteligencia extraordinarios
     - example: Fue un escritor genial que cambió la novela moderna.
- relations: adjective_of genio (NOUN)
**Lexeme 2: genial**, ADV
- grammar: invariable True
- said: /xe.ˈnjal/ (es-ES), /xe.ˈnjal/ (es-MX)
  1. [A2] muy bien o de una manera muy agradable
     - example: Lo pasamos genial durante las vacaciones de verano.
     - collocations: pasarlo genial; sentar genial
     - labels: formality informal

### 2. pase

**Lexeme 1: pase**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈpa.se/ (es-ES), /ˈpa.se/ (es-MX)
  1. [B1] envío del balón o la pelota a un compañero del mismo equipo
     - example: El centrocampista dio un pase perfecto al delantero en el último minuto.
     - frames: pase a alguien
     - collocations: dar un pase; pase largo; pase corto; pase de gol; pase en profundidad; pase atrás
  2. [B1] permiso o documento que deja a alguien entrar en un lugar o viajar
     - example: Necesitas enseñar el pase en la puerta para entrar al congreso.
     - collocations: pase de prensa; pase gratuito; pase de abordar; pase de temporada
  3. [B2] acceso de un equipo o un participante a la siguiente fase de una competición
     - example: Con esta victoria el equipo consigue el pase a la final.
     - frames: pase a algo
     - collocations: conseguir el pase; sellar el pase
  4. [B2] cada una de las veces que se proyecta una película o se presenta un espectáculo
     - example: Compramos entradas para el último pase de la película.
     - collocations: pase de modelos; pase privado; primer pase
  5. [B2] cambio de un jugador de un equipo a otro mediante un acuerdo entre los clubes
     - example: El club confirmó ayer el pase de su portero a un equipo europeo.
     - regions: es-ES mainly
  6. [C1] movimiento del torero con la capa o la muleta para que el toro siga de largo
     - example: El público aplaudió cada pase del torero con mucho entusiasmo.
     - collocations: pase de pecho; pase natural
- relations: derived_from pasar (VERB)

### 3. filosofía

**Lexeme 1: filosofía**, NOUN
- grammar: gender Fem; countability Both
- said: /fi.lo.so.ˈfi.a/ (es-ES), /fi.lo.so.ˈfi.a/ (es-MX)
  1. [B1] estudio racional de las preguntas más generales sobre la existencia, el conocimiento y la moral
     - example: Este año en el instituto tenemos dos horas semanales de filosofía.
     - collocations: estudiar filosofía; historia de la filosofía; filosofía griega; filosofía moderna; filosofía política; facultad de filosofía; licenciado en filosofía
     - grammar: countability Mass
  2. [B2] conjunto de ideas y principios con que una persona o un grupo entiende las cosas y actúa
     - example: La filosofía de nuestra empresa es tratar bien a cada cliente.
     - frames: la filosofía de alguien/algo
     - collocations: filosofía de vida; filosofía de trabajo
     - grammar: countability Count
  3. [B2] calma y fortaleza de ánimo para aceptar los problemas y las desgracias
     - example: Perdió el tren, pero se lo tomó con mucha filosofía.
     - frames: tomarse algo con filosofía
     - collocations: tomárselo con filosofía
     - grammar: countability Mass; note usually in tomarse algo con filosofía

### 4. enorme

**Lexeme 1: enorme**, ADJ
- grammar: note same form for masculine and feminine; plural enormes
- said: /e.ˈnoɾ.me/ (es-ES), /e.ˈnoɾ.me/ (es-MX)
  1. [A2] muy grande en tamaño, cantidad o intensidad, mucho más de lo normal
     - example: Vivimos al lado de un parque enorme lleno de árboles.
     - opposites: diminuto

### 5. ante

**Lexeme 1: ante**, ADP
- grammar: invariable True
- said: /ˈan.te/ (es-ES), /ˈan.te/ (es-MX)
  1. [B1] en presencia de alguien o delante de algo
     - example: El acusado tuvo que declarar ante el juez esta mañana.
     - frames: ante algo/alguien
     - collocations: ante la duda; ante todo; ante esta situación
  2. [B1] frente a una situación o un hecho, como reacción a él
     - example: Ante la falta de lluvia, el pueblo limitó el uso del agua.
     - frames: ante algo
     - collocations: comparecer ante; ante notario; ante los ojos de; ante el público
**Lexeme 2: ante**, NOUN
- grammar: gender Masc; countability Mass
- said: /ˈan.te/ (es-ES), /ˈan.te/ (es-MX)
  1. [B2] piel curtida de algunos animales, con una superficie suave como el terciopelo
     - example: Me he comprado unas botas de ante para el invierno.
     - collocations: de ante; zapatos de ante; chaqueta de ante
     - regions: es-ES mainly

### 6. responsable

**Lexeme 1: responsable**, ADJ
- grammar: comparable True
- said: /res.pon.ˈsa.ble/ (es-ES), /res.pon.ˈsa.ble/ (es-MX)
  1. [B1] que tiene la obligación de cuidar algo o dar cuenta de ello
     - example: Cada alumno es responsable de su propio material escolar.
     - frames: responsable de algo; responsable de + inf
  2. [B1] que cumple sus obligaciones y actúa con cuidado y sensatez
     - example: Mi hermana mayor siempre ha sido muy responsable con el dinero.
     - opposites: irresponsable
  3. [B2] que causa un hecho o influye de manera decisiva en él
     - example: La falta de lluvia es responsable de esta mala cosecha.
     - frames: responsable de algo
**Lexeme 2: responsable**, NOUN
- grammar: gender Com; countability Count
- said: /res.pon.ˈsa.ble/ (es-ES), /res.pon.ˈsa.ble/ (es-MX)
  1. [B1] persona que tiene a su cargo una actividad, un grupo o un área
     - example: Hable usted con la responsable de ventas, por favor.
     - frames: responsable de algo
  2. [B2] persona que debe responder de un hecho o de sus consecuencias
     - example: Los responsables del robo fueron detenidos ayer por la tarde.
     - frames: responsable de algo

### 7. estudiar

**Lexeme 1: estudiar**, VERB
- grammar: conjugation 1; irregular False; valency Both
- said: /es.tu.ˈdjaɾ/ (es-ES), /es.tu.ˈdjaɾ/ (es-MX)
  1. [A1] esforzarse por aprender algo leyendo, practicando o memorizando
     - example: Esta noche tengo que estudiar para el examen de historia.
     - frames: estudiar algo; estudiar para algo
     - grammar: valency Both
  2. [A1] seguir los cursos de una carrera o materia en un centro de enseñanza
     - example: Mi hermana estudia medicina en una universidad pública.
     - frames: estudiar algo; estudiar en + lugar
     - grammar: valency Both
  3. [B1] examinar algo con atención para entenderlo o tomar una decisión
     - example: Vamos a estudiar tu propuesta con calma antes de responder.
     - grammar: valency Tr

### 8. paz

**Lexeme 1: paz**, NOUN
- grammar: gender Fem; countability Mass; note plural paces, mostly in set phrases such as hacer las paces
- said: /ˈpaθ/ (es-ES), /ˈpas/ (es-MX)
- forms: pazes [Number=Plur]
  1. [A2] situación en la que no hay guerra ni lucha armada entre países o grupos
     - example: Después de tantos años de guerra, el país por fin vive en paz.
     - collocations: firmar la paz; acuerdo de paz; proceso de paz; mantener la paz; tiempos de paz; paz duradera
     - opposites: guerra
  2. [B1] buena relación entre personas, sin peleas ni enfrentamientos
     - example: Mis hermanos discutieron ayer, pero hoy ya han hecho las paces.
     - frames: estar en paz con alguien
     - collocations: hacer las paces; vivir en paz; estar en paz
  3. [B1] tranquilidad y calma, en un lugar o en el ánimo de una persona
     - example: Necesito un poco de paz para poder concentrarme en el trabajo.
     - collocations: paz interior; dejar en paz; paz y tranquilidad; en paz descanse; encontrar la paz

### 9. costa

**Lexeme 1: costa**, NOUN
- grammar: gender Fem; countability Count
- said: /ˈkos.ta/ (es-ES), /ˈkos.ta/ (es-MX)
  1. [A2] orilla del mar y tierra que está cerca de ella
     - example: Cada verano alquilamos una casa pequeña en la costa.
     - collocations: a toda costa; vivir a costa de
  2. [B2] precio, gasto o esfuerzo que supone conseguir algo
     - example: Está dispuesto a ganar el campeonato a toda costa.
     - frames: a costa de algo/alguien
     - collocations: la costa mediterránea; la costa atlántica; pueblo de la costa; a lo largo de la costa; ir a la costa; frente a la costa
     - grammar: number Sing; note almost only in a costa de and a toda costa
  3. [C1] gastos que causa un juicio y que paga una de las partes
     - example: El juez condenó a la empresa a pagar las costas del proceso.
     - collocations: condenar en costas; pagar las costas
     - labels: domain law
     - grammar: number Plur
- relations: derived_from costar (VERB), for sense 2, 3 only

### 10. oposición

**Lexeme 1: oposición**, NOUN
- grammar: gender Fem; countability Both
- said: /o.po.si.ˈθjon/ (es-ES), /o.po.si.ˈsjon/ (es-MX)
  1. [B1] actitud o acción de quien está en contra de algo o lo rechaza
     - example: El nuevo impuesto ha encontrado una fuerte oposición entre los vecinos.
     - frames: oposición a algo; en oposición a algo
     - collocations: encontrar oposición; fuerte oposición; mostrar su oposición; manifestar su oposición
     - grammar: countability Mass, mainly
     - opposites: apoyo
  2. [B1] partido o grupo de partidos políticos que no forman parte del gobierno
     - example: Los diputados de la oposición votarán en contra del presupuesto.
     - collocations: líder de la oposición; partido de la oposición; estar en la oposición; pasar a la oposición
     - grammar: number Sing; countability Count
  3. [B2] conjunto de exámenes que se hacen para conseguir un puesto de trabajo público
     - example: Lleva dos años preparando oposiciones para ser profesora de primaria.
     - frames: oposiciones a algo
     - collocations: preparar oposiciones; aprobar las oposiciones; sacar las oposiciones; presentarse a unas oposiciones
     - regions: es-419 mainly
     - grammar: countability Count; number Plur, mainly
  4. [C1] relación entre dos cosas contrarias o muy distintas entre sí
     - example: La novela juega con la oposición entre la ciudad y el campo.
     - frames: oposición entre algo y algo
     - grammar: countability Count
