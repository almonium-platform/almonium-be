package com.almonium.cardgame.engine

import com.fasterxml.jackson.databind.ObjectMapper
import com.networknt.schema.JsonSchemaFactory
import com.networknt.schema.SpecVersion
import java.security.MessageDigest

/** The card data, loaded once and checked against its schema. */
class CardCatalog(
    val version: String,
    /** A hash of the card file, stored with each game so an old log replays against its own cards. */
    val hash: String,
    defs: List<CardDef>,
    val roles: List<String>,
    val genres: List<String>,
) {
    private val byId: Map<String, CardDef> = defs.associateBy { it.id }
    val all: List<CardDef> = defs

    operator fun get(id: String): CardDef = byId[id] ?: throw IllegalArgumentException("Unknown card $id")

    /** The cards a game uses: the core set plus every module switched on. */
    fun inPlay(modules: Set<String>): List<CardDef> = all.filter { it.set == CORE || it.set in modules }

    companion object {
        const val CORE = "core"
        private const val CARDS = "/cardgame/cards.json"
        private const val SCHEMA = "/cardgame/cards.schema.json"

        fun fromClasspath(): CardCatalog {
            val cards = resource(CARDS)
            return load(cards, resource(SCHEMA))
        }

        private fun resource(path: String): String =
            CardCatalog::class.java.getResourceAsStream(path)?.use { it.readBytes().toString(Charsets.UTF_8) }
                ?: throw IllegalStateException("Missing $path")

        fun load(
            cardsJson: String,
            schemaJson: String?,
        ): CardCatalog {
            val mapper = ObjectMapper()
            val tree = mapper.readTree(cardsJson)
            if (schemaJson != null) {
                val schema = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V202012).getSchema(schemaJson)
                val problems = schema.validate(tree)
                require(problems.isEmpty()) {
                    "cards.json does not match its schema: " + problems.take(5).joinToString("; ") { it.message }
                }
            }
            @Suppress("UNCHECKED_CAST")
            val root = mapper.convertValue(tree, Map::class.java) as Map<String, Any?>
            val defs = (root["cards"] as List<*>).map { parse(it as Map<*, *>) }
            val duplicates = defs.groupBy { it.id }.filter { it.value.size > 1 }.keys
            require(duplicates.isEmpty()) { "Duplicate card ids: $duplicates" }
            val digest = MessageDigest.getInstance("SHA-256").digest(cardsJson.toByteArray(Charsets.UTF_8))
            return CardCatalog(
                version = root["version"].toString(),
                hash = digest.joinToString("") { "%02x".format(it) }.take(16),
                defs = defs,
                roles = (root["roles"] as? List<*>)?.map { it.toString() } ?: emptyList(),
                genres = (root["genres"] as? List<*>)?.map { it.toString() } ?: emptyList(),
            )
        }

        private fun parse(raw: Map<*, *>): CardDef {
            fun str(key: String): String? = raw[key] as? String

            fun int(key: String): Int = (raw[key] as? Number)?.toInt() ?: 0

            fun effects(key: String): List<Effect> = (raw[key] as? List<*>)?.map { Effect.of(it) } ?: emptyList()
            val onOpen = raw["on_open"]
            return CardDef(
                id = str("id")!!,
                name = str("name")!!,
                type = CardType.valueOf(str("type")!!.uppercase()),
                deck = Pile.valueOf(str("deck")!!.uppercase()),
                set = str("set")!!,
                copies = int("copies"),
                level = (raw["level"] as? Number)?.toInt(),
                levelRule = str("level_rule"),
                genre = str("genre"),
                treasure = int("treasure"),
                levelsWon = int("levels_won"),
                abilities = effects("abilities"),
                penalty = effects("penalty"),
                kind = str("kind"),
                effects = effects("effects"),
                onOpen = onOpen as? String,
                onOpenEffect = (onOpen as? Map<*, *>)?.let { Effect.of(it) },
                bonus = int("bonus"),
                slot = str("slot"),
                slotsUsed = int("slots_used"),
                onlyFor = str("only_for"),
                gold = int("gold"),
                attachesTo = str("attaches_to"),
                subtype = str("subtype"),
                timing = str("timing"),
                nullifiable = str("nullifiable"),
                passive = effects("passive"),
                paid = effects("paid"),
                condition = str("condition"),
                reward = effects("reward"),
            )
        }
    }
}
