package com.almonium.learning.lexicon.door;

import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

/**
 * How a question travels to the dictionary service: {@code {"ask": "lookup", "with": ["en", "walked"]}} one way, the
 * answer as JSON the other, {@code null} for an empty {@link Optional}. A question is a method of {@link Dictionary}
 * by name and its arguments in order; the service reads them by the types of its own copy of the interface, which
 * DictionaryContractTest keeps the same as this one in both repositories.
 */
@Component
@RequiredArgsConstructor
public class DictionaryWire {
    private static final Map<String, Method> QUESTIONS = Arrays.stream(Dictionary.class.getMethods())
            .collect(Collectors.toMap(Method::getName, Function.identity()));

    private final ObjectMapper objectMapper;

    static Optional<Method> question(String name) {
        return Optional.ofNullable(QUESTIONS.get(name));
    }

    byte[] ask(String question, Object[] arguments) {
        return objectMapper.writeValueAsBytes(Map.of("ask", question, "with", arguments));
    }

    Object answered(Method question, byte[] answer) {
        Type type = question.getGenericReturnType();
        if (question.getReturnType() == Optional.class) {
            Type held = ((ParameterizedType) type).getActualTypeArguments()[0];
            return Optional.ofNullable(objectMapper.readValue(answer, objectMapper.constructType(held)));
        }
        return objectMapper.readValue(answer, objectMapper.constructType(type));
    }
}
