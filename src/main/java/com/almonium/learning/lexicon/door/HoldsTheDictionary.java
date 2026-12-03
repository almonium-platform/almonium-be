package com.almonium.learning.lexicon.door;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

/**
 * On what exists only in a backend that holds the dictionary in its own database: the answers from its tables and
 * the endpoints that publish into them. A backend that asks another for the dictionary has none of it.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@ConditionalOnProperty(name = "app.lexicon.source", havingValue = "local", matchIfMissing = true)
public @interface HoldsTheDictionary {}
