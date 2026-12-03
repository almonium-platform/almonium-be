# Spanish: entries to check (2 of 4)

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

### 11. cualquiera

**Lexeme 1: cualquiera**, DET
- grammar: note same form for both genders; shortened to cualquier before a noun; plural cualesquiera is formal and rare
- said: /kwal.ˈkje.ɾa/ (es-ES), /kwal.ˈkje.ɾa/ (es-MX)
- forms: cualquier [Number=Sing] (before a noun); cualesquiera [Number=Plur] (formal); cualesquier [Number=Plur] (formal, before a noun)
  1. [A2] uno u otro, sin importar cuál, de entre todos los posibles
     - example: Puedes llamarme a cualquier hora del día o de la noche.
     - frames: cualquier + sustantivo; un + sustantivo + cualquiera
     - collocations: en cualquier caso; en cualquier momento; de cualquier manera; de cualquier forma; cualquier cosa; en cualquier parte
  2. [B1] común, sin nada especial que lo distinga de los demás
     - example: Para nosotros hoy no es un día cualquiera.
     - frames: un + sustantivo + cualquiera
     - grammar: note after the noun, usually with un or una
**Lexeme 2: cualquiera**, PRON
- grammar: note same form for both genders; plural cualesquiera is formal and rare
- said: /kwal.ˈkje.ɾa/ (es-ES), /kwal.ˈkje.ɾa/ (es-MX)
- forms: cualesquiera [Number=Plur, PronType=Ind] (formal)
  1. [A2] una persona o cosa, sin importar cuál, de entre varias o todas
     - example: Cualquiera puede aprender a nadar con un poco de práctica.
     - frames: cualquiera de algo/alguien; cualquiera que + subj
     - collocations: cualquiera de los dos; cualquiera que sea
  2. [B2] usado en exclamaciones para decir que nadie se atrevería a hacer algo
     - example: ¡Cualquiera le dice ahora que se ha equivocado!
     - collocations: cualquiera sabe
     - labels: formality informal, attitude ironic
**Lexeme 3: cualquiera**, NOUN
- grammar: gender Com; countability Count; note plural cualquieras
- said: /kwal.ˈkje.ɾa/ (es-ES), /kwal.ˈkje.ɾa/ (es-MX)
  1. [C1] persona sin importancia ni valor, a la que se trata con desprecio
     - example: No permitas que te traten como a un cualquiera.
     - labels: attitude derogatory
  2. [C1] mujer a la que se acusa de tener relaciones sexuales con muchos hombres
     - example: Aquel insulto, llamarla una cualquiera, provocó una fuerte discusión.
     - labels: attitude offensive
     - grammar: note only feminine: una cualquiera

### 12. vista

**Lexeme 1: vista**, NOUN
- grammar: gender Fem
- said: /ˈbis.ta/ (es-ES), /ˈbis.ta/ (es-MX)
  1. [A2] sentido del cuerpo que permite percibir con los ojos la luz, las formas y los colores
     - example: Con los años mi abuelo ha ido perdiendo la vista.
     - collocations: perder la vista; tener buena vista; vista cansada; corto de vista; a simple vista
     - grammar: countability Mass
  2. [B1] dirección en que alguien pone los ojos para mirar algo
     - example: Cuando entré en la sala, todos levantaron la vista.
     - collocations: levantar la vista; bajar la vista; fijar la vista; apartar la vista; a primera vista; perder de vista
     - grammar: countability Mass
  3. [A2] paisaje o conjunto de cosas que se observan desde un lugar
     - example: Desde nuestra habitación hay unas vistas preciosas de la montaña.
     - collocations: con vistas al mar; vista panorámica; tener vistas
     - grammar: countability Count; note often plural: una casa con vistas al mar
  4. [B2] habilidad para darse cuenta de las cosas y actuar con acierto
     - example: Tienes mucha vista para encontrar buenos negocios.
     - frames: vista para algo
     - collocations: tener vista; tener mucha vista
     - grammar: countability Mass
  5. [C1] sesión de un tribunal en que las partes presentan pruebas y argumentos
     - example: La vista del juicio se celebrará el próximo mes en la capital.
     - collocations: vista oral; celebrar la vista; aplazar la vista
     - labels: domain law
     - grammar: countability Count
- relations: derived_from ver (VERB)

### 13. dónde

**Lexeme 1: dónde**, ADV
- grammar: invariable True; note written with an accent in direct and indirect questions and exclamations; often after a preposition (de, por, hasta)
- said: /ˈdon.de/ (es-ES), /ˈdon.de/ (es-MX)
  1. [A1] se usa para preguntar por el lugar en que está o sucede algo
     - example: Todavía no sé dónde vamos a pasar las vacaciones este año.
     - frames: preguntar dónde + ind; no saber dónde + inf
     - collocations: de dónde; por dónde; a dónde; hacia dónde; hasta dónde; dónde está
- relations: confusable donde (ADV): donde without an accent is the relative adverb, not used in questions

### 14. mates

**Lexeme 1: mates**, NOUN
- grammar: gender Fem; number Plur; countability Count; note clipped form; often without an article as a school subject
- said: /ˈma.tes/ (es-ES), /ˈma.tes/ (es-MX)
  1. [B1] ciencia que estudia los números, las cantidades y las formas, sobre todo como asignatura escolar
     - example: Este año las mates me resultan mucho más fáciles que antes.
     - collocations: examen de mates; profesor de mates; aprobar mates; suspender mates; deberes de mates
     - labels: formality informal
     - regions: es-ES mainly
- relations: derived_from matemáticas (NOUN)

### 15. comunista

**Lexeme 1: comunista**, ADJ
- grammar: note same form for masculine and feminine; plural comunistas
- said: /ko.mu.ˈnis.ta/ (es-ES), /ko.mu.ˈnis.ta/ (es-MX)
  1. [B1] de la doctrina política que quiere suprimir la propiedad privada y las clases sociales
     - example: El partido comunista obtuvo pocos votos en las últimas elecciones.
     - collocations: partido comunista; régimen comunista; ideología comunista; país comunista; bloque comunista
  2. [B1] que defiende la doctrina política que quiere suprimir la propiedad privada
     - example: Mi abuelo era comunista y nunca cambió de ideas.
     - opposites: anticomunista
- relations: derived_from comunismo (NOUN)

### 16. lunes

**Lexeme 1: lunes**, NOUN
- grammar: gender Masc; countability Count; note same form in the plural: el lunes, los lunes
- said: /ˈlu.nes/ (es-ES), /ˈlu.nes/ (es-MX)
- forms: lunes [Number=Plur]
  1. [A1] día de la semana que va después del domingo y antes del martes
     - example: Los lunes siempre me cuesta mucho levantarme temprano.
     - collocations: el lunes; los lunes

### 17. número

**Lexeme 1: número**, NOUN
- grammar: gender Masc; countability Count
- said: /ˈnu.me.ɾo/ (es-ES), /ˈnu.me.ɾo/ (es-MX)
  1. [A1] signo o palabra que expresa una cantidad y sirve para contar
     - example: Mi hijo pequeño ya sabe escribir los números del uno al diez.
     - collocations: número par; número impar; número entero; número primo; números romanos
  2. [A1] cifra o serie de cifras que se da a algo para identificarlo
     - example: Apunta mi número de teléfono antes de que se te olvide.
     - collocations: número de teléfono; marcar un número; número de cuenta; número de serie; equivocarse de número
  3. [A2] cantidad de personas o cosas de una misma clase
     - example: Cada año aumenta el número de turistas que visitan la costa.
     - frames: el número de algo/alguien; un número de algo
     - collocations: en gran número; número limitado; aumentar el número; reducir el número
  4. [B1] cada uno de los ejemplares de una revista o un periódico que se publican
     - example: En el último número de la revista hay un reportaje muy interesante.
     - collocations: último número; número atrasado; número especial
  5. [B1] cada una de las partes de un espectáculo o una función
     - example: El número de los payasos fue lo que más gustó a los niños.
     - collocations: número musical; número de magia
  6. [A2] medida de los zapatos o de algunas prendas de vestir
     - example: Estas botas me quedan pequeñas, necesito un número más.
     - collocations: calzar un número
  7. [B2] categoría que indica si una palabra se refiere a uno o a varios
     - example: El adjetivo debe concordar con el sustantivo en género y número.
     - collocations: género y número; concordancia en número
     - labels: domain grammar
  8. [B2] comportamiento exagerado o escandaloso para llamar la atención
     - example: No montes un número delante de todo el mundo, por favor.
     - collocations: montar un número; dar el número
     - labels: formality formal, figurative True
     - regions: es-ES mainly
- relations: confusable numerar (VERB): numero, without an accent and stressed on the second syllable, is a form of numerar

### 18. maría

**Lexeme 1: María**, PROPN
- grammar: gender Fem
- said: /ma.ˈɾi.a/ (es-ES), /ma.ˈɾi.a/ (es-MX)
  1. [A1] nombre de mujer muy frecuente en los países de habla hispana
     - example: La iglesia del pueblo está dedicada a la Virgen María.
  2. [B1] madre de Jesús, venerada por los cristianos
     - example: En mi clase hay tres niñas que se llaman María.
     - collocations: la Virgen María; Santa María; Ave María
     - labels: domain religion
**Lexeme 2: maría**, NOUN
- grammar: gender Fem
- said: /ma.ˈɾi.a/ (es-ES), /ma.ˈɾi.a/ (es-MX)
  1. [B2] droga que se fuma, hecha con hojas secas de cáñamo
     - example: Lo multaron por llevar un poco de maría en el bolsillo.
     - collocations: fumar maría; un porro de maría
     - labels: formality slang
     - regions: es-ES mainly
     - grammar: countability Mass
  2. [B2] asignatura muy fácil de aprobar en un centro de enseñanza
     - example: Todos dicen que esa optativa es una maría.
     - collocations: ser una maría
     - labels: formality informal, domain education
     - regions: es-ES only
     - grammar: countability Count
  3. [B1] galleta redonda, fina y sencilla, hecha con harina, azúcar y aceite
     - example: Para merendar, mojo unas marías en un vaso de leche.
     - collocations: galleta maría
     - regions: es-ES mainly
     - grammar: countability Count
  4. [C1] mujer indígena que vende productos en la calle o pide dinero en la ciudad
     - example: En la esquina del mercado una maría vende dulces de amaranto.
     - labels: attitude derogatory, formality informal
     - regions: es-MX only
     - grammar: countability Count

### 19. enseñanza

**Lexeme 1: enseñanza**, NOUN
- grammar: gender Fem
- said: /en.se.ˈnan.θa/ (es-ES), /en.se.ˈnan.sa/ (es-MX)
  1. [B1] actividad de transmitir conocimientos o habilidades a otras personas
     - example: Lleva más de veinte años dedicándose a la enseñanza de idiomas.
     - frames: enseñanza de algo
     - collocations: dedicarse a la enseñanza; métodos de enseñanza; enseñanza a distancia; calidad de la enseñanza
     - grammar: countability Mass
  2. [B1] sistema organizado de educación de un país, o cada uno de sus niveles
     - example: La enseñanza pública debe ser gratuita y de calidad para todos.
     - collocations: enseñanza primaria; enseñanza secundaria; enseñanza superior; enseñanza pública; enseñanza privada; enseñanza obligatoria
     - grammar: countability Mass
  3. [B2] idea o lección útil que se aprende de alguien o de una experiencia
     - example: Aquel fracaso me dejó una enseñanza que nunca he olvidado.
     - collocations: sacar una enseñanza; seguir las enseñanzas
     - grammar: countability Count; number Plur, mainly; note often plural: las enseñanzas de un maestro
- relations: verbal_noun_of enseñar (VERB)

### 20. sonrisa

**Lexeme 1: sonrisa**, NOUN
- grammar: gender Fem; countability Count
- said: /son.ˈɾi.sa/ (es-ES), /son.ˈɾi.sa/ (es-MX)
  1. [A2] gesto de alegría o simpatía que se hace curvando la boca hacia arriba, sin ruido
     - example: Siempre nos recibe con una sonrisa en la cara.
     - collocations: esbozar una sonrisa; dibujarse una sonrisa; con una sonrisa; sonrisa de oreja a oreja; sonrisa forzada; sonrisa pícara; devolver la sonrisa; arrancar una sonrisa
- relations: derived_from sonreír (VERB)
