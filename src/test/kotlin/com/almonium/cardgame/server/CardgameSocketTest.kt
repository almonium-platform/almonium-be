package com.almonium.cardgame.server

import com.almonium.auth.firebase.gateway.FirebaseAuthGateway
import com.almonium.auth.firebase.model.FirebaseIdentity
import com.almonium.auth.firebase.service.FirebaseSessionCookieService
import com.almonium.cardgame.server.dto.RoomStatus
import com.almonium.cardgame.server.repository.CardgameStore
import com.almonium.cardgame.server.service.CardgameCodec
import com.almonium.cardgame.server.service.CardgameService
import com.almonium.config.GoogleCloudTestConfig
import com.almonium.config.PostgresContainer
import jakarta.websocket.ContainerProvider
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.ArgumentMatchers.anyBoolean
import org.mockito.ArgumentMatchers.anyString
import org.mockito.Mockito
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.web.server.LocalServerPort
import org.springframework.boot.testcontainers.context.ImportTestcontainers
import org.springframework.context.annotation.Import
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.test.context.bean.override.mockito.MockitoBean
import org.springframework.web.socket.TextMessage
import org.springframework.web.socket.WebSocketHttpHeaders
import org.springframework.web.socket.WebSocketSession
import org.springframework.web.socket.client.standard.StandardWebSocketClient
import org.springframework.web.socket.handler.TextWebSocketHandler
import java.net.URI
import java.time.Instant
import java.util.UUID
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.TimeUnit

/**
 * The last line of build step 4: four members at four real sockets play one whole game to the end.
 * The application runs on a real port, and only Firebase's verdict on a session cookie is stood in for.
 * Its rows are committed, so it removes its members, and with them its game, when it is done.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, properties = ["app.web-domain=http://table.test"])
@Import(GoogleCloudTestConfig::class)
@ImportTestcontainers(PostgresContainer::class)
internal class CardgameSocketTest {
    @LocalServerPort
    var port: Int = 0

    @Value("\${server.servlet.context-path:}")
    lateinit var contextPath: String

    @Autowired
    lateinit var jdbc: JdbcTemplate

    @Autowired
    lateinit var service: CardgameService

    @Autowired
    lateinit var store: CardgameStore

    @Autowired
    lateinit var codec: CardgameCodec

    @MockitoBean
    lateinit var firebase: FirebaseAuthGateway

    private val members = List(4) { UUID.randomUUID() }
    private val sockets = ArrayList<WebSocketSession>()

    @BeforeEach
    fun setUp() {
        members.forEachIndexed { index, id ->
            jdbc.update(
                """
                insert into user_core (id, username, email, email_verified, registered, setup_step, firebase_uid)
                values (?, ?, ?, true, current_timestamp, 'COMPLETED', ?)
                """,
                id,
                "table$index-${id.toString().take(8)}",
                "table$index-$id@email.com",
                uid(index),
            )
        }
        Mockito.`when`(firebase.verifySessionCookie(anyString(), anyBoolean())).thenAnswer { call ->
            val uid = call.getArgument<String>(0)
            FirebaseIdentity(uid, "$uid@email.com", true, Instant.now(), "password")
        }
    }

    @AfterEach
    fun tearDown() {
        sockets.forEach { runCatching { it.close() } }
        members.forEach { jdbc.update("delete from user_core where id = ?", it) }
    }

    private fun uid(index: Int) = "table-uid-$index-${members[index]}"

    private inner class Player(
        val seat: Int,
    ) : TextWebSocketHandler() {
        val frames = CopyOnWriteArrayList<Map<String, Any?>>()
        lateinit var gameId: UUID

        @Volatile
        var result: Any? = null

        @Volatile
        var lastSeq = -1

        override fun handleTextMessage(
            session: WebSocketSession,
            message: TextMessage,
        ) {
            val frame = codec.map(message.payload)
            frames += frame
            if (frame["type"] != "update") return
            lastSeq = frame["seq"] as Int
            @Suppress("UNCHECKED_CAST")
            result = (frame["view"] as Map<String, Any?>)["result"] ?: result

            @Suppress("UNCHECKED_CAST")
            val decision = frame["decision"] as? Map<String, Any?> ?: return
            // The last legal action always moves the game on: open a book, pass, roll, the last card.
            val action = (decision["legalActions"] as List<*>).last()
            val answer = mapOf("type" to "action", "gameId" to gameId.toString(), "decisionId" to decision["id"], "action" to action)
            session.sendMessage(TextMessage(codec.write(answer)))
        }
    }

    private fun connect(
        handler: TextWebSocketHandler,
        cookie: String?,
        origin: String = "http://table.test",
    ): WebSocketSession {
        val container = ContainerProvider.getWebSocketContainer()
        container.defaultMaxTextMessageBufferSize = 2 * 1024 * 1024
        val headers = WebSocketHttpHeaders()
        headers.add("Origin", origin)
        if (cookie != null) headers.add("Cookie", "${FirebaseSessionCookieService.COOKIE_NAME}=$cookie")
        // The first request to a cold server on a busy machine can outlast the client's five seconds.
        val client = StandardWebSocketClient(container)
        client.setUserProperties(mapOf("org.apache.tomcat.websocket.IO_TIMEOUT_MS" to "60000"))
        val session = client.execute(handler, headers, URI("ws://localhost:$port$contextPath/cardgame/ws")).get(90, TimeUnit.SECONDS)
        sockets += session
        return session
    }

    @Test
    fun `the socket refuses a handshake with no session and one from a foreign origin`() {
        assertThatThrownBy { connect(TextWebSocketHandler(), null) }.hasMessageContaining("401")
        assertThatThrownBy { connect(TextWebSocketHandler(), uid(0), origin = "http://elsewhere.test") }.hasMessageContaining("403")
    }

    @Test
    fun `four members at four sockets play one whole game to the end`() {
        val id = service.create(members[0], 4).id
        (1..3).forEach { service.join(id, members[it]) }
        val players = List(4) { Player(it).apply { gameId = id } }
        val sessions = players.mapIndexed { index, player -> connect(player, uid(index)) }
        sessions.forEach { it.sendMessage(TextMessage(codec.write(mapOf("type" to "sync", "gameId" to id.toString(), "lastSeq" to 0)))) }
        service.start(id, members[0])

        val deadline = System.currentTimeMillis() + 120_000
        while (players.any { it.result == null } && System.currentTimeMillis() < deadline) Thread.sleep(50)

        assertThat(players.map { it.result }).doesNotContainNull()
        assertThat(players.map { it.result }.distinct()).hasSize(1)
        val row = store.find(id)!!
        assertThat(row.status).isEqualTo(RoomStatus.FINISHED)
        assertThat(players.map { it.lastSeq }.distinct()).containsExactly(row.seq)
        assertThat(players.flatMap { it.frames }.filter { it["type"] == "rejected" }).isEmpty()
        assertThat(players[2].frames.first()["type"]).isEqualTo("room")
        assertThat(service.engine.hash(service.replay(row).first)).isEqualTo(service.engine.hash(codec.state(store.snapshot(id)!!.state)))
    }
}
