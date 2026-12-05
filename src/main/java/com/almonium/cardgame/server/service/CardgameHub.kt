package com.almonium.cardgame.server.service

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component
import org.springframework.web.socket.TextMessage
import org.springframework.web.socket.WebSocketSession
import org.springframework.web.socket.handler.ConcurrentWebSocketSessionDecorator
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CopyOnWriteArraySet

/** One open socket and the member behind it. */
class TableClient(
    session: WebSocketSession,
    val userId: UUID,
) {
    val id: String = session.id
    private val out = ConcurrentWebSocketSessionDecorator(session, SEND_TIME_LIMIT_MS, SEND_BUFFER_BYTES)

    fun send(json: String): Boolean =
        try {
            if (out.isOpen) out.sendMessage(TextMessage(json))
            out.isOpen
        } catch (e: Exception) {
            LOG.debug("Dropping card game socket {}: {}", id, e.message)
            false
        }

    companion object {
        private const val SEND_TIME_LIMIT_MS = 5_000
        private const val SEND_BUFFER_BYTES = 1024 * 1024
        private val LOG = LoggerFactory.getLogger(TableClient::class.java)
    }
}

/**
 * Which sockets watch which table. It lives in this process only: a client on another instance
 * sees a change when it next syncs, which it does on every reconnect.
 */
@Component
class CardgameHub {
    private val watchers = ConcurrentHashMap<UUID, MutableSet<TableClient>>()

    fun watch(
        gameId: UUID,
        client: TableClient,
    ) {
        watchers.computeIfAbsent(gameId) { CopyOnWriteArraySet() }.add(client)
    }

    fun leave(clientId: String) {
        for ((gameId, clients) in watchers) {
            clients.removeIf { it.id == clientId }
            if (clients.isEmpty()) watchers.remove(gameId, clients)
        }
    }

    fun watchers(gameId: UUID): List<TableClient> = watchers[gameId]?.toList() ?: emptyList()

    /** Sends each watcher the frame built for its member. A socket that cannot take it is dropped. */
    fun publish(
        gameId: UUID,
        frame: (userId: UUID) -> String?,
    ) {
        val clients = watchers[gameId] ?: return
        val perUser = HashMap<UUID, String?>()
        for (client in clients) {
            val json = perUser.getOrPut(client.userId) { frame(client.userId) } ?: continue
            if (!client.send(json)) clients.remove(client)
        }
    }
}
