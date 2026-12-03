package com.almonium.learning.lexicon.door;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

/** On what exists only in a backend that asks another backend for the dictionary. */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@ConditionalOnProperty(name = "app.lexicon.source", havingValue = "remote")
public @interface AsksForTheDictionary {}
