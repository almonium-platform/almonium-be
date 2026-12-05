package com.almonium.cardgame.engine

/**
 * A table for rule tests. It starts every game the same way: seat 0 to play, level 1, empty hands and no
 * objectives, so a test puts down only the cards its rule needs.
 */
internal class Table(
    players: Int = 4,
    seed: Long = 7,
    config: GameConfig = GameConfig(players = players),
) {
    val engine = Engine(CATALOG)
    var s: GameState = engine.newGame(config, seed)
    val events = ArrayList<GameEvent>()
    private val claimed = HashSet<Int>()

    init {
        edit { run ->
            for (p in run.s.players) {
                p.hand.forEach { run.discard(it) }
                p.objectives.forEach { run.discard(it) }
            }
            run.s =
                run.s.copy(
                    bookDeck = run.s.bookDeck + run.s.bookDiscard,
                    bookDiscard = emptyList(),
                    treasureDeck = run.s.treasureDeck + run.s.treasureDiscard,
                    treasureDiscard = emptyList(),
                    firstSeat = 0,
                    phase = Phase.PREPARE,
                    tasks = listOf(Task(TaskKind.TURN, seat = 0)),
                )
        }
        events.clear()
    }

    /** Changes the state by hand, then lets the engine ask its question again with a fresh legal list. */
    fun edit(change: (run: Run) -> Unit) {
        val run = Run(CATALOG, s)
        change(run)
        run.s = run.s.copy(pending = null)
        run.advance()
        s = run.s
        events += run.events
    }

    fun card(def: String): Int {
        val found = s.cards.indices.first { s.cards[it] == def && it !in claimed }
        claimed += found
        return found
    }

    fun hand(
        seat: Int,
        vararg defs: String,
    ): List<Int> {
        val cards = defs.map { card(it) }
        edit { run -> cards.forEach { run.toHand(seat, it) } }
        return cards
    }

    fun gear(
        seat: Int,
        vararg defs: String,
    ): List<Int> {
        val cards = defs.map { card(it) }
        edit { run ->
            cards.forEach { c ->
                run.detach(c)
                run.setP(seat) { it.copy(gear = it.gear + GearInPlay(c)) }
            }
        }
        return cards
    }

    fun role(
        seat: Int,
        def: String,
    ): Int {
        val c = card(def)
        edit { run ->
            run.detach(c)
            run.setP(seat) { it.copy(roles = it.roles + c) }
        }
        return c
    }

    fun objective(
        seat: Int,
        def: String,
    ): Int {
        val c = card(def)
        edit { run ->
            run.detach(c)
            run.setP(seat) { it.copy(objectives = it.objectives + c) }
        }
        return c
    }

    /** Starts a fresh turn for a seat, as if the turns before it had passed with nothing happening. */
    fun startTurn(seat: Int) = edit { run -> run.s = run.s.copy(fight = null, tasks = listOf(Task(TaskKind.TURN, seat = seat))) }

    fun view(seat: Int): Map<String, Any?> = engine.viewFor(s, seat)

    fun fighters(): Int = Run(CATALOG, s).fighterTotal()

    fun monsters(): Int = Run(CATALOG, s).monsterTotal()

    fun level(
        seat: Int,
        level: Int,
    ) = edit { run -> run.setP(seat) { it.copy(level = level) } }

    /** Puts cards on top of the book deck, the first one named on top. */
    fun topOfBook(vararg defs: String): List<Int> {
        val cards = defs.map { card(it) }
        edit { run ->
            cards.forEach { run.detach(it) }
            run.s = run.s.copy(bookDeck = cards + run.s.bookDeck)
        }
        return cards
    }

    fun topOfTreasure(vararg defs: String): List<Int> {
        val cards = defs.map { card(it) }
        edit { run ->
            cards.forEach { run.detach(it) }
            run.s = run.s.copy(treasureDeck = cards + run.s.treasureDeck)
        }
        return cards
    }

    /** Makes the next die show this face. Nothing else random may happen before the roll. */
    fun nextRoll(face: Int) {
        var seed = s.rng
        while (true) {
            val probe = Run(CATALOG, s.copy(rng = seed))
            if (probe.rand(6) + 1 == face) break
            seed++
        }
        s = s.copy(rng = seed)
    }

    val decision: Decision get() = s.pending ?: throw AssertionError("The game is over: ${s.result}")
    val kind: DecisionKind get() = decision.kind
    val legal: List<Action> get() = decision.legalActions

    fun p(seat: Int): PlayerState = s.players[seat]

    fun defs(cards: List<Int>): List<String> = cards.map { s.cards[it] }

    fun act(
        seat: Int,
        action: Action,
    ) {
        val applied = engine.apply(s, seat, action)
        s = applied.state
        events += applied.events
    }

    fun act(action: Action) = act(decision.seat, action)

    fun pass() = act(Action.PASS)

    /** Opens the top book and declines to double down if a fight starts. */
    fun open(doubleDown: Boolean = false) {
        act(Action("open_book"))
        if (s.pending?.kind == DecisionKind.DOUBLE_DOWN) act(Action("double_down", declare = doubleDown))
    }

    /** Every seat passes until the fight is decided. */
    fun passAll() {
        while (s.pending?.kind == DecisionKind.FIGHT_ACTION) pass()
    }

    fun playCard(
        seat: Int,
        card: Int,
        targets: Targets? = null,
        option: String? = null,
    ) = act(seat, Action("play_card", card = card, targets = targets, option = option))

    /** Passes for other seats until this seat is asked for its fight action. */
    fun untilFightTurnOf(seat: Int) {
        while (s.pending?.kind == DecisionKind.FIGHT_ACTION && decision.seat != seat) pass()
        check(s.pending?.kind == DecisionKind.FIGHT_ACTION && decision.seat == seat) { "Seat $seat is not asked: ${s.pending}" }
    }

    fun happened(type: String): List<GameEvent> = events.filter { it.type == type }

    companion object {
        val CATALOG: CardCatalog = CardCatalog.fromClasspath()
    }
}
