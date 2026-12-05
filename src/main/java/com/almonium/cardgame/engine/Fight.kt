package com.almonium.cardgame.engine

// "A fight, step by step" and "Losing a fight" from the rulebook.

private const val BEFORE = 0
private const val DOUBLE_DOWN = 1
private const val ACTIONS = 2
private const val ROUGH_DRAFT = 3
private const val COMPARE = 4
private const val SAUCER = 5
private const val WIN = 10
private const val WIN_TREASURE = 11
private const val WIN_AFTER = 12
private const val WIN_END = 13
private const val LOSE = 20
private const val LOSE_END = 21
private const val END = 30

internal fun Run.inFight(seat: Int): Boolean = s.fight?.let { it.fighter == seat || it.helpers.any { h -> h.seat == seat } } ?: false

internal fun Run.fightSeats(): List<Int> = listOf(f.fighter) + f.helpers.map { it.seat }

internal fun Run.enhancerEffect(card: Int): Effect? = def(card).effects.firstOrNull { it.id == "enhance_monster" }

internal fun Run.monsterLevel(m: MonsterInFight): Int = (m.level ?: 0) + m.enhancers.sumOf { enhancerEffect(it)?.int("level") ?: 0 }

internal fun Run.monsterTreasure(m: MonsterInFight): Int {
    val effects = m.enhancers.mapNotNull { enhancerEffect(it) }
    val floor = effects.maxOfOrNull { it.int("min_treasure") } ?: 0
    return maxOf(m.treasure + effects.sumOf { it.int("treasure") }, floor, 0)
}

internal fun Run.fighterTotal(): Int {
    val fight = f
    val levelOnly = fight.monsters.any { it.has("level_only") }
    val noGear = levelOnly || fight.monsters.any { it.has("no_gear") }
    var total = 0
    for (seat in fightSeats()) {
        val times = if (seat == fight.fighter && fight.stuntDouble) 2 else 1
        total += times * (p(seat).level + if (noGear) 0 else gearBonus(seat))
    }
    if (!levelOnly) total += fight.modifiers.filter { it.side == Side.FIGHTER }.sumOf { it.amount }
    total += fightStatus(fight.fighter, "fight_modifier")?.amount ?: 0
    return total
}

internal fun Run.monsterTotal(): Int {
    val fight = f
    val seats = fightSeats()
    var total = fight.modifiers.filter { it.side == Side.MONSTERS }.sumOf { it.amount }
    for (m in fight.monsters) {
        total += monsterLevel(m)
        for (a in m.abilities) {
            when (a.id) {
                "bonus_against" -> if (seats.any { holds(it, a.str("role") ?: "") }) total += a.int("amount")
                "hates_company" -> if (fight.helpers.isNotEmpty()) total += a.int("amount")
                "grudge" -> if (p(fight.fighter).counter("lost_" + m.def) > 0) total += a.int("amount")
            }
        }
    }
    return total
}

internal fun Run.totals() {
    if (s.fight == null) return
    emit("totals_changed", "fighters" to fighterTotal(), "monsters" to monsterTotal())
}

internal fun Run.makeMonster(
    card: Int,
    key: Int,
    addedBy: Int?,
    opened: Boolean,
    fighterPower: Int,
): MonsterInFight {
    val d = def(card)
    val returns = s.sequelReturns[card] ?: 0
    val level =
        when (d.levelRule) {
            "fighter_total_power" -> fighterPower
            "die_times_three" -> null
            else -> (d.level ?: 0) + returns * cfg.sequelLevel
        }
    return MonsterInFight(
        key = key,
        card = card,
        def = d.id,
        level = level,
        treasure = d.treasure + returns * cfg.sequelTreasure,
        levelsWon = d.levelsWon,
        abilities = d.abilities,
        addedBy = addedBy,
        openedThisTurn = opened,
    )
}

internal fun Run.startFight(
    fighter: Int,
    card: Int,
    winEligible: Boolean,
    noLevel: Boolean,
    turnFight: Boolean,
    opened: Boolean,
) {
    detach(card)
    val monster = makeMonster(card, 0, null, opened, p(fighter).level + gearBonus(fighter))
    s =
        s.copy(
            fights = s.fights + 1,
            fight =
                FightState(
                    fighter = fighter,
                    monsters = listOf(monster),
                    winEligible = winEligible,
                    noLevel = noLevel,
                    turnFight = turnFight,
                    toAct = fighter,
                ),
        )
    emit("fight_started", "fighter" to fighter, "card" to card, "def" to monster.def)
    totals()
    push(Task(TaskKind.FIGHT, seat = fighter, card = card))
}

internal fun Run.addMonster(
    card: Int,
    by: Int,
) {
    val power = fighterTotal()
    detach(card)
    setF { it.copy(monsters = it.monsters + makeMonster(card, it.nextKey, by, false, power), nextKey = it.nextKey + 1) }
    markMonsterSide(by)
    emit("monster_added", "card" to card, "def" to s.cards[card], "by" to by)
    totals()
}

/** A monster played from hand: added to the fight, or thrown at a monster to remove it. */
internal fun Run.playMonster(
    seat: Int,
    a: Action,
) {
    val card = a.card!!
    if (a.option == "defend") {
        val target = f.monsters.firstOrNull { it.key == a.targets?.monster }
        discard(card)
        if (target != null) removeMonster(target, "defended")
    } else {
        addMonster(card, seat)
    }
}

internal fun Run.removeMonster(
    m: MonsterInFight,
    reason: String,
) {
    m.enhancers.forEach { discard(it) }
    setF { it.copy(monsters = it.monsters.filter { other -> other.key != m.key }) }
    if (!m.isCopy) discard(m.card)
    emit("monster_removed", "def" to m.def, "reason" to reason)
    if (f.monsters.isEmpty()) setF { it.copy(over = "empty") } else totals()
}

/** True while a win in this fight could take the fighter to the winning level. */
internal fun Run.fightForTheWin(): Boolean {
    val fight = f
    return fight.winEligible && !fight.noLevel && p(fight.fighter).level + cfg.maxLevelsPerFight + 1 >= cfg.winLevel
}

internal fun Run.helperRoom(candidate: Int): Boolean {
    val fight = f
    if (fight.monsters.any { it.has("no_helper") } || fightStatus(fight.fighter, "no_help") != null) return false
    if (rule("unlimited_helpers") || fight.helpers.isEmpty()) return true
    return fight.helpers.size == 1 && (holds(candidate, "agent") || holds(fight.helpers[0].seat, "agent"))
}

internal fun Run.fightActions(seat: Int): List<Action> {
    val fight = f
    val out = ArrayList<Action>()
    val isFighter = seat == fight.fighter
    val helper = fight.helpers.firstOrNull { it.seat == seat }
    val inside = isFighter || helper != null
    val cap = if (inside) cfg.capFighter else cfg.capOthers
    val canPlay = (fight.cardsPlayed[seat] ?: 0) < cap
    val monsterSide = !rule("no_cards_on_monster_side") && helper?.noReward != true
    val levelOnly = fight.monsters.any { it.has("level_only") }
    val oneShots =
        !rule("no_one_shots") &&
            fight.monsters.none { it.has("no_one_shots") } &&
            !(isFighter && fightStatus(seat, "no_one_shots") != null)
    val others = clockwise(seat).drop(1)

    if (canPlay) {
        for (card in distinctByDef(p(seat).hand)) {
            val d = def(card)
            when (d.type) {
                CardType.SPECIAL -> {
                    when {
                        d.subtype == "one_shot" -> {
                            if (!oneShots) continue
                            val bonus = d.effects.firstOrNull { it.id == "fight_bonus" }
                            if (bonus != null) {
                                val soloOnly = bonus.str("condition") == "fighter_has_no_helper"
                                if (!levelOnly && (!soloOnly || fight.helpers.isEmpty())) {
                                    out += Action("play_card", card = card, targets = Targets(side = "fighter"))
                                }
                                if (bonus.str("side") == "either" && monsterSide) {
                                    out += Action("play_card", card = card, targets = Targets(side = "monsters"))
                                }
                            } else if (d.script("second_draft")) {
                                fight.modifiers.filter { it.by == seat }.forEach {
                                    out += Action("play_card", card = card, targets = Targets(card = it.source))
                                }
                            }
                        }

                        d.subtype == "enhancer" -> {
                            val raises = (enhancerEffect(card)?.int("level") ?: 0) > 0
                            if (!raises || monsterSide) {
                                fight.monsters.forEach { out += Action("play_card", card = card, targets = Targets(monster = it.key)) }
                            }
                        }

                        d.script("cameo") -> {
                            if (monsterSide) {
                                distinctByDef(p(seat).hand.filter { def(it).type == CardType.MONSTER }).forEach {
                                    out += Action("play_card", card = card, targets = Targets(card = it))
                                }
                            }
                        }

                        d.script("double_booking") -> {
                            if (monsterSide) {
                                fight.monsters.filter { !it.isCopy }.forEach {
                                    out += Action("play_card", card = card, targets = Targets(monster = it.key))
                                }
                            }
                        }

                        d.script("stunt_double") -> {
                            if (isFighter && !fight.stuntDouble) out += Action("play_card", card = card)
                        }

                        d.script("understudy") -> {
                            if (isFighter && !fightForTheWin()) {
                                others.filter { !inFight(it) }.forEach {
                                    out +=
                                        Action("play_card", card = card, targets = Targets(seat = it))
                                }
                            }
                        }

                        d.script("lost_the_plot") -> {
                            fight.helpers.filter { it.seat != seat }.forEach {
                                out += Action("play_card", card = card, targets = Targets(seat = it.seat))
                            }
                        }

                        else -> {
                            out += anyTimePlays(seat, card, false)
                        }
                    }
                }

                CardType.CURSE -> {
                    if (d.isJunk || rule("no_curses") || d.script("reprint")) continue
                    if (d.script("group_project")) {
                        if (isFighter && !fightForTheWin()) {
                            others.filter { !inFight(it) && helperRoom(it) }.forEach {
                                out += Action("play_card", card = card, targets = Targets(seat = it))
                            }
                        }
                        continue
                    }
                    for (target in others) {
                        if (inFight(target) && !monsterSide) continue
                        out += Action("play_card", card = card, targets = Targets(seat = target))
                    }
                }

                CardType.MONSTER -> {
                    val joins = d.has("stowaway") || fight.monsters.any { cat[it.def].genre == d.genre }
                    if (joins && monsterSide) out += Action("play_card", card = card, option = "add")
                    val level = d.level
                    if (inside && level != null && !d.has("untameable")) {
                        fight.monsters.filter { it.level != null && monsterLevel(it) <= level }.forEach {
                            out += Action("play_card", card = card, option = "defend", targets = Targets(monster = it.key))
                        }
                    }
                }

                else -> {}
            }
        }
        out += roleActions(seat)
    }

    val costs = distinctByDef(spendable(seat))
    if (isFighter && holds(seat, "critic") && (fight.abilityUses["critic"] ?: 0) < 3) {
        costs.forEach { out += Action("use_ability", role = "critic", ability = "bonus", cost = listOf(it)) }
    }
    if (isFighter && holds(seat, "poet") && spendable(seat).size >= 3) {
        fight.monsters.forEach { out += Action("use_ability", role = "poet", ability = "charm", targets = Targets(monster = it.key)) }
    }
    if (holds(seat, "editor")) {
        for (enhancer in fight.monsters.flatMap { it.enhancers }) {
            costs.forEach {
                out +=
                    Action("use_ability", role = "editor", ability = "cancel", cost = listOf(it), targets = Targets(card = enhancer))
            }
        }
    }
    out += abilityActions(seat)

    if (isFighter) {
        val pot = fight.monsters.sumOf { monsterTreasure(it) }
        val shares = listOf(0, 1, pot / 2, pot).filter { it <= pot }.distinct()
        for (other in others) {
            if (inFight(other) || !helperRoom(other) || (fight.asked[other] ?: 0) >= cfg.asksPerSeat) continue
            shares.forEach { out += Action("ask_help", seat = other, deal = Deal(it)) }
        }
    }
    out += Action.PASS
    return out
}

internal fun Run.useFightAbility(
    seat: Int,
    a: Action,
) {
    when (a.ability) {
        "bonus" -> {
            payCost(seat, a.cost)
            setF {
                it.copy(
                    modifiers = it.modifiers + Modifier(-1, Side.FIGHTER, 1, seat),
                    abilityUses = it.abilityUses + ("critic" to (it.abilityUses["critic"] ?: 0) + 1),
                )
            }
            totals()
        }

        "charm" -> {
            val target = f.monsters.firstOrNull { it.key == a.targets?.monster } ?: return
            spendable(seat).forEach { discardFrom(seat, it) }
            val treasure = monsterTreasure(target)
            removeMonster(target, "charmed")
            drawTreasure(seat, treasure, false)
        }

        "cancel" -> {
            payCost(seat, a.cost)
            val card = a.targets!!.card!!
            discard(card)
            emit("card_cancelled", "card" to card, "def" to s.cards[card], "seat" to seat)
            totals()
        }
    }
}

private fun Run.beforeFightActions(t: Task): List<Action> {
    val fight = f
    val seat = fight.fighter
    val monster = fight.monsters.first()
    val out = ArrayList<Action>()
    val pass = monster.abilities.any { it.id == "spares" && it.str("mode") == "lets_pass" && holds(seat, it.str("role") ?: "") }
    if (pass) out += Action("choose", option = "pass")
    monster.ability("toll")?.let { toll ->
        cover(seat, toll.int("gold"), null)?.let { out += Action("pay_gold", cards = it, forCard = monster.card) }
    }
    if (!monster.has("untameable")) {
        hasInHand(seat, "tame")?.let { out += Action("play_card", card = it) }
        if (gearCard(seat, "saucer_of_milk") != null && !s.turnFlags.saucerUsed) out += Action("use_ability", ability = "saucer")
    }
    return out
}

internal fun Run.stepFight(t: Task) {
    val fight = f
    if (fight.over != null && t.step < END) {
        setTop(t.copy(step = END))
        return
    }
    when (t.step) {
        BEFORE -> {
            val options = beforeFightActions(t)
            if (options.isEmpty()) {
                setTop(t.copy(step = DOUBLE_DOWN))
            } else {
                val kind = if (options.all { it.type == "pay_gold" }) DecisionKind.PAY_TOLL else DecisionKind.PASS_OR_FIGHT
                ask(fight.fighter, kind, options + Action("choose", option = "fight"), mapOf("monster" to fight.monsters.first().def))
            }
        }

        SAUCER -> {
            if (s.lastRoll >= 5) {
                toHand(fight.fighter, fight.monsters.first().card)
                setF { it.copy(over = "tamed") }
            } else {
                setTop(t.copy(step = BEFORE))
            }
        }

        DOUBLE_DOWN -> {
            ask(
                fight.fighter,
                DecisionKind.DOUBLE_DOWN,
                listOf(Action("double_down", declare = false), Action("double_down", declare = true)),
            )
        }

        ACTIONS -> {
            if (fight.step != "actions") setF { it.copy(step = "actions") }
            if (fight.passesInARow >= n) {
                setF { it.copy(step = "decided") }
                setTop(t.copy(step = ROUGH_DRAFT))
                return
            }
            val seat = fight.toAct
            val actions = fightActions(seat)
            if (actions.size == 1) {
                setF { it.copy(passesInARow = it.passesInARow + 1, toAct = left(seat)) }
            } else {
                ask(seat, DecisionKind.FIGHT_ACTION, actions)
            }
        }

        ROUGH_DRAFT -> {
            val unknown = fight.monsters.firstOrNull { it.level == null }
            if (unknown == null) {
                setTop(t.copy(step = COMPARE))
            } else if (t.n == 1) {
                setTop(t.copy(n = 0))
                setF { fi -> fi.copy(monsters = fi.monsters.map { if (it.key == unknown.key) it.copy(level = s.lastRoll * 3) else it }) }
                totals()
            } else {
                setTop(t.copy(n = 1))
                push(Task(TaskKind.ROLL, seat = fight.fighter, tag = "rough_draft"))
            }
        }

        COMPARE -> {
            val ours = fighterTotal()
            val theirs = monsterTotal()
            val won = ours > theirs || (ours == theirs && fightSeats().any { holds(it, "critic") })
            setTop(t.copy(step = if (won) WIN else LOSE))
        }

        WIN -> {
            win(t)
        }

        WIN_TREASURE -> {
            winTreasure(t)
        }

        WIN_AFTER -> {
            winAfter(t)
        }

        WIN_END -> {
            for (m in fight.monsters.filter { !it.isCopy }) {
                val sequel = m.ability("sequel") ?: continue
                val returns = s.sequelReturns[m.card] ?: 0
                if (returns >= sequel.int("max_returns", 3)) continue
                m.enhancers.forEach { discard(it) }
                detach(m.card)
                val at = rand(s.bookDeck.size + 1)
                s =
                    s.copy(
                        bookDeck = s.bookDeck.take(at) + m.card + s.bookDeck.drop(at),
                        sequelReturns = s.sequelReturns + (m.card to returns + 1),
                    )
                emit("card_moved", "card" to m.card, "def" to m.def, "to" to "book_deck")
            }
            setTop(t.copy(step = END))
        }

        LOSE -> {
            emit("fight_lost", "fighter" to fight.fighter, "fighters" to fighterTotal(), "monsters" to monsterTotal())
            for (seat in fight.monsterSideSeats.filter { !inFight(it) }) {
                drawTreasure(seat, cfg.sabotageTreasure, false)
                bump(seat, "backed_monster")
            }
            for (seat in fightSeats()) fight.monsters.forEach { bump(seat, "lost_" + it.def) }
            setTop(t.copy(step = LOSE_END))
            for (seat in fightSeats().reversed()) {
                push(Task(TaskKind.RUN, seat = seat, ids = fight.monsters.map { it.key }))
            }
        }

        LOSE_END -> {
            for (m in fight.monsters.filter { !it.isCopy }) {
                val returns = s.nextInLineReturns[m.card] ?: 0
                if (cat[m.def].penalty.any { it.id == "monster_to_deck_top" } && returns < cfg.nextInLineReturns) {
                    m.enhancers.forEach { discard(it) }
                    detach(m.card)
                    s = s.copy(bookDeck = listOf(m.card) + s.bookDeck, nextInLineReturns = s.nextInLineReturns + (m.card to returns + 1))
                    emit("card_moved", "card" to m.card, "def" to m.def, "to" to "book_deck_top")
                }
            }
            setTop(t.copy(step = END))
        }

        END -> {
            endFight()
        }
    }
}

private fun Run.endFight() {
    val fight = f
    pop()
    for (m in fight.monsters) {
        m.enhancers.forEach { discard(it) }
        if (!m.isCopy) discard(m.card)
    }
    val fought = fight.over == null || fight.over == "empty"
    if (fight.turnFight && fight.over != "tamed") s = s.copy(turnFlags = s.turnFlags.copy(fought = true))
    s = s.copy(fight = null)
    if (fought) {
        val spent = p(fight.fighter).statuses.filter { it.until == "own_next_fight_ends" && it.sinceFight < s.fights }
        spent.forEach { endStatus(fight.fighter, it) }
    }
    emit("fight_ended", "outcome" to (fight.over ?: "resolved"))
}

internal fun Run.answerFight(
    t: Task,
    a: Action,
) {
    val fight = f
    when (t.step) {
        BEFORE -> {
            when (a.type) {
                "choose" -> {
                    if (a.option == "pass") {
                        val monster = fight.monsters.first()
                        setF { it.copy(over = "passed") }
                        drawTreasure(fight.fighter, monsterTreasure(monster), false)
                    } else {
                        setTop(t.copy(step = DOUBLE_DOWN))
                    }
                }

                "pay_gold" -> {
                    a.cards!!.forEach { discardFrom(fight.fighter, it) }
                    emit("gear_changed", "seat" to fight.fighter)
                    setF { it.copy(over = "toll") }
                    enforceSlots(fight.fighter)
                }

                "play_card" -> {
                    startPlay(fight.fighter, a)
                }

                "use_ability" -> {
                    s = s.copy(turnFlags = s.turnFlags.copy(saucerUsed = true))
                    setTop(t.copy(step = SAUCER))
                    push(Task(TaskKind.ROLL, seat = fight.fighter, tag = "saucer"))
                }
            }
        }

        DOUBLE_DOWN -> {
            if (a.declare == true) {
                setF { it.copy(doubleDown = true) }
                emit("double_down", "seat" to fight.fighter)
            }
            setTop(t.copy(step = ACTIONS))
        }

        ACTIONS -> {
            val seat = fight.toAct
            if (a.type == "pass") {
                setF { it.copy(passesInARow = it.passesInARow + 1, toAct = left(seat)) }
                return
            }
            setF { it.copy(passesInARow = 0, toAct = left(seat)) }
            when (a.type) {
                "ask_help" -> {
                    val asked = a.seat!!
                    setF { it.copy(asked = it.asked + (asked to (it.asked[asked] ?: 0) + 1)) }
                    emit("help_asked", "fighter" to seat, "seat" to asked, "treasure" to (a.deal?.treasure ?: 0))
                    push(Task(TaskKind.HELP, seat = asked, from = seat, n = a.deal?.treasure ?: 0))
                }

                else -> {
                    doTable(seat, a)
                }
            }
        }
    }
}

internal fun Run.stepHelp(t: Task) {
    val forced = p(t.seat).status("must_help")
    if (forced != null) {
        pop()
        endStatus(t.seat, forced)
        joinFight(t.seat, 0, true)
        return
    }
    ask(
        t.seat,
        DecisionKind.ANSWER_HELP,
        listOf(Action("answer_help", accept = true), Action("answer_help", accept = false)),
        mapOf("fighter" to t.from, "treasure" to t.n),
    )
}

internal fun Run.answerHelp(
    t: Task,
    a: Action,
) {
    pop()
    if (a.accept == true && s.fight != null && helperRoom(t.seat)) {
        joinFight(t.seat, t.n, false)
    } else {
        emit("help_answered", "seat" to t.seat, "accept" to false)
    }
}

internal fun Run.joinFight(
    seat: Int,
    treasure: Int,
    noReward: Boolean,
) {
    setF { it.copy(helpers = it.helpers + Helper(seat, treasure, noReward)) }
    emit("help_answered", "seat" to seat, "accept" to true, "treasure" to treasure)
    totals()
}

private fun Run.win(t: Task) {
    val fight = f
    val fighter = fight.fighter
    emit(
        "fight_won",
        "fighter" to fighter,
        "helpers" to fight.helpers.map { it.seat },
        "fighters" to fighterTotal(),
        "monsters" to monsterTotal(),
    )
    for (m in fight.monsters) {
        cat[m.def].genre?.let { bump(fighter, "beat_$it") }
        if (monsterLevel(m) >= cfg.ignoresWeakMonsterLevel) bump(fighter, "beat_level_14")
        if (m.abilities.any { it.id == "bonus_against" && holds(fighter, it.str("role") ?: "") }) bump(fighter, "beat_enemy")
    }
    if (fight.helpers.isEmpty() && fight.monsters.size >= 2) bump(fighter, "won_alone_vs_two")
    if (fight.monsterSideSeats.any { it != fighter }) bump(fighter, "won_despite_sabotage")
    fight.helpers.forEach { bump(it.seat, "helped_win") }
    setTop(t.copy(step = WIN_TREASURE))
    val choice = fight.monsters.firstNotNullOfOrNull { it.ability("winner_choice") }
    if (choice != null) {
        val options = choice.options().map { Effect("option", mapOf("effects" to it)) }
        push(Task(TaskKind.CHOOSE_ONE, seat = fighter, n = fighter, from = fighter, effects = options))
    }
    if (!fight.noLevel) {
        val levels = minOf(fight.monsters.sumOf { it.levelsWon }, cfg.maxLevelsPerFight) + if (fight.doubleDown) 1 else 0
        gainLevels(fighter, levels, winCeiling(), "fight")
    }
}

/** Level 10 comes only from a fight that includes a monster the fighter opened from the book deck this turn. */
internal fun Run.winCeiling(): Int {
    val fight = s.fight
    return if (fight != null && fight.winEligible && fight.monsters.any { it.openedThisTurn }) cfg.winLevel else cfg.winLevel - 1
}

private fun Run.winTreasure(t: Task) {
    val fight = f
    val fighter = fight.fighter
    setTop(t.copy(step = WIN_AFTER))
    val paid = fight.helpers.filter { !it.noReward }
    val faceUp = fight.helpers.isNotEmpty()
    var pot = 0
    var helpersPot = 0
    for (m in fight.monsters) {
        if (m.has("pays_the_helper") && paid.isNotEmpty()) helpersPot += monsterTreasure(m) else pot += monsterTreasure(m)
    }
    val drawnByFighter = ArrayList<Int>()
    for ((index, helper) in paid.withIndex()) {
        val share = minOf(helper.treasure, pot)
        pot -= share
        val bonus = helpersPot / paid.size + if (index < helpersPot % paid.size) 1 else 0
        drawTreasure(helper.seat, share + bonus, faceUp)
    }
    drawnByFighter += drawTreasure(fighter, pot, faceUp)
    for (g in p(fighter).gear) {
        for (a in def(g.card).abilities.filter { it.id == "extra_treasure" }) {
            val applies =
                when (a.str("condition")) {
                    "beat_monster_of_genre" -> fight.monsters.any { cat[it.def].genre == a.str("genre") }
                    "won_without_helper" -> fight.helpers.isEmpty()
                    else -> false
                }
            if (applies) drawnByFighter += drawTreasure(fighter, a.int("count", 1), faceUp)
        }
    }
    for (helper in paid) if (holds(helper.seat, "agent")) drawTreasure(helper.seat, 1, faceUp)
    val round = (s.turn - 1) / n + 1
    for (seat in clockwise(fighter).drop(1)) {
        if (gearCard(seat, "light_fingers") != null && p(seat).counter("light_fingers_round") != round && drawnByFighter.isNotEmpty()) {
            push(Task(TaskKind.LIGHT_FINGERS, seat = seat, from = fighter, ids = drawnByFighter, n = round))
        }
    }
}

private fun Run.winAfter(t: Task) {
    val fight = f
    val fighter = fight.fighter
    setTop(t.copy(step = WIN_END))
    val lowest = s.players.minOf { it.level }
    for (helper in fight.helpers.filter { !it.noReward }) {
        if (p(helper.seat).level == lowest) gainLevels(helper.seat, 1, cfg.maxLevelFromCards, "underdog")
        if (fight.monsters.any { it.has("shared_glory") }) gainLevels(helper.seat, 1, cfg.maxLevelFromCards, "shared_glory")
    }
    val saboteurs = fight.monsterSideSeats.filter { it != fighter && !inFight(it) }
    if (fight.doubleDown) {
        for (seat in saboteurs) {
            val hand = spendable(seat)
            if (hand.isNotEmpty()) discardFrom(seat, hand[rand(hand.size)])
        }
    }
    hasInHand(fighter, "chain_letter")?.let { push(Task(TaskKind.CHAIN_LETTER, seat = fighter, card = it)) }
    if (saboteurs.isNotEmpty() && hasInHand(fighter, "payback") != null) push(Task(TaskKind.PAYBACK, seat = fighter, ids = saboteurs))
}

// ---- running away ----

internal fun Run.stepRun(t: Task) {
    val remaining = t.ids.filter { key -> f.monsters.any { it.key == key } }
    when {
        remaining.isEmpty() -> {
            pop()
        }

        remaining.size == 1 || f.escapeAll.contains(t.seat) -> {
            setTop(t.copy(ids = remaining.drop(1)))
            push(Task(TaskKind.RUN_ONE, seat = t.seat, n = remaining.first(), from = 0))
        }

        else -> {
            ask(
                t.seat,
                DecisionKind.RUN_ORDER,
                remaining.map { Action("choose", option = it.toString()) },
                mapOf("monsters" to remaining),
            )
        }
    }
}

internal fun Run.answerRun(
    t: Task,
    a: Action,
) {
    val key = a.option!!.toInt()
    setTop(t.copy(ids = t.ids - key))
    push(Task(TaskKind.RUN_ONE, seat = t.seat, n = key, from = 0))
}

internal fun Run.stepRunOne(t: Task) {
    val seat = t.seat
    val m = f.monsters.firstOrNull { it.key == t.n }
    if (m == null) {
        pop()
        return
    }
    when (t.step) {
        0 -> {
            val spared = m.abilities.any { it.id == "spares" && it.str("mode") == "will_not_chase" && holds(seat, it.str("role") ?: "") }
            val ignored = monsterLevel(m) >= cfg.ignoresWeakMonsterLevel && p(seat).level < cfg.ignoresWeakPlayerLevel
            if (seat in f.escapeAll || spared || ignored) {
                escaped(t, m, "no_roll")
                return
            }
            val options = ArrayList<Action>()
            hasInHand(seat, "emergency_exit")?.let { options += Action("play_card", card = it) }
            if (gearCard(seat, "fire_exit_key") != null && p(seat).level > 1) options += Action("use_ability", ability = "fire_exit")
            if (holds(seat, "poet") && t.from < 3) {
                distinctByDef(spendable(seat)).forEach {
                    options +=
                        Action("use_ability", role = "poet", ability = "run_bonus", cost = listOf(it))
                }
            }
            if (options.isEmpty()) {
                setTop(t.copy(step = 1))
            } else {
                ask(seat, DecisionKind.RUN_AWAY, options + Action("choose", option = "roll"), runContext(seat, m, t.from))
            }
        }

        1 -> {
            setTop(t.copy(step = 2))
            val holders = clockwise(seat).drop(1).filter { hasInHand(it, "dead_end") != null }
            if (holders.isNotEmpty()) push(Task(TaskKind.OFFER, ids = holders, tag = "dead_end", n = seat))
        }

        2 -> {
            if (f.deadEnd) {
                setF { it.copy(deadEnd = false) }
                caught(t, m)
            } else {
                setTop(t.copy(step = 3))
                push(Task(TaskKind.ROLL, seat = seat, tag = "run_away"))
            }
        }

        3 -> {
            var bonus = t.from + (if (holds(seat, "ghostwriter")) 1 else 0)
            p(seat).status("run_away_modifier")?.let {
                bonus += it.amount
                endStatus(seat, it)
            }
            val costs = distinctByDef(spendable(seat))
            when {
                s.lastRoll + bonus >= cfg.runAwayTarget -> {
                    escaped(t, m, "roll")
                }

                holds(seat, "ghostwriter") && costs.isNotEmpty() -> {
                    setTop(t.copy(step = 4, m = bonus))
                    ask(
                        seat,
                        DecisionKind.RUN_AWAY,
                        costs.map { Action("use_ability", role = "ghostwriter", ability = "reroll", cost = listOf(it)) } + Action.PASS,
                        mapOf("monster" to m.def, "roll" to s.lastRoll, "need" to cfg.runAwayTarget - bonus),
                    )
                }

                else -> {
                    caught(t, m)
                }
            }
        }

        5 -> {
            if (s.lastRoll + t.m >= cfg.runAwayTarget) escaped(t, m, "reroll") else caught(t, m)
        }
    }
}

/** What the runner is told before a roll: the monster, and the face the die must show or beat. */
private fun Run.runContext(
    seat: Int,
    m: MonsterInFight,
    paid: Int,
): Map<String, Any?> {
    val bonus = paid + (if (holds(seat, "ghostwriter")) 1 else 0) + (p(seat).status("run_away_modifier")?.amount ?: 0)
    return mapOf("monster" to m.def, "bonus" to bonus, "need" to cfg.runAwayTarget - bonus)
}

internal fun Run.answerRunOne(
    t: Task,
    a: Action,
) {
    val seat = t.seat
    if (t.step == 4) {
        if (a.type == "pass") {
            f.monsters.firstOrNull { it.key == t.n }?.let { caught(t, it) } ?: pop()
        } else {
            payCost(seat, a.cost)
            setTop(t.copy(step = 5))
            push(Task(TaskKind.ROLL, seat = seat, tag = "run_away"))
        }
        return
    }
    when (a.type) {
        "choose" -> {
            setTop(t.copy(step = 1))
        }

        "play_card" -> {
            startPlay(seat, a)
        }

        "use_ability" -> {
            if (a.ability == "fire_exit") {
                setF { it.copy(escapeAll = (it.escapeAll + seat).distinct()) }
                loseLevels(seat, 1, "fire_exit_key")
            } else {
                payCost(seat, a.cost)
                setTop(t.copy(from = t.from + 1))
            }
        }
    }
}

private fun Run.escaped(
    t: Task,
    m: MonsterInFight,
    how: String,
) {
    pop()
    emit("escaped", "seat" to t.seat, "def" to m.def, "how" to how)
    bump(t.seat, "ran_away")
    val shot = m.ability("parting_shot")?.effects("effects") ?: emptyList()
    if (shot.isNotEmpty()) push(Task(TaskKind.EFFECTS, seat = t.seat, from = -1, card = m.card, effects = shot))
}

private fun Run.caught(
    t: Task,
    m: MonsterInFight,
) {
    pop()
    emit("caught", "seat" to t.seat, "def" to m.def)
    val penalty = cat[m.def].penalty.filter { it.id != "monster_to_deck_top" }
    if (penalty.isNotEmpty()) push(Task(TaskKind.EFFECTS, seat = t.seat, from = -1, card = m.card, effects = penalty))
    if (t.seat == f.fighter && f.doubleDown && !f.doubleDownPaid) {
        setF { it.copy(doubleDownPaid = true) }
        loseLevels(t.seat, 1, "double_down")
    }
}

// ---- dice and offers ----

internal fun Run.stepRoll(t: Task) {
    if (t.step == 1) {
        pop()
        return
    }
    val roll = rand(6) + 1
    s = s.copy(lastRoll = roll)
    emit("die_rolled", "seat" to t.seat, "roll" to roll, "purpose" to t.tag)
    setTop(t.copy(step = 1))
    val holders = clockwise(t.seat).filter { hasInHand(it, "poetic_licence") != null }
    if (holders.isNotEmpty()) push(Task(TaskKind.OFFER, ids = holders, tag = "poetic", n = t.seat))
}

/** Asks seats one by one whether they answer: a Nullifier or Reflect, a Dead End, a Poetic Licence. */
internal fun Run.stepOffer(t: Task) {
    if (t.ids.isEmpty()) {
        pop()
        return
    }
    val seat = t.ids.first()
    val actions =
        when (t.tag) {
            "respond" -> {
                val held = s.tasks.lastOrNull { it.kind == TaskKind.PLAY && it.card == t.card }
                if (held == null || held.flags and CANCELLED != 0) {
                    pop()
                    return
                }
                responses(seat, held, def(held.card))
            }

            "dead_end" -> {
                if (s.fight == null || f.deadEnd) {
                    pop()
                    return
                }
                listOfNotNull(hasInHand(seat, "dead_end")?.let { Action("play_card", card = it, targets = Targets(seat = t.n)) })
            }

            else -> {
                hasInHand(seat, "poetic_licence")?.let { card -> (1..6).map { Action("play_card", card = card, option = it.toString()) } }
                    ?: emptyList()
            }
        }
    if (actions.isEmpty()) {
        setTop(t.copy(ids = t.ids.drop(1)))
        return
    }
    val context =
        when (t.tag) {
            "respond" -> {
                val held = s.tasks.lastOrNull { it.kind == TaskKind.PLAY && it.card == t.card }
                mapOf("to" to s.cards[t.card], "card" to t.card, "by" to held?.seat, "target" to held?.n?.takeIf { it >= 0 })
            }

            "dead_end" -> {
                mapOf("to" to "run_away", "runner" to t.n)
            }

            else -> {
                mapOf("to" to "die", "roll" to s.lastRoll, "roller" to t.n)
            }
        }
    ask(seat, DecisionKind.RESPOND, actions + Action.PASS, context)
}

internal fun Run.answerOffer(
    t: Task,
    a: Action,
) {
    val seat = t.ids.first()
    setTop(t.copy(ids = t.ids.drop(1)))
    when (a.type) {
        "pass" -> {}

        "use_ability" -> {
            gearCard(seat, "fire_exit_key")?.let { loseGear(seat, it) }
            markPlay(t.card) { it.copy(flags = it.flags or CANCELLED) }
        }

        "play_card" -> {
            if (s.cards[a.card!!] == "nullifier") {
                discard(a.card)
                emit("card_played", "seat" to seat, "card" to a.card, "def" to "nullifier", "against" to s.cards[t.card])
                markPlay(t.card) { it.copy(flags = it.flags or CANCELLED) }
            } else {
                startPlay(seat, a)
            }
        }
    }
}

// ---- after a win ----

internal fun Run.stepLightFingers(t: Task) {
    when (t.step) {
        0 -> {
            ask(
                t.seat,
                DecisionKind.CHOOSE_OPTION,
                listOf(Action("choose", option = "steal"), Action("choose", option = "skip")),
                mapOf("for" to "light_fingers"),
            )
        }

        else -> {
            pop()
            val loot = t.ids.filter { it in p(t.from).hand }
            if (s.lastRoll >= 5 && loot.isNotEmpty()) {
                val card = loot[rand(loot.size)]
                toHand(t.seat, card)
                emit("card_moved", "card" to card, "def" to s.cards[card], "from" to t.from, "to" to t.seat)
            } else if (s.lastRoll == 1 && p(t.seat).gear.isNotEmpty()) {
                push(Task(TaskKind.PICK, seat = t.seat, from = t.seat, n = 1, tag = "give_gear", m = t.from))
            }
        }
    }
}

internal fun Run.answerLightFingers(
    t: Task,
    a: Action,
) {
    if (a.option != "steal") {
        pop()
        return
    }
    setP(t.seat) { it.copy(counters = it.counters + ("light_fingers_round" to t.n)) }
    setTop(t.copy(step = 1))
    push(Task(TaskKind.ROLL, seat = t.seat, tag = "light_fingers"))
}

internal fun Run.stepPayback(t: Task) {
    val card = hasInHand(t.seat, "payback")
    if (card == null || t.step == 1) {
        pop()
        return
    }
    val actions = ArrayList<Action>()
    actions += Action("play_card", card = card, option = "cards")
    for (other in t.ids) {
        p(other).gear.filter { stealable(it) }.forEach {
            actions += Action("play_card", card = card, option = "gear", targets = Targets(seat = other, card = it.card))
        }
    }
    ask(t.seat, DecisionKind.CHOOSE_OPTION, actions + Action.PASS, mapOf("for" to "payback"))
}

internal fun Run.answerPayback(
    t: Task,
    a: Action,
) {
    setTop(t.copy(step = 1))
    if (a.type == "play_card") startPlay(t.seat, a)
}

internal fun Run.stepChainLetter(t: Task) {
    if (t.card !in p(t.seat).hand) {
        pop()
        return
    }
    ask(t.seat, DecisionKind.CHOOSE_PLAYER, clockwise(t.seat).drop(1).map { Action("choose", seat = it) }, mapOf("for" to "chain_letter"))
}

internal fun Run.answerChainLetter(
    t: Task,
    a: Action,
) {
    pop()
    toHand(a.seat!!, t.card)
    emit("card_moved", "card" to t.card, "def" to s.cards[t.card], "from" to t.seat, "to" to a.seat)
}
