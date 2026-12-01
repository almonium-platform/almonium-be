package com.almonium.cardgame.engine

/** One effect record from the card data: an id plus its free-form parameters. */
data class Effect(
    val id: String,
    val p: Map<String, Any?> = emptyMap(),
) {
    fun int(
        key: String,
        default: Int = 0,
    ): Int = (p[key] as? Number)?.toInt() ?: default

    fun str(key: String): String? = p[key] as? String

    fun strings(key: String): List<String> = (p[key] as? List<*>)?.map { it.toString() } ?: emptyList()

    fun effects(key: String): List<Effect> = (p[key] as? List<*>)?.map { of(it) } ?: emptyList()

    /** A list of effect lists, as used by `options`. */
    fun options(): List<List<Effect>> = (p["options"] as? List<*>)?.map { row -> (row as List<*>).map { of(it) } } ?: emptyList()

    companion object {
        fun of(raw: Any?): Effect {
            if (raw is Effect) return raw
            val map = raw as Map<*, *>
            // A serialised Effect has the shape {id, p}; a card record has the parameters beside the id.
            val nested = map["p"]
            val params =
                if (nested is Map<*, *> && map.size == 2) {
                    nested.entries.associate { it.key.toString() to it.value }
                } else {
                    map.entries.filter { it.key != "id" }.associate { it.key.toString() to it.value }
                }
            return Effect(map["id"].toString(), params)
        }
    }
}

enum class CardType { MONSTER, CURSE, GEAR, BOOST, SPECIAL, ROLE, EVENT, OBJECTIVE }

enum class Pile { BOOK, TREASURE, OBJECTIVE }

/** Everything in one `cards.json` entry. Loaded once, shared, never changed. */
data class CardDef(
    val id: String,
    val name: String,
    val type: CardType,
    val deck: Pile,
    val set: String,
    val copies: Int,
    val level: Int? = null,
    val levelRule: String? = null,
    val genre: String? = null,
    val treasure: Int = 0,
    val levelsWon: Int = 0,
    val abilities: List<Effect> = emptyList(),
    val penalty: List<Effect> = emptyList(),
    val kind: String? = null,
    val effects: List<Effect> = emptyList(),
    val onOpen: String? = null,
    val onOpenEffect: Effect? = null,
    val bonus: Int = 0,
    val slot: String? = null,
    val slotsUsed: Int = 0,
    val onlyFor: String? = null,
    val gold: Int = 0,
    val attachesTo: String? = null,
    val subtype: String? = null,
    val timing: String? = null,
    val nullifiable: String? = null,
    val passive: List<Effect> = emptyList(),
    val paid: List<Effect> = emptyList(),
    val condition: String? = null,
    val reward: List<Effect> = emptyList(),
) {
    fun ability(id: String): Effect? = abilities.firstOrNull { it.id == id }

    fun has(id: String): Boolean = abilities.any { it.id == id }

    fun script(name: String): Boolean = (abilities + effects + passive + paid).any { it.id == "script" && it.str("name") == name }

    val isItem: Boolean get() = type == CardType.GEAR || type == CardType.BOOST
    val isJunk: Boolean get() = type == CardType.CURSE && kind == "junk"
}

/** Every tunable number from the rulebook's "All the numbers" table. */
data class GameConfig(
    val players: Int = 4,
    val modules: Set<String> = emptySet(),
    val startLevel: Int = 1,
    val winLevel: Int = 10,
    val startBookCards: Int = 3,
    val startTreasureCards: Int = 3,
    val objectivesDrawn: Int = 3,
    val objectivesKept: Int = 2,
    val handLimit: Int = 6,
    val gearSlots: Int = 4,
    val trinketLimit: Int = 2,
    val setBonus: Int = 2,
    val capFighter: Int = 3,
    val capOthers: Int = 2,
    val runAwayTarget: Int = 5,
    val maxLevelsPerFight: Int = 2,
    val sabotageTreasure: Int = 1,
    val sellGold: Int = 1000,
    val maxLevelFromCards: Int = 8,
    val maxLevelFromObjective: Int = 9,
    val checkpoint: Int = 5,
    val ignoresWeakMonsterLevel: Int = 14,
    val ignoresWeakPlayerLevel: Int = 5,
    val sequelLevel: Int = 3,
    val sequelTreasure: Int = 1,
    /**
     * How often a "Next in line" monster (Time Paradox) may go back on top of the book deck. The rulebook
     * sets no limit, and without one a table that cannot beat it meets it every turn for ever.
     */
    val nextInLineReturns: Int = 3,
    /** How many times the fighter may ask the same seat for help in one fight. */
    val asksPerSeat: Int = 1,
    /** Table-management actions (equip, sell and so on) allowed in one phase, so a phase always ends. */
    val managementActionsPerPhase: Int = 24,
    /** Trades that may be proposed in one turn by the whole table, so offers cannot hold a turn up. */
    val tradeOffersPerTurn: Int = 6,
    /** A game that needs more decisions than this is stopped as a draw: it is a bug, not a result. */
    val maxDecisions: Int = 20_000,
)

data class GearInPlay(
    val card: Int,
    val boost: Int? = null,
    val permit: Int? = null,
) {
    val all: List<Int> get() = listOfNotNull(card, boost, permit)
}

/** A lingering marker on a player: a curse still in force or a monster's lasting penalty. */
data class Status(
    val name: String,
    val amount: Int = 0,
    val until: String = "",
    val card: Int? = null,
    val sinceTurn: Int = 0,
    /** How many fights had begun when it was laid: "your next fight" is the first one after that. */
    val sinceFight: Int = 0,
)

data class PlayerState(
    val seat: Int,
    val level: Int = 1,
    val hand: List<Int> = emptyList(),
    /** Gear, trinkets and the Book Cart, oldest first, so the newest piece is the last. */
    val gear: List<GearInPlay> = emptyList(),
    val roles: List<Int> = emptyList(),
    /** Double Life and lingering curses lying in front of the player. */
    val attached: List<Int> = emptyList(),
    val statuses: List<Status> = emptyList(),
    val objectives: List<Int> = emptyList(),
    val completed: List<Int> = emptyList(),
    val counters: Map<String, Int> = emptyMap(),
    /** The piece of gear a Bookseller has freed from its role restriction. */
    val exemptGear: Int? = null,
) {
    fun counter(name: String): Int = counters[name] ?: 0

    fun status(name: String): Status? = statuses.firstOrNull { it.name == name }
}

enum class Side { FIGHTER, MONSTERS }

data class MonsterInFight(
    /** Unique within the fight, so a target stays valid when another monster leaves. */
    val key: Int,
    val card: Int,
    val def: String,
    /** Null until a level rule has set it (Rough Draft rolls at the end). */
    val level: Int?,
    val treasure: Int,
    val levelsWon: Int,
    /** A copy of the card's ability records, so one fight can edit them and leave the card alone. */
    val abilities: List<Effect>,
    val enhancers: List<Int> = emptyList(),
    val isCopy: Boolean = false,
    val addedBy: Int? = null,
    val openedThisTurn: Boolean = false,
) {
    fun has(id: String): Boolean = abilities.any { it.id == id }

    fun ability(id: String): Effect? = abilities.firstOrNull { it.id == id }
}

data class Modifier(
    val source: Int,
    val side: Side,
    val amount: Int,
    val by: Int,
)

data class Helper(
    val seat: Int,
    val treasure: Int = 0,
    val noReward: Boolean = false,
)

data class FightState(
    val fighter: Int,
    val helpers: List<Helper> = emptyList(),
    val monsters: List<MonsterInFight> = emptyList(),
    val modifiers: List<Modifier> = emptyList(),
    val cardsPlayed: Map<Int, Int> = emptyMap(),
    /** Who played which card into this fight. */
    val playedBy: Map<Int, Int> = emptyMap(),
    val monsterSideSeats: List<Int> = emptyList(),
    val doubleDown: Boolean = false,
    val passesInARow: Int = 0,
    val toAct: Int = 0,
    /** True while a win here may give level 10. */
    val winEligible: Boolean = false,
    /** A leader hunter fought by the leader gives treasure and no level. */
    val noLevel: Boolean = false,
    /** True when this fight is the turn player's phase 2 fight, so phase 3 is skipped. */
    val turnFight: Boolean = false,
    val stuntDouble: Boolean = false,
    val oneShotsPlayed: Int = 0,
    val asked: Map<Int, Int> = emptyMap(),
    val abilityUses: Map<String, Int> = emptyMap(),
    /** Seats that escape every monster with no roll. */
    val escapeAll: List<Int> = emptyList(),
    val deadEnd: Boolean = false,
    val doubleDownPaid: Boolean = false,
    /** Set when the fight ends before the totals are compared: tamed, passed, toll, empty. */
    val over: String? = null,
    /** start, actions or decided. Only cards played during the actions step count toward the cap. */
    val step: String = "start",
    val nextKey: Int = 1,
)

data class ActiveEvent(
    val card: Int,
    val openedBy: Int,
    val rule: String,
)

/** One action from a player, a bot or a test. Only the fields its type needs are filled. */
data class Action(
    val type: String,
    val card: Int? = null,
    val cards: List<Int>? = null,
    val replaces: Int? = null,
    val boost: Int? = null,
    val gear: Int? = null,
    val doubled: Int? = null,
    val forCard: Int? = null,
    val to: Int? = null,
    val give: List<Int>? = null,
    val take: List<Int>? = null,
    val monster: Int? = null,
    val declare: Boolean? = null,
    val seat: Int? = null,
    val deal: Deal? = null,
    val accept: Boolean? = null,
    val targets: Targets? = null,
    val option: String? = null,
    val role: String? = null,
    val ability: String? = null,
    val cost: List<Int>? = null,
) {
    companion object {
        val PASS = Action("pass")
    }
}

data class Targets(
    val seat: Int? = null,
    val side: String? = null,
    val monster: Int? = null,
    val card: Int? = null,
)

data class Deal(
    val treasure: Int = 0,
)

enum class DecisionKind {
    SETUP,
    PREPARE,
    OPEN_BOOK,
    PASS_OR_FIGHT,
    PAY_TOLL,
    PHASE_THREE,
    END_TURN,
    DOUBLE_DOWN,
    FIGHT_ACTION,
    ANSWER_HELP,
    ANSWER_TRADE,
    RESPOND,
    RUN_ORDER,
    RUN_AWAY,
    CHOOSE_CARDS,
    CHOOSE_PLAYER,
    CHOOSE_OPTION,
    CHARITY,
    SHARE_WIN,
    ;

    /** Turn-level decisions are the ones another seat may interrupt with a curse. */
    val turnLevel: Boolean get() = this == PREPARE || this == PHASE_THREE || this == END_TURN
}

data class Decision(
    val id: Int,
    val seat: Int,
    val kind: DecisionKind,
    val legalActions: List<Action>,
    val context: Map<String, Any?> = emptyMap(),
)

/**
 * Something that happened. `data` is what every seat may see. `secret` is added only for the
 * seats in `visibleTo`, so a card drawn into a hand shows its identity to its owner alone.
 */
data class GameEvent(
    val type: String,
    val data: Map<String, Any?> = emptyMap(),
    val visibleTo: List<Int> = emptyList(),
    val secret: Map<String, Any?> = emptyMap(),
) {
    fun forSeat(seat: Int?): Map<String, Any?> {
        val base = linkedMapOf<String, Any?>("type" to type)
        base.putAll(data)
        if (seat != null && seat in visibleTo) base.putAll(secret)
        return base
    }
}

data class GameResult(
    val winners: List<Int>,
    /** level_10, clock, duel, shared, gold or stopped. */
    val reason: String,
)

/** A step the engine still has to run. The stack of these is the engine's whole memory of "what next". */
data class Task(
    val kind: TaskKind,
    val seat: Int = -1,
    val step: Int = 0,
    val card: Int = -1,
    val n: Int = 0,
    val m: Int = -1,
    val ids: List<Int> = emptyList(),
    val effects: List<Effect> = emptyList(),
    val tag: String = "",
    val from: Int = -1,
    val flags: Int = 0,
)

enum class TaskKind {
    SETUP,
    TURN,
    OPENED,
    FIGHT,
    RUN,
    RUN_ONE,
    ROLL,
    OFFER,
    PLAY,
    EFFECTS,
    PICK,
    CHOOSE_ONE,
    HELP,
    TRADE,
    LIGHT_FINGERS,
    PAYBACK,
    CHAIN_LETTER,
    END_GAME,
}

data class TurnFlags(
    val fought: Boolean = false,
    val soldDouble: Boolean = false,
    val saucerUsed: Boolean = false,
    val managementActions: Int = 0,
    val tradeOffers: Int = 0,
)

enum class Phase { SETUP, PREPARE, OPEN_BOOK, PHASE_THREE, END_TURN, OVER }

/** The whole game as one immutable value. Hands and deck order are all here; hiding them is the view's job. */
data class GameState(
    val config: GameConfig,
    val rng: Long,
    /** Card definition id by instance id. One instance per physical card. */
    val cards: List<String>,
    val turn: Int = 0,
    val activeSeat: Int = 0,
    val firstSeat: Int = 0,
    val phase: Phase = Phase.SETUP,
    val players: List<PlayerState>,
    /** The top of each deck is its first card; the top of each discard pile is its last. */
    val bookDeck: List<Int> = emptyList(),
    val bookDiscard: List<Int> = emptyList(),
    val treasureDeck: List<Int> = emptyList(),
    val treasureDiscard: List<Int> = emptyList(),
    val objectiveDeck: List<Int> = emptyList(),
    /** Cards that are being played and have not landed yet. */
    val limbo: List<Int> = emptyList(),
    val activeEvents: List<ActiveEvent> = emptyList(),
    val fight: FightState? = null,
    val pending: Decision? = null,
    val tasks: List<Task> = emptyList(),
    val result: GameResult? = null,
    val decisionSeq: Int = 0,
    val decisionCount: Int = 0,
    val lastRoll: Int = 0,
    val finalRound: Boolean = false,
    /** How many times each Sequel monster has come back. */
    val sequelReturns: Map<Int, Int> = emptyMap(),
    val nextInLineReturns: Map<Int, Int> = emptyMap(),
    val turnFlags: TurnFlags = TurnFlags(),
    /** How many fights have begun in this game. */
    val fights: Int = 0,
) {
    fun def(
        catalog: CardCatalog,
        card: Int,
    ): CardDef = catalog[cards[card]]
}

class IllegalActionException(
    val reason: String,
) : RuntimeException(reason)

data class Applied(
    val state: GameState,
    val events: List<GameEvent>,
)
