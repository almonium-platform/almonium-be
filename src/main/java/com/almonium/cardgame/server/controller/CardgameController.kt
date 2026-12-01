package com.almonium.cardgame.server.controller

import com.almonium.auth.common.annotation.Auth
import com.almonium.cardgame.server.dto.AutopilotRequest
import com.almonium.cardgame.server.dto.CreateRoomRequest
import com.almonium.cardgame.server.dto.RoomView
import com.almonium.cardgame.server.service.CardgameService
import org.springframework.http.CacheControl
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
import java.time.Duration
import java.util.UUID

/** Rooms of the card game: opening a table, taking a seat, adding bots and starting. Play itself goes over the socket. */
@RestController
class CardgameController(
    private val service: CardgameService,
) {
    @GetMapping("/cardgame/cards", produces = [MediaType.APPLICATION_JSON_VALUE])
    fun cards(): ResponseEntity<String> =
        ResponseEntity.ok().cacheControl(CacheControl.maxAge(Duration.ofMinutes(10)).cachePrivate()).body(service.cardsJson)

    @GetMapping("/cardgame/rooms")
    fun rooms(
        @Auth userId: UUID,
    ): List<RoomView> = service.rooms(userId)

    @PostMapping("/cardgame/rooms")
    fun create(
        @Auth userId: UUID,
        @RequestBody body: CreateRoomRequest,
    ): RoomView = service.create(userId, body.seats)

    @GetMapping("/cardgame/rooms/{id}")
    fun room(
        @Auth userId: UUID,
        @PathVariable id: UUID,
    ): RoomView = service.room(id, userId)

    @PostMapping("/cardgame/rooms/{id}/join")
    fun join(
        @Auth userId: UUID,
        @PathVariable id: UUID,
    ): RoomView = service.join(id, userId)

    @PostMapping("/cardgame/rooms/{id}/leave")
    fun leave(
        @Auth userId: UUID,
        @PathVariable id: UUID,
    ): ResponseEntity<Void> {
        service.leave(id, userId)
        return ResponseEntity.noContent().build()
    }

    @PostMapping("/cardgame/rooms/{id}/bots")
    fun addBot(
        @Auth userId: UUID,
        @PathVariable id: UUID,
    ): RoomView = service.addBot(id, userId)

    @DeleteMapping("/cardgame/rooms/{id}/seats/{seat}")
    fun emptySeat(
        @Auth userId: UUID,
        @PathVariable id: UUID,
        @PathVariable seat: Int,
    ): RoomView = service.emptySeat(id, userId, seat)

    @PostMapping("/cardgame/rooms/{id}/seats/{seat}/autopilot")
    fun autopilot(
        @Auth userId: UUID,
        @PathVariable id: UUID,
        @PathVariable seat: Int,
        @RequestBody body: AutopilotRequest,
    ): RoomView = service.autopilot(id, userId, seat, body.on)

    @PostMapping("/cardgame/rooms/{id}/start")
    fun start(
        @Auth userId: UUID,
        @PathVariable id: UUID,
    ): RoomView = service.start(id, userId)
}
