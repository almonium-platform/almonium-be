package com.almonium.cardgame.bots

import com.almonium.cardgame.engine.Action
import com.almonium.cardgame.engine.CardType
import com.almonium.cardgame.engine.Decision
import com.almonium.cardgame.engine.DecisionKind
import com.almonium.cardgame.engine.Engine
import com.almonium.cardgame.engine.GameState
import kotlin.random.Random

/**
 * A bot with a handful of plain rules: put gear down, fight what it can beat, ask for help when it
 * cannot, save a Nullifier for a curse aimed at itself, and spoil the leader's fight when that
 * would change the result. It is a table partner, not a balance instrument. It reads only what its
 * seat may see: its own hand and the public view.
 */
class SimpleBot(
    private val engine: Engine,
    seed: Long,
) : Bot {
    private val random = Random(seed)
    private val catalog = engine.catalog
    override val name = "simple"

    override fun choose(
        state: GameState,
        decision: Decision,
    ): Action {
        val seat = decision.seat
        val legal = decision.legalActions

        fun def(card: Int?) = card?.let { catalog[state.cards[it]] }

        fun first(type: String) = legal.firstOrNull { it.type == type }

        fun option(name: String) = legal.firstOrNull { it.type == "choose" && it.option == name }
        val view = engine.viewFor(state, seat)

        @Suppress("UNCHECKED_CAST")
        val fight = view["fight"] as? Map<String, Any?>
        val ours = (fight?.get("fighters") as? Int) ?: 0
        val theirs = (fight?.get("monstersTotal") as? Int) ?: 0
        val me = state.players[seat]

        // Putting things on the table is always worth doing first.
        legal.firstOrNull { it.type == "equip" && it.replaces == null }?.let { return it }
        first("attach_boost")?.let { return it }
        legal.firstOrNull { it.type == "play_role" && it.replaces == null && state.fight == null }?.let { return it }

        return when (decision.kind) {
            DecisionKind.SETUP -> {
                legal.firstOrNull { it.type == "choose" } ?: Action.PASS
            }

            DecisionKind.PREPARE, DecisionKind.END_TURN -> {
                legal.firstOrNull { it.type == "play_card" && it.targets == null && def(it.card)?.id in LEVEL_CARDS }?.let { return it }
                legal.firstOrNull { it.type == "play_card" && def(it.card)?.id == "uncatalogued_shelf" }?.let { return it }
                if (decision.kind == DecisionKind.END_TURN) first("sell")?.let { return it }
                first("pay_gold")?.let { return it }
                first("open_book") ?: Action.PASS
            }

            DecisionKind.OPEN_BOOK -> {
                Action.PASS
            }

            DecisionKind.PASS_OR_FIGHT, DecisionKind.PAY_TOLL -> {
                when {
                    ours > theirs -> option("fight")
                    else -> option("pass") ?: first("pay_gold") ?: first("play_card") ?: first("use_ability") ?: option("fight")
                }!!
            }

            DecisionKind.PHASE_THREE -> {
                val power = me.level + ((view["players"] as List<*>)[seat] as Map<*, *>)["gearBonus"] as Int
                legal
                    .filter { it.type == "look_for_trouble" }
                    .filter { (def(it.monster)?.level ?: 99) < power - 1 }
                    .maxByOrNull { def(it.monster)?.level ?: 0 }
                    ?: first("second_draw")
                    ?: Action.PASS
            }

            DecisionKind.DOUBLE_DOWN -> {
                Action("double_down", declare = ours >= theirs + 6)
            }

            DecisionKind.FIGHT_ACTION -> {
                fightAction(state, seat, legal, ours, theirs)
            }

            DecisionKind.ANSWER_HELP -> {
                val fighter = state.fight?.fighter ?: seat
                val lowest = state.players.minOf { it.level }
                val worthIt = ((decision.context["treasure"] as? Int) ?: 0) > 0 || me.level == lowest
                Action("answer_help", accept = worthIt && state.players[fighter].level < state.config.winLevel - 2)
            }

            DecisionKind.RESPOND -> {
                respond(state, decision, seat)
            }

            DecisionKind.RUN_AWAY -> {
                legal.firstOrNull { it.type == "play_card" }
                    ?: option("roll")
                    ?: legal.firstOrNull { it.type == "use_ability" && it.ability == "reroll" }
                    ?: legal.first()
            }

            // The handoff: the first bots refuse every trade.
            DecisionKind.ANSWER_TRADE -> {
                Action("answer_trade", accept = false)
            }

            DecisionKind.SHARE_WIN -> {
                option("share")!!
            }

            DecisionKind.CHOOSE_OPTION -> {
                if (decision.context["for"] == "light_fingers") option("skip")!! else legal.first()
            }

            DecisionKind.CHOOSE_PLAYER -> {
                // Hand a nuisance to whoever is ahead.
                legal.maxByOrNull { a -> a.seat?.let { state.players[it].level } ?: 0 }!!
            }

            DecisionKind.CHOOSE_CARDS, DecisionKind.CHARITY -> {
                // Give up the least useful card: no items first, then the weakest.
                legal.minByOrNull { a ->
                    a.cards
                        ?.firstOrNull()
                        ?.let { def(it) }
                        ?.let { it.bonus * 100 + it.gold } ?: 0
                }!!
            }

            else -> {
                legal.firstOrNull { it.type == "pass" } ?: legal[random.nextInt(legal.size)]
            }
        }
    }

    private fun fightAction(
        state: GameState,
        seat: Int,
        legal: List<Action>,
        ours: Int,
        theirs: Int,
    ): Action {
        val fight = state.fight ?: return Action.PASS
        val inside = fight.fighter == seat || fight.helpers.any { it.seat == seat }
        val critic =
            (listOf(fight.fighter) + fight.helpers.map { it.seat }).any { s ->
                state.players[s].roles.any {
                    state.cards[it] ==
                        "critic"
                }
            }
        val winning = ours > theirs || (ours == theirs && critic)
        val plays = legal.filter { it.type == "play_card" }

        fun bonus(a: Action): Int {
            val d = catalog[state.cards[a.card!!]]
            return d.effects.firstOrNull { it.id == "fight_bonus" }?.int("amount") ?: 0
        }
        if (inside) {
            if (winning) return Action.PASS
            val gap = theirs - ours + if (critic) 0 else 1
            // The smallest single card that turns the fight.
            plays
                .filter { it.targets?.side == "fighter" && bonus(it) >= gap }
                .minByOrNull { bonus(it) }
                ?.let { return it }
            legal.firstOrNull { it.type == "use_ability" && it.role == "critic" && gap <= 3 }?.let { return it }
            if (fight.fighter == seat) {
                val ask = legal.filter { it.type == "ask_help" }
                val useful = ask.filter { a -> state.players[a.seat!!].level + 2 >= gap }
                useful
                    .filter { (it.deal?.treasure ?: 0) == 1 }
                    .ifEmpty { useful }
                    .firstOrNull()
                    ?.let { return it }
            }
            plays.filter { it.targets?.side == "fighter" && bonus(it) > 0 }.maxByOrNull { bonus(it) }?.let { return it }
            return Action.PASS
        }
        // Outside the fight: spoil it only for a leader, and only when one card is enough.
        val leaderLevel = state.players.maxOf { it.level }
        val fighterLevel = state.players[fight.fighter].level
        if (winning && fighterLevel >= maxOf(leaderLevel, 5) && fighterLevel > state.players[seat].level) {
            val gap = ours - theirs + if (critic) 1 else 0
            plays
                .filter { it.targets?.side == "monsters" && bonus(it) >= gap }
                .minByOrNull { bonus(it) }
                ?.let { return it }
        }
        return Action.PASS
    }

    private fun respond(
        state: GameState,
        decision: Decision,
        seat: Int,
    ): Action {
        val legal = decision.legalActions
        val to = decision.context["to"]
        if (to == "die") {
            // Poetic Licence: rescue the bot's own failed escape.
            val mine = decision.context["roller"] == seat && state.fight != null && state.lastRoll < state.config.runAwayTarget
            return legal.firstOrNull { mine && it.option == "6" } ?: Action.PASS
        }
        if (to == "run_away") return Action.PASS
        val held = (decision.context["card"] as? Int)?.let { catalog[state.cards[it]] }
        val aimedAtMe = state.tasks.any { it.card == decision.context["card"] && it.n == seat }
        if (held?.type == CardType.CURSE && aimedAtMe) {
            legal.firstOrNull { it.type == "play_card" }?.let { return it }
        }
        return Action.PASS
    }

    companion object {
        private val LEVEL_CARDS = setOf("page_turner", "mixed_reviews")
    }
}
