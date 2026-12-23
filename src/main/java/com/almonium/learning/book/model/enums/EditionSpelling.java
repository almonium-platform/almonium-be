package com.almonium.learning.book.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.Arrays;

/**
 * Which spelling an edition's text uses, as the processor counted it from the words that are spelled differently;
 * no model is involved. English is British or American ("colour" and "color"), and {@code MIXED} is an answer and
 * not a failure there: some texts we take in use both, a British printing of an American novel for one. German is
 * spelled as it is since the reform of 1996 or as it was from 1901 until then ("dass" and "daß"; the tags are BCP
 * 47's), and is never {@code MIXED}. Portuguese is Brazilian or European: an original says which its author wrote,
 * and a text the processor wrote is counted by how it says that something is going on ("está fazendo" and "está a
 * fazer"); it is never {@code MIXED} either. A book with no spelling is in another language, has too few such words
 * to say, or has not been counted yet.
 */
public enum EditionSpelling {
    AMERICAN("en-US"),
    BRITISH("en-GB"),
    MIXED("mixed"),
    GERMAN_1996("de-1996"),
    GERMAN_1901("de-1901"),
    PORTUGUESE_BR("pt-BR"),
    PORTUGUESE_PT("pt-PT");

    private final String tag;

    EditionSpelling(String tag) {
        this.tag = tag;
    }

    @JsonValue
    public String tag() {
        return tag;
    }

    /** Null for a tag this backend does not know, so a newer processor's label never fails a publication. */
    @JsonCreator
    public static EditionSpelling fromTag(String tag) {
        return Arrays.stream(values())
                .filter(spelling -> spelling.tag.equals(tag))
                .findFirst()
                .orElse(null);
    }
}
