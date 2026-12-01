package com.almonium.cardgame.engine

/**
 * One call into the engine: the state being rebuilt and the events it produces. Every rule is a
 * function on this class, spread over the files of this package. Nothing here outlives the call.
 */
internal class Run(
    val cat: CardCatalog,
    var s: GameState,
) {
    val events = ArrayList<GameEvent>()
    val cfg: GameConfig get() = s.config
    val n: Int get() = s.players.size

    fun def(card: Int): CardDef = cat[s.cards[card]]

    fun p(seat: Int): PlayerState = s.players[seat]

    fun setP(
        seat: Int,
        change: (PlayerState) -> PlayerState,
    ) {
        s = s.copy(players = s.players.map { if (it.seat == seat) change(it) else it })
    }

    val f: FightState get() = s.fight ?: throw IllegalStateException("No fight")

    fun setF(change: (FightState) -> FightState) {
        s.fight?.let { s = s.copy(fight = change(it)) }
    }

    fun left(seat: Int): Int = (seat + 1) % n

    fun right(seat: Int): Int = (seat + n - 1) % n

    /** Every seat, clockwise, starting with `from`. */
    fun clockwise(from: Int): List<Int> = (0 until n).map { (from + it) % n }

    // ---- events ----

    fun emit(
        type: String,
        vararg data: Pair<String, Any?>,
    ) {
        events += GameEvent(type, linkedMapOf(*data))
    }

    fun emitSecret(
        type: String,
        visibleTo: List<Int>,
        secret: Map<String, Any?>,
        vararg data: Pair<String, Any?>,
    ) {
        events += GameEvent(type, linkedMapOf(*data), visibleTo, secret)
    }

    // ---- the seeded generator ----

    fun rand(bound: Int): Int {
        var z = s.rng + -0x61c8864680b583ebL
        s = s.copy(rng = z)
        z = (z xor (z ushr 30)) * -0x40a7b892e31b1a47L
        z = (z xor (z ushr 27)) * -0x6b2fb644ecceee15L
        z = z xor (z ushr 31)
        return Math.floorMod(z, bound.toLong()).toInt()
    }

    fun <T> shuffled(list: List<T>): List<T> {
        val out = list.toMutableList()
        for (i in out.size - 1 downTo 1) {
            val j = rand(i + 1)
            val keep = out[i]
            out[i] = out[j]
            out[j] = keep
        }
        return out
    }

    // ---- the task stack ----

    fun push(task: Task) {
        if (s.result != null) return
        s = s.copy(tasks = s.tasks + task)
    }

    fun pop() {
        if (s.result != null) return
        s = s.copy(tasks = s.tasks.dropLast(1))
    }

    fun top(): Task = s.tasks.last()

    fun setTop(task: Task) {
        if (s.result != null) return
        s = s.copy(tasks = s.tasks.dropLast(1) + task)
    }

    fun ask(
        seat: Int,
        kind: DecisionKind,
        actions: List<Action>,
        context: Map<String, Any?> = emptyMap(),
    ) {
        check(actions.isNotEmpty()) { "Empty legal list for $kind" }
        val id = s.decisionSeq + 1
        s =
            s.copy(
                pending = Decision(id, seat, kind, actions.distinct(), context),
                decisionSeq = id,
                decisionCount = s.decisionCount + 1,
            )
    }

    fun finish(
        winners: List<Int>,
        reason: String,
    ) {
        if (s.result != null) return
        s = s.copy(result = GameResult(winners, reason), pending = null, tasks = emptyList(), phase = Phase.OVER)
        emit("game_over", "winners" to winners, "reason" to reason)
    }

    // ---- where cards are ----

    /** Takes a card out of wherever it is. A piece of gear takes its boost along to the discard pile. */
    fun detach(card: Int) {
        val lostAttachments = ArrayList<Int>()
        val players =
            s.players.map { pl ->
                var gear = pl.gear
                if (gear.any { card in it.all }) {
                    gear =
                        gear.mapNotNull { g ->
                            when (card) {
                                g.card -> {
                                    lostAttachments += listOfNotNull(g.boost, g.permit)
                                    null
                                }

                                g.boost -> {
                                    g.copy(boost = null)
                                }

                                g.permit -> {
                                    g.copy(permit = null)
                                }

                                else -> {
                                    g
                                }
                            }
                        }
                }
                if (card in pl.hand || card in pl.roles || card in pl.attached || card in pl.objectives || gear !== pl.gear) {
                    pl.copy(
                        hand = pl.hand - card,
                        gear = gear,
                        roles = pl.roles - card,
                        attached = pl.attached - card,
                        objectives = pl.objectives - card,
                        exemptGear = pl.exemptGear.takeIf { it != card },
                    )
                } else {
                    pl
                }
            }
        s =
            s.copy(
                players = players,
                bookDeck = s.bookDeck - card,
                bookDiscard = s.bookDiscard - card,
                treasureDeck = s.treasureDeck - card,
                treasureDiscard = s.treasureDiscard - card,
                objectiveDeck = s.objectiveDeck - card,
                limbo = s.limbo - card,
                activeEvents = s.activeEvents.filter { it.card != card },
                fight =
                    s.fight?.let { fight ->
                        fight.copy(
                            monsters =
                                fight.monsters
                                    .filter { it.card != card || it.isCopy }
                                    .map { it.copy(enhancers = it.enhancers - card) },
                        )
                    },
            )
        for (extra in lostAttachments) {
            s = s.copy(treasureDiscard = s.treasureDiscard + extra)
        }
    }

    fun discard(card: Int) {
        detach(card)
        s =
            when (def(card).deck) {
                Pile.BOOK -> s.copy(bookDiscard = s.bookDiscard + card)
                Pile.TREASURE -> s.copy(treasureDiscard = s.treasureDiscard + card)
                Pile.OBJECTIVE -> s.copy(objectiveDeck = s.objectiveDeck + card)
            }
    }

    fun discardFrom(
        seat: Int,
        card: Int,
    ) {
        discard(card)
        emit("card_discarded", "seat" to seat, "card" to card, "def" to s.cards[card])
    }

    fun toHand(
        seat: Int,
        card: Int,
    ) {
        detach(card)
        setP(seat) { it.copy(hand = it.hand + card) }
    }

    fun toLimbo(card: Int) {
        detach(card)
        s = s.copy(limbo = s.limbo + card)
    }

    /** Draws the top book card for the caller to place. Emptying the deck starts the last round. */
    fun takeBook(): Int? {
        val card = s.bookDeck.firstOrNull() ?: return null
        s = s.copy(bookDeck = s.bookDeck.drop(1))
        if (s.bookDeck.isEmpty()) s = s.copy(finalRound = true)
        return card
    }

    fun takeTreasure(): Int? {
        if (s.treasureDeck.isEmpty() && s.treasureDiscard.isNotEmpty()) {
            s = s.copy(treasureDeck = shuffled(s.treasureDiscard), treasureDiscard = emptyList())
        }
        val card = s.treasureDeck.firstOrNull() ?: return null
        s = s.copy(treasureDeck = s.treasureDeck.drop(1))
        return card
    }

    fun drawTreasure(
        seat: Int,
        count: Int,
        faceUp: Boolean,
    ): List<Int> {
        val drawn = ArrayList<Int>()
        repeat(count) {
            val card = takeTreasure() ?: return@repeat
            setP(seat) { it.copy(hand = it.hand + card) }
            drawn += card
            drawnEvent(seat, card, "treasure", faceUp)
        }
        return drawn
    }

    fun drawnEvent(
        seat: Int,
        card: Int,
        deck: String,
        faceUp: Boolean,
    ) {
        val identity = mapOf("card" to card, "def" to s.cards[card])
        if (faceUp) {
            emit("card_drawn", "seat" to seat, "deck" to deck, "card" to card, "def" to s.cards[card])
        } else {
            emitSecret("card_drawn", listOf(seat), identity, "seat" to seat, "deck" to deck)
        }
    }

    // ---- players ----

    fun holds(
        seat: Int,
        role: String,
    ): Boolean = p(seat).roles.any { s.cards[it] == role }

    fun hasInHand(
        seat: Int,
        defId: String,
    ): Int? = p(seat).hand.firstOrNull { s.cards[it] == defId }

    fun gearCard(
        seat: Int,
        defId: String,
    ): Int? = p(seat).gear.firstOrNull { s.cards[it.card] == defId }?.card

    /** Hand cards that may be discarded, given away or used to pay: everything but junk curses. */
    fun spendable(seat: Int): List<Int> = p(seat).hand.filter { !def(it).isJunk }

    /** One card per distinct definition, so a legal list does not repeat identical choices. */
    fun distinctByDef(cards: List<Int>): List<Int> = cards.distinctBy { s.cards[it] }

    fun rule(name: String): Boolean = s.activeEvents.any { it.rule == name }

    fun bump(
        seat: Int,
        counter: String,
        by: Int = 1,
    ) {
        setP(seat) { it.copy(counters = it.counters + (counter to it.counter(counter) + by)) }
    }

    fun setLevel(
        seat: Int,
        level: Int,
        reason: String,
    ) {
        val old = p(seat).level
        val next = level.coerceIn(1, cfg.winLevel)
        if (next == old) return
        setP(seat) { it.copy(level = next) }
        emit("level_changed", "seat" to seat, "from" to old, "to" to next, "reason" to reason)
        if (next >= cfg.winLevel) finish(listOf(seat), "level_10")
    }

    fun gainLevels(
        seat: Int,
        count: Int,
        max: Int,
        reason: String,
    ) {
        val level = p(seat).level
        if (level >= max) return
        setLevel(seat, minOf(level + count, max), reason)
    }

    fun loseLevels(
        seat: Int,
        count: Int,
        reason: String,
    ) = setLevel(seat, maxOf(1, p(seat).level - count), reason)

    fun fallToCheckpoint(seat: Int) {
        val level = p(seat).level
        val before = level
        setLevel(seat, if (level >= cfg.checkpoint) cfg.checkpoint else 1, "checkpoint")
        if (before != p(seat).level) emit("checkpoint_fall", "seat" to seat)
    }

    fun dropToLowest(seat: Int) {
        val level = p(seat).level
        val lowest = s.players.minOf { it.level }
        val floor = if (level >= cfg.checkpoint) maxOf(lowest, cfg.checkpoint) else lowest
        setLevel(seat, minOf(level, floor), "drop_to_lowest")
    }

    fun addStatus(
        seat: Int,
        status: Status,
    ) {
        setP(seat) { it.copy(statuses = it.statuses + status.copy(sinceTurn = s.turn, sinceFight = s.fights)) }
        emit("status_added", "seat" to seat, "name" to status.name, "amount" to status.amount)
    }

    fun endStatus(
        seat: Int,
        status: Status,
    ) {
        setP(seat) { it.copy(statuses = it.statuses - status) }
        emit("status_removed", "seat" to seat, "name" to status.name)
        val card = status.card
        if (card != null && card in p(seat).attached && p(seat).statuses.none { it.card == card }) discard(card)
    }

    /** A marker that binds "your next fight", if it was laid before the fight now being fought began. */
    fun fightStatus(
        seat: Int,
        name: String,
    ): Status? = p(seat).statuses.firstOrNull { it.name == name && it.sinceFight < s.fights }

    fun endStatuses(
        seat: Int,
        until: String,
    ) {
        for (status in p(seat).statuses.filter { it.until == until }) endStatus(seat, status)
    }

    // ---- gear ----

    fun gearActive(
        seat: Int,
        gear: GearInPlay,
    ): Boolean {
        val need = def(gear.card).onlyFor ?: return true
        return holds(seat, need) || gear.permit != null || (p(seat).exemptGear == gear.card && holds(seat, "bookseller"))
    }

    fun pieceBonus(gear: GearInPlay): Int = def(gear.card).bonus + (gear.boost?.let { def(it).bonus } ?: 0)

    fun setBonus(seat: Int): Int {
        val perGenre =
            p(seat)
                .gear
                .mapNotNull { def(it.card).genre }
                .groupingBy { it }
                .eachCount()
        return cfg.setBonus * perGenre.count { it.value >= 2 }
    }

    fun gearBonus(seat: Int): Int = p(seat).gear.filter { gearActive(seat, it) }.sumOf { pieceBonus(it) } + setBonus(seat)

    fun slotsOf(gear: GearInPlay): Int {
        val d = def(gear.card)
        if (d.slot != "gear") return 0
        val pocket = gear.boost?.let { b -> def(b).abilities.any { it.id == "large_takes_one_slot" } } ?: false
        return if (pocket) 1 else d.slotsUsed
    }

    fun slotsUsed(gear: List<GearInPlay>): Int = gear.sumOf { slotsOf(it) }

    fun slotCapacity(gear: List<GearInPlay>): Int =
        cfg.gearSlots + gear.sumOf { g -> def(g.card).abilities.filter { it.id == "extra_gear_slot" }.sumOf { it.int("count", 1) } }

    fun trinkets(gear: List<GearInPlay>): Int = gear.count { def(it.card).slot == "trinket" }

    fun fits(gear: List<GearInPlay>): Boolean =
        slotsUsed(gear) <= slotCapacity(gear) &&
            trinkets(gear) <= cfg.trinketLimit &&
            gear.count { def(it.card).slot == "none" } <= 1

    fun goldOf(
        seat: Int,
        card: Int,
    ): Int {
        val piece = p(seat).gear.firstOrNull { it.card == card }
        val extra = piece?.boost?.let { b -> def(b).abilities.filter { it.id == "gear_gold_bonus" }.sumOf { it.int("gold") } } ?: 0
        return def(card).gold + extra
    }

    /** Items a player may give up for gold: gear on the table and gear or boosts in hand. */
    fun sellable(seat: Int): List<Int> = p(seat).gear.map { it.card } + p(seat).hand.filter { def(it).isItem && def(it).gold > 0 }

    fun stealable(gear: GearInPlay): Boolean = gear.boost?.let { b -> def(b).abilities.none { it.id == "unstealable" } } ?: true

    /** Moves a piece of gear, with what is attached to it, to another player: onto the table if it fits, else to hand. */
    fun moveGear(
        from: Int,
        to: Int,
        card: Int,
    ) {
        val piece = p(from).gear.firstOrNull { it.card == card } ?: return
        setP(from) { it.copy(gear = it.gear - piece, exemptGear = it.exemptGear.takeIf { e -> e != card }) }
        land(from, to, piece)
        bump(to, "took_gear")
        afterGearLost(from, card)
    }

    /** Puts a piece that has left one table in front of its new owner: on the table if it fits, else in hand. */
    fun land(
        from: Int,
        to: Int,
        piece: GearInPlay,
    ) {
        val card = piece.card
        val restricted = def(card).onlyFor?.let { !holds(to, it) && piece.permit == null } ?: false
        if (!restricted && fits(p(to).gear + piece)) {
            setP(to) { it.copy(gear = it.gear + piece) }
        } else {
            setP(to) { it.copy(hand = it.hand + card) }
            for (extra in listOfNotNull(piece.boost, piece.permit)) s = s.copy(treasureDiscard = s.treasureDiscard + extra)
        }
        emit("card_moved", "card" to card, "def" to s.cards[card], "from" to from, "to" to to)
        emit("gear_changed", "seat" to from)
        emit("gear_changed", "seat" to to)
    }

    fun loseGear(
        seat: Int,
        card: Int,
    ) {
        if (p(seat).gear.none { it.card == card }) return
        discard(card)
        emit("card_discarded", "seat" to seat, "card" to card, "def" to s.cards[card])
        emit("gear_changed", "seat" to seat)
        afterGearLost(seat, card)
    }

    /** Book Cart: whoever loses it gives up one more piece of gear. */
    private fun afterGearLost(
        seat: Int,
        card: Int,
    ) {
        if (def(card).script("book_cart_lost") && p(seat).gear.isNotEmpty()) {
            push(Task(TaskKind.PICK, seat = seat, from = seat, n = 1, tag = "lose_gear"))
        }
    }

    /** Gear must fit the slots: a player whose table no longer fits gives pieces up until it does. */
    fun enforceSlots(seat: Int) {
        if (!fits(p(seat).gear)) push(Task(TaskKind.PICK, seat = seat, from = seat, n = 9, tag = "fit_gear"))
    }

    fun bestGear(seat: Int): Int? = p(seat).gear.maxByOrNull { pieceBonus(it) }?.card

    fun lowestOther(seat: Int): Int? {
        val others = clockwise(seat).drop(1)
        val min = others.minOfOrNull { p(it).level } ?: return null
        return others.first { p(it).level == min }
    }
}
