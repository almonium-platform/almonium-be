package com.almonium.learning.lexicon.door;

import com.almonium.learning.book.controller.internal.StudioSignature;
import com.almonium.learning.lexicon.dto.response.LexiconMiss;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Optional;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ObjectNode;

/**
 * The dictionary service as a test stands in for it: the same address, the same signature, a question read by the
 * method's own types and answered by the {@link Dictionary} it is given. The service's own answering end is
 * almonium-lexicon's DictionaryAskController, which this follows.
 */
@RestController
@RequestMapping("/internal/lexicon/ask")
class DictionaryStandIn {
    private final Dictionary held;
    private final StudioSignature signature;
    private final ObjectMapper objectMapper;

    DictionaryStandIn(Dictionary held, StudioSignature signature, ObjectMapper objectMapper) {
        this.held = held;
        this.signature = signature;
        this.objectMapper = objectMapper;
    }

    @PostMapping
    ResponseEntity<byte[]> ask(
            @RequestHeader("X-Almonium-Studio-Timestamp") long timestamp,
            @RequestHeader("X-Almonium-Studio-Signature") String signed,
            @RequestBody byte[] body)
            throws IllegalAccessException, InvocationTargetException {
        signature.verify(timestamp, signed, body);
        JsonNode asked = objectMapper
                .reader()
                .with(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS)
                .readTree(body);
        Method question = DictionaryWire.question(asked.path("ask").asString()).orElseThrow();
        Type[] types = question.getGenericParameterTypes();
        Object[] arguments = new Object[types.length];
        for (int i = 0; i < types.length; i++) {
            JsonNode given = asked.path("with").get(i);
            arguments[i] =
                    given.isNull() ? null : objectMapper.treeToValue(given, objectMapper.constructType(types[i]));
        }
        Object answer = question.invoke(held, arguments);
        if (answer instanceof LexiconMiss miss) {
            // The dictionary sends this field internally. Public sheet serialization omits it.
            ObjectNode payload = objectMapper.valueToTree(miss);
            answer = payload.put("suggestionIndexed", miss.suggestionIndexed());
        }
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(objectMapper.writeValueAsBytes(
                        answer instanceof Optional<?> optional ? optional.orElse(null) : answer));
    }
}
