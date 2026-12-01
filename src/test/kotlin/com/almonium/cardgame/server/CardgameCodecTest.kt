package com.almonium.cardgame.server

import com.almonium.cardgame.bots.RandomBot
import com.almonium.cardgame.engine.CardCatalog
import com.almonium.cardgame.engine.Engine
import com.almonium.cardgame.engine.GameConfig
import com.almonium.cardgame.server.service.CardgameCodec
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CardgameCodecTest {
    private val engine = Engine(CardCatalog.fromClasspath())
    private val codec = CardgameCodec()

    @Test
    fun `a state written as JSON and read back is the same state at every step of a game`() {
        for (seed in 1L..6L) {
            var state = engine.newGame(GameConfig(players = 4), seed)
            val bots = List(4) { RandomBot(seed * 7 + it) }
            var step = 0
            while (state.result == null) {
                if (step++ % 3 == 0) {
                    val back = codec.state(codec.write(state))
                    val before = state.toString()
                    val after = back.toString()
                    val at = before.indices.firstOrNull { it >= after.length || before[it] != after[it] } ?: before.length
                    assertThat(after.drop(maxOf(0, at - 120)).take(240))
                        .describedAs("seed $seed step $step")
                        .isEqualTo(before.drop(maxOf(0, at - 120)).take(240))
                    assertThat(back).isEqualTo(state)
                    state = back
                }
                val decision = state.pending!!
                val action = codec.action(codec.write(bots[decision.seat].choose(state, decision)))
                state = engine.apply(state, decision.seat, action).state
            }
        }
    }

    @Test
    fun `an action leaves out the fields it does not use`() {
        val json =
            codec.write(
                com.almonium.cardgame.engine
                    .Action("equip", card = 7),
            )
        assertThat(json).isEqualTo("""{"type":"equip","card":7}""")
    }
}
