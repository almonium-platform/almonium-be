package com.almonium.cardgame.sim

import com.almonium.cardgame.bots.Bot
import com.almonium.cardgame.bots.RandomBot
import com.almonium.cardgame.bots.SimpleBot
import com.almonium.cardgame.engine.CardCatalog
import com.almonium.cardgame.engine.Engine
import com.almonium.cardgame.engine.GameConfig
import com.almonium.cardgame.engine.GameEvent
import com.almonium.cardgame.engine.GameState
import java.io.File

/** What one finished game looked like. One of these becomes one line of the output file. */
data class GameRecord(
    val seed: Long,
    val players: Int,
    val bots: List<String>,
    val modules: List<String>,
    val ending: String,
    val winners: List<Int>,
    val winnerRoles: List<String>,
    val levels: List<Int>,
    val turns: Int,
    val decisions: Int,
    val fights: Int,
    val fightsWithHelper: Int,
    val fightsWon: Int,
    val escapes: Int,
    val cardsPlayed: Map<String, Int>,
    val cardsCancelled: Map<String, Int>,
    val monstersFought: Map<String, Int>,
    val monstersBeaten: Map<String, Int>,
    val roleTurns: Map<String, Int>,
    val broken: String? = null,
) {
    fun toJson(): String {
        fun q(s: String) = "\"" + s.replace("\"", "\\\"") + "\""

        fun map(m: Map<String, Int>) = m.entries.joinToString(",", "{", "}") { q(it.key) + ":" + it.value }
        return "{" +
            listOf(
                "\"seed\":$seed",
                "\"players\":$players",
                "\"bots\":" + bots.joinToString(",", "[", "]") { q(it) },
                "\"modules\":" + modules.joinToString(",", "[", "]") { q(it) },
                "\"ending\":" + q(ending),
                "\"winners\":$winners",
                "\"winnerRoles\":" + winnerRoles.joinToString(",", "[", "]") { q(it) },
                "\"levels\":$levels",
                "\"turns\":$turns",
                "\"decisions\":$decisions",
                "\"fights\":$fights",
                "\"fightsWithHelper\":$fightsWithHelper",
                "\"fightsWon\":$fightsWon",
                "\"escapes\":$escapes",
                "\"cardsPlayed\":" + map(cardsPlayed),
                "\"cardsCancelled\":" + map(cardsCancelled),
                "\"monstersFought\":" + map(monstersFought),
                "\"monstersBeaten\":" + map(monstersBeaten),
                "\"roleTurns\":" + map(roleTurns),
                "\"broken\":" + (broken?.let { q(it) } ?: "null"),
            ).joinToString(",") + "}"
    }
}

/** Plays bots against bots. It touches no database: it returns records and can write them to a file. */
class Simulator(
    private val catalog: CardCatalog,
    private val checkInvariants: Boolean = true,
) {
    val engine = Engine(catalog)

    fun play(
        seed: Long,
        config: GameConfig,
        bots: List<Bot> = List(config.players) { RandomBot(seed * 31 + it) },
    ): GameRecord {
        val played = HashMap<String, Int>()
        val cancelled = HashMap<String, Int>()
        val fought = HashMap<String, Int>()
        val beaten = HashMap<String, Int>()
        val roleTurns = HashMap<String, Int>()
        var fights = 0
        var helped = 0
        var won = 0
        var escapes = 0
        var broken: String? = null
        var currentMonsters = ArrayList<String>()

        fun note(
            events: List<GameEvent>,
            state: GameState,
        ) {
            for (e in events) {
                when (e.type) {
                    "card_played" -> {
                        played.merge(e.data["def"].toString(), 1, Int::plus)
                    }

                    "card_cancelled" -> {
                        cancelled.merge(e.data["def"].toString(), 1, Int::plus)
                    }

                    "fight_started" -> {
                        fights++
                        currentMonsters = arrayListOf(e.data["def"].toString())
                    }

                    "monster_added" -> {
                        currentMonsters += e.data["def"].toString()
                    }

                    "fight_won" -> {
                        won++
                        if ((e.data["helpers"] as List<*>).isNotEmpty()) helped++
                        currentMonsters.forEach { beaten.merge(it, 1, Int::plus) }
                    }

                    "fight_ended" -> {
                        currentMonsters.forEach { fought.merge(it, 1, Int::plus) }
                    }

                    "fight_lost" -> {
                        if (state.fight?.helpers?.isNotEmpty() == true) helped++
                    }

                    "escaped" -> {
                        escapes++
                    }

                    "turn_started" -> {
                        val seat = e.data["seat"] as Int
                        state.players[seat].roles.forEach { roleTurns.merge(state.cards[it], 1, Int::plus) }
                    }
                }
            }
        }

        val started = engine.start(config, seed)
        var state = started.state
        note(started.events, state)
        try {
            while (state.result == null) {
                if (checkInvariants) {
                    Invariants.check(catalog, state)?.let { throw IllegalStateException(it) }
                }
                val decision = state.pending ?: throw IllegalStateException("no decision and no result")
                var interrupted = false
                if (decision.kind.turnLevel) {
                    for (seat in 0 until config.players) {
                        if (seat == decision.seat) continue
                        val options = engine.interrupts(state, seat)
                        val action = bots[seat].interrupt(state, seat, options) ?: continue
                        val applied = engine.apply(state, seat, action)
                        state = applied.state
                        note(applied.events, state)
                        interrupted = true
                        break
                    }
                }
                if (interrupted) continue
                val applied = engine.apply(state, decision.seat, bots[decision.seat].choose(state, decision))
                state = applied.state
                note(applied.events, state)
            }
            if (checkInvariants) Invariants.check(catalog, state)?.let { throw IllegalStateException(it) }
        } catch (e: RuntimeException) {
            broken = e.javaClass.simpleName + ": " + e.message + " at " + e.stackTrace.firstOrNull { it.className.contains("cardgame") }
        }
        val result = state.result
        return GameRecord(
            seed = seed,
            players = config.players,
            bots = bots.map { it.name },
            modules = config.modules.sorted(),
            ending = if (broken != null) "broken" else result?.reason ?: "unfinished",
            winners = result?.winners ?: emptyList(),
            winnerRoles = result?.winners?.flatMap { w -> state.players[w].roles.map { state.cards[it] } } ?: emptyList(),
            levels = state.players.map { it.level },
            turns = state.turn,
            decisions = state.decisionCount,
            fights = fights,
            fightsWithHelper = helped,
            fightsWon = won,
            escapes = escapes,
            cardsPlayed = played,
            cardsCancelled = cancelled,
            monstersFought = fought,
            monstersBeaten = beaten,
            roleTurns = roleTurns,
            broken = broken,
        )
    }

    companion object {
        /** Arguments: games, players, first seed, output file (or -), bot type (random or simple). All optional. */
        @JvmStatic
        fun main(args: Array<String>) {
            val games = args.getOrNull(0)?.toInt() ?: 1000
            val players = args.getOrNull(1)?.toInt() ?: 4
            val firstSeed = args.getOrNull(2)?.toLong() ?: 1L
            val out = args.getOrNull(3)?.takeIf { it != "-" }?.let { File(it) }
            val botType = args.getOrNull(4) ?: "random"
            val simulator = Simulator(CardCatalog.fromClasspath())
            val config = GameConfig(players = players)
            val endings = sortedMapOf<String, Int>()
            var decisions = 0L
            var turns = 0L
            val startedAt = System.nanoTime()
            val writer = out?.bufferedWriter()
            var firstBroken: GameRecord? = null
            for (i in 0 until games) {
                val seed = firstSeed + i
                val record =
                    if (botType == "simple") {
                        simulator.play(seed, config, List(players) { SimpleBot(simulator.engine, seed * 31 + it) })
                    } else {
                        simulator.play(seed, config)
                    }
                endings.merge(record.ending, 1, Int::plus)
                decisions += record.decisions
                turns += record.turns
                if (record.broken != null && firstBroken == null) firstBroken = record
                writer?.appendLine(record.toJson())
            }
            writer?.close()
            val seconds = (System.nanoTime() - startedAt) / 1e9
            println("games=$games players=$players endings=$endings")
            println(
                "avg turns=%.1f avg decisions=%.1f games/s=%.1f".format(
                    turns.toDouble() / games,
                    decisions.toDouble() / games,
                    games / seconds,
                ),
            )
            firstBroken?.let { println("FIRST BROKEN: seed=${it.seed} ${it.broken}") }
        }
    }
}
