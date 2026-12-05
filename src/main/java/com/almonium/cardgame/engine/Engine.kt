package com.almonium.cardgame.engine

import java.security.MessageDigest

/**
 * The whole rules engine behind five calls. It takes a state and one action and returns a new state
 * and a list of events. It never reads a clock, never logs and never saves: the same seed and the
 * same actions always give the same game.
 */
class Engine(
    val catalog: CardCatalog,
) {
    /** Shuffles, deals and stops at the first decision. A card with no implementation stops the start. */
    fun newGame(
        config: GameConfig,
        seed: Long,
    ): GameState = start(config, seed).state

    fun start(
        config: GameConfig,
        seed: Long,
    ): Applied {
        require(config.players in 3..6) { "The game is for three to six players" }
        val gaps = missing(config.modules)
        require(gaps.isEmpty()) { "Cards with no implementation: $gaps" }
        val defs = catalog.inPlay(config.modules)
        val instances = defs.flatMap { d -> List(d.copies) { d.id } }
        val run =
            Run(
                catalog,
                GameState(
                    config = config,
                    rng = seed,
                    cards = instances,
                    players = List(config.players) { PlayerState(seat = it, level = config.startLevel) },
                ),
            )

        fun pile(pile: Pile) = run.shuffled(instances.indices.filter { catalog[instances[it]].deck == pile })
        run.s = run.s.copy(bookDeck = pile(Pile.BOOK))
        run.s = run.s.copy(treasureDeck = pile(Pile.TREASURE))
        run.s = run.s.copy(objectiveDeck = pile(Pile.OBJECTIVE))
        for (seat in 0 until config.players) {
            val books = run.s.bookDeck.take(config.startBookCards)
            val treasures = run.s.treasureDeck.take(config.startTreasureCards)
            val objectives = run.s.objectiveDeck.take(config.objectivesDrawn)
            run.s =
                run.s.copy(
                    bookDeck = run.s.bookDeck.drop(books.size),
                    treasureDeck = run.s.treasureDeck.drop(treasures.size),
                    objectiveDeck = run.s.objectiveDeck.drop(objectives.size),
                )
            run.setP(seat) { it.copy(hand = books + treasures, objectives = objectives) }
        }
        run.s = run.s.copy(firstSeat = run.rand(config.players))
        run.push(Task(TaskKind.SETUP, seat = 0))
        run.advance()
        return Applied(run.s, run.events)
    }

    /** Which seat must act, with every legal action, or null when the game is over. */
    fun decision(state: GameState): Decision? = state.pending

    /**
     * Applies one action. The seat that owns the decision answers it. Any other seat may only
     * interrupt, and only with an action from [interrupts].
     */
    fun apply(
        state: GameState,
        seat: Int,
        action: Action,
    ): Applied {
        if (state.result != null) throw IllegalActionException("game_over")
        val decision = state.pending ?: throw IllegalActionException("no_decision")
        val run = Run(catalog, state)
        if (seat == decision.seat) {
            if (action !in decision.legalActions && !run.freeFormLegal(decision, action)) throw IllegalActionException("illegal_action")
            run.s = run.s.copy(pending = null)
            run.answer(action)
        } else {
            val trade = action.type == "propose_trade" && decision.kind.turnLevel && run.tradeLegal(seat, action)
            if (!trade && action !in interrupts(state, seat)) throw IllegalActionException("not_your_decision")
            run.s = run.s.copy(pending = null)
            run.doTable(seat, action)
        }
        run.advance()
        return Applied(run.s, run.events)
    }

    /** What a seat may play out of turn: curses and other "any time" cards, outside a fight. */
    fun interrupts(
        state: GameState,
        seat: Int,
    ): List<Action> {
        val decision = state.pending ?: return emptyList()
        if (state.result != null || state.fight != null || !decision.kind.turnLevel || seat == decision.seat) return emptyList()
        if (seat !in state.players.indices) return emptyList()
        return Run(catalog, state).playsOutsideFight(seat, ownTurn = false, setup = false).distinct()
    }

    /** The state as one seat may see it. A seat of null is a spectator who sees no hand at all. */
    fun viewFor(
        state: GameState,
        seat: Int?,
    ): Map<String, Any?> = Run(catalog, state).view(seat)

    /** A stable fingerprint of a state, for the "same seed, same game" check. */
    fun hash(state: GameState): String =
        MessageDigest
            .getInstance("SHA-256")
            .digest(state.toString().toByteArray(Charsets.UTF_8))
            .joinToString("") { "%02x".format(it) }

    /** Effect ids and script names used by the cards in play that the engine has no code for. */
    fun missing(modules: Set<String>): List<String> {
        val gaps = sortedSetOf<String>()

        fun walk(
            card: String,
            e: Effect,
        ) {
            if (e.id == "script") {
                if (e.str("name") !in SCRIPTS) gaps += "$card: script ${e.str("name")}"
            } else if (e.id !in EFFECTS) {
                gaps += "$card: ${e.id}"
            }
            if (e.id == "table_rule" && e.str("name") !in TABLE_RULES) gaps += "$card: table_rule ${e.str("name")}"
            e.effects("effects").forEach { walk(card, it) }
            if (e.p["options"] is List<*>) e.options().flatten().forEach { walk(card, it) }
            (e.p["rows"] as? List<*>)?.forEach { row -> ((row as Map<*, *>)["effects"] as List<*>).forEach { walk(card, Effect.of(it)) } }
        }
        for (d in catalog.inPlay(modules)) {
            (d.abilities + d.penalty + d.effects + d.passive + d.paid + d.reward + listOfNotNull(d.onOpenEffect)).forEach { walk(d.id, it) }
            if (d.type == CardType.OBJECTIVE && d.condition !in OBJECTIVES) gaps += "${d.id}: objective ${d.condition}"
        }
        return gaps.toList()
    }

    companion object {
        val EFFECTS =
            setOf(
                "bonus_against",
                "spares",
                "stowaway",
                "preys_on_the_weak",
                "hunts_the_leader",
                "sequel",
                "expose_hand",
                "parting_shot",
                "hates_company",
                "level_only",
                "no_gear",
                "no_helper",
                "no_one_shots",
                "dice_penalty",
                "grudge",
                "pays_the_helper",
                "shared_glory",
                "toll",
                "winner_choice",
                "untameable",
                "discard",
                "discard_hand",
                "discard_down_to",
                "give_card",
                "lose_gear",
                "give_gear",
                "steal_gear",
                "lose_levels",
                "gain_levels",
                "lose_role",
                "reveal_hand",
                "fall_to_checkpoint",
                "drop_to_lowest_level",
                "status",
                "choose_one",
                "die_table",
                "monster_to_deck_top",
                "fight_bonus",
                "enhance_monster",
                "draw_treasure",
                "extra_treasure",
                "redirect_curse",
                "tame_monster",
                "peek_hand",
                "cancel_enhancer",
                "auto_escape",
                "run_away_bonus",
                "discard_for_bonus",
                "wins_ties",
                "hand_limit",
                "second_helper",
                "extra_gear_slot",
                "gear_gold_bonus",
                "unstealable",
                "large_takes_one_slot",
                "ignore_role_restriction",
                "hold_two_roles",
                "junk",
                "table_rule",
            )
        val SCRIPTS =
            setOf(
                "checked_out_opened",
                "group_project",
                "group_project_opened",
                "reprint",
                "chain_letter",
                "dust_jacket",
                "fire_exit_key_cancel_curse",
                "light_fingers",
                "book_cart_lost",
                "second_draft",
                "cameo",
                "double_booking",
                "stunt_double",
                "understudy",
                "dead_end",
                "poetic_licence",
                "nullifier",
                "lost_the_plot",
                "payback",
                "turn_the_page",
                "poet_charm",
                "librarian_peek_book_deck",
                "editor_take_from_discard",
                "ghostwriter_reroll_escape",
                "bookseller_sell_double",
            )
        val TABLE_RULES = setOf("no_curses", "no_cards_on_monster_side", "unlimited_helpers", "no_one_shots")
        val OBJECTIVES =
            setOf(
                "beat_two_same_genre",
                "beat_level_14_plus",
                "beat_own_enemy",
                "win_alone_vs_two",
                "win_despite_sabotage",
                "back_monster_twice",
                "help_win_three",
                "run_away_three",
                "fill_four_slots",
                "wear_three_same_genre",
                "take_gear",
                "hold_two_roles",
            )
    }
}

/** Builds the per-seat view. Another player's hand, objectives and the order of a deck never appear in it. */
internal fun Run.view(seat: Int?): Map<String, Any?> {
    fun card(c: Int) = mapOf("card" to c, "def" to s.cards[c])
    val fight = s.fight
    val exposed = fight?.takeIf { fi -> fi.monsters.any { it.has("expose_hand") } }?.fighter
    val players =
        s.players.map { pl ->
            val shown = pl.seat == seat || pl.status("hand_revealed") != null || pl.seat == exposed
            linkedMapOf(
                "seat" to pl.seat,
                "level" to pl.level,
                "handCount" to pl.hand.size,
                "hand" to if (shown) pl.hand.map { card(it) } else null,
                "gear" to
                    pl.gear.map { g ->
                        mapOf(
                            "card" to g.card,
                            "def" to s.cards[g.card],
                            "boost" to g.boost?.let { s.cards[it] },
                            "permit" to (g.permit != null),
                            "active" to gearActive(pl.seat, g),
                            "bonus" to pieceBonus(g),
                        )
                    },
                "gearBonus" to gearBonus(pl.seat),
                "roles" to pl.roles.map { card(it) },
                "attached" to pl.attached.map { card(it) },
                "statuses" to pl.statuses.map { mapOf("name" to it.name, "amount" to it.amount) },
                "objectiveCount" to pl.objectives.size,
                "completed" to pl.completed.map { card(it) },
            )
        }
    val me = seat?.let { s.players.getOrNull(it) }
    val librarianPeek =
        seat != null && seat == s.activeSeat && s.phase == Phase.PREPARE && holds(seat, "librarian") && s.bookDeck.isNotEmpty()
    return linkedMapOf(
        "you" to
            me?.let {
                mapOf(
                    "seat" to it.seat,
                    "level" to it.level,
                    "hand" to it.hand.map { c -> card(c) },
                    "objectives" to it.objectives.map { c -> card(c) },
                    "handLimit" to handLimit(it.seat),
                    "topBook" to if (librarianPeek) s.cards[s.bookDeck.first()] else null,
                )
            },
        "players" to players,
        "turn" to s.turn,
        "activeSeat" to s.activeSeat,
        "firstSeat" to s.firstSeat,
        "phase" to s.phase.name,
        "bookDeckCount" to s.bookDeck.size,
        "treasureDeckCount" to s.treasureDeck.size,
        "bookDiscard" to s.bookDiscard.map { card(it) },
        "treasureDiscard" to s.treasureDiscard.map { card(it) },
        "activeEvents" to
            s.activeEvents.map { mapOf("card" to it.card, "def" to s.cards[it.card], "openedBy" to it.openedBy, "rule" to it.rule) },
        "fight" to
            fight?.let { fi ->
                mapOf(
                    "fighter" to fi.fighter,
                    "helpers" to fi.helpers.map { mapOf("seat" to it.seat, "treasure" to it.treasure, "noReward" to it.noReward) },
                    "monsters" to
                        fi.monsters.map { m ->
                            mapOf(
                                "key" to m.key,
                                "card" to m.card,
                                "def" to m.def,
                                "level" to m.level?.let { monsterLevel(m) },
                                "treasure" to monsterTreasure(m),
                                "enhancers" to m.enhancers.map { card(it) },
                                "isCopy" to m.isCopy,
                            )
                        },
                    "modifiers" to
                        fi.modifiers.map {
                            mapOf(
                                "card" to it.source.takeIf { c -> c >= 0 },
                                "def" to it.source.takeIf { c -> c >= 0 }?.let { c -> s.cards[c] },
                                "side" to it.side.name,
                                "amount" to it.amount,
                                "by" to it.by,
                            )
                        },
                    "fighters" to fighterTotal(),
                    "monstersTotal" to monsterTotal(),
                    "doubleDown" to fi.doubleDown,
                    "toAct" to fi.toAct,
                    "step" to fi.step,
                    "cardsPlayed" to fi.cardsPlayed.mapKeys { it.key.toString() },
                    "monsterSideSeats" to fi.monsterSideSeats.toList(),
                )
            },
        "waitingFor" to s.pending?.seat,
        "waitingKind" to s.pending?.kind?.name,
        "finalRound" to s.finalRound,
        "result" to s.result?.let { mapOf("winners" to it.winners, "reason" to it.reason) },
    )
}
