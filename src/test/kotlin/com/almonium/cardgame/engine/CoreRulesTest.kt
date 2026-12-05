package com.almonium.cardgame.engine

import com.almonium.cardgame.bots.RandomBot
import com.almonium.cardgame.sim.Simulator
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

/** Build step 1 of the technical handoff. Each test names the rulebook sentence it holds the engine to. */
internal class CoreRulesTest {
    private fun playThrough(seed: Long): String {
        val engine = Engine(Table.CATALOG)
        var state = engine.newGame(GameConfig(players = 4), seed)
        val bots = List(4) { RandomBot(seed + it, interruptChance = 0.0) }
        while (state.result == null) {
            val decision = state.pending!!
            state = engine.apply(state, decision.seat, bots[decision.seat].choose(state, decision)).state
        }
        return engine.hash(state)
    }

    @Test
    fun `the same seed and the same actions give the same state`() {
        assertThat(playThrough(11)).isEqualTo(playThrough(11))
        assertThat(playThrough(11)).isNotEqualTo(playThrough(12))
    }

    @Test
    fun `setup deals three book and three treasure cards and three objectives to each player`() {
        val engine = Engine(Table.CATALOG)
        val state = engine.newGame(GameConfig(players = 5), 3)
        for (p in state.players) {
            assertThat(p.hand.count { Table.CATALOG[state.cards[it]].deck == Pile.BOOK }).isEqualTo(3)
            assertThat(p.hand.count { Table.CATALOG[state.cards[it]].deck == Pile.TREASURE }).isEqualTo(3)
            assertThat(p.level).isEqualTo(1)
        }
        assertThat(state.players[0].objectives).hasSize(3)
        assertThat(state.pending!!.kind).isEqualTo(DecisionKind.SETUP)
        val kept = engine.apply(state, 0, state.pending!!.legalActions.first()).state
        assertThat(kept.players[0].objectives).hasSize(2)
    }

    @Test
    fun `with every module off the decks hold 100 book cards 87 treasure cards and 24 objectives`() {
        val core = Table.CATALOG.inPlay(emptySet())
        assertThat(core.filter { it.deck == Pile.BOOK }.sumOf { it.copies }).isEqualTo(100)
        assertThat(core.filter { it.deck == Pile.TREASURE }.sumOf { it.copies }).isEqualTo(87)
        assertThat(core.filter { it.deck == Pile.OBJECTIVE }.sumOf { it.copies }).isEqualTo(24)
    }

    @Test
    fun `every effect id and script name used by a core card has a handler`() {
        assertThat(Engine(Table.CATALOG).missing(emptySet())).isEmpty()
    }

    @Test
    fun `a module whose cards have no implementation stops the start`() {
        assertThatThrownBy { Engine(Table.CATALOG).newGame(GameConfig(players = 4, modules = setOf("tricks")), 1) }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("no implementation")
    }

    @Test
    fun `an opened monster starts a fight`() {
        val t = Table()
        t.topOfBook("paper_cut")
        t.act(Action("open_book"))
        assertThat(t.s.fight!!.fighter).isEqualTo(0)
        assertThat(
            t.s.fight!!
                .monsters
                .map { it.def },
        ).containsExactly("paper_cut")
        assertThat(t.kind).isEqualTo(DecisionKind.DOUBLE_DOWN)
    }

    @Test
    fun `any other opened card goes to the hand and the opener goes to phase 3`() {
        val t = Table()
        val role = t.topOfBook("critic").single()
        t.open()
        assertThat(t.p(0).hand).containsExactly(role)
        assertThat(t.kind).isEqualTo(DecisionKind.PHASE_THREE)
    }

    @Test
    fun `a fight compares level plus gear against the monster and the higher total wins`() {
        val t = Table()
        t.gear(0, "ray_gun")
        t.topOfBook("silverfish")
        t.open()
        t.passAll()
        assertThat(t.happened("fight_won")).hasSize(1)
        assertThat(t.happened("fight_won").single().data["fighters"]).isEqualTo(3)
    }

    @Test
    fun `a tie goes to the monster`() {
        val t = Table()
        t.gear(0, "enchanted_bookmark")
        t.topOfBook("silverfish")
        t.open()
        t.nextRoll(6)
        t.passAll()
        assertThat(t.happened("fight_lost")).hasSize(1)
        assertThat(t.p(0).level).isEqualTo(1)
    }

    @Test
    fun `a win gives the printed levels and treasure`() {
        val t = Table()
        t.gear(0, "ray_gun", "jetpack")
        t.topOfBook("endless_prologue")
        t.open()
        t.passAll()
        assertThat(t.p(0).level).isEqualTo(2)
        assertThat(t.p(0).hand).hasSize(2)
        assertThat(t.kind).isEqualTo(DecisionKind.END_TURN)
    }

    @Test
    fun `a loss rolls once per monster and five or more escapes`() {
        val t = Table()
        t.hand(0, "critic")
        t.topOfBook("insta_love")
        t.open()
        t.nextRoll(5)
        t.passAll()
        assertThat(t.happened("die_rolled")).hasSize(1)
        assertThat(t.happened("escaped")).hasSize(1)
        assertThat(t.p(0).hand).hasSize(1)
    }

    @Test
    fun `a failed roll applies that monster's penalty`() {
        val t = Table()
        t.hand(0, "critic")
        t.topOfBook("silverfish")
        t.open()
        t.nextRoll(4)
        t.passAll()
        assertThat(t.happened("caught")).hasSize(1)
        assertThat(t.p(0).hand).isEmpty()
    }

    @Test
    fun `levels 1 to 4 fall to 1 at a checkpoint fall and levels 5 to 9 fall to 5`() {
        val t = Table()
        t.level(1, 4)
        t.level(2, 9)
        t.edit { run ->
            run.fallToCheckpoint(1)
            run.fallToCheckpoint(2)
        }
        assertThat(t.p(1).level).isEqualTo(1)
        assertThat(t.p(2).level).isEqualTo(5)
    }

    @Test
    fun `a failed escape from the Dark Lord sends a level 7 player to level 5`() {
        val t = Table()
        t.level(0, 7)
        t.topOfBook("dark_lord")
        t.open()
        t.nextRoll(2)
        t.passAll()
        assertThat(t.p(0).level).isEqualTo(5)
    }

    @Test
    fun `a monster of level 14 or higher does not chase a player below level 5`() {
        val t = Table()
        t.level(0, 4)
        t.topOfBook("dark_lord")
        t.open()
        t.passAll()
        assertThat(t.happened("die_rolled")).isEmpty()
        assertThat(t.happened("escaped").single().data["how"]).isEqualTo("no_roll")
        assertThat(t.p(0).level).isEqualTo(4)
    }

    @Test
    fun `there are four gear slots and a large item takes two`() {
        val t = Table()
        t.gear(0, "throne_of_overdue_books", "ray_gun")
        val (fits, tooMany) = t.hand(0, "jetpack", "trench_coat")
        t.act(Action("equip", card = fits))
        assertThat(t.legal).doesNotContain(Action("equip", card = tooMany))
        assertThat(t.legal.filter { it.type == "equip" && it.card == tooMany }).allMatch { it.replaces != null }
    }

    @Test
    fun `role-only gear is refused without the role`() {
        val t = Table()
        val staff = t.hand(0, "staff_of_shushing").single()
        assertThat(t.legal).doesNotContain(Action("equip", card = staff))
        assertThatThrownBy { t.act(Action("equip", card = staff)) }.isInstanceOf(IllegalActionException::class.java)
        t.role(0, "librarian")
        assertThat(t.legal).contains(Action("equip", card = staff))
    }

    @Test
    fun `role-only gear on the table gives nothing once its owner loses the role`() {
        val t = Table()
        val role = t.role(0, "librarian")
        t.gear(0, "staff_of_shushing")
        t.edit { run -> assertThat(run.gearBonus(0)).isEqualTo(4) }
        t.edit { run -> run.loseRole(0, role) }
        t.edit { run -> assertThat(run.gearBonus(0)).isEqualTo(0) }
        assertThat(t.p(0).gear).hasSize(1)
    }

    @Test
    fun `a set bonus of two applies for each genre with two or more items`() {
        val t = Table()
        t.gear(0, "ray_gun", "jetpack", "dust_jacket")
        t.edit { run -> assertThat(run.gearBonus(0)).isEqualTo(2 + 3 + 1 + 2) }
    }

    @Test
    fun `selling 1000 gold gives a level and gives no change`() {
        val t = Table()
        val items = t.gear(0, "throne_of_overdue_books", "trench_coat", "ray_gun")
        t.act(Action("sell", cards = items))
        assertThat(t.p(0).level).isEqualTo(2)
        assertThat(t.p(0).gear).isEmpty()
    }

    @Test
    fun `items worth less than 1000 gold cannot be sold for a level`() {
        val t = Table()
        val items = t.gear(0, "throne_of_overdue_books", "pocket_calculator")
        assertThatThrownBy { t.act(Action("sell", cards = items)) }.isInstanceOf(IllegalActionException::class.java)
    }

    @Test
    fun `selling never passes level 8`() {
        val t = Table()
        t.level(0, 8)
        val items = t.gear(0, "throne_of_overdue_books", "trench_coat")
        assertThat(t.legal.filter { it.type == "sell" }).isEmpty()
        assertThatThrownBy { t.act(Action("sell", cards = items)) }.isInstanceOf(IllegalActionException::class.java)
    }

    @Test
    fun `level 10 comes from killing a monster opened from the book deck that turn`() {
        val t = Table()
        t.level(0, 9)
        t.topOfBook("paper_cut")
        t.open()
        t.passAll()
        assertThat(t.s.result).isEqualTo(GameResult(listOf(0), "level_10"))
    }

    @Test
    fun `look for trouble never gives level 10`() {
        val t = Table()
        t.level(0, 9)
        val monster = t.hand(0, "paper_cut").single()
        t.topOfBook("critic")
        t.open()
        t.act(Action("look_for_trouble", monster = monster))
        t.act(Action("double_down", declare = false))
        t.passAll()
        assertThat(t.happened("fight_won")).hasSize(1)
        assertThat(t.p(0).level).isEqualTo(9)
        assertThat(t.s.result).isNull()
    }

    @Test
    fun `one fight gives at most two levels`() {
        val t = Table()
        t.level(0, 3)
        t.gear(0, "throne_of_overdue_books", "wall_of_red_string")
        val extra = t.hand(1, "cameo", "silverfish", "red_herring")
        t.topOfBook("paper_cut")
        t.open()
        t.untilFightTurnOf(1)
        t.playCard(1, extra[0], Targets(card = extra[1]))
        t.untilFightTurnOf(1)
        t.playCard(1, extra[2], option = "add")
        t.passAll()
        assertThat(t.happened("fight_won")).hasSize(1)
        assertThat(t.p(0).level).isEqualTo(5)
    }

    @Test
    fun `the fighter may have one helper and the deal is binding`() {
        val t = Table()
        t.gear(0, "ray_gun", "jetpack")
        t.hand(0, "dramatic_pause")
        t.level(2, 3)
        t.level(3, 3)
        t.level(0, 3)
        t.level(1, 3)
        t.topOfBook("love_triangle")
        t.open()
        t.act(Action("ask_help", seat = 1, deal = Deal(2)))
        assertThat(t.kind).isEqualTo(DecisionKind.ANSWER_HELP)
        t.act(1, Action("answer_help", accept = true))
        assertThat(
            t.s.fight!!
                .helpers
                .map { it.seat },
        ).containsExactly(1)
        t.untilFightTurnOf(0)
        assertThat(t.legal.filter { it.type == "ask_help" }).isEmpty()
        t.passAll()
        // 3 + 5 + 3 against 8 + 2 for company: a win, and the helper takes the two treasures agreed.
        assertThat(t.happened("fight_won")).hasSize(1)
        assertThat(t.p(1).hand).hasSize(2)
        assertThat(t.p(0).hand).hasSize(2)
    }

    @Test
    fun `on a loss the fighter and the helper both roll to escape`() {
        val t = Table()
        t.topOfBook("unpronounceable_name")
        t.open()
        t.act(Action("ask_help", seat = 1, deal = Deal(0)))
        t.act(1, Action("answer_help", accept = true))
        t.passAll()
        assertThat(t.happened("fight_lost")).hasSize(1)
        assertThat(t.happened("die_rolled").map { it.data["seat"] }).containsExactly(0, 1)
    }

    @Test
    fun `a helper with the lowest level gains a level on a win up to level 8`() {
        val t = Table()
        t.level(0, 4)
        t.level(2, 2)
        t.level(3, 2)
        t.gear(0, "ray_gun")
        t.topOfBook("silverfish")
        t.open()
        t.act(Action("ask_help", seat = 1, deal = Deal(0)))
        t.act(1, Action("answer_help", accept = true))
        t.passAll()
        assertThat(t.p(1).level).isEqualTo(2)
    }

    @Test
    fun `a helper who is not the lowest gains nothing for helping`() {
        val t = Table()
        t.level(1, 3)
        t.gear(0, "ray_gun")
        t.topOfBook("silverfish")
        t.open()
        t.act(Action("ask_help", seat = 1, deal = Deal(0)))
        t.act(1, Action("answer_help", accept = true))
        t.passAll()
        assertThat(t.p(1).level).isEqualTo(3)
    }

    @Test
    fun `the fighter plays at most three cards in one fight and every other player at most two`() {
        val t = Table()
        val mine = t.hand(0, "dramatic_pause", "dramatic_pause", "dramatic_pause", "dramatic_pause")
        val theirs = t.hand(1, "plot_armour", "plot_armour", "plot_armour")
        t.topOfBook("unpronounceable_name")
        t.open()
        for (i in 0..2) {
            t.untilFightTurnOf(0)
            t.playCard(0, mine[i], Targets(side = "fighter"))
            if (i < 2) {
                t.untilFightTurnOf(1)
                t.playCard(1, theirs[i], Targets(side = "monsters"))
            }
        }
        assertThat(t.s.fight!!.cardsPlayed).isEqualTo(mapOf(0 to 3, 1 to 2))
        while (t.s.fight != null && t.kind == DecisionKind.FIGHT_ACTION) {
            assertThat(t.legal.filter { it.type == "play_card" }).isEmpty()
            t.pass()
        }
    }

    @Test
    fun `at the end of a turn the hand is cut to six and the extra cards go to the lowest-level player`() {
        val t = Table()
        t.level(0, 3)
        t.level(1, 3)
        t.level(3, 2)
        t.hand(0, "dramatic_pause", "dramatic_pause", "plot_armour", "plot_armour", "surprise_ending", "page_turner", "cameo")
        t.topOfBook("critic", "poet")
        t.open()
        t.act(Action("second_draw"))
        t.pass()
        assertThat(t.kind).isEqualTo(DecisionKind.CHARITY)
        while (t.s.pending?.kind == DecisionKind.CHARITY) t.act(t.legal.first())
        assertThat(t.p(0).hand).hasSize(6)
        assertThat(t.p(2).hand).hasSize(3)
        assertThat(t.s.activeSeat).isEqualTo(1)
    }

    @Test
    fun `a giver who is the lowest discards the extra cards`() {
        val t = Table()
        t.hand(0, "dramatic_pause", "dramatic_pause", "plot_armour", "plot_armour", "surprise_ending", "page_turner")
        t.topOfBook("critic")
        t.open()
        t.act(Action("second_draw"))
        t.pass()
        while (t.s.pending?.kind == DecisionKind.CHARITY) t.act(t.legal.first())
        assertThat(t.p(0).hand).hasSize(6)
        assertThat((1..3).sumOf { t.p(it).hand.size }).isEqualTo(0)
    }

    @Test
    fun `the hand limit is checked only at the end of the player's own turn`() {
        val t = Table()
        t.hand(1, "dramatic_pause", "dramatic_pause", "plot_armour", "plot_armour", "surprise_ending", "page_turner", "cameo", "tame")
        t.topOfBook("critic")
        t.open()
        t.act(Action("second_draw"))
        t.pass()
        assertThat(t.s.activeSeat).isEqualTo(1)
        assertThat(t.p(1).hand).hasSize(8)
    }

    private fun lastRound(t: Table) {
        t.edit { run ->
            val keep = run.s.bookDeck.first()
            run.s = run.s.copy(bookDiscard = run.s.bookDiscard + run.s.bookDeck.drop(1), bookDeck = listOf(keep))
        }
        t.topOfBook("critic")
        t.edit { run -> run.s = run.s.copy(bookDiscard = run.s.bookDiscard + run.s.bookDeck.drop(1), bookDeck = run.s.bookDeck.take(1)) }
        t.open()
        while (t.s.pending?.kind in setOf(DecisionKind.PREPARE, DecisionKind.PHASE_THREE, DecisionKind.END_TURN)) t.pass()
    }

    @Test
    fun `when the book deck runs out the round is played to its end and the highest level wins`() {
        val t = Table()
        t.level(2, 4)
        lastRound(t)
        assertThat(t.s.turn).isEqualTo(4)
        assertThat(t.s.result).isEqualTo(GameResult(listOf(2), "clock"))
    }

    @Test
    fun `tied players who all accept share the win`() {
        val t = Table()
        t.level(1, 4)
        t.level(2, 4)
        lastRound(t)
        assertThat(t.kind).isEqualTo(DecisionKind.SHARE_WIN)
        t.act(Action("choose", option = "share"))
        t.act(Action("choose", option = "share"))
        assertThat(t.s.result).isEqualTo(GameResult(listOf(1, 2), "shared"))
    }

    @Test
    fun `if one tied player refuses the duel is fought on level and gear`() {
        val t = Table()
        t.level(1, 4)
        t.level(2, 4)
        t.gear(2, "ray_gun")
        lastRound(t)
        t.act(Action("choose", option = "share"))
        t.act(Action("choose", option = "duel"))
        assertThat(t.s.result).isEqualTo(GameResult(listOf(2), "duel"))
    }

    @Test
    fun `a tied duel goes to the most gold in gear`() {
        val t = Table()
        t.level(1, 4)
        t.level(2, 4)
        t.gear(1, "trench_coat")
        t.gear(2, "false_moustache")
        lastRound(t)
        t.act(Action("choose", option = "duel"))
        t.act(Action("choose", option = "share"))
        assertThat(t.s.result).isEqualTo(GameResult(listOf(2), "gold"))
    }

    @Test
    fun `the legal list is never empty and no random game breaks a rule of the table`() {
        val simulator = Simulator(Table.CATALOG)
        for (players in 3..6) {
            for (seed in 1L..40L) {
                val record = simulator.play(seed + players * 1000, GameConfig(players = players))
                assertThat(record.broken).describedAs("seed ${record.seed} with $players players").isNull()
                assertThat(record.ending).isNotEqualTo("stopped")
            }
        }
    }

    @Test
    fun `an action that is not in the legal list is rejected and changes nothing`() {
        val t = Table()
        val before = t.s
        assertThatThrownBy { t.act(Action("second_draw")) }.isInstanceOf(IllegalActionException::class.java)
        assertThatThrownBy { t.act(2, Action("open_book")) }.isInstanceOf(IllegalActionException::class.java)
        assertThat(t.s).isSameAs(before)
    }

    @Test
    fun `a view holds no card from another hand no other objectives and no deck order`() {
        val engine = Engine(Table.CATALOG)
        val state = engine.newGame(GameConfig(players = 4), 5)
        val view = engine.viewFor(state, 1)
        val text = view.toString()
        val mine = state.players[1].hand + state.players[1].objectives
        val hidden = state.players.filter { it.seat != 1 }.flatMap { it.hand + it.objectives } + state.bookDeck + state.treasureDeck
        assertThat(hidden.filter { Regex("card=$it[,}]").containsMatchIn(text) }).isEmpty()
        assertThat(mine.filter { Regex("card=$it[,}]").containsMatchIn(text) }).hasSameSizeAs(mine)
        @Suppress("UNCHECKED_CAST")
        val others = (view["players"] as List<Map<String, Any?>>).filter { it["seat"] != 1 }
        assertThat(others).allMatch { it["hand"] == null && it["handCount"] == 6 }
    }
}
