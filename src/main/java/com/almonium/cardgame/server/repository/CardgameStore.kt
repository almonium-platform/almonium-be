package com.almonium.cardgame.server.repository

import com.almonium.cardgame.server.dto.RoomStatus
import com.almonium.cardgame.server.dto.SeatView
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import org.springframework.stereotype.Repository
import java.sql.ResultSet
import java.time.Instant
import java.util.UUID

data class GameRow(
    val id: UUID,
    val hostUserId: UUID,
    val seats: Int,
    val status: RoomStatus,
    val config: String?,
    val seed: Long?,
    val cardsVersion: String?,
    val seq: Int,
    val result: String?,
    val createdAt: Instant,
)

data class ActionRow(
    val seq: Int,
    val seat: Int,
    val action: String,
)

data class SnapshotRow(
    val seq: Int,
    val state: String,
)

/** The four card game tables: the room and game row, its seats, the ordered action log and the latest state. */
@Repository
class CardgameStore(
    private val jdbc: NamedParameterJdbcTemplate,
) {
    fun create(
        id: UUID,
        host: UUID,
        seats: Int,
    ) {
        jdbc.update(
            "insert into cardgame (id, host_user_id, seats, status, seq, created_at) values (:id, :host, :seats, 'LOBBY', 0, now())",
            MapSqlParameterSource("id", id).addValue("host", host).addValue("seats", seats),
        )
    }

    fun find(id: UUID): GameRow? =
        jdbc.query("select * from cardgame where id = :id", MapSqlParameterSource("id", id), ::game).firstOrNull()

    /** The game row, locked until the transaction ends, so two actions on one game cannot interleave. */
    fun lock(id: UUID): GameRow? =
        jdbc.query("select * from cardgame where id = :id for update", MapSqlParameterSource("id", id), ::game).firstOrNull()

    fun openRoomsOf(user: UUID): List<GameRow> =
        jdbc.query(
            """
            select g.* from cardgame g
            where g.status <> 'FINISHED'
              and exists (select 1 from cardgame_player p where p.game_id = g.id and p.user_id = :user)
            order by g.created_at desc
            limit 50
            """,
            MapSqlParameterSource("user", user),
            ::game,
        )

    fun seats(id: UUID): List<SeatView> =
        jdbc.query(
            """
            select p.seat, p.user_id, p.bot, u.username, pr.avatar_url
            from cardgame_player p
            left join user_core u on u.id = p.user_id
            left join profile pr on pr.id = p.user_id
            where p.game_id = :id
            order by p.seat
            """,
            MapSqlParameterSource("id", id),
        ) { row, _ ->
            val seat = row.getInt("seat")
            val bot = row.getBoolean("bot")
            SeatView(
                seat = seat,
                userId = row.getObject("user_id", UUID::class.java),
                username = row.getString("username") ?: if (bot) "Bot ${seat + 1}" else "Former member",
                avatarUrl = row.getString("avatar_url"),
                bot = bot,
            )
        }

    fun seat(
        id: UUID,
        seat: Int,
        user: UUID?,
        bot: Boolean,
    ) {
        jdbc.update(
            "insert into cardgame_player (game_id, seat, user_id, bot) values (:id, :seat, :user, :bot)",
            MapSqlParameterSource("id", id).addValue("seat", seat).addValue("user", user).addValue("bot", bot),
        )
    }

    /** Hands a seat to a bot, or back to its member. The member keeps the seat either way. */
    fun autopilot(
        id: UUID,
        seat: Int,
        on: Boolean,
    ) {
        jdbc.update(
            "update cardgame_player set bot = :bot where game_id = :id and seat = :seat",
            MapSqlParameterSource("id", id).addValue("seat", seat).addValue("bot", on),
        )
    }

    fun unseat(
        id: UUID,
        seat: Int,
    ) {
        jdbc.update(
            "delete from cardgame_player where game_id = :id and seat = :seat",
            MapSqlParameterSource("id", id).addValue("seat", seat),
        )
    }

    fun delete(id: UUID) {
        jdbc.update("delete from cardgame where id = :id", MapSqlParameterSource("id", id))
    }

    fun host(
        id: UUID,
        host: UUID,
    ) {
        jdbc.update("update cardgame set host_user_id = :host where id = :id", MapSqlParameterSource("id", id).addValue("host", host))
    }

    fun start(
        id: UUID,
        config: String,
        seed: Long,
        cardsVersion: String,
    ) {
        jdbc.update(
            """
            update cardgame set status = 'ACTIVE', config = cast(:config as jsonb), seed = :seed, cards_version = :version, seq = 0
            where id = :id
            """,
            MapSqlParameterSource("id", id).addValue("config", config).addValue("seed", seed).addValue("version", cardsVersion),
        )
    }

    fun appendAction(
        id: UUID,
        seq: Int,
        seat: Int,
        action: String,
    ) {
        jdbc.update(
            "insert into cardgame_action (game_id, seq, seat, action, created_at) values (:id, :seq, :seat, cast(:action as jsonb), now())",
            MapSqlParameterSource("id", id).addValue("seq", seq).addValue("seat", seat).addValue("action", action),
        )
        jdbc.update("update cardgame set seq = :seq where id = :id", MapSqlParameterSource("id", id).addValue("seq", seq))
    }

    fun actions(id: UUID): List<ActionRow> =
        jdbc.query(
            "select seq, seat, action from cardgame_action where game_id = :id order by seq",
            MapSqlParameterSource("id", id),
        ) { row, _ -> ActionRow(row.getInt("seq"), row.getInt("seat"), row.getString("action")) }

    fun saveSnapshot(
        id: UUID,
        seq: Int,
        state: String,
    ) {
        jdbc.update(
            """
            insert into cardgame_snapshot (game_id, seq, state) values (:id, :seq, cast(:state as json))
            on conflict (game_id) do update set seq = excluded.seq, state = excluded.state
            """,
            MapSqlParameterSource("id", id).addValue("seq", seq).addValue("state", state),
        )
    }

    fun snapshot(id: UUID): SnapshotRow? =
        jdbc
            .query("select seq, state from cardgame_snapshot where game_id = :id", MapSqlParameterSource("id", id)) { row, _ ->
                SnapshotRow(row.getInt("seq"), row.getString("state"))
            }.firstOrNull()

    fun finish(
        id: UUID,
        result: String,
    ) {
        jdbc.update(
            "update cardgame set status = 'FINISHED', result = cast(:result as jsonb), finished_at = now() where id = :id",
            MapSqlParameterSource("id", id).addValue("result", result),
        )
    }

    private fun game(
        row: ResultSet,
        @Suppress("UNUSED_PARAMETER") index: Int,
    ) = GameRow(
        id = row.getObject("id", UUID::class.java),
        hostUserId = row.getObject("host_user_id", UUID::class.java),
        seats = row.getInt("seats"),
        status = RoomStatus.valueOf(row.getString("status")),
        config = row.getString("config"),
        seed = row.getLong("seed").takeIf { !row.wasNull() },
        cardsVersion = row.getString("cards_version"),
        seq = row.getInt("seq"),
        result = row.getString("result"),
        createdAt = row.getTimestamp("created_at").toInstant(),
    )
}
