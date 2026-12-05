package com.almonium.cardgame.engine

import com.almonium.cardgame.bots.SimpleBot
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

/** "Trading" in the rulebook: gear on the table, at any time outside a fight, and every deal is binding. */
internal class TradingTest {
    @Test
    fun `gear on the table is traded when the other player accepts and the deal is binding`() {
        val t = Table()
        val mine = t.gear(0, "ray_gun").single()
        val theirs = t.gear(2, "jetpack", "trench_coat")
        t.act(Action("propose_trade", to = 2, give = listOf(mine), take = listOf(theirs[0])))
        assertThat(t.kind).isEqualTo(DecisionKind.ANSWER_TRADE)
        assertThat(t.decision.seat).isEqualTo(2)
        t.act(Action("answer_trade", accept = true))
        assertThat(t.p(0).gear.map { it.card }).containsExactly(theirs[0])
        assertThat(t.p(2).gear.map { it.card }).containsExactly(theirs[1], mine)
        assertThat(t.happened("trade_done")).hasSize(1)
        assertThat(t.kind).isEqualTo(DecisionKind.PREPARE)
        assertThat(t.decision.seat).isEqualTo(0)
    }

    @Test
    fun `a refused trade moves nothing`() {
        val t = Table()
        val mine = t.gear(0, "ray_gun").single()
        val theirs = t.gear(2, "jetpack").single()
        t.act(Action("propose_trade", to = 2, give = listOf(mine), take = listOf(theirs)))
        t.act(Action("answer_trade", accept = false))
        assertThat(t.p(0).gear.map { it.card }).containsExactly(mine)
        assertThat(t.p(2).gear.map { it.card }).containsExactly(theirs)
    }

    @Test
    fun `a player may propose a trade on another player's turn`() {
        val t = Table()
        val theirs = t.gear(1, "ray_gun").single()
        t.act(1, Action("propose_trade", to = 3, give = listOf(theirs)))
        assertThat(t.decision.seat).isEqualTo(3)
        t.act(Action("answer_trade", accept = true))
        assertThat(t.p(3).gear.map { it.card }).containsExactly(theirs)
        assertThat(t.decision.seat).isEqualTo(0)
    }

    @Test
    fun `cards in hand cannot be traded and nothing is traded during a fight`() {
        val t = Table()
        val held = t.hand(0, "ray_gun").single()
        val mine = t.gear(0, "jetpack").single()
        assertThatThrownBy { t.act(Action("propose_trade", to = 1, give = listOf(held))) }.isInstanceOf(IllegalActionException::class.java)
        assertThatThrownBy { t.act(Action("propose_trade", to = 0, give = listOf(mine))) }.isInstanceOf(IllegalActionException::class.java)
        assertThatThrownBy { t.act(Action("propose_trade", to = 1)) }.isInstanceOf(IllegalActionException::class.java)
        t.topOfBook("unpronounceable_name")
        t.open()
        assertThatThrownBy { t.act(Action("propose_trade", to = 1, give = listOf(mine))) }.isInstanceOf(IllegalActionException::class.java)
        assertThatThrownBy {
            t.act(
                2,
                Action("propose_trade", to = 1, give = emptyList()),
            )
        }.isInstanceOf(IllegalActionException::class.java)
    }

    @Test
    fun `traded gear lands on the table if it fits and in the hand if it does not`() {
        val t = Table()
        val staff = t.gear(0, "staff_of_shushing").single()
        val large = t.gear(0, "throne_of_overdue_books").single()
        t.gear(1, "ray_gun", "jetpack", "trench_coat")
        t.act(Action("propose_trade", to = 1, give = listOf(staff, large)))
        t.act(Action("answer_trade", accept = true))
        // The staff is for a Librarian only and the throne needs two slots: neither can lie on seat 1's table.
        assertThat(t.p(1).hand).containsExactlyInAnyOrder(staff, large)
        assertThat(t.p(1).gear).hasSize(3)
    }

    @Test
    fun `a trade does not count as taking a piece of gear from another player`() {
        val t = Table()
        t.objective(1, "objective_take_gear")
        val mine = t.gear(0, "ray_gun").single()
        t.act(Action("propose_trade", to = 1, give = listOf(mine)))
        t.act(Action("answer_trade", accept = true))
        assertThat(t.p(1).completed).isEmpty()
    }

    @Test
    fun `offers are limited in a turn and the first bots refuse every trade`() {
        val t = Table()
        val mine = t.gear(0, "ray_gun").single()
        val bot = SimpleBot(t.engine, 1)
        repeat(t.s.config.tradeOffersPerTurn) {
            t.act(Action("propose_trade", to = 1, give = listOf(mine)))
            t.act(bot.choose(t.s, t.decision))
        }
        assertThat(t.p(0).gear.map { it.card }).containsExactly(mine)
        assertThatThrownBy { t.act(Action("propose_trade", to = 1, give = listOf(mine))) }.isInstanceOf(IllegalActionException::class.java)
    }
}
