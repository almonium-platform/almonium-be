# Russian: two entries for each word (10 words)

Each word below has two entries of a learner's dictionary of Russian, A and B, written by two different writers
under the same rules. You are not told which writer wrote which, and the sides change from word to word. Some of
these words are hard on purpose: two words under one spelling, forms that are not words of their own, senses of
one country only, rude words.

For each word say which entry serves a learner better, and name the faults of each. A writer may have refused a
word as no dictionary word of its own ("refused: inflected form of ..."); that is right for an inflected form, an
abbreviation or a name, and wrong for a word a dictionary of Russian lists.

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
  sense, or an example is not natural Russian.
- **collocation**: a collocation that is not said that way in Russian; or one that does not belong
  among the ten a learner is shown for the sense, because anyone would build it from the meanings
  or because it is rare; or a list that lacks the commonest partner of the sense while it has
  rarer ones. Quote the collocation in "what". A frame with the wrong preposition or case is a
  fact, not this.

These are this dictionary's own definitions, not faults:

- valency Refl stands for every use with a reflexive pronoun, whatever a grammar of Russian calls it
  (reflexive, reciprocal, pronominal); Tr means the verb takes a direct object, so a verb whose
  object needs a preposition or the dative is Intr.
- a grammar value (countability, valency, position, number) says how the word is ordinarily used, as
  a learner's dictionary of Russian prints it: "Mass" is "uncountable" in that sense, although kinds
  of the thing can be counted. Followed by "mainly", the other use is common too. Report a value
  only when a learner's dictionary would not print it for this word or sense.
- position Attr means the adjective is used joined to a noun and not after a verb such as "be",
  wherever Russian puts it (before the noun in English, mostly after it in French); Pred means only
  after such a verb. Neither says on which side of the noun the adjective stands.
- a lexeme is one word with one way of saying and inflecting it. Two homonyms that are said and
  inflected alike are senses of one lexeme here, although dictionaries of Russian number them apart.
- a headword that is also an inflected form of another word (given, ladies), an abbreviation or a
  name has only the lexemes it is the lemma of. The reader reaches the other word by a link that
  is not shown here.
- a frame is the word with what it governs, every open place marked (depend on sth); a collocation
  is the word with a particular word it usually goes with, or a set phrase, with no open place
  (heavy rain, in the lead). A sense holds at most five frames and ten collocations, so a missing one
  is not a fault.

## The answer

One line of JSON for every word, in the order given, inside a single ```json block:

```json
{"id": 1, "better": "A", "why": "B lacks the metal, the commoner of the two words spelt lead", "A": [], "B": [{"fault": "missing-core", "where": "lexemes", "what": "the metal is missing"}]}
```

"better" is "A", "B" or "same": "same" only when you could not say which you would rather give a learner. "why" is
one sentence. "A" and "B" list each entry's faults as above, empty when it has none.

## The words

### 1. замок

#### Entry A

**Lexeme 1: замок**, NOUN
- grammar: gender Masc; animacy Inan; countability Count; declension 2
- said: /ˈza.mək/ за́мок (ru-RU)
- forms: замка [Case=Gen, Number=Sing] за́мка; замки [Case=Nom, Number=Plur] за́мки; замков [Case=Gen, Number=Plur] за́мков
  1. [A2] большое старинное укреплённое здание, в котором жили правители или знатные люди
     - example: На вершине холма стоит старинный каменный замок с высокой башней.
     - collocations: старинный замок; средневековый замок; королевский замок; рыцарский замок
**Lexeme 2: замок**, NOUN
- grammar: gender Masc; animacy Inan; countability Count; declension 2
- said: /zɐ.ˈmok/ замо́к (ru-RU)
- forms: замка [Case=Gen, Number=Sing] замка́; замки [Case=Nom, Number=Plur] замки́; замков [Case=Gen, Number=Plur] замко́в
  1. [A2] механическое или электронное устройство для запирания двери, ворот или ящика
     - example: Перед выходом из дома не забудь закрыть дверь на замок.
     - collocations: закрыть на замок; запереть на замок; дверной замок; висячий замок; кодовый замок; взломать замок; повесить замок
  2. [B1] застёжка для соединения краёв одежды, сумки, чемодана или украшения
     - example: На моей зимней куртке сломался замок, и его пришлось заменить.
     - collocations: застегнуть замок; расстегнуть замок; сломать замок

#### Entry B

**Lexeme 1: замок**, NOUN
- grammar: gender Masc; animacy Inan; countability Count; declension 2
- said: /ˈza.mək/ за́мок (ru-RU)
- forms: замка [Case=Gen, Number=Sing] за́мка; замки [Case=Nom, Number=Plur] за́мки; замков [Case=Gen, Number=Plur] за́мков
  1. [A2] старинное укреплённое жилище знатного владельца со стенами и башнями
     - example: На вершине холма стоит старинный замок с высокими башнями.
     - collocations: средневековый замок; старинный замок; рыцарский замок; песочный замок; развалины замка
**Lexeme 2: замок**, NOUN
- grammar: gender Masc; animacy Inan; countability Count; declension 2
- said: /zɐ.ˈmok/ замо́к (ru-RU)
- forms: замка [Case=Gen, Number=Sing] замка́; замки [Case=Nom, Number=Plur] замки́; замков [Case=Gen, Number=Plur] замко́в
  1. [A2] устройство, которое запирают и открывают ключом или кодом
     - example: Не забудь закрыть дверь на замок, когда будешь уходить.
     - collocations: закрыть на замок; под замком; висячий замок; кодовый замок; ключ от замка; повесить замок; сломать замок; врезать замок
  2. [B2] приспособление, которое скрепляет концы цепочки, браслета или застёжки
     - example: У браслета сломался замок, и он упал в траву.
     - collocations: застегнуть замок

### 2. мука

#### Entry A

**Lexeme 1: мука**, NOUN
- grammar: gender Fem; animacy Inan; countability Mass; number Sing; declension 1
- said: /mu.ˈka/ мука́ (ru-RU)
- forms: муки [Case=Gen, Number=Sing] муки́; муку [Case=Acc, Number=Sing] муку́
  1. [A2] мелкий порошок из размолотых зёрен, из которого пекут хлеб
     - example: Для этого пирога вам понадобится два стакана муки.
     - collocations: пшеничная мука; ржаная мука; кукурузная мука; мука высшего сорта; просеять муку; мешок муки
- relations: confusable мука (NOUN): spelt the same as му́ка, torment, which has the stress on the first syllable
**Lexeme 2: мука**, NOUN
- grammar: gender Fem; animacy Inan; declension 1
- said: /ˈmu.kə/ му́ка (ru-RU)
- forms: муки [Case=Gen, Number=Sing] му́ки; муки [Case=Nom, Number=Plur] му́ки; мук [Case=Gen, Number=Plur]
  1. [B2] сильное физическое или душевное страдание
     - example: Каждый шаг по горной тропе давался ему с мукой.
     - collocations: муки совести; муки творчества; адские муки; терпеть муки; одна мука; не жизнь, а мука; хождение по мукам
- relations: confusable мука (NOUN): spelt the same as мука́, flour, which has the stress on the last syllable

#### Entry B

**Lexeme 1: мука**, NOUN
- grammar: gender Fem; animacy Inan; countability Mass; number Sing; declension 1
- said: /mu.ˈka/ мука́ (ru-RU)
- forms: муки [Case=Gen, Number=Sing] муки́
  1. [A2] мелкий порошок из перемолотого зерна для выпечки и приготовления пищи
     - example: Для этого пирога нужно просеять три стакана пшеничной муки.
     - collocations: пшеничная мука; ржаная мука; просеять муку; обвалять в муке; мука высшего сорта
**Lexeme 2: мука**, NOUN
- grammar: gender Fem; animacy Inan; countability Count; declension 1
- said: /ˈmu.kə/ му́ка (ru-RU)
- forms: муки [Case=Gen, Number=Sing] му́ки; муки [Case=Nom, Number=Plur] му́ки; мук [Case=Gen, Number=Plur]
  1. [B2] сильное физическое или душевное страдание, которое трудно выносить
     - example: Ожидание результатов экзамена превратилось для него в настоящую муку.
     - collocations: душевные муки; муки совести; испытывать муки; обречь на муки; сплошная мука

### 3. печь

#### Entry A

**Lexeme 1: печь**, NOUN
- grammar: gender Fem; animacy Inan; countability Count; declension 3
- said: /ˈpʲetɕ/ печь (ru-RU)
- forms: печи [Case=Gen, Number=Sing] пе́чи; печи [Case=Nom, Number=Plur] пе́чи; печей [Case=Gen, Number=Plur] пече́й; печи [Case=Loc, Number=Sing] печи́ (after в and на: в печи́, but о пе́чи)
  1. [B1] устройство из кирпича или металла для отопления дома и приготовления еды
     - example: Зимой мы каждое утро топим печь сухими дровами.
     - collocations: топить печь; растопить печь; русская печь; лежать на печи
  2. [B1] устройство для нагрева или обработки чего-либо высокой температурой
     - example: Разогрей суп в микроволновой печи, он совсем остыл.
     - collocations: микроволновая печь; доменная печь; плавильная печь
**Lexeme 2: печь**, VERB
- grammar: aspect Imp; valency Both; conjugation 1
- said: /ˈpʲetɕ/ печь (ru-RU)
- forms: пеку [Tense=Pres, Person=1, Number=Sing, VerbForm=Fin, Mood=Ind] пеку́; печёшь [Tense=Pres, Person=2, Number=Sing, VerbForm=Fin, Mood=Ind] печёшь; пекут [Tense=Pres, Person=3, Number=Plur, VerbForm=Fin, Mood=Ind] пеку́т; пёк [Tense=Past, Gender=Masc, Number=Sing, VerbForm=Fin, Mood=Ind]; пекла [Tense=Past, Gender=Fem, Number=Sing, VerbForm=Fin, Mood=Ind] пекла́; пеки [Mood=Imp, Person=2, Number=Sing, VerbForm=Fin] пеки́
  1. [A2] готовить еду сухим жаром в духовке или на углях
     - example: По выходным бабушка всегда печёт нам пироги с капустой.
     - frames: печь что; печь кому что
     - collocations: печь пироги; печь хлеб; печь блины; печь торт; печь картошку
     - grammar: valency Tr
  2. [B2] сильно жечь своими горячими лучами
     - example: В полдень солнце печёт так, что невозможно выйти на улицу.
     - collocations: солнце печёт
     - grammar: valency Intr; note said of the sun; often impersonal: печёт
- relations: aspect_partner испечь (VERB), for sense 1 only

#### Entry B

**Lexeme 1: печь**, NOUN
- grammar: gender Fem; animacy Inan; countability Count; declension 3
- said: /ˈpʲetɕ/ печь (ru-RU)
- forms: печи [Case=Gen, Number=Sing] пе́чи; печи [Case=Loc, Number=Sing] печи́ (after в and на (в печи́, на печи́)); печи [Case=Nom, Number=Plur] пе́чи; печей [Case=Gen, Number=Plur] пече́й
  1. [A2] устройство из кирпича или металла для отопления помещения и приготовления пищи
     - example: Зимой бабушка каждый вечер топит большую русскую печь.
     - collocations: топить печь; растопить печь; русская печь; микроволновая печь; газовая печь; электрическая печь
  2. [B2] промышленное сооружение для нагревания или плавки материалов при высокой температуре
     - example: На заводе металл плавят в огромной доменной печи.
     - collocations: доменная печь; плавильная печь
**Lexeme 2: печь**, VERB
- grammar: aspect Imp; valency Both; conjugation 1
- said: /ˈpʲetɕ/ печь (ru-RU)
- forms: пеку [Tense=Pres, Person=1, Number=Sing, VerbForm=Fin, Mood=Ind] пеку́; печёшь [Tense=Pres, Person=2, Number=Sing, VerbForm=Fin, Mood=Ind] печёшь; пекут [Tense=Pres, Person=3, Number=Plur, VerbForm=Fin, Mood=Ind] пеку́т; пёк [Tense=Past, Gender=Masc, Number=Sing, VerbForm=Fin, Mood=Ind]; пекла [Tense=Past, Gender=Fem, Number=Sing, VerbForm=Fin, Mood=Ind] пекла́; пекло [Tense=Past, Gender=Neut, Number=Sing, VerbForm=Fin, Mood=Ind] пекло́; пекли [Tense=Past, Number=Plur, VerbForm=Fin, Mood=Ind] пекли́; пеки [Mood=Imp, Person=2, Number=Sing, VerbForm=Fin] пеки́
  1. [A2] готовить пищу из теста в горячей духовке или на сковороде
     - example: По выходным мы часто печём яблочный пирог для всей семьи.
     - frames: печь что
     - collocations: печь хлеб; печь пироги; печь блины; печь торт
     - grammar: valency Tr
  2. [B2] сильно греть, обжигать жаром или горячими лучами
     - example: В июле солнце печёт так сильно, что трудно выходить на улицу.
     - grammar: valency Intr, mainly
- relations: aspect_partner испечь (VERB), for sense 1 only

### 4. три

#### Entry A

**Lexeme 1: три**, NUM
- grammar: note In the nominative and inanimate accusative the noun after it is genitive singular: три книги.
- said: /ˈtrʲi/ три (ru-RU)
- forms: трёх [Case=Gen,Loc]; трём [Case=Dat]; тремя [Case=Ins] тремя́
  1. [A1] число, на единицу большее двух
     - example: Мы прожили в этом маленьком городе три года.
     - frames: три кого/чего
     - collocations: три раза; в три часа; три четверти; раз, два, три

#### Entry B

**Lexeme 1: три**, NUM
- grammar: note takes genitive singular of nouns in nominative and accusative
- said: /ˈtrʲi/ три (ru-RU)
- forms: трёх [Case=Gen,Loc]; трём [Case=Dat]; тремя [Case=Ins] тремя́
  1. [A1] число и количество, следующее сразу за двумя
     - example: На столе лежат три свежих яблока и одна груша.
  2. [A2] удовлетворительная школьная оценка по пятибалльной системе
     - example: Он получил три по физике и решил пересдать экзамен.
     - collocations: получить три; поставить три

### 5. кофе

#### Entry A

**Lexeme 1: кофе**, NOUN
- grammar: gender Masc; animacy Inan; countability Mass; invariable True; note neuter agreement (вкусное кофе) is accepted in casual speech
- said: /ˈko.fʲɪ/ ко́фе (ru-RU)
  1. [A1] тёмный горячий напиток из обжаренных молотых зёрен тропического дерева
     - example: По утрам я обычно пью крепкий кофе без сахара.
     - collocations: чёрный кофе; кофе с молоком; крепкий кофе; варить кофе; заварить кофе; пить кофе; чашка кофе; сварить кофе
  2. [A2] обжаренные зёрна тропического дерева или порошок из них
     - example: Не забудь купить в магазине пачку молотого кофе.
     - collocations: молотый кофе; кофе в зёрнах; растворимый кофе; молоть кофе; пачка кофе

#### Entry B

**Lexeme 1: кофе**, NOUN
- grammar: gender Masc; animacy Inan; countability Mass; invariable True; note traditionally masculine; neuter is also used in informal speech
- said: /ˈko.fʲɪ/ ко́фе (ru-RU)
  1. [A1] горячий тёмный напиток из обжаренных и молотых зёрен тропического растения
     - example: По утрам я обычно пью крепкий чёрный кофе без сахара.
     - collocations: чёрный кофе; крепкий кофе; кофе с молоком; варить кофе; пить кофе; чашка кофе
  2. [A2] обжаренные зёрна или порошок, из которых готовят этот напиток
     - example: В магазине продаётся свежий молотый кофе и кофе в зёрнах.
     - collocations: молотый кофе; растворимый кофе; кофе в зёрнах; молоть кофе

### 6. человек

#### Entry A

**Lexeme 1: человек**, NOUN
- grammar: gender Masc; animacy Anim; countability Count; declension 2; irregular True; note plural is formed from another stem: люди
- said: /tɕɪ.lɐ.ˈvʲek/ челове́к (ru-RU)
- forms: человека [Case=Gen, Number=Sing] челове́ка; люди [Case=Nom, Number=Plur] лю́ди; людей [Case=Gen, Number=Plur] люде́й; человек [Case=Gen, Number=Plur] челове́к (after numbers and сколько, несколько: пять человек); людьми [Case=Ins, Number=Plur] людьми́
  1. [A1] живое существо, обладающее разумом и речью
     - example: В соседней комнате сидел незнакомый человек в сером пальто.
     - collocations: молодой человек; пожилой человек; простой человек; права человека; каждый человек
  2. [A2] личность с определёнными чертами характера и поведения
     - example: Мой дед был честным и очень добрым человеком.
     - collocations: настоящий человек; близкий человек; свой человек; человек слова; стать человеком
  3. [C2] слуга в богатом доме или работник трактира
     - example: Эй, человек, подай-ка нам ещё горячего чаю!
     - labels: time archaic

#### Entry B

**Lexeme 1: человек**, NOUN
- grammar: gender Masc; animacy Anim; countability Count; declension 2; irregular True
- said: /tɕɪ.lɐ.ˈvʲek/ челове́к (ru-RU)
- forms: человека [Case=Gen, Number=Sing] челове́ка; люди [Case=Nom, Number=Plur] лю́ди; людей [Case=Gen, Number=Plur] люде́й; людьми [Case=Ins, Number=Plur] людьми́; человек [Case=Gen, Number=Plur] челове́к (after numerals and quantifiers (пять человек))
  1. [A1] живое существо, обладающее разумом и речью; отдельная личность
     - example: Каждый человек имеет право на образование и свободу.
     - collocations: молодой человек; пожилой человек; деловой человек; близкий человек; знакомый человек; настоящий человек

### 7. год

#### Entry A

**Lexeme 1: год**, NOUN
- grammar: gender Masc; animacy Inan; countability Count; declension 2
- said: /ˈɡot/ год (ru-RU)
- forms: года [Case=Gen, Number=Sing] го́да; году [Case=Loc, Number=Sing] году́ (after в and на: в году́, but о го́де); годы [Case=Nom, Number=Plur] го́ды; года [Case=Nom, Number=Plur] года́; годов [Case=Gen, Number=Plur] годо́в; лет [Case=Gen, Number=Plur] (after numbers from five and quantifiers: пять лет)
  1. [A1] промежуток времени продолжительностью в двенадцать месяцев
     - example: Прошлый год был очень удачным для нашей семьи.
     - collocations: Новый год; учебный год; високосный год; круглый год; из года в год; прошлый год; следующий год
  2. [A2] определённый период жизни человека или историческая эпоха
     - example: Школьные годы навсегда остались в моей памяти.
     - collocations: школьные годы; молодые годы; в последние годы; с годами
     - grammar: number Plur

#### Entry B

**Lexeme 1: год**, NOUN
- grammar: gender Masc; animacy Inan; countability Count; declension 2
- said: /ˈɡot/ год (ru-RU)
- forms: года [Case=Gen, Number=Sing] го́да; году [Case=Loc, Number=Sing] году́ (after в: в этом году́, but о го́де); годы [Case=Nom, Number=Plur] го́ды; года [Case=Nom, Number=Plur] года́ (colloquial, mostly of age: года́ не те); лет [Case=Gen, Number=Plur] (after numbers and words of quantity: пять лет, много лет); годов [Case=Gen, Number=Plur] годо́в (of decades and periods: 90-х годо́в); годам [Case=Dat, Number=Plur] года́м
  1. [A1] промежуток времени в двенадцать месяцев
     - example: Мы живём в этом городе уже почти три года.
     - collocations: в этом году; в прошлом году; в следующем году; Новый год; круглый год; из года в год; год за годом; високосный год; через год; каждый год
  2. [A2] установленный период учёбы или работы от начала до конца
     - example: Учебный год в наших школах начинается первого сентября.
     - collocations: учебный год; финансовый год; отчётный год
  3. [B1] период времени в жизни человека или в истории
     - example: В годы войны мой дед работал на большом заводе.
     - frames: в годы чего
     - collocations: девяностые годы; школьные годы; студенческие годы; лучшие годы; с годами
     - grammar: number Plur
  4. [B2] возраст человека, обычно уже немолодой
     - example: В твои годы я уже работал и жил отдельно.
     - collocations: в годах; не по годам; годы не те
     - grammar: number Plur

### 8. нравиться

#### Entry A

**Lexeme 1: нравиться**, VERB
- grammar: aspect Imp; valency Intr; conjugation 2
- said: /ˈnra.vʲɪ.tsə/ нра́виться (ru-RU)
- forms: нравлюсь [Tense=Pres, Person=1, Number=Sing, VerbForm=Fin, Mood=Ind] нра́влюсь; нравишься [Tense=Pres, Person=2, Number=Sing, VerbForm=Fin, Mood=Ind] нра́вишься; нравятся [Tense=Pres, Person=3, Number=Plur, VerbForm=Fin, Mood=Ind] нра́вятся; нравился [Tense=Past, Gender=Masc, Number=Sing, VerbForm=Fin, Mood=Ind] нра́вился; нравилась [Tense=Past, Gender=Fem, Number=Sing, VerbForm=Fin, Mood=Ind] нра́вилась; нравься [Mood=Imp, Person=2, Number=Sing, VerbForm=Fin]
  1. [A1] вызывать у кого-либо приятное чувство, симпатию, быть по вкусу
     - example: Мне очень нравится гулять по вечерам в старом парке.
     - frames: нравиться кому; кому нравится + инф.
     - collocations: очень нравиться; больше всего нравиться; не нравиться
     - grammar: note the person who likes is in the dative; the thing liked is the subject
- relations: aspect_partner понравиться (VERB)

#### Entry B

**Lexeme 1: нравиться**, VERB
- grammar: aspect Imp; valency Intr; conjugation 2; reflexive True
- said: /ˈnra.vʲi.tsə/ нра́виться (ru-RU)
- forms: нравлюсь [Tense=Pres, Person=1, Number=Sing, VerbForm=Fin, Mood=Ind] нра́влюсь; нравишься [Tense=Pres, Person=2, Number=Sing, VerbForm=Fin, Mood=Ind] нра́вишься; нравятся [Tense=Pres, Person=3, Number=Plur, VerbForm=Fin, Mood=Ind] нра́вятся; нравился [Tense=Past, Gender=Masc, Number=Sing, VerbForm=Fin, Mood=Ind] нра́вился; нравилась [Tense=Past, Gender=Fem, Number=Sing, VerbForm=Fin, Mood=Ind] нра́вилась; нравься [Mood=Imp, Person=2, Number=Sing, VerbForm=Fin] нра́вься
  1. [A1] вызывать у кого-либо приятное чувство, симпатию или одобрение
     - example: Мне очень нравится гулять по этому тихому парку ранним утром.
     - frames: нравиться кому; нравиться кому + инф.
- relations: aspect_partner понравиться (VERB)

### 9. блин

#### Entry A

**Lexeme 1: блин**, NOUN
- grammar: gender Masc; animacy Inan; countability Count; declension 2
- said: /ˈblʲin/ блин (ru-RU)
- forms: блина [Case=Gen, Number=Sing] блина́; блины [Case=Nom, Number=Plur] блины́; блинов [Case=Gen, Number=Plur] блино́в
  1. [A2] тонкая круглая лепёшка из жидкого теста, поджаренная на сковороде
     - example: По воскресеньям бабушка всегда печёт нам блины на завтрак.
     - frames: блин с чем
     - collocations: печь блины; блины со сметаной; блины с икрой; первый блин комом
  2. [C1] плоский металлический диск, который надевают на гриф штанги
     - example: Он повесил на штангу ещё два тяжёлых блина.
     - labels: formality informal
**Lexeme 2: блин**, INTJ
- said: /ˈblʲin/ блин (ru-RU)
  1. [B1] используется для выражения досады, раздражения или удивления
     - example: Блин, я опять забыл ключи от квартиры дома!
     - labels: formality informal, attitude euphemistic

#### Entry B

**Lexeme 1: блин**, NOUN
- grammar: gender Masc; animacy Inan; countability Count; declension 2
- said: /ˈblʲin/ блин (ru-RU)
- forms: блина [Case=Gen, Number=Sing] блина́; блины [Case=Nom, Number=Plur] блины́; блинов [Case=Gen, Number=Plur] блино́в
  1. [A2] тонкая круглая лепёшка из жидкого теста, испечённая на сковороде
     - example: На завтрак бабушка испекла тонкие блины со сметаной и вареньем.
     - collocations: печь блины; жарить блины; блины с начинкой; блины со сметаной; первый блин комом
  2. [B2] тяжёлый плоский металлический диск, который надевают на штангу
     - example: Спортсмен добавил на штангу ещё два тяжёлых блина.
     - collocations: блин для штанги
     - labels: formality informal
**Lexeme 2: блин**, INTJ
- said: /ˈblʲin/ блин (ru-RU)
  1. [B1] используется для выражения досады, удивления или разочарования
     - example: Блин, я опять забыл ключи от квартиры дома.
     - labels: formality informal, attitude euphemistic

### 10. нельзя

#### Entry A

**Lexeme 1: нельзя**, ADV
- grammar: position Pred
- said: /nʲɪlʲ.ˈzʲa/ нельзя́ (ru-RU)
  1. [A1] не разрешается, запрещено совершать какое-либо действие
     - example: В этом зале нельзя громко разговаривать и снимать на камеру.
     - frames: нельзя + инф.; кому нельзя + инф.
     - opposites: можно
  2. [A2] невозможно, нет возможности совершить какое-либо действие
     - example: В такую сильную метель нельзя выйти из дома без тёплой куртки.
     - frames: нельзя + инф.; кому нельзя + инф.
     - opposites: можно

#### Entry B

**Lexeme 1: нельзя**, ADV
- grammar: position Pred; invariable True; note predicative; the person is in the dative, the action an infinitive
- said: /nʲɪlʲ.ˈzʲa/ нельзя́ (ru-RU)
  1. [A1] не разрешается, не позволено делать что-либо
     - example: Детям нельзя смотреть этот фильм без родителей.
     - frames: нельзя + инф.; кому нельзя + инф.; нельзя ли + инф.
     - collocations: здесь нельзя курить; так нельзя; нельзя ли потише
     - opposites: можно
  2. [A2] невозможно, нет возможности сделать что-либо
     - example: Этот старый замок нельзя открыть без ключа.
     - frames: нельзя + инф.; кому нельзя + инф.; нельзя не + инф.
     - collocations: как нельзя лучше; нельзя не признать; нельзя сказать
     - opposites: можно
