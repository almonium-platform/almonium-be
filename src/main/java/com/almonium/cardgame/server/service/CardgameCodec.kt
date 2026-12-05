package com.almonium.cardgame.server.service

import com.almonium.cardgame.engine.Action
import com.almonium.cardgame.engine.GameConfig
import com.almonium.cardgame.engine.GameState
import com.fasterxml.jackson.annotation.JsonInclude
import org.springframework.stereotype.Component
import tools.jackson.databind.DeserializationFeature
import tools.jackson.databind.json.JsonMapper
import tools.jackson.module.kotlin.KotlinModule

/** JSON for everything the card game stores or sends: states, actions, configs and frames. Nulls are left out. */
@Component
class CardgameCodec {
    val mapper: JsonMapper =
        JsonMapper
            .builder()
            .addModule(KotlinModule.Builder().build())
            .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
            .changeDefaultPropertyInclusion { it.withValueInclusion(JsonInclude.Include.NON_NULL) }
            .build()

    fun write(value: Any): String = mapper.writeValueAsString(value)

    fun state(json: String): GameState = mapper.readValue(json, GameState::class.java)

    fun action(json: String): Action = mapper.readValue(json, Action::class.java)

    fun config(json: String): GameConfig = mapper.readValue(json, GameConfig::class.java)

    @Suppress("UNCHECKED_CAST")
    fun map(json: String): Map<String, Any?> = mapper.readValue(json, Map::class.java) as Map<String, Any?>
}
