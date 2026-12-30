package com.almonium.cardgame.server

import com.almonium.cardgame.bots.SimpleBot
import com.almonium.cardgame.engine.Action
import com.almonium.cardgame.engine.DecisionKind
import com.almonium.cardgame.engine.GameState
import com.almonium.cardgame.engine.Table
import com.almonium.cardgame.engine.Targets
import com.almonium.cardgame.server.dto.RejectedFrame
import com.almonium.cardgame.server.dto.RoomStatus
import com.almonium.cardgame.server.dto.UpdateFrame
import com.almonium.cardgame.server.repository.CardgameStore
import com.almonium.cardgame.server.service.CardgameCodec
import com.almonium.cardgame.server.service.CardgameHub
import com.almonium.cardgame.server.service.CardgameService
import com.almonium.cardgame.server.service.TableClient
import com.almonium.config.PostgresContainer
import com.almonium.user.core.exception.ResourceConflictException
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.Mockito
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest
import org.springframework.boot.testcontainers.context.ImportTestcontainers
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import org.springframework.scheduling.TaskScheduler
import org.springframework.test.context.jdbc.Sql
import org.springframework.transaction.PlatformTransactionManager
import org.springframework.web.server.ResponseStatusException
import org.springframework.web.socket.TextMessage
import org.springframework.web.socket.WebSocketSession
import java.lang.reflect.Proxy
import java.util.UUID

/** Build step 4 of the technical handoff, against the real schema: rooms, the action rules of the server, and storage. */
@DataJpaTest
@ImportTestcontainers(PostgresContainer::class)
@Sql(scripts = ["classpath:db/add-users.sql"], executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
internal class CardgameServiceTest {
    @Autowired
    lateinit var jdbc: JdbcTemplate

    @Autowired
    lateinit var transactions: PlatformTransactionManager

    private val codec = CardgameCodec()
    private val hub = CardgameHub()
    private lateinit var store: CardgameStore
    private lateinit var service: CardgameService
    private lateinit var members: List<UUID>

    /** A socket that records every frame it is sent. */
    private inner class Socket(
        val userId: UUID,
    ) {
        val frames = ArrayList<Map<String, Any?>>()
        private val id = UUID.randomUUID().toString()
        val client =
            TableClient(
                Proxy.newProxyInstance(javaClass.classLoader, arrayOf(WebSocketSession::class.java)) { _, method, args ->
                    when (method.name) {
                        "getId" -> {
                            id
                        }

                        "isOpen" -> {
                            true
                        }

                        "sendMessage" -> {
                            frames += codec.map((args[0] as TextMessage).payload)
                            null
                        }

                        "hashCode" -> {
                            id.hashCode()
                        }

                        "equals" -> {
                            false
                        }

                        "toString" -> {
                            "socket $id"
                        }

                        else -> {
                            when (method.returnType) {
                                Int::class.javaPrimitiveType -> 0
                                Boolean::class.javaPrimitiveType -> false
                                else -> null
                            }
                        }
                    }
                } as WebSocketSession,
                userId,
            )

        fun last(type: String): Map<String, Any?> = frames.last { it["type"] == type }
    }

    @BeforeEach
    fun setUp() {
        store = CardgameStore(NamedParameterJdbcTemplate(jdbc))
        service = newService()
        val extra = listOf(UUID.randomUUID(), UUID.randomUUID())
        extra.forEachIndexed { index, id ->
            jdbc.update(
                "insert into user_core (id, username, email, email_verified, registered, setup_step) values (?, ?, ?, true, current_timestamp, 'COMPLETED')",
                id,
                "reader$index",
                "reader$index@email.com",
            )
        }
        members =
            listOf(UUID.fromString("01956ce2-34fa-71f2-97b1-dacd41dbaba1"), UUID.fromString("01956cde-a541-7ac1-8b32-2896d096ecdf")) + extra
    }

    private fun newService() = CardgameService(store, codec, hub, transactions, Mockito.mock(TaskScheduler::class.java), 0)

    private fun startedGame(humans: Int = 4): UUID {
        val id = service.create(members[0], 4).id
        for (i in 1 until humans) service.join(id, members[i])
        repeat(4 - humans) { service.addBot(id, members[0]) }
        service.start(id, members[0])
        return id
    }

    private fun state(id: UUID): GameState = codec.state(store.snapshot(id)!!.state)

    private fun seq(id: UUID): Int = store.find(id)!!.seq

    /** Plays the member's seat, or a bot's, with the simple bot's choice. */
    private fun playOneStep(id: UUID) {
        val current = state(id)
        val decision = current.pending!!
        val seat = store.seats(id).first { it.seat == decision.seat }
        if (seat.bot) {
            service.botTurn(id)
        } else {
            val reply = service.act(id, seat.userId!!, decision.id, SimpleBot(service.engine, 5L + seq(id)).choose(current, decision))
            assertThat(reply).isNull()
        }
    }

    @Test
    fun `a room fills seat by seat and starts only when every seat is taken`() {
        val room = service.create(members[0], 3)
        assertThat(room.status).isEqualTo(RoomStatus.LOBBY)
        assertThat(room.youSeat).isEqualTo(0)
        assertThat(service.join(room.id, members[1]).youSeat).isEqualTo(1)
        assertThat(service.join(room.id, members[1]).players).hasSize(2)
        assertThatThrownBy { service.start(room.id, members[0]) }.isInstanceOf(ResourceConflictException::class.java)
        assertThatThrownBy { service.addBot(room.id, members[1]) }.isInstanceOf(ResponseStatusException::class.java)
        val full = service.addBot(room.id, members[0])
        assertThat(full.players.map { it.bot }).containsExactly(false, false, true)
        assertThatThrownBy { service.join(room.id, members[2]) }.isInstanceOf(ResourceConflictException::class.java)
        assertThat(service.start(room.id, members[0]).status).isEqualTo(RoomStatus.ACTIVE)
        assertThat(service.rooms(members[1]).map { it.id }).containsExactly(room.id)
        assertThat(service.rooms(members[2])).isEmpty()
    }

    @Test
    fun `a table seats three to six players`() {
        assertThatThrownBy { service.create(members[0], 2) }.isInstanceOf(ResponseStatusException::class.java)
        assertThatThrownBy { service.create(members[0], 7) }.isInstanceOf(ResponseStatusException::class.java)
    }

    @Test
    fun `a host who leaves the lobby hands the table on and the last member to leave closes it`() {
        val id = service.create(members[0], 3).id
        service.join(id, members[1])
        service.leave(id, members[0])
        assertThat(service.room(id, members[1]).hostSeat).isEqualTo(1)
        service.leave(id, members[1])
        assertThat(store.find(id)).isNull()
    }

    @Test
    fun `an action from the wrong seat or with an old decision id is rejected and changes nothing`() {
        val id = startedGame()
        val decision = state(id).pending!!
        val other = members[(decision.seat + 1) % 4]
        val owner = members[decision.seat]

        val wrongSeat = service.act(id, other, decision.id, decision.legalActions.first()) as RejectedFrame
        assertThat(wrongSeat.reason).isEqualTo("not_your_decision")
        val stale = service.act(id, owner, decision.id - 1, decision.legalActions.first()) as RejectedFrame
        assertThat(stale.reason).isEqualTo("stale_decision")
        assertThat(stale.currentDecisionId).isEqualTo(decision.id)
        val illegal = service.act(id, owner, decision.id, Action("second_draw")) as RejectedFrame
        assertThat(illegal.reason).isEqualTo("illegal_action")
        val stranger = service.act(id, UUID.randomUUID(), decision.id, decision.legalActions.first()) as RejectedFrame
        assertThat(stranger.reason).isEqualTo("not_in_game")

        assertThat(seq(id)).isEqualTo(0)
        assertThat(store.actions(id)).isEmpty()
    }

    @Test
    fun `the same action sent twice is applied once`() {
        val id = startedGame()
        val decision = state(id).pending!!
        val owner = members[decision.seat]
        assertThat(service.act(id, owner, decision.id, decision.legalActions.first())).isNull()
        val again = service.act(id, owner, decision.id, decision.legalActions.first())
        assertThat(again).isInstanceOf(UpdateFrame::class.java)
        assertThat(seq(id)).isEqualTo(1)
        assertThat(store.actions(id)).hasSize(1)
    }

    @Test
    fun `every seat is sent each change and only the seat that must act gets the decision`() {
        val id = startedGame()
        val sockets = members.map { Socket(it) }
        sockets.forEach { service.sync(id, it.client, 0) }
        val decision = state(id).pending!!
        service.act(id, members[decision.seat], decision.id, decision.legalActions.first())
        val next = state(id).pending!!
        for ((seat, socket) in sockets.withIndex()) {
            val update = socket.last("update")
            assertThat(update["seq"]).isEqualTo(1)
            assertThat(update["waitingFor"]).isEqualTo(next.seat)
            assertThat(update["decision"] != null).isEqualTo(seat == next.seat)
            @Suppress("UNCHECKED_CAST")
            val players = (update["view"] as Map<String, Any?>)["players"] as List<Map<String, Any?>>
            assertThat(players.filter { it["seat"] != seat }).allMatch { it["hand"] == null }
            assertThat(players.single { it["seat"] == seat }["hand"]).isNotNull()
        }
    }

    @Test
    fun `a client that reconnects gets the current view and the events it missed and can continue`() {
        val id = startedGame()
        repeat(12) { playOneStep(id) }
        val decision = state(id).pending!!
        val socket = Socket(members[decision.seat])
        service.sync(id, socket.client, 9)
        assertThat(socket.frames.first()["type"]).isEqualTo("room")
        val update = socket.last("update")
        assertThat(update["seq"]).isEqualTo(12)
        @Suppress("UNCHECKED_CAST")
        assertThat((update["decision"] as Map<String, Any?>)["id"]).isEqualTo(decision.id)
        assertThat(service.act(id, members[decision.seat], decision.id, decision.legalActions.first())).isNull()
        assertThat(socket.last("update")["seq"]).isEqualTo(13)
    }

    @Test
    fun `a spectator gets the public view with no hand at all`() {
        val id = startedGame()
        val socket = Socket(UUID.fromString("01956cde-a541-7ac1-8b32-2896d096ecdf").let { members[1] })
        val watcher = Socket(UUID.randomUUID())
        service.sync(id, socket.client, 0)
        service.sync(id, watcher.client, 0)
        @Suppress("UNCHECKED_CAST")
        val view = watcher.last("update")["view"] as Map<String, Any?>
        assertThat(view["you"]).isNull()
        @Suppress("UNCHECKED_CAST")
        assertThat(view["players"] as List<Map<String, Any?>>).allMatch { it["hand"] == null }
        assertThat(watcher.last("update")["decision"]).isNull()
    }

    private fun plant(
        id: UUID,
        planted: GameState,
    ) {
        store.saveSnapshot(id, seq(id), codec.write(planted))
        service = newService()
    }

    @Test
    fun `an interrupt is accepted outside a fight`() {
        val id = startedGame()
        val table = Table()
        val curse = table.hand(1, "spoiler").single()
        table.level(0, 3)
        plant(id, table.s)
        val reply = service.interrupt(id, members[1], seq(id), Action("play_card", card = curse, targets = Targets(seat = 0)))
        assertThat(reply).isNull()
        assertThat(state(id).players[0].level).isEqualTo(2)
        assertThat(state(id).pending!!.kind).isEqualTo(DecisionKind.PREPARE)
        assertThat(seq(id)).isEqualTo(1)
    }

    @Test
    fun `an interrupt is refused inside a fight`() {
        val id = startedGame()
        val table = Table()
        val curse = table.hand(1, "spoiler").single()
        table.hand(0, "dramatic_pause")
        table.level(0, 3)
        table.topOfBook("unpronounceable_name")
        table.open()
        assertThat(table.kind).isEqualTo(DecisionKind.FIGHT_ACTION)
        plant(id, table.s)
        val reply = service.interrupt(id, members[1], seq(id), Action("play_card", card = curse, targets = Targets(seat = 0)))
        assertThat((reply as RejectedFrame).reason).isEqualTo("not_your_decision")
        assertThat(state(id).players[0].level).isEqualTo(3)
        assertThat(seq(id)).isEqualTo(0)
    }

    @Test
    fun `a server restart in the middle of a game loses nothing`() {
        val id = startedGame()
        repeat(40) { playOneStep(id) }
        val before = Socket(members[2]).also { service.sync(id, it.client, 0) }.last("update")
        service = newService()
        val after = Socket(members[2]).also { service.sync(id, it.client, 0) }.last("update")
        assertThat(after).isEqualTo(before)
        playOneStep(id)
        assertThat(seq(id)).isEqualTo(41)
    }

    @Test
    fun `the action log replays from the seed to the stored state`() {
        val id = startedGame()
        repeat(60) { if (state(id).result == null) playOneStep(id) }
        val replayed = service.replay(store.find(id)!!)
        val stored = state(id).toString()
        val rebuilt = replayed.first.toString()
        val at = stored.indices.firstOrNull { it >= rebuilt.length || stored[it] != rebuilt[it] } ?: stored.length
        assertThat(rebuilt.drop(maxOf(0, at - 100)).take(220)).isEqualTo(stored.drop(maxOf(0, at - 100)).take(220))
        assertThat(service.engine.hash(replayed.first)).isEqualTo(service.engine.hash(state(id)))
        assertThat(replayed.second.map { it.first }).isEqualTo((1..seq(id)).toList())
    }

    @Test
    fun `four members play one whole game to the end`() {
        val id = startedGame()
        var steps = 0
        while (state(id).result == null && steps++ < 5000) playOneStep(id)
        val row = store.find(id)!!
        assertThat(row.status).isEqualTo(RoomStatus.FINISHED)
        assertThat(codec.map(row.result!!)["reason"]).isIn("level_10", "clock", "shared", "duel", "gold")
        val result = service.room(id, members[0]).result!!
        assertThat(result["levels"]).isEqualTo(state(id).players.map { it.level })
        assertThat(store.actions(id)).hasSize(row.seq)
        val decision = state(id).pending
        assertThat(decision).isNull()
        val late = service.act(id, members[0], 1, Action.PASS) as RejectedFrame
        assertThat(late.reason).isEqualTo("game_over")
        assertThat(service.rooms(members[0])).isEmpty()
    }

    @Test
    fun `a bot plays the seat of a member who is away until the member takes it back`() {
        val id = startedGame()
        val waiting = state(id).pending!!.seat
        val away = members[waiting]
        val other = members[(waiting + 1) % 4]
        val host = members[0]
        if (other != host) {
            assertThatThrownBy { service.autopilot(id, other, waiting, true) }.isInstanceOf(ResponseStatusException::class.java)
        }
        val room = service.autopilot(id, host, waiting, true)
        assertThat(room.players[waiting].bot).isTrue()
        assertThat(room.players[waiting].userId).isEqualTo(away)
        service.botTurn(id)
        assertThat(seq(id)).isEqualTo(1)
        assertThat(service.autopilot(id, away, waiting, false).players[waiting].bot).isFalse()
        val before = seq(id)
        if (state(id).pending!!.seat == waiting) {
            service.botTurn(id)
            assertThat(seq(id)).isEqualTo(before)
        }
    }

    @Test
    fun `one member plays a whole game against three bots`() {
        val id = startedGame(humans = 1)
        var steps = 0
        while (state(id).result == null && steps++ < 5000) playOneStep(id)
        assertThat(store.find(id)!!.status).isEqualTo(RoomStatus.FINISHED)
    }
}
