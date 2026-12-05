package com.almonium.cardgame.server.dto

import com.almonium.cardgame.engine.Action
import java.time.Instant
import java.util.UUID

enum class RoomStatus { LOBBY, ACTIVE, FINISHED }

data class SeatView(
    val seat: Int,
    val userId: UUID?,
    val username: String,
    val avatarUrl: String?,
    val bot: Boolean,
)

data class RoomView(
    val id: UUID,
    val status: RoomStatus,
    val seats: Int,
    val hostSeat: Int?,
    val youSeat: Int?,
    val players: List<SeatView>,
    val createdAt: Instant,
    val result: Map<String, Any?>?,
)

data class CreateRoomRequest(
    val seats: Int = 4,
)

data class AutopilotRequest(
    val on: Boolean = true,
)

/** One frame from a client: sync, action or interrupt. */
data class ClientFrame(
    val type: String = "",
    val gameId: UUID? = null,
    val lastSeq: Int? = null,
    val decisionId: Int? = null,
    val seq: Int? = null,
    val action: Action? = null,
)

data class DecisionView(
    val id: Int,
    val kind: String,
    val legalActions: List<Action>,
    val context: Map<String, Any?>,
)

data class RoomFrame(
    val room: RoomView,
) {
    val type = "room"
}

data class UpdateFrame(
    val gameId: UUID,
    val seq: Int,
    val events: List<Map<String, Any?>>,
    val view: Map<String, Any?>,
    val decision: DecisionView?,
    val waitingFor: Int?,
    val interrupts: List<Action>,
) {
    val type = "update"
}

data class RejectedFrame(
    val gameId: UUID?,
    val reason: String,
    val currentDecisionId: Int? = null,
) {
    val type = "rejected"
}
