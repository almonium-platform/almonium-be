package com.almonium.cardgame.sim

import com.almonium.cardgame.engine.CardCatalog
import com.almonium.cardgame.engine.GameState

/** The checks the simulator runs after every action. Each returns the first broken rule, or null. */
object Invariants {
    fun check(
        catalog: CardCatalog,
        state: GameState,
    ): String? {
        val seen = IntArray(state.cards.size)

        fun count(cards: Iterable<Int>) = cards.forEach { seen[it]++ }
        count(state.bookDeck)
        count(state.bookDiscard)
        count(state.treasureDeck)
        count(state.treasureDiscard)
        count(state.objectiveDeck)
        count(state.limbo)
        count(state.activeEvents.map { it.card })
        for (p in state.players) {
            count(p.hand)
            count(p.gear.flatMap { it.all })
            count(p.roles)
            count(p.attached)
            count(p.objectives)
            count(p.completed)
        }
        state.fight?.let { fight ->
            count(fight.monsters.filter { !it.isCopy }.map { it.card })
            count(fight.monsters.flatMap { it.enhancers })
        }
        val wrong = seen.indices.firstOrNull { seen[it] != 1 }
        if (wrong != null) return "card $wrong (${state.cards[wrong]}) is in ${seen[wrong]} places"

        for (p in state.players) {
            if (p.level !in 1..state.config.winLevel) return "seat ${p.seat} is at level ${p.level}"
            val gearSlots =
                p.gear.sumOf { g ->
                    val d = catalog[state.cards[g.card]]
                    val pocket = g.boost?.let { b -> catalog[state.cards[b]].abilities.any { it.id == "large_takes_one_slot" } } ?: false
                    if (d.slot != "gear") {
                        0
                    } else if (pocket) {
                        1
                    } else {
                        d.slotsUsed
                    }
                }
            val capacity =
                state.config.gearSlots + p.gear.count { g -> catalog[state.cards[g.card]].abilities.any { it.id == "extra_gear_slot" } }
            val givingUp = state.tasks.any { it.from == p.seat && (it.tag == "fit_gear" || it.tag == "lose_gear") }
            if (gearSlots > capacity && !givingUp) return "seat ${p.seat} uses $gearSlots gear slots of $capacity"
            val trinkets = p.gear.count { catalog[state.cards[it.card]].slot == "trinket" }
            if (trinkets > state.config.trinketLimit) return "seat ${p.seat} has $trinkets trinkets"
        }
        // Understudy and Lost the Plot move a seat out of the fight, so only the higher cap can be checked here.
        state.fight?.let { fight ->
            for ((seat, played) in fight.cardsPlayed) {
                if (played > state.config.capFighter) return "seat $seat played $played cards in one fight"
            }
        }
        if (state.decisionCount > state.config.maxDecisions + 1) return "the game ran past ${state.config.maxDecisions} decisions"
        if (state.result == null && state.pending == null) return "no decision and no result"
        if (state.pending != null && state.pending.legalActions.isEmpty()) return "an empty legal list"
        return null
    }
}
