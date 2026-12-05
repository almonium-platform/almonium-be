package com.almonium.cardgame.bots

import com.almonium.cardgame.engine.Action
import com.almonium.cardgame.engine.Decision
import com.almonium.cardgame.engine.GameState
import kotlin.random.Random

/** A player that only ever picks from the engine's legal list. */
interface Bot {
    val name: String

    fun choose(
        state: GameState,
        decision: Decision,
    ): Action

    /** Asked once per turn-level decision of another seat. Null means "no interrupt". */
    fun interrupt(
        state: GameState,
        seat: Int,
        options: List<Action>,
    ): Action? = null
}

/** Picks uniformly at random. It finds crashes; it says nothing about balance. */
class RandomBot(
    seed: Long,
    private val interruptChance: Double = 0.05,
) : Bot {
    private val random = Random(seed)
    override val name = "random"

    override fun choose(
        state: GameState,
        decision: Decision,
    ): Action = decision.legalActions[random.nextInt(decision.legalActions.size)]

    override fun interrupt(
        state: GameState,
        seat: Int,
        options: List<Action>,
    ): Action? = if (options.isNotEmpty() && random.nextDouble() < interruptChance) options[random.nextInt(options.size)] else null
}
