package com.almonium.cardgame.server.socket

import com.almonium.auth.common.model.PrincipalDetails
import com.almonium.cardgame.server.dto.ClientFrame
import com.almonium.cardgame.server.dto.RejectedFrame
import com.almonium.cardgame.server.service.CardgameCodec
import com.almonium.cardgame.server.service.CardgameHub
import com.almonium.cardgame.server.service.CardgameService
import com.almonium.cardgame.server.service.TableClient
import org.slf4j.LoggerFactory
import org.springframework.security.core.Authentication
import org.springframework.stereotype.Component
import org.springframework.web.socket.CloseStatus
import org.springframework.web.socket.TextMessage
import org.springframework.web.socket.WebSocketSession
import org.springframework.web.socket.handler.TextWebSocketHandler
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

/**
 * The table's socket. The handshake is an ordinary authenticated request, so the member is already
 * known when the socket opens. Three frames come in: sync, action and interrupt.
 */
@Component
class CardgameSocketHandler(
    private val service: CardgameService,
    private val hub: CardgameHub,
    private val codec: CardgameCodec,
) : TextWebSocketHandler() {
    private val clients = ConcurrentHashMap<String, TableClient>()

    override fun afterConnectionEstablished(session: WebSocketSession) {
        val userId = ((session.principal as? Authentication)?.principal as? PrincipalDetails)?.userId
        if (userId == null) {
            session.close(CloseStatus.POLICY_VIOLATION)
            return
        }
        clients[session.id] = TableClient(session, userId)
    }

    override fun handleTextMessage(
        session: WebSocketSession,
        message: TextMessage,
    ) {
        val client = clients[session.id] ?: return
        val frame =
            try {
                codec.mapper.readValue(message.payload, ClientFrame::class.java)
            } catch (e: RuntimeException) {
                client.send(codec.write(RejectedFrame(null, "bad_message")))
                return
            }
        val gameId: UUID? = frame.gameId
        try {
            val reply: Any? =
                when {
                    frame.type == "ping" -> {
                        null
                    }

                    gameId == null -> {
                        RejectedFrame(null, "bad_message")
                    }

                    frame.type == "sync" -> {
                        service.sync(gameId, client, frame.lastSeq ?: 0)
                        null
                    }

                    frame.type == "action" && frame.action != null && frame.decisionId != null -> {
                        service.act(gameId, client.userId, frame.decisionId, frame.action)
                    }

                    frame.type == "interrupt" && frame.action != null && frame.seq != null -> {
                        service.interrupt(gameId, client.userId, frame.seq, frame.action)
                    }

                    else -> {
                        RejectedFrame(gameId, "bad_message")
                    }
                }
            if (reply != null) client.send(codec.write(reply))
        } catch (e: RuntimeException) {
            LOG.error("Card game frame {} failed for game {}", frame.type, gameId, e)
            client.send(codec.write(RejectedFrame(gameId, "server_error")))
        }
    }

    override fun afterConnectionClosed(
        session: WebSocketSession,
        status: CloseStatus,
    ) {
        clients.remove(session.id)
        hub.leave(session.id)
    }

    companion object {
        private val LOG = LoggerFactory.getLogger(CardgameSocketHandler::class.java)
    }
}
