package com.almonium.cardgame.engine

// What a player may do with their own table and hand outside a fight, and how a played card resolves.

internal const val CANCELLED = 1
internal const val REFLECTED = 2

internal fun Run.roleLimit(seat: Int): Int = if (p(seat).attached.any { c -> def(c).effects.any { it.id == "hold_two_roles" } }) 2 else 1

/** Table management plus the cards and abilities a seat may use outside a fight. */
internal fun Run.tableActions(
    seat: Int,
    ownTurn: Boolean,
    setup: Boolean = false,
): List<Action> {
    val out = ArrayList<Action>()
    val pl = p(seat)
    if (ownTurn) {
        for (card in distinctByDef(pl.hand.filter { def(it).type == CardType.GEAR })) {
            val d = def(card)
            if (d.onlyFor != null && !holds(seat, d.onlyFor)) continue
            val piece = GearInPlay(card)
            if (fits(pl.gear + piece)) {
                out += Action("equip", card = card)
            } else {
                for (old in pl.gear) {
                    if (def(old.card).slot == d.slot && fits(pl.gear - old + piece)) {
                        out += Action("equip", card = card, replaces = old.card)
                    }
                }
            }
        }
        for (boost in distinctByDef(pl.hand.filter { def(it).type == CardType.BOOST })) {
            val large = def(boost).attachesTo == "large_gear"
            for (g in pl.gear) {
                val d = def(g.card)
                if (g.boost == null && d.slot == "gear" && (!large || d.slotsUsed == 2)) {
                    out += Action("attach_boost", boost = boost, gear = g.card)
                }
            }
        }
        if (!setup) {
            pl.gear.forEach { out += Action("unequip", card = it.card) }
            out += sellOptions(seat)
            for (junk in pl.hand.filter { def(it).isJunk }) {
                val cost = def(junk).effects.firstOrNull { it.id == "junk" }?.int("remove_cost_gold") ?: 0
                if (cost > 0) cover(seat, cost, null)?.let { out += Action("pay_gold", cards = it, forCard = junk) }
            }
        }
    }
    out += playsOutsideFight(seat, ownTurn, setup)
    return out
}

/** The smallest handful of items worth at least `need`, or null when the player cannot pay. */
internal fun Run.cover(
    seat: Int,
    need: Int,
    doubled: Int?,
): List<Int>? {
    fun value(card: Int) = goldOf(seat, card) * (if (card == doubled) 2 else 1)
    val items = sellable(seat).sortedBy { value(it) }
    items.firstOrNull { value(it) >= need }?.let { return listOf(it) }
    val picked = ArrayList<Int>()
    var total = 0
    for (item in items.reversed()) {
        picked += item
        total += value(item)
        if (total >= need) return picked
    }
    return null
}

internal fun Run.sellOptions(seat: Int): List<Action> {
    if (p(seat).level >= cfg.maxLevelFromCards) return emptyList()
    val out = ArrayList<Action>()
    cover(seat, cfg.sellGold, null)?.let { out += Action("sell", cards = it) }
    if (holds(seat, "bookseller") && !s.turnFlags.soldDouble) {
        val best = sellable(seat).maxByOrNull { goldOf(seat, it) }
        if (best != null) cover(seat, cfg.sellGold, best)?.let { if (best in it) out += Action("sell", cards = it, doubled = best) }
    }
    return out
}

/** A sale or a payment typed by a person is checked against the same rules as a listed one. */
internal fun Run.freeFormLegal(
    decision: Decision,
    a: Action,
): Boolean {
    val seat = decision.seat
    if (a.type == "propose_trade") return decision.kind.turnLevel && tradeLegal(seat, a)
    if (a.type == "ask_help") {
        // Any split of the treasure is a legal deal; the listed ones are only a sample for bots.
        val share = a.deal?.treasure ?: 0
        return decision.kind == DecisionKind.FIGHT_ACTION &&
            decision.legalActions.any { it.type == "ask_help" && it.seat == a.seat } &&
            a.copy(deal = null) == Action("ask_help", seat = a.seat) &&
            share in 0..f.monsters.sumOf { monsterTreasure(it) }
    }
    val cards = a.cards ?: return false
    if (cards.isEmpty() || cards.distinct().size != cards.size || !sellable(seat).containsAll(cards)) return false
    return when (a.type) {
        "sell" -> {
            if (decision.legalActions.none { it.type == "sell" } && p(seat).level >= cfg.maxLevelFromCards) return false
            if (!decision.kind.turnLevel) return false
            val doubled = a.doubled
            if (doubled != null && (doubled !in cards || !holds(seat, "bookseller") || s.turnFlags.soldDouble)) return false
            p(seat).level < cfg.maxLevelFromCards &&
                cards.sumOf { goldOf(seat, it) * (if (it == doubled) 2 else 1) } >= cfg.sellGold
        }

        "pay_gold" -> {
            val listed = decision.legalActions.firstOrNull { it.type == "pay_gold" && it.forCard == a.forCard } ?: return false
            a.doubled == null && cards.sumOf { goldOf(seat, it) } >= priceOf(listed.forCard!!)
        }

        else -> {
            false
        }
    }
}

internal fun Run.priceOf(card: Int): Int {
    val d = def(card)
    return d.ability("toll")?.int("gold") ?: d.effects.firstOrNull { it.id == "junk" }?.int("remove_cost_gold") ?: 0
}

internal fun Run.playsOutsideFight(
    seat: Int,
    ownTurn: Boolean,
    setup: Boolean,
): List<Action> {
    val out = ArrayList<Action>()
    out += roleActions(seat)
    if (setup) return out
    val others = clockwise(seat).drop(1)
    for (card in distinctByDef(p(seat).hand)) {
        val d = def(card)
        when (d.type) {
            CardType.CURSE -> {
                if (d.isJunk || rule("no_curses") || d.script("group_project")) continue
                if (d.script("reprint") && s.bookDiscard.none { def(it).type == CardType.MONSTER }) continue
                others.forEach { out += Action("play_card", card = card, targets = Targets(seat = it)) }
            }

            CardType.SPECIAL -> {
                out += anyTimePlays(seat, card, ownTurn)
            }

            else -> {}
        }
    }
    out += abilityActions(seat)
    return out
}

internal fun Run.roleActions(seat: Int): List<Action> {
    val out = ArrayList<Action>()
    val pl = p(seat)
    for (card in distinctByDef(pl.hand.filter { def(it).type == CardType.ROLE })) {
        if (holds(seat, s.cards[card])) continue
        if (pl.roles.size < roleLimit(seat)) {
            out += Action("play_role", card = card)
        } else {
            pl.roles.forEach { out += Action("play_role", card = card, replaces = it) }
        }
    }
    return out
}

/** Cards with the timing "any time" or "on your own turn". */
internal fun Run.anyTimePlays(
    seat: Int,
    card: Int,
    ownTurn: Boolean,
): List<Action> {
    val d = def(card)
    val out = ArrayList<Action>()
    val pl = p(seat)
    if (d.timing == "any_time") {
        for (e in d.effects) {
            when (e.id) {
                "gain_levels" -> {
                    if (pl.level < e.int("max_level", cfg.maxLevelFromCards)) out += Action("play_card", card = card)
                }

                "choose_one" -> {
                    e.options().forEachIndexed { index, option ->
                        val first = option.first()
                        if (first.str("target") == "chosen_player") {
                            clockwise(seat).drop(1).filter { p(it).level > 1 }.forEach {
                                out += Action("play_card", card = card, option = index.toString(), targets = Targets(seat = it))
                            }
                        } else if (pl.level < first.int("max_level", cfg.maxLevelFromCards)) {
                            out += Action("play_card", card = card, option = index.toString())
                        }
                    }
                }
            }
        }
    }
    if (d.timing == "own_turn" && ownTurn && s.fight == null) {
        for (e in d.effects) {
            when (e.id) {
                "draw_treasure" -> {
                    out += Action("play_card", card = card)
                }

                "hold_two_roles" -> {
                    if (roleLimit(seat) < 2) out += Action("play_card", card = card)
                }

                "ignore_role_restriction" -> {
                    pl.gear.filter { def(it.card).onlyFor != null && it.permit == null }.forEach {
                        out += Action("play_card", card = card, targets = Targets(card = it.card))
                    }
                }
            }
        }
    }
    return out
}

/** Paid role abilities that work at any time: the Librarian's look and the Bookseller's exemption. */
internal fun Run.abilityActions(seat: Int): List<Action> {
    val out = ArrayList<Action>()
    val costs = distinctByDef(spendable(seat))
    if (costs.isEmpty()) return out
    if (holds(seat, "librarian")) {
        for (target in clockwise(seat).drop(1).filter { p(it).hand.isNotEmpty() }) {
            costs.forEach {
                out +=
                    Action("use_ability", role = "librarian", ability = "peek", cost = listOf(it), targets = Targets(seat = target))
            }
        }
    }
    if (holds(seat, "bookseller")) {
        for (g in p(seat).gear.filter { !gearActive(seat, it) }) {
            costs.forEach {
                out += Action("use_ability", role = "bookseller", ability = "exempt", cost = listOf(it), targets = Targets(card = g.card))
            }
        }
    }
    return out
}

/** Runs a table action. Returns false when the action is not one of them. */
internal fun Run.doTable(
    seat: Int,
    a: Action,
): Boolean {
    when (a.type) {
        "equip" -> {
            a.replaces?.let { loseGear(seat, it) }
            detach(a.card!!)
            setP(seat) { it.copy(gear = it.gear + GearInPlay(a.card)) }
            emit("gear_changed", "seat" to seat, "card" to a.card, "def" to s.cards[a.card])
        }

        "unequip" -> {
            toHand(seat, a.card!!)
            emit("gear_changed", "seat" to seat)
            enforceSlots(seat)
        }

        "attach_boost" -> {
            detach(a.boost!!)
            setP(seat) { pl -> pl.copy(gear = pl.gear.map { if (it.card == a.gear) it.copy(boost = a.boost) else it }) }
            emit("gear_changed", "seat" to seat, "card" to a.boost, "def" to s.cards[a.boost], "attachedTo" to s.cards[a.gear!!])
        }

        "sell" -> {
            a.cards!!.forEach { discardFrom(seat, it) }
            if (a.doubled != null) s = s.copy(turnFlags = s.turnFlags.copy(soldDouble = true))
            emit("gear_changed", "seat" to seat)
            enforceSlots(seat)
            gainLevels(seat, 1, cfg.maxLevelFromCards, "sell")
        }

        "pay_gold" -> {
            a.cards!!.forEach { discardFrom(seat, it) }
            emit("gear_changed", "seat" to seat)
            discardFrom(seat, a.forCard!!)
            enforceSlots(seat)
        }

        "play_role" -> {
            playRole(seat, a)
        }

        "play_card" -> {
            startPlay(seat, a)
        }

        "use_ability" -> {
            useAbility(seat, a)
        }

        "propose_trade" -> {
            s = s.copy(turnFlags = s.turnFlags.copy(tradeOffers = s.turnFlags.tradeOffers + 1))
            emit(
                "trade_proposed",
                "from" to seat,
                "to" to a.to,
                "give" to (a.give ?: emptyList()).map { s.cards[it] },
                "take" to (a.take ?: emptyList()).map { s.cards[it] },
            )
            push(
                Task(
                    TaskKind.TRADE,
                    seat = a.to!!,
                    from = seat,
                    ids = a.give ?: emptyList(),
                    tag = (a.take ?: emptyList()).joinToString(","),
                ),
            )
        }

        else -> {
            return false
        }
    }
    return true
}

internal fun Run.playRole(
    seat: Int,
    a: Action,
) {
    val replacedBookseller = a.replaces?.let { s.cards[it] == "bookseller" } ?: false
    a.replaces?.let { discard(it) }
    detach(a.card!!)
    setP(seat) { it.copy(roles = it.roles + a.card, exemptGear = if (replacedBookseller) null else it.exemptGear) }
    emit("role_changed", "seat" to seat, "roles" to p(seat).roles.map { s.cards[it] })
    countCap(seat, a.card)
}

internal fun Run.loseRole(
    seat: Int,
    card: Int,
) {
    val hadTwo = p(seat).roles.size >= 2
    val wasBookseller = s.cards[card] == "bookseller"
    discard(card)
    if (wasBookseller) setP(seat) { it.copy(exemptGear = null) }
    if (hadTwo) p(seat).attached.filter { c -> def(c).effects.any { it.id == "hold_two_roles" } }.forEach { discard(it) }
    emit("role_changed", "seat" to seat, "roles" to p(seat).roles.map { s.cards[it] })
}

internal fun Run.payCost(
    seat: Int,
    cost: List<Int>?,
) {
    cost?.forEach { discardFrom(seat, it) }
}

internal fun Run.useAbility(
    seat: Int,
    a: Action,
) {
    when (a.ability) {
        "peek" -> {
            payCost(seat, a.cost)
            val target = a.targets!!.seat!!
            val hand = p(target).hand
            emitSecret(
                "hand_revealed",
                listOf(seat),
                mapOf("cards" to hand.map { mapOf("card" to it, "def" to s.cards[it]) }),
                "seat" to target,
                "to" to seat,
            )
        }

        "exempt" -> {
            payCost(seat, a.cost)
            setP(seat) { it.copy(exemptGear = a.targets!!.card) }
            emit("gear_changed", "seat" to seat)
        }

        else -> {
            useFightAbility(seat, a)
        }
    }
}

/** Counts a card toward the cap of the fight it is played into. */
internal fun Run.countCap(
    seat: Int,
    card: Int,
) {
    val fight = s.fight ?: return
    if (fight.step != "actions") return
    setF { it.copy(cardsPlayed = it.cardsPlayed + (seat to (it.cardsPlayed[seat] ?: 0) + 1), playedBy = it.playedBy + (card to seat)) }
}

internal fun Run.markMonsterSide(seat: Int) {
    val fight = s.fight ?: return
    if (seat != fight.fighter) setF { it.copy(monsterSideSeats = (it.monsterSideSeats + seat).distinct()) }
}

/** Puts a card on the table as "being played". Its effect is held until the response window closes. */
internal fun Run.startPlay(
    seat: Int,
    a: Action,
) {
    val card = a.card!!
    val d = def(card)
    toLimbo(card)
    emit(
        "card_played",
        "seat" to seat,
        "card" to card,
        "def" to d.id,
        "targetSeat" to a.targets?.seat,
        "side" to a.targets?.side,
        "monster" to a.targets?.monster,
        "option" to a.option,
    )
    if (d.type == CardType.MONSTER) {
        countCap(seat, card)
        playMonster(seat, a)
        return
    }
    if (!d.script("nullifier") && d.id != "reflect") countCap(seat, card)
    push(
        Task(
            TaskKind.PLAY,
            seat = seat,
            card = card,
            n = a.targets?.seat ?: -1,
            m = a.targets?.monster ?: a.targets?.card ?: -1,
            tag = a.option ?: a.targets?.side ?: "",
        ),
    )
}

internal fun Run.responders(t: Task): List<Int> {
    val d = def(t.card)
    return clockwise(t.seat).drop(1).filter { responses(it, t, d).isNotEmpty() }
}

/** What one seat may answer a held card with. */
internal fun Run.responses(
    seat: Int,
    held: Task,
    d: CardDef,
): List<Action> {
    val out = ArrayList<Action>()
    // Curses carry no "nullifiable" field in the card data; the rulebook says a Nullifier cancels one as it is played.
    if (d.nullifiable == "yes" || d.type == CardType.CURSE) {
        hasInHand(seat, "nullifier")?.let { out += Action("play_card", card = it, targets = Targets(card = held.card)) }
    }
    if (d.type == CardType.CURSE && held.n == seat && held.flags and REFLECTED == 0) {
        hasInHand(seat, "reflect")?.let { out += Action("play_card", card = it, targets = Targets(card = held.card)) }
        gearCard(seat, "fire_exit_key")?.let { out += Action("use_ability", ability = "key_cancel", targets = Targets(card = held.card)) }
    }
    return out
}

internal fun Run.markPlay(
    card: Int,
    change: (Task) -> Task,
) {
    s = s.copy(tasks = s.tasks.map { if (it.kind == TaskKind.PLAY && it.card == card) change(it) else it })
}

internal fun Run.stepPlay(t: Task) {
    val d = def(t.card)
    if (t.step == 0) {
        setTop(t.copy(step = 1))
        val seats = responders(t)
        if (seats.isNotEmpty()) push(Task(TaskKind.OFFER, card = t.card, ids = seats, tag = "respond"))
        return
    }
    pop()
    if (t.flags and CANCELLED != 0) {
        discard(t.card)
        emit("card_cancelled", "card" to t.card, "def" to d.id, "seat" to t.seat)
        return
    }
    when (d.type) {
        CardType.CURSE -> {
            val fight = s.fight
            if (fight != null && t.seat != fight.fighter && (t.n == fight.fighter || fight.helpers.any { it.seat == t.n })) {
                markMonsterSide(t.seat)
            }
            applyCurse(t.seat, t.n, t.card)
        }

        else -> {
            d.effects.forEach { resolveSpecial(t, it) }
        }
    }
    if (t.card in s.limbo) discard(t.card)
}

internal fun Run.applyCurse(
    caster: Int,
    target: Int,
    card: Int,
) {
    val d = def(card)
    emit("curse_applied", "seat" to target, "card" to card, "def" to d.id, "by" to caster.takeIf { it >= 0 })
    when (d.kind) {
        "junk" -> {
            toHand(target, card)
        }

        "lingering" -> {
            detach(card)
            setP(target) { it.copy(attached = it.attached + card) }
            push(Task(TaskKind.EFFECTS, seat = target, from = caster, card = card, effects = d.effects))
        }

        else -> {
            discard(card)
            push(Task(TaskKind.EFFECTS, seat = target, from = caster, card = card, effects = d.effects))
        }
    }
}

private fun Run.resolveSpecial(
    t: Task,
    e: Effect,
) {
    val seat = t.seat
    when (e.id) {
        "fight_bonus" -> {
            if (s.fight == null) return
            val side = if (t.tag == "monsters") Side.MONSTERS else Side.FIGHTER
            var amount = e.int("amount")
            (e.p["amount_if"] as? Map<*, *>)?.let { alt ->
                val genres = p(seat).gear.mapNotNull { def(it.card).genre }
                if (f.monsters.any { cat[it.def].genre in genres }) amount = (alt["amount"] as Number).toInt()
            }
            if (e.str("amount_per") != null) amount *= f.oneShotsPlayed
            setF { it.copy(modifiers = it.modifiers + Modifier(t.card, side, amount, seat), oneShotsPlayed = it.oneShotsPlayed + 1) }
            if (side == Side.MONSTERS) markMonsterSide(seat)
            totals()
        }

        "enhance_monster" -> {
            if (s.fight == null || f.monsters.none { it.key == t.m }) return
            detach(t.card)
            setF { fight ->
                fight.copy(
                    monsters =
                        fight.monsters.map {
                            if (it.key ==
                                t.m
                            ) {
                                it.copy(enhancers = it.enhancers + t.card)
                            } else {
                                it
                            }
                        },
                )
            }
            if (e.int("level") > 0) markMonsterSide(seat)
            totals()
        }

        "gain_levels" -> {
            gainLevels(seat, e.int("count", 1), e.int("max_level", cfg.maxLevelFromCards), "card")
        }

        "choose_one" -> {
            val option = e.options()[t.tag.toInt()]
            for (effect in option.reversed()) {
                val target = if (effect.str("target") == "chosen_player") t.n else seat
                push(Task(TaskKind.EFFECTS, seat = target, from = seat, card = t.card, effects = listOf(effect)))
            }
        }

        "draw_treasure" -> {
            drawTreasure(seat, e.int("count", 1), false)
        }

        "hold_two_roles" -> {
            detach(t.card)
            setP(seat) { it.copy(attached = it.attached + t.card) }
        }

        "ignore_role_restriction" -> {
            if (p(seat).gear.none { it.card == t.m }) return
            detach(t.card)
            setP(seat) { pl -> pl.copy(gear = pl.gear.map { if (it.card == t.m) it.copy(permit = t.card) else it }) }
            emit("gear_changed", "seat" to seat)
        }

        "auto_escape" -> {
            setF { it.copy(escapeAll = (it.escapeAll + seat).distinct()) }
        }

        "tame_monster" -> {
            val monster = s.fight?.monsters?.firstOrNull() ?: return
            toHand(f.fighter, monster.card)
            setF { it.copy(over = "tamed") }
        }

        "redirect_curse" -> {
            markPlay(t.m) { it.copy(n = it.seat, flags = it.flags or REFLECTED) }
        }

        "script" -> {
            resolveScript(t, e.str("name") ?: "")
        }
    }
}

private fun Run.resolveScript(
    t: Task,
    name: String,
) {
    val seat = t.seat
    when (name) {
        "second_draft" -> {
            setF { fight ->
                fight.copy(
                    modifiers =
                        fight.modifiers.map {
                            if (it.source == t.m &&
                                it.by == seat
                            ) {
                                it.copy(amount = it.amount * 2)
                            } else {
                                it
                            }
                        },
                )
            }.also { totals() }
        }

        "cameo" -> {
            if (s.fight == null || t.m !in p(seat).hand) return
            addMonster(t.m, seat)
        }

        "double_booking" -> {
            val original = s.fight?.monsters?.firstOrNull { it.key == t.m } ?: return
            setF {
                it.copy(
                    monsters = it.monsters + original.copy(key = it.nextKey, isCopy = true, enhancers = emptyList(), addedBy = seat),
                    nextKey =
                        it.nextKey + 1,
                )
            }
            markMonsterSide(seat)
            emit("monster_added", "def" to original.def, "by" to seat, "copy" to true)
            totals()
        }

        "stunt_double" -> {
            setF { it.copy(stuntDouble = true) }.also { totals() }
        }

        "understudy" -> {
            if (s.fight == null || t.n < 0) return
            setF { it.copy(fighter = t.n, winEligible = false, helpers = it.helpers.filter { h -> h.seat != t.n }) }
            emit("fighter_changed", "seat" to t.n, "by" to seat)
            totals()
        }

        "dead_end" -> {
            setF { it.copy(deadEnd = true) }
        }

        "poetic_licence" -> {
            val value = t.tag.toIntOrNull() ?: return
            s = s.copy(lastRoll = value)
            emit("die_set", "seat" to seat, "roll" to value)
        }

        "lost_the_plot" -> {
            val fight = s.fight ?: return
            if (fight.helpers.none { it.seat == t.n }) return
            val theirs = fight.playedBy.filter { it.value == t.n }.keys
            setF { fi ->
                fi.copy(
                    helpers = fi.helpers.filter { it.seat != t.n },
                    modifiers = fi.modifiers.filter { it.source !in theirs },
                    cardsPlayed = fi.cardsPlayed - t.n,
                    playedBy = fi.playedBy - theirs,
                )
            }
            for (card in theirs) {
                val inFight = f.monsters.any { card in it.enhancers }
                if (inFight || card in s.treasureDiscard || card in s.bookDiscard) toHand(t.n, card)
            }
            emit("helper_left", "seat" to t.n)
            totals()
        }

        "payback" -> {
            val fight = s.fight ?: return
            if (t.tag == "gear") {
                moveGear(t.n, seat, t.m)
            } else {
                for (other in fight.monsterSideSeats.filter { it != seat }) {
                    val hand = spendable(other)
                    if (hand.isEmpty()) continue
                    val card = hand[rand(hand.size)]
                    toHand(seat, card)
                    emitSecret(
                        "card_moved",
                        listOf(seat, other),
                        mapOf("card" to card, "def" to s.cards[card]),
                        "from" to other,
                        "to" to seat,
                    )
                }
            }
        }

        "turn_the_page" -> {
            val index = s.tasks.indexOfLast { it.kind == TaskKind.OPENED }
            if (index < 0) return
            val opened = s.tasks[index]
            discard(opened.card)
            val next = takeBook()
            if (next == null) {
                s = s.copy(tasks = s.tasks.filterIndexed { i, _ -> i != index })
                return
            }
            toLimbo(next)
            emit("book_opened", "seat" to opened.seat, "card" to next, "def" to s.cards[next])
            s = s.copy(tasks = s.tasks.mapIndexed { i, task -> if (i == index) task.copy(card = next, step = 1, tag = "forced") else task })
        }
    }
}

// ---- trading ----

/** Gear on the table may be traded at any time outside a fight. Cards in hand cannot be traded. */
internal fun Run.tradeLegal(
    seat: Int,
    a: Action,
): Boolean {
    val to = a.to ?: return false
    val give = a.give ?: emptyList()
    val take = a.take ?: emptyList()
    if (s.fight != null || to == seat || to !in s.players.indices || seat !in s.players.indices) return false
    if (give.isEmpty() && take.isEmpty()) return false
    if (give.distinct().size != give.size || take.distinct().size != take.size) return false
    if (s.turnFlags.tradeOffers >= cfg.tradeOffersPerTurn) return false
    if (a != Action("propose_trade", to = to, give = a.give, take = a.take)) return false
    return p(seat).gear.map { it.card }.containsAll(give) && p(to).gear.map { it.card }.containsAll(take)
}

private fun Task.taken(): List<Int> = tag.split(",").filter { it.isNotEmpty() }.map { it.toInt() }

internal fun Run.stepTrade(t: Task) {
    val stillThere = p(t.from).gear.map { it.card }.containsAll(t.ids) && p(t.seat).gear.map { it.card }.containsAll(t.taken())
    if (s.fight != null || !stillThere) {
        pop()
        return
    }
    ask(
        t.seat,
        DecisionKind.ANSWER_TRADE,
        listOf(Action("answer_trade", accept = false), Action("answer_trade", accept = true)),
        mapOf(
            "from" to t.from,
            "give" to t.ids.map { mapOf("card" to it, "def" to s.cards[it]) },
            "take" to t.taken().map { mapOf("card" to it, "def" to s.cards[it]) },
        ),
    )
}

/** Every deal is binding: an accepted trade moves the gear at once, onto the table where it fits. */
internal fun Run.answerTrade(
    t: Task,
    a: Action,
) {
    pop()
    if (a.accept != true) {
        emit("trade_declined", "from" to t.from, "to" to t.seat)
        return
    }
    val taken = t.taken()
    // Both sides hand over first, so a swap between two full tables fits.
    val out = t.ids.mapNotNull { c -> p(t.from).gear.firstOrNull { it.card == c } }
    val back = taken.mapNotNull { c -> p(t.seat).gear.firstOrNull { it.card == c } }
    setP(t.from) { it.copy(gear = it.gear - out.toSet(), exemptGear = it.exemptGear.takeIf { e -> e !in t.ids }) }
    setP(t.seat) { it.copy(gear = it.gear - back.toSet(), exemptGear = it.exemptGear.takeIf { e -> e !in taken }) }
    back.forEach { land(t.seat, t.from, it) }
    out.forEach { land(t.from, t.seat, it) }
    emit("trade_done", "from" to t.from, "to" to t.seat, "give" to t.ids.map { s.cards[it] }, "take" to taken.map { s.cards[it] })
    enforceSlots(t.from)
    enforceSlots(t.seat)
}
