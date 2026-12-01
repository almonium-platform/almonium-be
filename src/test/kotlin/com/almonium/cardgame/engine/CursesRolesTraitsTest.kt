package com.almonium.cardgame.engine

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

/** Build step 2 of the technical handoff: curses, roles, monster traits, events and objectives. */
internal class CursesRolesTraitsTest {
    private fun curse(
        t: Table,
        caster: Int,
        def: String,
        target: Int,
    ): Int {
        val card = t.hand(caster, def).single()
        t.playCard(caster, card, Targets(seat = target))
        return card
    }

    // ---- curses ----

    @Test
    fun `a curse played from hand outside a fight arrives as an interrupt and hits the player named`() {
        val t = Table()
        t.level(0, 3)
        val card = curse(t, 1, "spoiler", 0)
        assertThat(t.p(0).level).isEqualTo(2)
        assertThat(t.s.bookDiscard).contains(card)
        assertThat(t.kind).isEqualTo(DecisionKind.PREPARE)
        assertThat(t.decision.seat).isEqualTo(0)
    }

    @Test
    fun `a curse opened from the book deck hits the opener`() {
        val t = Table()
        t.level(0, 3)
        t.topOfBook("spoiler")
        t.open()
        assertThat(t.p(0).level).isEqualTo(2)
        assertThat(t.kind).isEqualTo(DecisionKind.PHASE_THREE)
    }

    @Test
    fun `a level never drops below 1`() {
        val t = Table()
        curse(t, 1, "spoiler", 0)
        assertThat(t.p(0).level).isEqualTo(1)
    }

    @Test
    fun `Bad Review costs a level and a Critic is immune`() {
        val t = Table()
        t.level(0, 3)
        t.level(2, 3)
        t.role(0, "critic")
        curse(t, 1, "bad_review", 0)
        assertThat(t.p(0).level).isEqualTo(3)
        val u = Table()
        u.level(2, 3)
        curse(u, 1, "bad_review", 2)
        assertThat(u.p(2).level).isEqualTo(2)
    }

    @Test
    fun `Coffee Stain makes the target lose a piece of gear of their choice`() {
        val t = Table()
        val gear = t.gear(0, "ray_gun", "jetpack")
        curse(t, 1, "coffee_stain", 0)
        assertThat(t.kind).isEqualTo(DecisionKind.CHOOSE_CARDS)
        t.act(Action("choose", cards = listOf(gear[0])))
        assertThat(t.p(0).gear.map { it.card }).containsExactly(gear[1])
    }

    @Test
    fun `Dog-Eared Page takes the best piece of gear`() {
        val t = Table()
        val gear = t.gear(0, "ray_gun", "jetpack")
        curse(t, 1, "dog_eared_page", 0)
        assertThat(t.p(0).gear.map { it.card }).containsExactly(gear[0])
    }

    @Test
    fun `Checked Out lets the caster take one piece of gear of its genres`() {
        val t = Table()
        val gear = t.gear(0, "ray_gun", "trench_coat")
        curse(t, 1, "checked_out_fantasy_or_scifi", 0)
        assertThat(t.p(1).gear.map { it.card }).containsExactly(gear[0])
        assertThat(t.p(0).gear.map { it.card }).containsExactly(gear[1])
    }

    @Test
    fun `Checked Out opened from a book sends that gear to the lowest-level player`() {
        val t = Table()
        t.level(0, 3)
        t.level(1, 3)
        t.level(3, 3)
        val gear = t.gear(0, "ray_gun", "trench_coat")
        t.topOfBook("checked_out_fantasy_or_scifi")
        t.open()
        assertThat(t.p(2).gear.map { it.card }).containsExactly(gear[0])
    }

    @Test
    fun `Chain keeps a piece of gear from being stolen`() {
        val t = Table()
        val gear = t.gear(0, "ray_gun").single()
        val chain = t.hand(0, "chain").single()
        t.act(Action("attach_boost", boost = chain, gear = gear))
        curse(t, 1, "checked_out_fantasy_or_scifi", 0)
        assertThat(t.p(0).gear.map { it.card }).containsExactly(gear)
    }

    @Test
    fun `Writer's Block gives minus five in the target's next fight and then ends`() {
        val t = Table()
        t.level(0, 5)
        val card = curse(t, 1, "writers_block", 0)
        assertThat(t.p(0).attached).containsExactly(card)
        t.topOfBook("silverfish")
        t.open()
        t.nextRoll(6)
        t.passAll()
        assertThat(t.happened("fight_lost").single().data["fighters"]).isEqualTo(0)
        assertThat(t.p(0).statuses).isEmpty()
        assertThat(t.s.bookDiscard).contains(card)
    }

    @Test
    fun `Wet Floor gives minus two on the next run-away roll`() {
        val t = Table()
        curse(t, 1, "wet_floor", 0)
        t.topOfBook("silverfish")
        t.hand(0, "critic")
        t.open()
        t.nextRoll(6)
        t.passAll()
        assertThat(t.happened("caught")).hasSize(1)
        assertThat(t.p(0).statuses).isEmpty()
    }

    @Test
    fun `Tongue-Tied stops the target playing one-shots in their next fight`() {
        val t = Table()
        curse(t, 1, "tongue_tied", 0)
        t.hand(0, "dramatic_pause", "annotated_edition")
        t.topOfBook("silverfish")
        t.open()
        assertThat(
            t.legal
                .filter { it.type == "play_card" }
                .map { t.s.cards[it.card!!] }
                .distinct(),
        ).containsExactly("annotated_edition")
    }

    @Test
    fun `Out of Character takes one role and Misfiled takes every role`() {
        val t = Table()
        t.role(0, "critic")
        curse(t, 1, "out_of_character", 0)
        assertThat(t.p(0).roles).isEmpty()
        val u = Table()
        u.role(0, "critic")
        u.role(0, "poet")
        curse(u, 1, "misfiled", 0)
        assertThat(u.p(0).roles).isEmpty()
    }

    @Test
    fun `Confiscated makes the target discard two cards of their choice`() {
        val t = Table()
        val hand = t.hand(0, "cameo", "tame", "page_turner")
        curse(t, 1, "confiscated", 0)
        t.act(Action("choose", cards = listOf(hand[0])))
        t.act(Action("choose", cards = listOf(hand[2])))
        assertThat(t.p(0).hand).containsExactly(hand[1])
    }

    @Test
    fun `a junk curse goes into the target's hand and cannot be given away as charity`() {
        val t = Table()
        t.level(0, 3)
        t.hand(0, "dramatic_pause", "dramatic_pause", "plot_armour", "plot_armour", "surprise_ending", "page_turner")
        val junk = t.topOfBook("unreturned_book", "critic")[0]
        t.open()
        assertThat(t.p(0).hand).contains(junk)
        t.act(Action("second_draw"))
        t.act(t.legal.first { it.type == "pass" })
        assertThat(t.kind).isEqualTo(DecisionKind.CHARITY)
        assertThat(t.legal.flatMap { it.cards!! }).doesNotContain(junk)
    }

    @Test
    fun `an Unreturned Book leaves for 300 gold on the player's own turn`() {
        val t = Table()
        val junk = t.hand(0, "unreturned_book").single()
        val item = t.gear(0, "false_moustache").single()
        t.act(Action("pay_gold", cards = listOf(item), forCard = junk))
        assertThat(t.p(0).hand).isEmpty()
        assertThat(t.p(0).gear).isEmpty()
    }

    @Test
    fun `a Chain Letter is passed to another player when its holder wins a fight`() {
        val t = Table()
        val letter = t.hand(0, "chain_letter").single()
        t.gear(0, "ray_gun")
        t.topOfBook("silverfish")
        t.open()
        t.passAll()
        assertThat(t.kind).isEqualTo(DecisionKind.CHOOSE_PLAYER)
        t.act(Action("choose", seat = 2))
        assertThat(t.p(2).hand).contains(letter)
    }

    @Test
    fun `a curse played in a fight counts toward the cap`() {
        val t = Table()
        t.hand(1, "spoiler")
        t.hand(0, "dramatic_pause")
        t.level(0, 3)
        t.topOfBook("unpronounceable_name")
        t.open()
        t.untilFightTurnOf(1)
        t.act(t.legal.first { it.type == "play_card" && it.targets?.seat == 0 })
        assertThat(t.s.fight!!.cardsPlayed).isEqualTo(mapOf(1 to 1))
        assertThat(t.s.fight!!.monsterSideSeats).containsExactly(1)
        assertThat(t.p(0).level).isEqualTo(2)
    }

    @Test
    fun `Group Project makes the target help the caster for no reward`() {
        val t = Table()
        t.level(1, 4)
        t.gear(0, "ray_gun")
        val card = t.hand(0, "group_project").single()
        t.topOfBook("endless_prologue")
        t.open()
        t.playCard(0, card, Targets(seat = 1))
        t.passAll()
        assertThat(t.happened("help_answered").single().data["accept"]).isEqualTo(true)
        assertThat(t.happened("fight_won")).hasSize(1)
        assertThat(t.p(1).hand).isEmpty()
        assertThat(t.p(0).hand).hasSize(2)
    }

    @Test
    fun `Group Project cannot be played in a fight that could give the caster level 10`() {
        val t = Table()
        t.level(0, 8)
        t.hand(0, "group_project")
        t.topOfBook("endless_prologue")
        t.open()
        assertThat(t.legal.filter { it.type == "play_card" }).isEmpty()
    }

    @Test
    fun `Reprint makes the target fight the first monster from the top of the book discard pile`() {
        val t = Table()
        val monster = t.card("silverfish")
        t.edit { run -> run.discard(monster) }
        t.level(0, 9)
        t.gear(2, "ray_gun")
        curse(t, 1, "reprint", 2)
        assertThat(t.s.fight!!.fighter).isEqualTo(2)
        assertThat(t.s.fight!!.winEligible).isFalse()
        t.act(Action("double_down", declare = false))
        t.passAll()
        assertThat(t.p(2).level).isEqualTo(2)
        assertThat(t.kind).isEqualTo(DecisionKind.PREPARE)
        assertThat(t.decision.seat).isEqualTo(0)
    }

    @Test
    fun `Dust Jacket protects its owner from curses they open from books but not from played ones`() {
        val t = Table()
        t.level(0, 3)
        t.gear(0, "dust_jacket")
        t.topOfBook("spoiler")
        t.open()
        assertThat(t.p(0).level).isEqualTo(3)
        curse(t, 1, "spoiler", 0)
        assertThat(t.p(0).level).isEqualTo(2)
    }

    @Test
    fun `the Fire Exit Key may be discarded to cancel one curse on its owner`() {
        val t = Table()
        t.level(0, 3)
        val key = t.gear(0, "fire_exit_key").single()
        curse(t, 1, "spoiler", 0)
        assertThat(t.kind).isEqualTo(DecisionKind.RESPOND)
        t.act(t.legal.first { it.type == "use_ability" })
        assertThat(t.p(0).level).isEqualTo(3)
        assertThat(t.s.treasureDiscard).contains(key)
    }

    // ---- roles ----

    @Test
    fun `a Critic wins ties as the fighter`() {
        val t = Table()
        t.role(0, "critic")
        t.gear(0, "enchanted_bookmark")
        t.topOfBook("silverfish")
        t.open()
        t.passAll()
        assertThat(t.happened("fight_won")).hasSize(1)
    }

    @Test
    fun `a Critic discards up to three cards in their own fight for plus one each`() {
        val t = Table()
        t.role(0, "critic")
        t.hand(0, "cameo", "lost_the_plot", "second_draft", "dead_end")
        t.topOfBook("endless_prologue")
        t.open()
        repeat(3) {
            t.untilFightTurnOf(0)
            t.act(t.legal.first { it.type == "use_ability" && it.role == "critic" })
        }
        assertThat(t.fighters()).isEqualTo(4)
        t.untilFightTurnOf(0)
        assertThat(t.legal.filter { it.type == "use_ability" && it.role == "critic" }).isEmpty()
        assertThat(t.s.fight!!.cardsPlayed).isEmpty()
    }

    @Test
    fun `a Collector has a hand limit of seven`() {
        val t = Table()
        t.role(0, "collector")
        t.hand(0, "dramatic_pause", "dramatic_pause", "plot_armour", "plot_armour", "surprise_ending")
        t.topOfBook("critic", "poet")
        t.open()
        t.act(Action("second_draw"))
        t.act(t.legal.first { it.type == "pass" })
        assertThat(t.p(0).hand).hasSize(7)
        assertThat(t.s.activeSeat).isEqualTo(1)
    }

    @Test
    fun `a Ghostwriter gets plus one on every run-away roll`() {
        val t = Table()
        t.role(0, "ghostwriter")
        t.topOfBook("silverfish")
        t.open()
        t.nextRoll(4)
        t.passAll()
        assertThat(t.happened("escaped")).hasSize(1)
    }

    @Test
    fun `a Ghostwriter discards one card to reroll a failed run-away roll once`() {
        val t = Table()
        t.role(0, "ghostwriter")
        val cards = t.hand(0, "cameo", "lost_the_plot")
        t.topOfBook("map_on_page_one")
        t.open()
        t.nextRoll(1)
        t.passAll()
        assertThat(t.kind).isEqualTo(DecisionKind.RUN_AWAY)
        t.nextRoll(1)
        t.act(Action("use_ability", role = "ghostwriter", ability = "reroll", cost = listOf(cards[0])))
        assertThat(t.happened("die_rolled")).hasSize(2)
        assertThat(t.happened("caught")).hasSize(1)
    }

    @Test
    fun `a Bookseller counts one item per turn at double its value when selling`() {
        val t = Table()
        t.role(0, "bookseller")
        val items = t.gear(0, "fainting_couch", "wall_of_red_string")
        t.act(Action("sell", cards = listOf(items[0]), doubled = items[0]))
        assertThat(t.p(0).level).isEqualTo(2)
        assertThat(t.legal.filter { it.type == "sell" && it.doubled != null }).isEmpty()
    }

    @Test
    fun `a Bookseller discards one card so one piece of gear ignores its role restriction`() {
        val t = Table()
        t.role(0, "bookseller")
        val staff = t.gear(0, "staff_of_shushing").single()
        val cost = t.hand(0, "cameo").single()
        assertThat(t.view(0)["players"].toString()).contains("active=false")
        t.act(Action("use_ability", role = "bookseller", ability = "exempt", cost = listOf(cost), targets = Targets(card = staff)))
        t.edit { run -> assertThat(run.gearBonus(0)).isEqualTo(4) }
    }

    @Test
    fun `a Librarian looks at the top card of the book deck in phase 1 of their turn`() {
        val t = Table()
        t.role(0, "librarian")
        t.topOfBook("nemesis")
        @Suppress("UNCHECKED_CAST")
        assertThat((t.view(0)["you"] as Map<String, Any?>)["topBook"]).isEqualTo("nemesis")
        @Suppress("UNCHECKED_CAST")
        assertThat((t.view(1)["you"] as Map<String, Any?>)["topBook"]).isNull()
    }

    @Test
    fun `a Librarian discards one card to look at one player's hand and nobody else sees it`() {
        val t = Table()
        t.role(0, "librarian")
        val cost = t.hand(0, "cameo").single()
        val secret = t.hand(2, "nullifier").single()
        t.act(Action("use_ability", role = "librarian", ability = "peek", cost = listOf(cost), targets = Targets(seat = 2)))
        val shown = t.happened("hand_revealed").single()
        assertThat(shown.forSeat(0).toString()).contains("card=$secret")
        assertThat(shown.forSeat(1).toString()).doesNotContain("nullifier")
        assertThat(shown.forSeat(null).toString()).doesNotContain("nullifier")
    }

    @Test
    fun `an Editor may take the top card of the discard pile instead of drawing and then discards one card`() {
        val t = Table()
        t.role(0, "editor")
        val wanted = t.card("nemesis")
        t.edit { run -> run.discard(wanted) }
        val held = t.hand(0, "cameo").single()
        t.topOfBook("poet")
        t.open()
        t.act(Action("use_ability", role = "editor", ability = "take_discard"))
        assertThat(t.kind).isEqualTo(DecisionKind.CHOOSE_CARDS)
        t.act(Action("choose", cards = listOf(held)))
        assertThat(t.p(0).hand).contains(wanted).doesNotContain(held)
    }

    @Test
    fun `an Editor discards one card to cancel one enhancer in any fight`() {
        val t = Table()
        t.role(1, "editor")
        val cost = t.hand(1, "cameo").single()
        val enhancer = t.hand(2, "annotated_edition").single()
        t.hand(0, "dramatic_pause")
        t.topOfBook("silverfish")
        t.open()
        t.untilFightTurnOf(2)
        t.playCard(2, enhancer, Targets(monster = 0))
        assertThat(t.monsters()).isEqualTo(7)
        t.untilFightTurnOf(1)
        t.act(Action("use_ability", role = "editor", ability = "cancel", cost = listOf(cost), targets = Targets(card = enhancer)))
        assertThat(t.monsters()).isEqualTo(2)
        assertThat(t.s.bookDiscard).contains(enhancer)
    }

    @Test
    fun `an Agent draws one extra treasure when a fight they helped is won`() {
        val t = Table()
        t.level(0, 3)
        t.level(1, 3)
        t.role(1, "agent")
        t.gear(0, "ray_gun")
        t.topOfBook("silverfish")
        t.open()
        t.act(Action("ask_help", seat = 1, deal = Deal(0)))
        t.act(1, Action("answer_help", accept = true))
        t.passAll()
        assertThat(t.p(1).hand).hasSize(1)
    }

    @Test
    fun `an Agent may join a fight as a second helper`() {
        val t = Table()
        t.role(2, "agent")
        t.hand(0, "dramatic_pause")
        t.topOfBook("unpronounceable_name")
        t.open()
        t.act(Action("ask_help", seat = 1, deal = Deal(0)))
        t.act(1, Action("answer_help", accept = true))
        t.untilFightTurnOf(0)
        assertThat(
            t.legal
                .filter { it.type == "ask_help" }
                .map { it.seat }
                .distinct(),
        ).containsExactly(2)
        t.act(Action("ask_help", seat = 2, deal = Deal(0)))
        t.act(2, Action("answer_help", accept = true))
        assertThat(
            t.s.fight!!
                .helpers
                .map { it.seat },
        ).containsExactly(1, 2)
    }

    @Test
    fun `a Poet discards their whole hand of at least three cards to charm a monster and draws its treasure`() {
        val t = Table()
        t.role(0, "poet")
        t.hand(0, "cameo", "lost_the_plot", "second_draft")
        t.topOfBook("endless_prologue")
        t.open()
        t.act(Action("use_ability", role = "poet", ability = "charm", targets = Targets(monster = 0)))
        assertThat(t.p(0).hand).hasSize(2)
        assertThat(t.p(0).level).isEqualTo(1)
        assertThat(t.happened("fight_won")).isEmpty()
        assertThat(t.kind).isEqualTo(DecisionKind.END_TURN)
    }

    @Test
    fun `a Poet discards up to three cards for plus one each on a run-away roll`() {
        val t = Table()
        t.role(0, "poet")
        val cards = t.hand(0, "cameo", "lost_the_plot")
        t.topOfBook("silverfish")
        t.open()
        t.passAll()
        assertThat(t.kind).isEqualTo(DecisionKind.RUN_AWAY)
        t.act(Action("use_ability", role = "poet", ability = "run_bonus", cost = listOf(cards[0])))
        t.nextRoll(4)
        t.act(Action("choose", option = "roll"))
        assertThat(t.happened("escaped")).hasSize(1)
    }

    @Test
    fun `a role changed in a fight counts toward the cap and the old role is discarded`() {
        val t = Table()
        val old = t.role(0, "critic")
        val new = t.hand(0, "poet").single()
        t.topOfBook("unpronounceable_name")
        t.open()
        t.act(Action("play_role", card = new, replaces = old))
        assertThat(t.p(0).roles).containsExactly(new)
        assertThat(t.s.bookDiscard).contains(old)
        assertThat(t.s.fight!!.cardsPlayed).isEqualTo(mapOf(0 to 1))
    }

    @Test
    fun `Double Life allows a second role and goes when its owner loses one of the two`() {
        val t = Table()
        t.role(0, "critic")
        val cards = t.hand(0, "double_life", "poet")
        t.act(Action("play_card", card = cards[0]))
        t.act(Action("play_role", card = cards[1]))
        assertThat(t.p(0).roles).hasSize(2)
        assertThat(t.p(0).attached).containsExactly(cards[0])
        t.edit { run -> run.loseRole(0, cards[1]) }
        assertThat(t.p(0).attached).isEmpty()
        assertThat(t.s.bookDiscard).contains(cards[0])
    }

    // ---- monster traits ----

    @Test
    fun `a bonus against a role applies when the fighter or a helper holds it`() {
        val t = Table()
        t.role(1, "librarian")
        t.hand(0, "dramatic_pause")
        t.topOfBook("paper_cut")
        t.open()
        assertThat(t.monsters()).isEqualTo(1)
        t.act(Action("ask_help", seat = 1, deal = Deal(0)))
        t.act(1, Action("answer_help", accept = true))
        assertThat(t.monsters()).isEqualTo(3)
    }

    @Test
    fun `will not chase lets the role escape with no roll`() {
        val t = Table()
        t.role(0, "agent")
        t.topOfBook("brooding_stranger")
        t.open()
        t.passAll()
        assertThat(t.happened("die_rolled")).isEmpty()
        assertThat(t.happened("escaped").single().data["how"]).isEqualTo("no_roll")
    }

    @Test
    fun `lets pass offers the choice to fight or pass and passing draws the treasure for no level`() {
        val t = Table()
        t.role(0, "editor")
        t.topOfBook("endless_prologue")
        t.act(Action("open_book"))
        assertThat(t.kind).isEqualTo(DecisionKind.PASS_OR_FIGHT)
        t.act(Action("choose", option = "pass"))
        assertThat(t.p(0).hand).hasSize(2)
        assertThat(t.p(0).level).isEqualTo(1)
        assertThat(t.kind).isEqualTo(DecisionKind.END_TURN)
    }

    @Test
    fun `hunts the leader sends the fight to the highest-level player and the opener carries on to phase 3`() {
        val t = Table()
        t.level(2, 5)
        t.topOfBook("obsessed_fan")
        t.act(Action("open_book"))
        assertThat(t.s.fight!!.fighter).isEqualTo(2)
        assertThat(t.decision.seat).isEqualTo(2)
        t.act(Action("double_down", declare = false))
        t.nextRoll(6)
        t.passAll()
        assertThat(t.kind).isEqualTo(DecisionKind.PHASE_THREE)
        assertThat(t.decision.seat).isEqualTo(0)
    }

    @Test
    fun `a leader who beats a leader hunter takes its treasure and no level`() {
        val t = Table()
        t.level(2, 9)
        t.gear(2, "ray_gun")
        t.topOfBook("obsessed_fan")
        t.act(Action("open_book"))
        t.act(Action("double_down", declare = false))
        t.passAll()
        assertThat(t.happened("fight_won")).hasSize(1)
        assertThat(t.p(2).level).isEqualTo(9)
        assertThat(t.p(2).hand).hasSize(3)
    }

    @Test
    fun `preys on the weak sends the fight to the lowest-level player and a win never gives level 10`() {
        val t = Table()
        // Everyone is at level 9 except seat 3, the weakest, who is one fight from winning the game.
        listOf(0, 1, 2).forEach { t.level(it, 9) }
        t.level(3, 8)
        t.gear(3, "jetpack")
        t.topOfBook("secret_admirer")
        t.act(Action("open_book"))
        assertThat(t.s.fight!!.fighter).isEqualTo(3)
        t.act(Action("double_down", declare = true))
        t.passAll()
        assertThat(t.p(3).level).isEqualTo(9)
        assertThat(t.s.result).isNull()
    }

    @Test
    fun `ties for the weakest go to the nearest player clockwise starting with the opener`() {
        val t = Table()
        t.topOfBook("secret_admirer")
        t.act(Action("open_book"))
        assertThat(t.s.fight!!.fighter).isEqualTo(0)
        assertThat(t.s.fight!!.winEligible).isTrue()
    }

    @Test
    fun `Clone ties with the fighter and a Critic wins that tie`() {
        val t = Table()
        t.level(0, 4)
        t.gear(0, "ray_gun")
        t.topOfBook("clone")
        t.open()
        assertThat(t.monsters()).isEqualTo(6)
        assertThat(t.fighters()).isEqualTo(6)
        t.nextRoll(6)
        t.passAll()
        assertThat(t.happened("fight_lost")).hasSize(1)

        val u = Table()
        u.role(0, "critic")
        u.level(0, 4)
        u.topOfBook("clone")
        u.open()
        u.passAll()
        assertThat(u.happened("fight_won")).hasSize(1)
    }

    @Test
    fun `Untested Prototype is rolled after all cards are played`() {
        val t = Table()
        t.level(0, 5)
        t.hand(0, "dramatic_pause")
        t.topOfBook("untested_prototype")
        t.open()
        assertThat(
            t.s.fight!!
                .monsters
                .single()
                .level,
        ).isNull()
        assertThat(t.happened("die_rolled")).isEmpty()
        t.nextRoll(1)
        t.passAll()
        assertThat(t.happened("die_rolled").first().data["purpose"]).isEqualTo("rough_draft")
        assertThat(t.happened("fight_won").single().data["monsters"]).isEqualTo(3)
    }

    @Test
    fun `a beaten Sequel is shuffled back into the book deck at plus three level and plus one treasure`() {
        val t = Table()
        t.level(0, 8)
        val monster = t.topOfBook("seven_part_trilogy").single()
        t.open()
        t.passAll()
        assertThat(t.s.bookDeck).contains(monster)
        t.startTurn(1)
        t.edit { run ->
            run.detach(monster)
            run.s = run.s.copy(bookDeck = listOf(monster) + run.s.bookDeck)
        }
        t.open()
        assertThat(t.monsters()).isEqualTo(9)
        assertThat(t.view(1)["fight"].toString()).contains("treasure=3")
    }

    @Test
    fun `Grudge gets plus three against a fighter who has already lost a fight to it`() {
        val t = Table()
        t.hand(0, "dramatic_pause")
        val monster = t.topOfBook("jilted_ex").single()
        t.open()
        assertThat(t.monsters()).isEqualTo(13)
        t.passAll()
        t.startTurn(0)
        t.edit { run ->
            run.detach(monster)
            run.s = run.s.copy(bookDeck = listOf(monster) + run.s.bookDeck)
        }
        t.open()
        assertThat(t.monsters()).isEqualTo(16)
    }

    @Test
    fun `Hates company gets plus two while the fighter has a helper`() {
        val t = Table()
        t.hand(0, "dramatic_pause")
        t.topOfBook("love_triangle")
        t.open()
        assertThat(t.monsters()).isEqualTo(8)
        t.act(Action("ask_help", seat = 1, deal = Deal(0)))
        t.act(1, Action("answer_help", accept = true))
        assertThat(t.monsters()).isEqualTo(10)
    }

    @Test
    fun `Level only counts nothing for the fighter but levels and cards may still be played for the monsters`() {
        val t = Table()
        t.level(0, 4)
        t.gear(0, "ray_gun", "jetpack")
        t.hand(0, "dramatic_pause")
        t.hand(1, "dramatic_pause")
        t.topOfBook("first_contact")
        t.open()
        assertThat(t.fighters()).isEqualTo(4)
        assertThat(t.legal.filter { it.type == "play_card" && it.targets?.side == "fighter" }).isEmpty()
        t.untilFightTurnOf(1)
        assertThat(t.legal.filter { it.type == "play_card" && it.targets?.side == "monsters" }).hasSize(1)
    }

    @Test
    fun `No gear makes the gear of the fighter and helpers count for nothing`() {
        val t = Table()
        t.level(0, 4)
        t.gear(0, "ray_gun", "jetpack")
        t.hand(0, "dramatic_pause")
        t.topOfBook("grey_goo")
        t.open()
        assertThat(t.fighters()).isEqualTo(4)
        assertThat(t.legal.filter { it.type == "play_card" && it.targets?.side == "fighter" }).hasSize(1)
    }

    @Test
    fun `No helper means the fighter may not ask for help`() {
        val t = Table()
        t.hand(0, "dramatic_pause")
        t.topOfBook("the_big_misunderstanding")
        t.open()
        assertThat(t.legal.filter { it.type == "ask_help" }).isEmpty()
    }

    @Test
    fun `The Big Misunderstanding stops its victim asking for help in their next fight`() {
        val t = Table()
        t.level(0, 5)
        t.hand(0, "dramatic_pause")
        t.topOfBook("the_big_misunderstanding")
        t.open()
        t.nextRoll(1)
        t.passAll()
        assertThat(t.p(0).level).isEqualTo(4)
        t.startTurn(0)
        t.topOfBook("unpronounceable_name")
        t.open()
        assertThat(t.legal.filter { it.type == "ask_help" }).isEmpty()
    }

    @Test
    fun `No one-shots lets nobody play a one-shot while enhancers may still be played`() {
        val t = Table()
        t.hand(0, "dramatic_pause", "abridged")
        t.topOfBook("locked_room")
        t.open()
        assertThat(t.legal.filter { it.type == "play_card" }.map { t.s.cards[it.card!!] }).containsExactly("abridged")
    }

    @Test
    fun `Locked Room stops its victim opening a book on their next turn`() {
        val t = Table()
        t.level(0, 5)
        t.hand(0, "abridged")
        t.topOfBook("locked_room")
        t.open()
        t.nextRoll(1)
        t.passAll()
        t.startTurn(0)
        assertThat(t.legal.map { it.type }).doesNotContain("open_book").contains("pass")
        t.pass()
        assertThat(t.kind).isEqualTo(DecisionKind.PHASE_THREE)
    }

    @Test
    fun `The Butler shows the fighter's hand to everyone for the whole fight`() {
        val t = Table()
        val secret = t.hand(0, "nullifier").single()
        t.topOfBook("the_butler")
        t.open()
        assertThat(t.view(2)["players"].toString()).contains("card=$secret")
    }

    @Test
    fun `a Toll is paid in items before the fight and sends the turn to phase 4`() {
        val t = Table()
        val item = t.gear(0, "fainting_couch").single()
        t.topOfBook("space_bureaucrat")
        t.act(Action("open_book"))
        assertThat(t.kind).isEqualTo(DecisionKind.PAY_TOLL)
        t.act(
            Action(
                "pay_gold",
                cards = listOf(item),
                forCard =
                    t.s.fight!!
                        .monsters
                        .single()
                        .card,
            ),
        )
        assertThat(t.s.fight).isNull()
        assertThat(t.happened("fight_won")).isEmpty()
        assertThat(t.kind).isEqualTo(DecisionKind.END_TURN)
    }

    @Test
    fun `Shared glory gives each helper a level and Pays the helper sends all the treasure to the helper`() {
        val t = Table()
        t.level(0, 8)
        t.level(1, 6)
        t.level(2, 3)
        t.level(3, 3)
        t.gear(0, "ray_gun")
        t.topOfBook("chosen_one")
        t.open()
        t.act(Action("ask_help", seat = 1, deal = Deal(0)))
        t.act(1, Action("answer_help", accept = true))
        t.passAll()
        assertThat(t.p(1).level).isEqualTo(7)

        val u = Table()
        u.level(0, 8)
        u.level(1, 6)
        u.topOfBook("double_agent")
        u.open()
        u.act(Action("ask_help", seat = 1, deal = Deal(0)))
        u.act(1, Action("answer_help", accept = true))
        u.passAll()
        assertThat(u.p(1).hand).hasSize(4)
        assertThat(u.p(0).hand).isEmpty()
    }

    @Test
    fun `a Parting shot applies even on a successful escape`() {
        val t = Table()
        t.hand(0, "cameo")
        t.topOfBook("cliffhanger")
        t.open()
        t.nextRoll(6)
        t.passAll()
        assertThat(t.happened("escaped")).hasSize(1)
        assertThat(t.p(0).hand).isEmpty()
    }

    @Test
    fun `the winner of Dragon on the Cover takes a second level or two extra treasures`() {
        val t = Table()
        t.level(0, 5)
        t.gear(0, "throne_of_overdue_books", "wall_of_red_string", "dragonhide_binding")
        t.topOfBook("dragon_on_the_cover")
        t.open()
        t.passAll()
        assertThat(t.kind).isEqualTo(DecisionKind.CHOOSE_OPTION)
        t.act(Action("choose", option = "1"))
        assertThat(t.p(0).level).isEqualTo(6)
        assertThat(t.p(0).hand).hasSize(6)
    }

    @Test
    fun `the loser to Dragon on the Cover picks the penalty`() {
        val t = Table()
        t.level(0, 6)
        t.gear(0, "ray_gun")
        t.topOfBook("dragon_on_the_cover")
        t.open()
        t.nextRoll(1)
        t.passAll()
        assertThat(t.kind).isEqualTo(DecisionKind.CHOOSE_OPTION)
        t.act(Action("choose", option = "0"))
        assertThat(t.p(0).level).isEqualTo(4)
        assertThat(t.p(0).gear).hasSize(1)
    }

    @Test
    fun `Heartbreaker rolls a die for its penalty`() {
        val t = Table()
        t.level(0, 8)
        t.topOfBook("heartbreaker")
        t.open()
        t.nextRoll(1)
        t.passAll()
        assertThat(t.happened("die_rolled").map { it.data["purpose"] }).containsExactly("run_away", "penalty")
        assertThat(t.p(0).level).isIn(7, 6, 5)
    }

    @Test
    fun `Time Paradox goes back on top of the book deck when the fighter does not win`() {
        val t = Table()
        t.level(0, 5)
        val monster = t.topOfBook("time_paradox").single()
        t.open()
        t.nextRoll(6)
        t.passAll()
        assertThat(t.s.bookDeck.first()).isEqualTo(monster)
    }

    @Test
    fun `players who played on the monsters' side draw one treasure if the fighter does not win`() {
        val t = Table()
        val card = t.hand(1, "dramatic_pause").single()
        t.gear(0, "ray_gun")
        t.hand(0, "cameo")
        t.topOfBook("silverfish")
        t.open()
        t.untilFightTurnOf(1)
        t.playCard(1, card, Targets(side = "monsters"))
        t.nextRoll(6)
        t.passAll()
        assertThat(t.happened("fight_lost")).hasSize(1)
        assertThat(t.p(1).hand).hasSize(1)
    }

    @Test
    fun `double down adds a level on a win`() {
        val t = Table()
        t.gear(0, "ray_gun")
        t.topOfBook("silverfish")
        t.open(doubleDown = true)
        t.passAll()
        assertThat(t.p(0).level).isEqualTo(3)
    }

    @Test
    fun `double down costs a level on a failed escape and saboteurs discard after a doubled win`() {
        val t = Table()
        t.level(0, 5)
        t.hand(0, "cameo")
        t.topOfBook("unpronounceable_name")
        t.open(doubleDown = true)
        t.nextRoll(1)
        t.passAll()
        assertThat(t.p(0).level).isEqualTo(2)

        val u = Table()
        u.level(0, 5)
        u.hand(0, "cameo")
        val spoil = u.hand(1, "dramatic_pause", "lost_the_plot")
        u.topOfBook("silverfish")
        u.open(doubleDown = true)
        u.untilFightTurnOf(1)
        u.playCard(1, spoil[0], Targets(side = "monsters"))
        u.passAll()
        assertThat(u.happened("fight_won")).hasSize(1)
        assertThat(u.p(1).hand).isEmpty()
    }

    // ---- events ----

    @Test
    fun `an event lasts until the start of the opener's next turn and two events apply together`() {
        val t = Table()
        t.hand(1, "spoiler")
        t.topOfBook("silence_please")
        t.open()
        assertThat(t.s.activeEvents.map { it.rule }).containsExactly("no_curses")
        assertThat(t.engine.interrupts(t.s, 1)).isEmpty()
        t.startTurn(1)
        t.topOfBook("reading_hour")
        t.open()
        assertThat(t.s.activeEvents.map { it.rule }).containsExactly("no_curses", "no_one_shots")
        t.startTurn(0)
        assertThat(t.s.activeEvents.map { it.rule }).containsExactly("no_one_shots")
        assertThat(t.engine.interrupts(t.s, 1)).isNotEmpty()
    }

    @Test
    fun `Closed Stacks lets nobody play cards on the monsters' side`() {
        val t = Table()
        t.topOfBook("closed_stacks")
        t.open()
        t.startTurn(1)
        t.hand(2, "dramatic_pause", "annotated_edition", "abridged")
        t.hand(1, "cameo")
        t.topOfBook("silverfish")
        t.open()
        t.untilFightTurnOf(2)
        assertThat(t.legal.filter { it.type == "play_card" }.map { t.s.cards[it.card!!] to it.targets?.side })
            .containsExactlyInAnyOrder("dramatic_pause" to "fighter", "abridged" to null)
    }

    @Test
    fun `Book Club lets any number of players help in a fight`() {
        val t = Table()
        t.topOfBook("book_club")
        t.open()
        t.startTurn(1)
        t.hand(1, "cameo")
        t.topOfBook("unpronounceable_name")
        t.open()
        for (helper in listOf(2, 3, 0)) {
            t.untilFightTurnOf(1)
            t.act(Action("ask_help", seat = helper, deal = Deal(0)))
            t.act(helper, Action("answer_help", accept = true))
        }
        assertThat(t.happened("help_answered").filter { it.data["accept"] == true }).hasSize(3)
    }

    @Test
    fun `Reading Hour lets nobody play one-shots`() {
        val t = Table()
        t.topOfBook("reading_hour")
        t.open()
        t.startTurn(1)
        t.hand(1, "dramatic_pause", "abridged")
        t.topOfBook("silverfish")
        t.open()
        assertThat(t.legal.filter { it.type == "play_card" }.map { t.s.cards[it.card!!] }).containsExactly("abridged")
    }

    // ---- objectives ----

    private fun completes(
        objective: String,
        setUp: (Table) -> Unit,
    ) {
        val t = Table()
        t.level(0, 3)
        val card = t.objective(0, objective)
        assertThat(t.p(0).completed).describedAs(objective).isEmpty()
        setUp(t)
        assertThat(t.p(0).completed).describedAs(objective).containsExactly(card)
        assertThat(t.p(0).level).describedAs(objective).isGreaterThanOrEqualTo(4)
    }

    private fun counted(
        counter: String,
        times: Int,
    ): (Table) -> Unit = { t -> t.edit { run -> run.bump(0, counter, times) } }

    @Test
    fun `each objective is complete the moment its condition is met and gives a level`() {
        completes("objective_beat_two_same_genre", counted("beat_scifi", 2))
        completes("objective_beat_level_14_plus", counted("beat_level_14", 1))
        completes("objective_beat_own_enemy", counted("beat_enemy", 1))
        completes("objective_win_alone_vs_two", counted("won_alone_vs_two", 1))
        completes("objective_win_despite_sabotage", counted("won_despite_sabotage", 1))
        completes("objective_back_monster_twice", counted("backed_monster", 2))
        completes("objective_help_win_three", counted("helped_win", 3))
        completes("objective_run_away_three", counted("ran_away", 3))
        completes("objective_take_gear", counted("took_gear", 1))
        completes("objective_fill_four_slots") { it.gear(0, "ray_gun", "jetpack", "trench_coat", "box_of_chocolates") }
        completes("objective_wear_three_same_genre") { it.gear(0, "ray_gun", "jetpack", "pocket_calculator") }
        completes("objective_hold_two_roles") {
            it.role(0, "critic")
            it.role(0, "poet")
        }
    }

    @Test
    fun `the counters behind the objectives are kept by real fights`() {
        val t = Table()
        t.level(0, 3)
        t.gear(0, "ray_gun")
        t.role(0, "collector")
        val added = t.hand(1, "wedding_crasher").single()
        t.topOfBook("silverfish")
        t.open()
        t.untilFightTurnOf(1)
        t.playCard(1, added, option = "add")
        t.edit { run -> run.setP(0) { it.copy(level = 9) } }
        t.passAll()
        val counters = t.p(0).counters
        assertThat(counters["won_alone_vs_two"]).isEqualTo(1)
        assertThat(counters["won_despite_sabotage"]).isEqualTo(1)
        assertThat(counters["beat_enemy"]).isEqualTo(1)
        assertThat(counters["beat_fantasy"]).isEqualTo(1)
        assertThat(counters["beat_romance"]).isEqualTo(1)
    }

    @Test
    fun `a completed objective can give level 9 and never level 10`() {
        val t = Table()
        t.level(0, 8)
        t.objective(0, "objective_take_gear")
        t.objective(0, "objective_help_win_three")
        t.edit { run -> run.bump(0, "took_gear") }
        assertThat(t.p(0).level).isEqualTo(9)
        t.edit { run -> run.bump(0, "helped_win", 3) }
        assertThat(t.p(0).level).isEqualTo(9)
        assertThat(t.p(0).completed).hasSize(2)
        assertThat(t.s.result).isNull()
    }
}
