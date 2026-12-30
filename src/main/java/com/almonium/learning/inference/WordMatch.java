package com.almonium.learning.inference;

import java.util.regex.Pattern;

public final class WordMatch {
    private WordMatch() {}

    // A word inside another word is not evidence. Scripts normally written without spaces allow adjacent characters.
    public static boolean contains(String text, String word) {
        String letter = "[[\\p{L}\\p{M}\\p{N}]&&[^\\p{IsHan}\\p{IsHiragana}\\p{IsKatakana}\\p{IsThai}]]";
        return Pattern.compile(
                        "(?<!" + letter + ")" + Pattern.quote(word) + "(?!" + letter + ")",
                        Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE)
                .matcher(text)
                .find();
    }
}
