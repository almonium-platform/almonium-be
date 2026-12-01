package com.almonium.cardgame.engine

// Setup, the four phases of a turn, opened books, effects, choices and the end of the game.

/** Runs every step that needs no choice and stops at the next decision or at the end of the game. */
internal fun Run.advance() {
    var guard = 0
    while (s.result == null && s.pending == null) {
        if (s.decisionCount > cfg.maxDecisions || ++guard > 100_000) {
            finish(emptyList(), "stopped")
            return
        }
        val t = s.tasks.lastOrNull() ?: throw IllegalStateException("Nothing left to do and no result")
        when (t.kind) {
            TaskKind.SETUP -> stepSetup(t)
            TaskKind.TURN -> stepTurn(t)
            TaskKind.OPENED -> stepOpened(t)
            TaskKind.FIGHT -> stepFight(t)
            TaskKind.RUN -> stepRun(t)
            TaskKind.RUN_ONE -> stepRunOne(t)
            TaskKind.ROLL -> stepRoll(t)
            TaskKind.OFFER -> stepOffer(t)
            TaskKind.PLAY -> stepPlay(t)
            TaskKind.EFFECTS -> stepEffects(t)
            TaskKind.PICK -> stepPick(t)
            TaskKind.CHOOSE_ONE -> stepChooseOne(t)
            TaskKind.HELP -> stepHelp(t)
            TaskKind.TRADE -> stepTrade(t)
            TaskKind.LIGHT_FINGERS -> stepLightFingers(t)
            TaskKind.PAYBACK -> stepPayback(t)
            TaskKind.CHAIN_LETTER -> stepChainLetter(t)
            TaskKind.END_GAME -> stepEndGame(t)
        }
        checkObjectives()
    }
}

/** Hands the answer to the task that asked. */
internal fun Run.answer(a: Action) {
    val t = top()
    when (t.kind) {
        TaskKind.SETUP -> answerSetup(t, a)
        TaskKind.TURN -> answerTurn(t, a)
        TaskKind.OPENED -> answerOpened(t, a)
        TaskKind.FIGHT -> answerFight(t, a)
        TaskKind.RUN -> answerRun(t, a)
        TaskKind.RUN_ONE -> answerRunOne(t, a)
        TaskKind.OFFER -> answerOffer(t, a)
        TaskKind.PICK -> answerPick(t, a)
        TaskKind.CHOOSE_ONE -> answerChooseOne(t, a)
        TaskKind.HELP -> answerHelp(t, a)
        TaskKind.TRADE -> answerTrade(t, a)
        TaskKind.LIGHT_FINGERS -> answerLightFingers(t, a)
        TaskKind.PAYBACK -> answerPayback(t, a)
        TaskKind.CHAIN_LETTER -> answerChainLetter(t, a)
        TaskKind.END_GAME -> answerEndGame(t, a)
        else -> throw IllegalStateException("${t.kind} asked nothing")
    }
}

// ---- setup ----

private fun Run.stepSetup(t: Task) {
    if (t.seat >= n) {
        pop()
        emit("game_started", "players" to n, "firstSeat" to s.firstSeat)
        push(Task(TaskKind.TURN, seat = s.firstSeat))
        return
    }
    if (t.step == 0) {
        val extra = p(t.seat).objectives.size - cfg.objectivesKept
        if (extra <= 0) {
            setTop(t.copy(step = 1))
        } else {
            ask(
                t.seat,
                DecisionKind.SETUP,
                p(t.seat).objectives.map { Action("choose", cards = listOf(it)) },
                mapOf("for" to "return_objective"),
            )
        }
    } else {
        ask(t.seat, DecisionKind.SETUP, tableActions(t.seat, ownTurn = true, setup = true) + Action.PASS, mapOf("for" to "starting_table"))
    }
}

private fun Run.answerSetup(
    t: Task,
    a: Action,
) {
    when {
        t.step == 0 -> discard(a.cards!!.first())
        a.type == "pass" -> setTop(Task(TaskKind.SETUP, seat = t.seat + 1))
        else -> doTable(t.seat, a)
    }
}

// ---- the turn ----

private const val TURN_START = 0
private const val TURN_PREPARE = 1
private const val TURN_THREE = 2
private const val TURN_END = 4
private const val TURN_CHARITY = 5
private const val TURN_NEXT = 6

internal fun Run.handLimit(seat: Int): Int =
    p(seat)
        .roles
        .flatMap { def(it).passive }
        .firstOrNull { it.id == "hand_limit" }
        ?.int("count") ?: cfg.handLimit

private fun Run.managementLeft(): Boolean = s.turnFlags.managementActions < cfg.managementActionsPerPhase

private fun Run.stepTurn(t: Task) {
    val seat = t.seat
    when (t.step) {
        TURN_START -> {
            s = s.copy(turn = s.turn + 1, activeSeat = seat, phase = Phase.PREPARE, turnFlags = TurnFlags())
            for (event in s.activeEvents.filter { it.openedBy == seat }) {
                discard(event.card)
                emit("event_ended", "card" to event.card, "def" to s.cards[event.card])
            }
            endStatuses(seat, "own_next_turn")
            emit("turn_started", "seat" to seat, "turn" to s.turn)
            setTop(t.copy(step = TURN_PREPARE))
        }

        TURN_PREPARE -> {
            val locked = p(seat).status("may_not_open_book") != null
            val open = if (s.bookDeck.isEmpty() || locked) Action.PASS else Action("open_book")
            ask(seat, DecisionKind.PREPARE, (if (managementLeft()) tableActions(seat, true) else emptyList()) + open)
        }

        TURN_THREE -> {
            if (s.turnFlags.fought) {
                setTop(t.copy(step = TURN_END))
                return
            }
            if (s.phase != Phase.PHASE_THREE) {
                s = s.copy(phase = Phase.PHASE_THREE, turnFlags = s.turnFlags.copy(managementActions = 0))
                emit("phase_changed", "phase" to "PHASE_THREE")
            }
            val actions = ArrayList<Action>()
            if (managementLeft()) actions += tableActions(seat, true)
            distinctByDef(p(seat).hand.filter { def(it).type == CardType.MONSTER }).forEach {
                actions +=
                    Action("look_for_trouble", monster = it)
            }
            if (s.bookDeck.isNotEmpty()) {
                actions += Action("second_draw")
                if (holds(seat, "editor") &&
                    s.bookDiscard.isNotEmpty()
                ) {
                    actions += Action("use_ability", role = "editor", ability = "take_discard")
                }
            } else {
                actions += Action.PASS
            }
            ask(seat, DecisionKind.PHASE_THREE, actions)
        }

        TURN_END -> {
            if (s.phase != Phase.END_TURN) {
                s = s.copy(phase = Phase.END_TURN, turnFlags = s.turnFlags.copy(managementActions = 0))
                emit("phase_changed", "phase" to "END_TURN")
            }
            ask(seat, DecisionKind.END_TURN, (if (managementLeft()) tableActions(seat, true) else emptyList()) + Action.PASS)
        }

        TURN_CHARITY -> {
            setTop(t.copy(step = TURN_NEXT))
            val over = p(seat).hand.size - handLimit(seat)
            if (over > 0) push(Task(TaskKind.PICK, seat = seat, from = seat, n = over, tag = "charity"))
        }

        TURN_NEXT -> {
            for (status in p(seat).statuses.filter { it.until == "own_next_turn_ends" && it.sinceTurn < s.turn }) endStatus(seat, status)
            pop()
            val next = left(seat)
            if (s.finalRound && next == s.firstSeat) push(Task(TaskKind.END_GAME)) else push(Task(TaskKind.TURN, seat = next))
        }
    }
}

private fun Run.answerTurn(
    t: Task,
    a: Action,
) {
    val seat = t.seat
    when (a.type) {
        "open_book" -> {
            setTop(t.copy(step = TURN_THREE))
            s = s.copy(phase = Phase.OPEN_BOOK)
            emit("phase_changed", "phase" to "OPEN_BOOK")
            val card = takeBook() ?: return
            toLimbo(card)
            emit("book_opened", "seat" to seat, "card" to card, "def" to s.cards[card])
            push(Task(TaskKind.OPENED, seat = seat, card = card))
        }

        "pass" -> {
            setTop(
                t.copy(
                    step =
                        if (t.step == TURN_PREPARE) {
                            TURN_THREE
                        } else if (t.step == TURN_THREE) {
                            TURN_END
                        } else {
                            TURN_CHARITY
                        },
                ),
            )
        }

        "look_for_trouble" -> {
            setTop(t.copy(step = TURN_END))
            startFight(seat, a.monster!!, winEligible = false, noLevel = false, turnFight = false, opened = false)
        }

        "second_draw" -> {
            setTop(t.copy(step = TURN_END))
            val card = takeBook() ?: return
            toHand(seat, card)
            drawnEvent(seat, card, "book", false)
        }

        "use_ability" -> {
            if (a.ability == "take_discard") {
                setTop(t.copy(step = TURN_END))
                val card = s.bookDiscard.last()
                toHand(seat, card)
                emit("card_drawn", "seat" to seat, "deck" to "book_discard", "card" to card, "def" to s.cards[card])
                push(Task(TaskKind.PICK, seat = seat, from = seat, n = 1, tag = "discard"))
            } else {
                managed()
                doTable(seat, a)
            }
        }

        else -> {
            managed()
            doTable(seat, a)
        }
    }
}

private fun Run.managed() {
    s = s.copy(turnFlags = s.turnFlags.copy(managementActions = s.turnFlags.managementActions + 1))
}

// ---- an opened book ----

private fun Run.stepOpened(t: Task) {
    val seat = t.seat
    val card = t.card
    val d = def(card)
    if (t.step == 0) {
        val page = hasInHand(seat, "turn_the_page")
        if (page ==
            null
        ) {
            setTop(t.copy(step = 1))
        } else {
            ask(
                seat,
                DecisionKind.OPEN_BOOK,
                listOf(Action.PASS, Action("play_card", card = page)),
                mapOf("opened" to d.id),
            )
        }
        return
    }
    pop()
    when (d.type) {
        CardType.MONSTER -> {
            val picked =
                when {
                    d.has("preys_on_the_weak") -> clockwise(seat).minByOrNull { p(it).level }!!
                    d.has("hunts_the_leader") -> clockwise(seat).maxByOrNull { p(it).level }!!
                    else -> seat
                }
            startFight(
                picked,
                card,
                winEligible = picked == seat,
                noLevel = picked != seat && d.has("hunts_the_leader"),
                turnFight = picked == seat,
                opened = picked == seat,
            )
        }

        CardType.CURSE -> {
            openedCurse(seat, card, d)
        }

        CardType.EVENT -> {
            detach(card)
            val name = d.effects.firstOrNull { it.id == "table_rule" }?.str("name") ?: ""
            s = s.copy(activeEvents = s.activeEvents + ActiveEvent(card, seat, name))
            emit("event_started", "card" to card, "def" to d.id, "seat" to seat)
        }

        else -> {
            toHand(seat, card)
        }
    }
}

private fun Run.answerOpened(
    t: Task,
    a: Action,
) {
    if (a.type == "pass") setTop(t.copy(step = 1)) else startPlay(t.seat, a)
}

private fun Run.openedCurse(
    seat: Int,
    card: Int,
    d: CardDef,
) {
    if (gearCard(seat, "dust_jacket") != null) {
        discard(card)
        emit("card_cancelled", "card" to card, "def" to d.id, "seat" to seat, "by" to "dust_jacket")
        return
    }
    when (d.onOpenEffect?.str("name")) {
        "checked_out_opened" -> {
            discard(card)
            val to = lowestOther(seat) ?: return
            val genres = d.effects.firstOrNull { it.id == "steal_gear" }?.strings("genres") ?: emptyList()
            push(Task(TaskKind.PICK, seat = seat, from = seat, n = 1, tag = "give_gear:" + genres.joinToString(","), m = to))
        }

        "group_project_opened" -> {
            detach(card)
            setP(seat) { it.copy(attached = it.attached + card) }
            addStatus(seat, Status("must_help", until = "used", card = card))
        }

        else -> {
            applyCurse(-1, seat, card)
        }
    }
}

// ---- effects ----

private fun Run.stepEffects(t: Task) {
    val e = t.effects.firstOrNull()
    if (e == null) {
        pop()
        return
    }
    setTop(t.copy(effects = t.effects.drop(1)))
    val target = t.seat
    if (e.strings("immune_roles").any { holds(target, it) }) return
    when (e.id) {
        "discard" -> {
            if (e.p["count"] == "die") {
                setTop(t.copy(effects = listOf(Effect("discard", e.p + ("count" to -1))) + t.effects.drop(1)))
                push(Task(TaskKind.ROLL, seat = target, tag = "penalty"))
                return
            }
            val count = if (e.int("count") == -1) s.lastRoll else e.int("count", 1)
            if (e.str("pick") == "random") {
                repeat(count) {
                    val hand = spendable(target)
                    if (hand.isNotEmpty()) discardFrom(target, hand[rand(hand.size)])
                }
            } else {
                push(Task(TaskKind.PICK, seat = target, from = target, n = count, tag = "discard"))
            }
        }

        "discard_hand" -> {
            spendable(target).forEach { discardFrom(target, it) }
        }

        "discard_down_to" -> {
            push(Task(TaskKind.PICK, seat = target, from = target, n = spendable(target).size - e.int("count"), tag = "discard"))
        }

        "give_card" -> {
            push(
                Task(
                    TaskKind.PICK,
                    seat = target,
                    from = target,
                    n = e.int("count", 1),
                    tag = "give_card",
                    m = seatNamed(e.str("to"), target, t.from),
                ),
            )
        }

        "lose_gear" -> {
            val count = e.int("count", 1)
            when (e.str("pick")) {
                "best" -> repeat(count) { bestGear(target)?.let { loseGear(target, it) } }
                "newest" -> repeat(count) { p(target).gear.lastOrNull()?.let { loseGear(target, it.card) } }
                "left_player" -> push(Task(TaskKind.PICK, seat = left(target), from = target, n = count, tag = "lose_gear"))
                else -> push(Task(TaskKind.PICK, seat = target, from = target, n = count, tag = "lose_gear"))
            }
        }

        "give_gear" -> {
            val to = seatNamed(e.str("to"), target, t.from)
            if (e.str("pick") == "best") {
                bestGear(target)?.let { moveGear(target, to, it) }
            } else {
                push(Task(TaskKind.PICK, seat = target, from = target, n = 1, tag = "give_gear", m = to))
            }
        }

        "steal_gear" -> {
            if (t.from >= 0) {
                push(
                    Task(
                        TaskKind.PICK,
                        seat = t.from,
                        from = target,
                        n = e.int("count", 1),
                        tag =
                            "steal_gear:" + e.strings("genres").joinToString(","),
                        m = t.from,
                    ),
                )
            }
        }

        "lose_levels" -> {
            loseLevels(target, e.int("count", 1), "effect")
        }

        "gain_levels" -> {
            val printed = e.int("max_level", cfg.maxLevelFromCards)
            gainLevels(target, e.int("count", 1), if (printed >= cfg.winLevel) winCeiling() else printed, "effect")
        }

        "lose_role" -> {
            val roles = p(target).roles
            when {
                e.p["count"] == "all" -> roles.forEach { loseRole(target, it) }
                roles.size == 1 -> loseRole(target, roles.first())
                roles.size > 1 -> push(Task(TaskKind.PICK, seat = target, from = target, n = 1, tag = "lose_role"))
            }
        }

        "reveal_hand" -> {
            addStatus(target, Status("hand_revealed", until = e.str("until") ?: "own_next_turn"))
        }

        "fall_to_checkpoint" -> {
            fallToCheckpoint(target)
        }

        "drop_to_lowest_level" -> {
            dropToLowest(target)
        }

        "status" -> {
            addStatus(
                target,
                Status(e.str("name") ?: "", e.int("amount"), e.str("until") ?: "", card = t.card.takeIf { it in p(target).attached }),
            )
        }

        "choose_one" -> {
            val options = e.options().map { Effect("option", mapOf("effects" to it)) }
            push(Task(TaskKind.CHOOSE_ONE, seat = target, n = target, from = t.from, card = t.card, effects = options))
        }

        "die_table" -> {
            setTop(t.copy(effects = listOf(Effect("die_table_rolled", e.p)) + t.effects.drop(1)))
            push(Task(TaskKind.ROLL, seat = target, tag = "penalty"))
        }

        "die_table_rolled" -> {
            val rows = e.p["rows"] as? List<*> ?: return
            val row =
                rows.map { it as Map<*, *> }.firstOrNull { r -> (r["rolls"] as List<*>).any { (it as Number).toInt() == s.lastRoll } }
                    ?: return
            push(
                Task(
                    TaskKind.EFFECTS,
                    seat = target,
                    from = t.from,
                    card = t.card,
                    effects = (row["effects"] as List<*>).map { Effect.of(it) },
                ),
            )
        }

        "draw_treasure" -> {
            drawTreasure(target, e.int("count", 1), false)
        }

        "script" -> {
            when (e.str("name")) {
                "group_project" -> {
                    if (s.fight != null && t.from == f.fighter && !inFight(target) && helperRoom(target)) joinFight(target, 0, true)
                }

                "reprint" -> {
                    val monster = s.bookDiscard.lastOrNull { def(it).type == CardType.MONSTER }
                    if (monster != null && s.fight == null) {
                        startFight(target, monster, winEligible = false, noLevel = false, turnFight = false, opened = false)
                    }
                }
            }
        }
    }
}

private fun Run.seatNamed(
    name: String?,
    target: Int,
    caster: Int,
): Int =
    when (name) {
        "left_player" -> left(target)
        "right_player" -> right(target)
        "caster" -> if (caster >= 0) caster else target
        else -> left(target)
    }

// ---- choosing cards ----

private fun Run.pickCandidates(t: Task): List<Int> {
    val subject = t.from
    val purpose = t.tag.substringBefore(":")
    val genres =
        t.tag
            .substringAfter(":", "")
            .split(",")
            .filter { it.isNotEmpty() }
    return when (purpose) {
        "discard", "give_card", "charity" -> spendable(subject)
        "lose_gear", "fit_gear" -> p(subject).gear.map { it.card }
        "give_gear" -> p(subject).gear.filter { genres.isEmpty() || def(it.card).genre in genres }.map { it.card }
        "steal_gear" -> p(subject).gear.filter { stealable(it) && (genres.isEmpty() || def(it.card).genre in genres) }.map { it.card }
        "lose_role" -> p(subject).roles
        else -> emptyList()
    }
}

/** Charity goes to the lowest-level player. A giver who is the lowest discards instead. */
private fun Run.charityTakers(giver: Int): List<Int> {
    val lowest = s.players.minOf { it.level }
    if (p(giver).level == lowest) return emptyList()
    return clockwise(giver).drop(1).filter { p(it).level == lowest }
}

private fun Run.stepPick(t: Task) {
    val candidates = pickCandidates(t)
    val purpose = t.tag.substringBefore(":")
    if (candidates.isEmpty() || t.n <= 0 || (purpose == "fit_gear" && fits(p(t.from).gear))) {
        pop()
        return
    }
    val takers = if (purpose == "charity") charityTakers(t.from) else emptyList()
    val forced = candidates.size <= t.n && purpose != "charity" && purpose != "fit_gear"
    if (forced) {
        pop()
        candidates.forEach { applyPick(t, purpose, it, null) }
        return
    }
    val actions =
        if (takers.size > 1) {
            candidates.flatMap { c -> takers.map { Action("choose", cards = listOf(c), seat = it) } }
        } else {
            candidates.map { Action("choose", cards = listOf(it)) }
        }
    val kind = if (purpose == "charity") DecisionKind.CHARITY else DecisionKind.CHOOSE_CARDS
    ask(t.seat, kind, actions, mapOf("for" to purpose, "from" to t.from, "count" to t.n, "to" to t.m.takeIf { it >= 0 }))
}

private fun Run.answerPick(
    t: Task,
    a: Action,
) {
    setTop(t.copy(n = t.n - 1))
    applyPick(t, t.tag.substringBefore(":"), a.cards!!.first(), a.seat)
}

private fun Run.applyPick(
    t: Task,
    purpose: String,
    card: Int,
    chosenSeat: Int?,
) {
    val subject = t.from
    when (purpose) {
        "discard" -> {
            discardFrom(subject, card)
        }

        "give_card" -> {
            toHand(t.m, card)
            emitSecret("card_moved", listOf(subject, t.m), mapOf("card" to card, "def" to s.cards[card]), "from" to subject, "to" to t.m)
        }

        "charity" -> {
            val to = chosenSeat ?: charityTakers(subject).firstOrNull()
            if (to == null) {
                discardFrom(subject, card)
            } else {
                toHand(to, card)
                emitSecret(
                    "card_moved",
                    listOf(subject, to),
                    mapOf("card" to card, "def" to s.cards[card]),
                    "from" to subject,
                    "to" to to,
                    "reason" to "charity",
                )
            }
        }

        "lose_gear", "fit_gear" -> {
            loseGear(subject, card)
        }

        "give_gear", "steal_gear" -> {
            moveGear(subject, t.m, card)
        }

        "lose_role" -> {
            loseRole(subject, card)
        }
    }
}

private fun Run.stepChooseOne(t: Task) {
    ask(
        t.seat,
        DecisionKind.CHOOSE_OPTION,
        t.effects.indices.map { Action("choose", option = it.toString()) },
        mapOf("options" to t.effects.map { option -> option.effects("effects").map { mapOf("id" to it.id) + it.p } }),
    )
}

private fun Run.answerChooseOne(
    t: Task,
    a: Action,
) {
    val chosen = t.effects[a.option!!.toInt()].effects("effects")
    setTop(Task(TaskKind.EFFECTS, seat = t.n, from = t.from, card = t.card, effects = chosen))
}

// ---- objectives ----

private fun Run.objectiveMet(
    pl: PlayerState,
    condition: String?,
): Boolean =
    when (condition) {
        "beat_two_same_genre" -> {
            cat.genres.any { pl.counter("beat_$it") >= 2 }
        }

        "beat_level_14_plus" -> {
            pl.counter("beat_level_14") >= 1
        }

        "beat_own_enemy" -> {
            pl.counter("beat_enemy") >= 1
        }

        "win_alone_vs_two" -> {
            pl.counter("won_alone_vs_two") >= 1
        }

        "win_despite_sabotage" -> {
            pl.counter("won_despite_sabotage") >= 1
        }

        "back_monster_twice" -> {
            pl.counter("backed_monster") >= 2
        }

        "help_win_three" -> {
            pl.counter("helped_win") >= 3
        }

        "run_away_three" -> {
            pl.counter("ran_away") >= 3
        }

        "fill_four_slots" -> {
            slotsUsed(pl.gear) >= cfg.gearSlots
        }

        "wear_three_same_genre" -> {
            pl.gear
                .mapNotNull { def(it.card).genre }
                .groupingBy { it }
                .eachCount()
                .any { it.value >= 3 }
        }

        "take_gear" -> {
            pl.counter("took_gear") >= 1
        }

        "hold_two_roles" -> {
            pl.roles.size >= 2
        }

        else -> {
            false
        }
    }

/** An objective is complete the moment its condition is met, on any player's turn. */
internal fun Run.checkObjectives() {
    if (s.result != null || s.phase == Phase.SETUP) return
    for (pl in s.players) {
        for (card in pl.objectives) {
            val d = def(card)
            if (!objectiveMet(p(pl.seat), d.condition)) continue
            setP(pl.seat) { it.copy(objectives = it.objectives - card, completed = it.completed + card) }
            emit("objective_completed", "seat" to pl.seat, "card" to card, "def" to d.id)
            val reward = d.reward.firstOrNull { it.id == "gain_levels" }
            gainLevels(
                pl.seat,
                reward?.int("count", 1) ?: 1,
                minOf(reward?.int("max_level") ?: cfg.maxLevelFromObjective, cfg.maxLevelFromObjective),
                "objective",
            )
        }
    }
}

// ---- the end on the clock ----

private fun Run.stepEndGame(t: Task) {
    if (t.step == 0) {
        val top = s.players.maxOf { it.level }
        val tied = s.players.filter { it.level == top }.map { it.seat }
        if (tied.size == 1) finish(tied, "clock") else setTop(t.copy(step = 1, ids = tied, n = 0, flags = 0))
        return
    }
    if (t.n < t.ids.size) {
        ask(
            t.ids[t.n],
            DecisionKind.SHARE_WIN,
            listOf(Action("choose", option = "share"), Action("choose", option = "duel")),
            mapOf("tied" to t.ids),
        )
        return
    }
    if (t.flags == 0) {
        finish(t.ids, "shared")
        return
    }
    val power = t.ids.associateWith { p(it).level + gearBonus(it) }
    val best = t.ids.filter { power[it] == power.values.max() }
    if (best.size == 1) {
        finish(best, "duel")
        return
    }
    val gold = best.associateWith { seat -> p(seat).gear.sumOf { goldOf(seat, it.card) } }
    finish(best.filter { gold[it] == gold.values.max() }, "gold")
}

private fun Run.answerEndGame(
    t: Task,
    a: Action,
) {
    setTop(t.copy(n = t.n + 1, flags = if (a.option == "duel") 1 else t.flags))
}
