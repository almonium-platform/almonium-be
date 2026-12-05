package com.almonium.cardgame.server.socket

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Configuration
import org.springframework.web.socket.config.annotation.EnableWebSocket
import org.springframework.web.socket.config.annotation.WebSocketConfigurer
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry

/**
 * Registers the table's socket. A browser does not apply CORS to a WebSocket, so the allowed
 * origins are checked here, against the same two settings the REST API uses.
 */
@Configuration
@EnableWebSocket
class CardgameSocketConfig(
    private val handler: CardgameSocketHandler,
    @Value("\${app.web-domain:}") private val webDomain: String,
    @Value("\${app.cors.allowed-origin-patterns:}") private val originPatterns: List<String>,
) : WebSocketConfigurer {
    override fun registerWebSocketHandlers(registry: WebSocketHandlerRegistry) {
        registry
            .addHandler(handler, "/cardgame/ws")
            .setAllowedOrigins(*listOf(webDomain).filter { it.isNotBlank() }.toTypedArray())
            .setAllowedOriginPatterns(*originPatterns.filter { it.isNotBlank() }.toTypedArray())
    }
}
