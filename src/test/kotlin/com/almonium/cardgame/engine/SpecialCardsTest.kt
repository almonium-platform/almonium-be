package com.almonium.cardgame.engine

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

/** Build step 3 of the technical handoff: the special cards of the core set, one test per card or script. */
internal class SpecialCardsTest {
    /** Seat 0 opens a monster with a card in hand, so the fight stops for its action. */
    private fun fight(
        monster: String,
        level: Int = 1,
        vararg hand: String,
    ): Pair<Table, List<Int>> {
        val t = Table()
        t.level(0, level)
        val cards = t.hand(0, *hand)
        t.topOfBook(monster)
        t.open()
        return t to cards
    }

    @Test
    fun `Nullifier cancels a card as it is played and the cancelled card still counts toward the cap`() {
        val (t, cards) = fight("unpronounceable_name", 1, "dramatic_pause")
        val answer = t.hand(2, "nullifier").single()
        t.playCard(0, cards[0], Targets(side = "fighter"))
        assertThat(t.kind).isEqualTo(DecisionKind.RESPOND)
        assertThat(t.decision.seat).isEqualTo(2)
        t.playCard(2, answer, Targets(card = cards[0]))
        assertThat(t.fighters()).isEqualTo(1)
        assertThat(t.happened("card_cancelled").single().data["def"]).isEqualTo("dramatic_pause")
        assertThat(t.s.fight!!.cardsPlayed).isEqualTo(mapOf(0 to 1))
        assertThat(t.s.treasureDiscard).contains(cards[0], answer)
    }

    @Test
    fun `Nullifier cancels a curse as it is played and any other player may be the one to do it`() {
        val t = Table()
        t.level(0, 3)
        val curse = t.hand(1, "spoiler").single()
        val answer = t.hand(3, "nullifier").single()
        t.playCard(1, curse, Targets(seat = 0))
        assertThat(t.kind).isEqualTo(DecisionKind.RESPOND)
        assertThat(t.decision.seat).isEqualTo(3)
        t.playCard(3, answer, Targets(card = curse))
        assertThat(t.p(0).level).isEqualTo(3)
        assertThat(t.s.bookDiscard).contains(curse)
        assertThat(t.kind).isEqualTo(DecisionKind.PREPARE)
    }

    @Test
    fun `a seat that lets a card happen leaves its effect to apply`() {
        val (t, cards) = fight("unpronounceable_name", 1, "dramatic_pause")
        t.hand(2, "nullifier")
        t.playCard(0, cards[0], Targets(side = "fighter"))
        t.pass()
        assertThat(t.fighters()).isEqualTo(3)
    }

    @Test
    fun `Reflect sends a curse aimed at one player back to its caster`() {
        val t = Table()
        t.level(0, 3)
        t.level(1, 3)
        val reflect = t.hand(0, "reflect").single()
        val curse = t.hand(1, "spoiler").single()
        t.playCard(1, curse, Targets(seat = 0))
        assertThat(t.kind).isEqualTo(DecisionKind.RESPOND)
        t.playCard(0, reflect, Targets(card = curse))
        assertThat(t.p(0).level).isEqualTo(3)
        assertThat(t.p(1).level).isEqualTo(2)
    }

    @Test
    fun `Reflect does not work on a curse opened from a book`() {
        val t = Table()
        t.level(0, 3)
        t.hand(0, "reflect")
        t.topOfBook("spoiler")
        t.open()
        assertThat(t.p(0).level).isEqualTo(2)
        assertThat(t.kind).isEqualTo(DecisionKind.PHASE_THREE)
    }

    @Test
    fun `a Reflect can itself be cancelled and the curse then lands`() {
        val t = Table()
        t.level(0, 3)
        val reflect = t.hand(0, "reflect").single()
        val curse = t.hand(1, "spoiler").single()
        val nullifier = t.hand(1, "nullifier").single()
        t.playCard(1, curse, Targets(seat = 0))
        t.playCard(0, reflect, Targets(card = curse))
        assertThat(t.decision.seat).isEqualTo(1)
        t.playCard(1, nullifier, Targets(card = reflect))
        assertThat(t.p(0).level).isEqualTo(2)
    }

    @Test
    fun `Poetic Licence sets a die after it is rolled`() {
        val (t, _) = fight("silverfish", 1, "cameo")
        val licence = t.hand(2, "poetic_licence").single()
        t.nextRoll(1)
        t.passAll()
        assertThat(t.kind).isEqualTo(DecisionKind.RESPOND)
        t.playCard(2, licence, option = "6")
        assertThat(t.happened("escaped")).hasSize(1)
        assertThat(t.happened("die_set").single().data["roll"]).isEqualTo(6)
    }

    @Test
    fun `the one-shots add their printed bonus to either side`() {
        val (t, cards) = fight("unpronounceable_name", 1, "plot_armour", "surprise_ending")
        t.playCard(0, cards[0], Targets(side = "fighter"))
        t.untilFightTurnOf(0)
        t.playCard(0, cards[1], Targets(side = "monsters"))
        assertThat(t.fighters()).isEqualTo(4)
        assertThat(t.monsters()).isEqualTo(17)
    }

    @Test
    fun `Fan Fiction gives four when the monster's genre matches a piece of the player's gear`() {
        val t = Table()
        t.gear(0, "ray_gun")
        val cards = t.hand(0, "fan_fiction", "fan_fiction")
        t.topOfBook("technobabble")
        t.open()
        t.playCard(0, cards[0], Targets(side = "fighter"))
        assertThat(t.fighters()).isEqualTo(1 + 2 + 4)
        val u = Table()
        val other = u.hand(0, "fan_fiction").single()
        u.topOfBook("technobabble")
        u.open()
        u.playCard(0, other, Targets(side = "fighter"))
        assertThat(u.fighters()).isEqualTo(1 + 2)
    }

    @Test
    fun `Solo Reading gives four to a fighter who has no helper`() {
        val (t, cards) = fight("unpronounceable_name", 1, "solo_reading")
        assertThat(t.legal.filter { it.card == cards[0] }.map { it.targets?.side }).containsExactly("fighter")
        t.playCard(0, cards[0], Targets(side = "fighter"))
        assertThat(t.fighters()).isEqualTo(5)
    }

    @Test
    fun `Second Draft doubles one other one-shot the same player played in this fight`() {
        val (t, cards) = fight("unpronounceable_name", 1, "plot_armour", "second_draft")
        t.playCard(0, cards[0], Targets(side = "fighter"))
        t.untilFightTurnOf(0)
        t.playCard(0, cards[1], Targets(card = cards[0]))
        assertThat(t.fighters()).isEqualTo(7)
    }

    @Test
    fun `Running Gag gives one for each one-shot already played in this fight`() {
        val (t, cards) = fight("unpronounceable_name", 1, "dramatic_pause", "dramatic_pause", "running_gag")
        t.playCard(0, cards[0], Targets(side = "fighter"))
        t.untilFightTurnOf(0)
        t.playCard(0, cards[1], Targets(side = "fighter"))
        t.untilFightTurnOf(0)
        t.playCard(0, cards[2], Targets(side = "fighter"))
        assertThat(t.fighters()).isEqualTo(1 + 2 + 2 + 2)
    }

    @Test
    fun `an enhancer changes the monster's level and its treasure`() {
        val (t, cards) = fight("silverfish", 5, "annotated_edition", "unabridged")
        t.playCard(0, cards[0], Targets(monster = 0))
        assertThat(t.monsters()).isEqualTo(7)
        t.untilFightTurnOf(0)
        t.playCard(0, cards[1], Targets(monster = 0))
        assertThat(t.monsters()).isEqualTo(17)
        assertThat(t.view(0)["fight"].toString()).contains("treasure=4")
    }

    @Test
    fun `Abridged takes five from the monster and one treasure but never leaves fewer than one`() {
        val (t, cards) = fight("silverfish", 1, "abridged")
        t.playCard(0, cards[0], Targets(monster = 0))
        assertThat(t.monsters()).isEqualTo(-3)
        t.passAll()
        assertThat(t.happened("fight_won")).hasSize(1)
        assertThat(t.p(0).hand).hasSize(1)
    }

    @Test
    fun `a Cameo adds a monster from hand and the two count as one card`() {
        val (t, cards) = fight("paper_cut", 1, "cameo", "nemesis")
        t.playCard(0, cards[0], Targets(card = cards[1]))
        assertThat(
            t.s.fight!!
                .monsters
                .map { it.def },
        ).containsExactly("paper_cut", "nemesis")
        assertThat(t.s.fight!!.cardsPlayed).isEqualTo(mapOf(0 to 1))
        assertThat(t.monsters()).isEqualTo(15)
    }

    @Test
    fun `a Stowaway or a monster of a genre already in the fight joins with no Cameo`() {
        val (t, cards) = fight("paper_cut", 1, "silverfish", "the_butler", "insta_love")
        val adds = t.legal.filter { it.type == "play_card" && it.option == "add" }.map { it.card }
        assertThat(adds).containsExactlyInAnyOrder(cards[0], cards[1])
    }

    @Test
    fun `all monsters must be beaten together and each brings its own treasure`() {
        val t = Table()
        t.level(0, 5)
        t.gear(0, "ray_gun")
        val added = t.hand(0, "silverfish").single()
        t.topOfBook("paper_cut")
        t.open()
        t.playCard(0, added, option = "add")
        t.passAll()
        assertThat(t.happened("fight_won").single().data["monsters"]).isEqualTo(3)
        assertThat(t.p(0).level).isEqualTo(7)
        assertThat(t.p(0).hand).hasSize(2)
    }

    @Test
    fun `Double Booking adds a copy with the same level and treasure`() {
        val t = Table()
        t.level(0, 7)
        t.gear(0, "ray_gun")
        val cards = t.hand(0, "double_booking")
        t.topOfBook("endless_prologue")
        t.open()
        t.playCard(0, cards[0], Targets(monster = 0))
        assertThat(
            t.s.fight!!
                .monsters
                .map { it.def to it.isCopy },
        ).containsExactly("endless_prologue" to false, "endless_prologue" to true)
        assertThat(t.monsters()).isEqualTo(8)
        t.passAll()
        assertThat(t.p(0).hand).hasSize(4)
        assertThat(t.s.bookDiscard.count { t.s.cards[it] == "endless_prologue" }).isEqualTo(1)
    }

    @Test
    fun `a defending monster removes one of equal or lower level and both are discarded`() {
        val (t, cards) = fight("paper_cut", 1, "cameo", "silverfish", "insta_love")
        t.playCard(0, cards[0], Targets(card = cards[1]))
        t.untilFightTurnOf(0)
        val key =
            t.s.fight!!
                .monsters
                .first { it.def == "silverfish" }
                .key
        t.playCard(0, cards[2], option = "defend", targets = Targets(monster = key))
        assertThat(
            t.s.fight!!
                .monsters
                .map { it.def },
        ).containsExactly("paper_cut")
        assertThat(t.s.bookDiscard).contains(cards[1], cards[2])
    }

    @Test
    fun `a defending monster cannot remove a monster of a higher level`() {
        val (t, cards) = fight("endless_prologue", 1, "silverfish")
        assertThat(t.legal.filter { it.card == cards[0] && it.option == "defend" }).isEmpty()
    }

    @Test
    fun `removing the last monster ends the fight with no level no treasure and no penalty`() {
        val (t, cards) = fight("paper_cut", 1, "insta_love")
        t.playCard(0, cards[0], option = "defend", targets = Targets(monster = 0))
        assertThat(t.s.fight).isNull()
        assertThat(t.p(0).level).isEqualTo(1)
        assertThat(t.p(0).hand).isEmpty()
        assertThat(t.happened("fight_won") + t.happened("fight_lost") + t.happened("die_rolled")).isEmpty()
        assertThat(t.kind).isEqualTo(DecisionKind.END_TURN)
    }

    @Test
    fun `Tame takes the monster the player would fight into their hand for no level and no treasure`() {
        val t = Table()
        val tame = t.hand(0, "tame").single()
        val monster = t.topOfBook("nemesis").single()
        t.act(Action("open_book"))
        assertThat(t.kind).isEqualTo(DecisionKind.PASS_OR_FIGHT)
        t.playCard(0, tame)
        assertThat(t.p(0).hand).containsExactly(monster)
        assertThat(t.p(0).level).isEqualTo(1)
        assertThat(t.kind).isEqualTo(DecisionKind.PHASE_THREE)
    }

    @Test
    fun `Tame and the Saucer of Milk do not work on an Untameable monster`() {
        val t = Table()
        t.hand(0, "tame")
        t.gear(0, "saucer_of_milk")
        t.topOfBook("dark_lord")
        t.act(Action("open_book"))
        assertThat(t.kind).isEqualTo(DecisionKind.DOUBLE_DOWN)
    }

    @Test
    fun `an Untameable monster cannot be played to defend`() {
        val (t, cards) = fight("paper_cut", 1, "dark_lord")
        assertThat(t.legal.filter { it.card == cards[0] && it.option == "defend" }).isEmpty()
    }

    @Test
    fun `the Saucer of Milk takes the monster into the hand on a five or a six once per turn`() {
        val t = Table()
        t.gear(0, "saucer_of_milk")
        val monster = t.topOfBook("nemesis").single()
        t.act(Action("open_book"))
        t.nextRoll(5)
        t.act(Action("use_ability", ability = "saucer"))
        assertThat(t.p(0).hand).containsExactly(monster)

        val u = Table()
        u.gear(0, "saucer_of_milk")
        u.topOfBook("nemesis")
        u.act(Action("open_book"))
        u.nextRoll(4)
        u.act(Action("use_ability", ability = "saucer"))
        assertThat(u.kind).isEqualTo(DecisionKind.DOUBLE_DOWN)
    }

    @Test
    fun `Understudy hands the fight to another player with its reward or its penalty`() {
        val (t, cards) = fight("unpronounceable_name", 1, "understudy")
        t.level(2, 6)
        t.playCard(0, cards[0], Targets(seat = 2))
        assertThat(t.happened("fighter_changed").single().data["seat"]).isEqualTo(2)
        t.nextRoll(1)
        t.passAll()
        assertThat(t.p(2).level).isEqualTo(4)
        assertThat(t.p(0).level).isEqualTo(1)
    }

    @Test
    fun `Understudy is refused in a fight for the winning level`() {
        val (t, cards) = fight("unpronounceable_name", 8, "understudy")
        assertThat(t.legal.filter { it.card == cards[0] }).isEmpty()
    }

    @Test
    fun `Stunt Double counts the fighter's level and gear twice and leaves one-shots alone`() {
        val t = Table()
        t.level(0, 3)
        t.gear(0, "ray_gun")
        val cards = t.hand(0, "stunt_double", "dramatic_pause")
        t.topOfBook("unpronounceable_name")
        t.open()
        t.playCard(0, cards[0])
        t.untilFightTurnOf(0)
        t.playCard(0, cards[1], Targets(side = "fighter"))
        assertThat(t.fighters()).isEqualTo(2 * (3 + 2) + 2)
    }

    @Test
    fun `Emergency Exit escapes every monster in the fight with no roll`() {
        val (t, cards) = fight("unpronounceable_name", 5, "emergency_exit")
        t.passAll()
        assertThat(t.kind).isEqualTo(DecisionKind.RUN_AWAY)
        t.playCard(0, cards[0])
        assertThat(t.happened("die_rolled")).isEmpty()
        assertThat(t.happened("escaped")).hasSize(1)
        assertThat(t.p(0).level).isEqualTo(5)
    }

    @Test
    fun `Dead End makes one player's escape roll fail`() {
        val (t, _) = fight("unpronounceable_name", 5, "cameo")
        val deadEnd = t.hand(3, "dead_end").single()
        t.passAll()
        assertThat(t.kind).isEqualTo(DecisionKind.RESPOND)
        assertThat(t.decision.seat).isEqualTo(3)
        t.playCard(3, deadEnd, Targets(seat = 0))
        assertThat(t.happened("die_rolled")).isEmpty()
        assertThat(t.happened("caught")).hasSize(1)
        assertThat(t.p(0).level).isEqualTo(3)
    }

    @Test
    fun `the Fire Exit Key escapes every monster for the price of one level`() {
        val t = Table()
        t.level(0, 5)
        t.gear(0, "fire_exit_key")
        t.topOfBook("unpronounceable_name")
        t.open()
        t.passAll()
        assertThat(t.kind).isEqualTo(DecisionKind.RUN_AWAY)
        t.act(Action("use_ability", ability = "fire_exit"))
        assertThat(t.p(0).level).isEqualTo(4)
        assertThat(t.happened("escaped")).hasSize(1)
        assertThat(t.happened("die_rolled")).isEmpty()
    }

    @Test
    fun `Lost the Plot makes a helper leave the fight and take back the cards they played`() {
        val (t, cards) = fight("unpronounceable_name", 1, "lost_the_plot", "cameo")
        val helped = t.hand(1, "plot_armour").single()
        t.act(Action("ask_help", seat = 1, deal = Deal(0)))
        t.act(1, Action("answer_help", accept = true))
        t.untilFightTurnOf(1)
        t.playCard(1, helped, Targets(side = "fighter"))
        assertThat(t.fighters()).isEqualTo(5)
        t.untilFightTurnOf(0)
        t.playCard(0, cards[0], Targets(seat = 1))
        assertThat(t.s.fight!!.helpers).isEmpty()
        assertThat(t.fighters()).isEqualTo(1)
        assertThat(t.p(1).hand).containsExactly(helped)
    }

    @Test
    fun `Payback takes one random hand card from each player who played on the monster's side`() {
        val t = Table()
        t.level(0, 5)
        val payback = t.hand(0, "payback").single()
        val theirs = t.hand(1, "dramatic_pause", "cameo")
        t.topOfBook("silverfish")
        t.open()
        t.untilFightTurnOf(1)
        t.playCard(1, theirs[0], Targets(side = "monsters"))
        t.passAll()
        assertThat(t.kind).isEqualTo(DecisionKind.CHOOSE_OPTION)
        t.playCard(0, payback, option = "cards")
        assertThat(t.p(0).hand).contains(theirs[1])
        assertThat(t.p(1).hand).isEmpty()
    }

    @Test
    fun `Payback may take one piece of gear from one saboteur instead`() {
        val t = Table()
        t.level(0, 5)
        val payback = t.hand(0, "payback").single()
        val theirs = t.hand(1, "dramatic_pause").single()
        val gear = t.gear(1, "jetpack").single()
        t.topOfBook("silverfish")
        t.open()
        t.untilFightTurnOf(1)
        t.playCard(1, theirs, Targets(side = "monsters"))
        t.passAll()
        t.playCard(0, payback, option = "gear", targets = Targets(seat = 1, card = gear))
        assertThat(t.p(0).gear.map { it.card }).containsExactly(gear)
    }

    @Test
    fun `Turn the Page discards the opened book and opens the next one which must be accepted`() {
        val t = Table()
        val page = t.hand(0, "turn_the_page", "turn_the_page")
        val books = t.topOfBook("nemesis", "critic")
        t.act(Action("open_book"))
        assertThat(t.kind).isEqualTo(DecisionKind.OPEN_BOOK)
        t.playCard(0, page[0])
        assertThat(t.s.bookDiscard).contains(books[0])
        assertThat(t.p(0).hand).contains(books[1], page[1])
        assertThat(t.kind).isEqualTo(DecisionKind.PHASE_THREE)
    }

    @Test
    fun `Page-Turner gives a level up to level 8`() {
        val t = Table()
        t.level(0, 7)
        val cards = t.hand(0, "page_turner", "page_turner")
        t.playCard(0, cards[0])
        assertThat(t.p(0).level).isEqualTo(8)
        assertThat(t.legal.filter { it.card == cards[1] }).isEmpty()
    }

    @Test
    fun `Mixed Reviews gives a level or makes another player lose one`() {
        val t = Table()
        t.level(2, 4)
        val cards = t.hand(0, "mixed_reviews", "mixed_reviews")
        t.playCard(0, cards[0], option = "0")
        assertThat(t.p(0).level).isEqualTo(2)
        t.playCard(0, cards[1], option = "1", targets = Targets(seat = 2))
        assertThat(t.p(2).level).isEqualTo(3)
    }

    @Test
    fun `Uncatalogued Shelf draws three more treasures on the player's own turn`() {
        val t = Table()
        val shelf = t.hand(0, "uncatalogued_shelf").single()
        t.playCard(0, shelf)
        assertThat(t.p(0).hand).hasSize(3)
        val u = Table()
        u.hand(1, "uncatalogued_shelf")
        assertThat(u.engine.interrupts(u.s, 1)).isEmpty()
    }

    @Test
    fun `Special Permission lets one piece of gear ignore its role restriction and is lost with it`() {
        val t = Table()
        val role = t.role(0, "librarian")
        val staff = t.gear(0, "staff_of_shushing").single()
        t.edit { run -> run.loseRole(0, role) }
        val permit = t.hand(0, "special_permission").single()
        t.playCard(0, permit, Targets(card = staff))
        t.edit { run -> assertThat(run.gearBonus(0)).isEqualTo(4) }
        t.edit { run -> run.loseGear(0, staff) }
        assertThat(t.s.treasureDiscard).contains(staff, permit)
    }

    @Test
    fun `a boost adds its bonus to one piece of gear and is lost with it`() {
        val t = Table()
        val gear = t.gear(0, "ray_gun").single()
        val boosts = t.hand(0, "annotation", "gilded_edges")
        t.act(Action("attach_boost", boost = boosts[0], gear = gear))
        t.edit { run -> assertThat(run.gearBonus(0)).isEqualTo(4) }
        assertThat(t.legal.filter { it.type == "attach_boost" }).isEmpty()
        t.edit { run -> run.loseGear(0, gear) }
        assertThat(t.s.treasureDiscard).contains(gear, boosts[0])
    }

    @Test
    fun `Gilded Edges adds 300 gold to its item and Pocket Edition makes a large item take one slot`() {
        val t = Table()
        val couch = t.gear(0, "fainting_couch").single()
        val boosts = t.hand(0, "gilded_edges")
        t.act(Action("attach_boost", boost = boosts[0], gear = couch))
        t.edit { run -> assertThat(run.goldOf(0, couch)).isEqualTo(900) }

        val u = Table()
        val throne = u.gear(0, "throne_of_overdue_books").single()
        val pocket = u.hand(0, "pocket_edition").single()
        u.edit { run -> assertThat(run.slotsUsed(run.p(0).gear)).isEqualTo(2) }
        u.act(Action("attach_boost", boost = pocket, gear = throne))
        u.edit { run -> assertThat(run.slotsUsed(run.p(0).gear)).isEqualTo(1) }
    }

    @Test
    fun `a Book Cart gives a fifth gear slot and whoever loses it gives up one piece of gear`() {
        val t = Table()
        val cart = t.gear(0, "book_cart").single()
        t.gear(0, "ray_gun", "jetpack", "trench_coat", "box_of_chocolates")
        val fifth = t.hand(0, "scented_candle").single()
        t.act(Action("equip", card = fifth))
        assertThat(t.p(0).gear).hasSize(6)
        t.edit { run -> run.loseGear(0, cart) }
        assertThat(t.kind).isEqualTo(DecisionKind.CHOOSE_CARDS)
        t.act(t.legal.first())
        assertThat(t.p(0).gear).hasSize(4)
    }

    @Test
    fun `trinkets use no gear slot and are limited to two`() {
        val t = Table()
        t.gear(0, "ray_gun", "jetpack", "trench_coat", "box_of_chocolates", "dust_jacket", "collectors_stamp")
        val third = t.hand(0, "fire_exit_key").single()
        assertThat(t.legal.filter { it.type == "equip" && it.card == third }).isNotEmpty().allMatch { it.replaces != null }
    }

    @Test
    fun `Collector's Stamp and the Frequent Reader Card draw an extra treasure on the wins they name`() {
        val t = Table()
        t.level(0, 5)
        t.gear(0, "collectors_stamp", "frequent_reader_card")
        t.topOfBook("silverfish")
        t.open()
        t.passAll()
        assertThat(t.p(0).hand).hasSize(3)
    }

    @Test
    fun `Light Fingers takes one of the winner's treasures on a five or six and costs a piece of gear on a one`() {
        val t = Table()
        t.level(0, 5)
        t.gear(2, "light_fingers")
        t.topOfBook("silverfish")
        t.open()
        t.passAll()
        assertThat(t.kind).isEqualTo(DecisionKind.CHOOSE_OPTION)
        assertThat(t.decision.seat).isEqualTo(2)
        t.nextRoll(6)
        t.act(Action("choose", option = "steal"))
        assertThat(t.p(2).hand).hasSize(1)
        assertThat(t.p(0).hand).isEmpty()

        val u = Table()
        u.level(0, 5)
        val fingers = u.gear(2, "light_fingers").single()
        u.topOfBook("silverfish")
        u.open()
        u.passAll()
        u.nextRoll(1)
        u.act(Action("choose", option = "steal"))
        assertThat(u.p(0).gear.map { it.card }).containsExactly(fingers)
        assertThat(u.p(2).gear).isEmpty()
    }
}
