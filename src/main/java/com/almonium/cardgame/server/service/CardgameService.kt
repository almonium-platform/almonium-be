package com.almonium.cardgame.server.service

import com.almonium.cardgame.bots.SimpleBot
import com.almonium.cardgame.engine.Action
import com.almonium.cardgame.engine.CardCatalog
import com.almonium.cardgame.engine.Engine
import com.almonium.cardgame.engine.GameConfig
import com.almonium.cardgame.engine.GameEvent
import com.almonium.cardgame.engine.GameState
import com.almonium.cardgame.engine.IllegalActionException
import com.almonium.cardgame.server.dto.DecisionView
import com.almonium.cardgame.server.dto.RejectedFrame
import com.almonium.cardgame.server.dto.RoomFrame
import com.almonium.cardgame.server.dto.RoomStatus
import com.almonium.cardgame.server.dto.RoomView
import com.almonium.cardgame.server.dto.SeatView
import com.almonium.cardgame.server.dto.UpdateFrame
import com.almonium.cardgame.server.repository.CardgameStore
import com.almonium.cardgame.server.repository.GameRow
import com.almonium.user.core.exception.ResourceConflictException
import jakarta.persistence.EntityNotFoundException
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.HttpStatus
import org.springframework.scheduling.TaskScheduler
import org.springframework.stereotype.Service
import org.springframework.transaction.PlatformTransactionManager
import org.springframework.transaction.support.TransactionTemplate
import org.springframework.web.server.ResponseStatusException
import java.security.SecureRandom
import java.time.Instant
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

/**
 * Rooms and running games. Every change to a game happens under a lock on its row, is written to
 * the action log and the snapshot in the same transaction, and is sent to the table's sockets only
 * after that transaction has committed.
 */
@Service
class CardgameService(
    private val store: CardgameStore,
    private val codec: CardgameCodec,
    private val hub: CardgameHub,
    transactionManager: PlatformTransactionManager,
    private val scheduler: TaskScheduler,
    @Value("\${cardgame.bot-delay-ms:900}") private val botDelayMs: Long,
) {
    private val tx = TransactionTemplate(transactionManager)
    val catalog: CardCatalog = CardCatalog.fromClasspath()
    val engine = Engine(catalog)
    val cardsJson: String =
        CardgameService::class.java.getResourceAsStream("/cardgame/cards.json")!!.use { it.readBytes().toString(Charsets.UTF_8) }

    /** The latest state of each game this process has touched, so an action need not parse the snapshot. */
    private val live = ConcurrentHashMap<UUID, Live>()
    private val botsDue = ConcurrentHashMap.newKeySet<UUID>()
    private val random = SecureRandom()

    private data class Live(
        val seq: Int,
        val state: GameState,
        /** The decision each seat answered last, so a resend of that answer is recognised. */
        val answered: Map<Int, Int> = emptyMap(),
    )

    private class Change(
        val row: GameRow,
        val seats: List<SeatView>,
        val seq: Int,
        val state: GameState?,
        val events: List<GameEvent>,
    )

    // ---- rooms ----

    fun rooms(userId: UUID): List<RoomView> = store.openRoomsOf(userId).map { roomView(it, store.seats(it.id), userId) }

    fun room(
        id: UUID,
        userId: UUID,
    ): RoomView = roomView(found(store.find(id)), store.seats(id), userId)

    fun create(
        userId: UUID,
        seats: Int,
    ): RoomView {
        if (seats !in 3..6) throw ResponseStatusException(HttpStatus.BAD_REQUEST, "A table seats three to six players")
        val id = UUID.randomUUID()
        tx.executeWithoutResult {
            store.create(id, userId, seats)
            store.seat(id, 0, userId, false)
        }
        return room(id, userId)
    }

    fun join(
        id: UUID,
        userId: UUID,
    ): RoomView =
        lobbyChange(id, userId) { row, seats ->
            if (seats.none { it.userId == userId }) store.seat(id, freeSeat(row, seats), userId, false)
        }

    fun leave(
        id: UUID,
        userId: UUID,
    ) {
        var deleted = false
        val view =
            lobbyChange(id, userId) { row, seats ->
                val mine = seats.firstOrNull { it.userId == userId } ?: return@lobbyChange
                store.unseat(id, mine.seat)
                if (row.hostUserId == userId) {
                    val heir = seats.firstOrNull { it.userId != null && it.userId != userId }
                    if (heir == null) {
                        store.delete(id)
                        deleted = true
                    } else {
                        store.host(id, heir.userId!!)
                    }
                }
            }
        if (deleted) live.remove(view.id)
    }

    fun addBot(
        id: UUID,
        userId: UUID,
    ): RoomView =
        lobbyChange(id, userId) { row, seats ->
            hostOnly(row, userId)
            store.seat(id, freeSeat(row, seats), null, true)
        }

    fun emptySeat(
        id: UUID,
        userId: UUID,
        seat: Int,
    ): RoomView =
        lobbyChange(id, userId) { row, seats ->
            hostOnly(row, userId)
            val target = seats.firstOrNull { it.seat == seat } ?: throw EntityNotFoundException("No such seat")
            if (target.userId == userId) throw ResourceConflictException("The host cannot be removed from the table")
            store.unseat(id, seat)
        }

    fun start(
        id: UUID,
        userId: UUID,
    ): RoomView {
        val change =
            tx.execute {
                val row = found(store.lock(id))
                hostOnly(row, userId)
                if (row.status != RoomStatus.LOBBY) throw ResourceConflictException("The game has already started")
                val seats = store.seats(id)
                if (seats.size != row.seats) throw ResourceConflictException("Every seat must be filled before the game starts")
                val config = GameConfig(players = row.seats)
                val seed = random.nextLong()
                val started = engine.start(config, seed)
                store.start(id, codec.write(config), seed, catalog.hash)
                store.saveSnapshot(id, 0, codec.write(started.state))
                live[id] = Live(0, started.state)
                Change(found(store.find(id)), seats, 0, started.state, started.events)
            }!!
        publish(change)
        return roomView(change.row, change.seats, userId)
    }

    /**
     * Lets a bot play a member's seat while they are away, or hands it back. The member and the
     * host may switch it on; only the member or the host may switch it off.
     */
    fun autopilot(
        id: UUID,
        userId: UUID,
        seat: Int,
        on: Boolean,
    ): RoomView {
        val change =
            tx.execute {
                val row = found(store.lock(id))
                if (row.status != RoomStatus.ACTIVE) throw ResourceConflictException("The game is not being played")
                val target = store.seats(id).firstOrNull { it.seat == seat } ?: throw EntityNotFoundException("No such seat")
                if (target.userId == null) throw ResourceConflictException("That seat is a bot's")
                if (target.userId != userId && row.hostUserId != userId) {
                    throw ResponseStatusException(HttpStatus.FORBIDDEN, "Only that player or the host can do that")
                }
                store.autopilot(id, seat, on)
                Change(row, store.seats(id), -1, null, emptyList())
            }!!
        publish(change)
        return roomView(change.row, change.seats, userId)
    }

    private fun lobbyChange(
        id: UUID,
        userId: UUID,
        change: (row: GameRow, seats: List<SeatView>) -> Unit,
    ): RoomView {
        val after =
            tx.execute {
                val row = found(store.lock(id))
                if (row.status != RoomStatus.LOBBY) throw ResourceConflictException("The game has already started")
                change(row, store.seats(id))
                val now = store.find(id)
                Change(now ?: row, if (now == null) emptyList() else store.seats(id), 0, null, emptyList())
            }!!
        publish(after)
        return roomView(after.row, after.seats, userId)
    }

    private fun freeSeat(
        row: GameRow,
        seats: List<SeatView>,
    ): Int = (0 until row.seats).firstOrNull { s -> seats.none { it.seat == s } } ?: throw ResourceConflictException("The table is full")

    private fun hostOnly(
        row: GameRow,
        userId: UUID,
    ) {
        if (row.hostUserId != userId) throw ResponseStatusException(HttpStatus.FORBIDDEN, "Only the host can do that")
    }

    private fun found(row: GameRow?): GameRow = row ?: throw EntityNotFoundException("No such table")

    private fun roomView(
        row: GameRow,
        seats: List<SeatView>,
        userId: UUID?,
    ) = RoomView(
        id = row.id,
        status = row.status,
        seats = row.seats,
        hostSeat = seats.firstOrNull { it.userId == row.hostUserId }?.seat,
        youSeat = seats.firstOrNull { userId != null && it.userId == userId }?.seat,
        players = seats,
        createdAt = row.createdAt,
        result = row.result?.let { codec.map(it) },
    )

    // ---- the table ----

    /** Subscribes a socket to a table and sends it the room and, once the game runs, the current view. */
    fun sync(
        id: UUID,
        client: TableClient,
        lastSeq: Int,
    ) {
        val row = store.find(id)
        if (row == null) {
            client.send(codec.write(RejectedFrame(id, "not_in_game")))
            return
        }
        hub.watch(id, client)
        val seats = store.seats(id)
        client.send(codec.write(RoomFrame(roomView(row, seats, client.userId))))
        if (row.status == RoomStatus.LOBBY) return
        val current = load(row)
        val seat = seats.firstOrNull { it.userId == client.userId }?.seat
        client.send(codec.write(updateFrame(id, current.seq, current.state, eventsSince(row, lastSeq), seat)))
        nudgeBots(id)
    }

    /** Answers the pending decision. Returns a frame for the sender alone when nothing was applied. */
    fun act(
        id: UUID,
        userId: UUID,
        decisionId: Int,
        action: Action,
    ): Any? = submit(id, userId, action) { live, seat -> checkDecision(id, live, seat, decisionId) }

    /** Plays a card out of turn. The engine accepts it only outside a fight, at a turn-level decision. */
    fun interrupt(
        id: UUID,
        userId: UUID,
        seq: Int,
        action: Action,
    ): Any? =
        submit(id, userId, action) { live, seat ->
            when {
                seq != live.seq -> RejectedFrame(id, "stale_decision", live.state.pending?.id)
                live.state.pending?.seat == seat -> RejectedFrame(id, "illegal_action", live.state.pending?.id)
                else -> null
            }
        }

    private fun checkDecision(
        id: UUID,
        live: Live,
        seat: Int,
        decisionId: Int,
    ): Any? {
        val decision = live.state.pending ?: return RejectedFrame(id, "game_over")
        return when {
            decisionId == decision.id && decision.seat == seat -> null
            live.answered[seat] == decisionId -> updateFrame(id, live.seq, live.state, emptyList(), seat)
            decisionId != decision.id -> RejectedFrame(id, "stale_decision", decision.id)
            else -> RejectedFrame(id, "not_your_decision", decision.id)
        }
    }

    private fun submit(
        id: UUID,
        userId: UUID,
        action: Action,
        refuse: (live: Live, seat: Int) -> Any?,
    ): Any? {
        var reply: Any? = null
        val change =
            tx.execute {
                val row = store.lock(id)
                if (row == null || row.status == RoomStatus.LOBBY) {
                    reply = RejectedFrame(id, "not_in_game")
                    return@execute null
                }
                val seats = store.seats(id)
                val seat = seats.firstOrNull { it.userId == userId }?.seat
                if (seat == null) {
                    reply = RejectedFrame(id, "not_in_game")
                    return@execute null
                }
                val current = load(row)
                if (row.status == RoomStatus.FINISHED || current.state.result != null) {
                    reply = RejectedFrame(id, "game_over")
                    return@execute null
                }
                reply = refuse(current, seat)
                if (reply != null) return@execute null
                try {
                    apply(row, seats, current, seat, action)
                } catch (e: IllegalActionException) {
                    reply = RejectedFrame(id, e.reason, current.state.pending?.id)
                    null
                }
            }
        if (change != null) publish(change)
        return reply
    }

    private fun apply(
        row: GameRow,
        seats: List<SeatView>,
        current: Live,
        seat: Int,
        action: Action,
    ): Change {
        val decisionId =
            current.state.pending
                ?.takeIf { it.seat == seat }
                ?.id
        val applied = engine.apply(current.state, seat, action)
        val seq = current.seq + 1
        store.appendAction(row.id, seq, seat, codec.write(action))
        store.saveSnapshot(row.id, seq, codec.write(applied.state))
        applied.state.result?.let {
            val levels = applied.state.players.map { player -> player.level }
            store.finish(row.id, codec.write(mapOf("winners" to it.winners, "reason" to it.reason, "levels" to levels)))
        }
        live[row.id] = Live(seq, applied.state, if (decisionId == null) current.answered else current.answered + (seat to decisionId))
        return Change(found(store.find(row.id)), seats, seq, applied.state, applied.events)
    }

    /** One move by a bot, if it is a bot's turn to decide. */
    fun botTurn(id: UUID) {
        botsDue.remove(id)
        val change =
            tx.execute {
                val row = store.lock(id) ?: return@execute null
                if (row.status != RoomStatus.ACTIVE) return@execute null
                val seats = store.seats(id)
                val current = load(row)
                val decision = current.state.pending ?: return@execute null
                if (seats.firstOrNull { it.seat == decision.seat }?.bot != true) return@execute null
                val bot = SimpleBot(engine, (row.seed ?: 0) + current.seq)
                apply(row, seats, current, decision.seat, bot.choose(current.state, decision))
            }
        if (change != null) publish(change)
    }

    /** Schedules the next bot move when the table is waiting for a bot. */
    fun nudgeBots(id: UUID) {
        val row = store.find(id) ?: return
        if (row.status != RoomStatus.ACTIVE) return
        val waiting = load(row).state.pending?.seat ?: return
        if (store.seats(id).firstOrNull { it.seat == waiting }?.bot != true) return
        if (!botsDue.add(id)) return
        scheduler.schedule(
            {
                try {
                    botTurn(id)
                } catch (e: RuntimeException) {
                    LOG.error("A bot could not move in card game {}", id, e)
                }
            },
            Instant.now().plusMillis(botDelayMs),
        )
    }

    // ---- state ----

    /** The current state: from memory, else from the snapshot, else by replaying the log from the seed. */
    private fun load(row: GameRow): Live {
        live[row.id]?.takeIf { it.seq == row.seq }?.let { return it }
        val fromSnapshot =
            store.snapshot(row.id)?.takeIf { it.seq == row.seq }?.let {
                try {
                    codec.state(it.state)
                } catch (e: RuntimeException) {
                    LOG.warn("The snapshot of card game {} could not be read; replaying its log", row.id, e)
                    null
                }
            }
        val loaded = Live(row.seq, fromSnapshot ?: replay(row).first)
        live[row.id] = loaded
        return loaded
    }

    /** Rebuilds a game from its seed and its ordered actions, with the events of each step. */
    fun replay(row: GameRow): Pair<GameState, List<Pair<Int, List<GameEvent>>>> {
        val config = codec.config(row.config ?: throw IllegalStateException("Card game ${row.id} has not started"))
        var state = engine.newGame(config, row.seed ?: 0)
        val steps = ArrayList<Pair<Int, List<GameEvent>>>()
        for (step in store.actions(row.id)) {
            val applied = engine.apply(state, step.seat, codec.action(step.action))
            state = applied.state
            steps += step.seq to applied.events
        }
        return state to steps
    }

    private fun eventsSince(
        row: GameRow,
        lastSeq: Int,
    ): List<GameEvent> {
        if (lastSeq <= 0 || lastSeq >= row.seq) return emptyList()
        return replay(row).second.filter { it.first > lastSeq }.flatMap { it.second }
    }

    private fun updateFrame(
        id: UUID,
        seq: Int,
        state: GameState,
        events: List<GameEvent>,
        seat: Int?,
    ) = UpdateFrame(
        gameId = id,
        seq = seq,
        events = events.map { it.forSeat(seat) },
        view = engine.viewFor(state, seat),
        decision = state.pending?.takeIf { it.seat == seat }?.let { DecisionView(it.id, it.kind.name, it.legalActions, it.context) },
        waitingFor = state.pending?.seat,
        interrupts = seat?.let { engine.interrupts(state, it) } ?: emptyList(),
    )

    private fun publish(change: Change) {
        val id = change.row.id
        if (change.state == null || change.seq == 0 || change.state.result != null) {
            hub.publish(id) { userId -> codec.write(RoomFrame(roomView(change.row, change.seats, userId))) }
        }
        if (change.state == null) {
            nudgeBots(id)
            return
        }
        val state = change.state
        hub.publish(id) { userId ->
            val seat = change.seats.firstOrNull { it.userId == userId }?.seat
            codec.write(updateFrame(id, change.seq, state, change.events, seat))
        }
        nudgeBots(id)
    }

    companion object {
        private val LOG = LoggerFactory.getLogger(CardgameService::class.java)
    }
}
