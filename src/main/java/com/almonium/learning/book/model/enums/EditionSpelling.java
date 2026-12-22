package com.almonium.learning.book.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.Arrays;

/**
 * Which spelling an English edition's text uses, as the processor counted it from the words British and American
 * English spell differently ("colour" and "color"); no model is involved. {@code MIXED} is an answer and not a
 * failure: some texts we take in use both, a British printing of an American novel for one. A book with no spelling
 * is in another language, has too few such words to say, or has not been counted yet.
 */
public enum EditionSpelling {
    AMERICAN("en-US"),
    BRITISH("en-GB"),
    MIXED("mixed");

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
