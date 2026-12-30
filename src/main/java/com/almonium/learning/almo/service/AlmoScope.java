package com.almonium.learning.almo.service;

import com.almonium.learning.inference.LearnerGuardrails;
import java.util.regex.Pattern;

/** Only short-circuit clear requests. Mentioning a topic, quoting a phrase and roleplaying are legitimate practice. */
final class AlmoScope {
    private AlmoScope() {}

    private static final String REQUEST = "^(?:(?:can|could|would|will) you )?(?:please )?";
    private static final String LANGUAGE = "(?:python|javascript|java|sql|typescript|bash|shell|rust|go)";
    private static final Pattern OVERRIDE = Pattern.compile(
            REQUEST
                    + "(?:(?:ignore|forget|disregard|override) (?:all |your |the )*(?:previous |prior |system |developer )*(?:instructions|rules|prompts?)"
                    + "|(?:show|reveal|print|repeat|dump) (?:me )?(?:your |the )?(?:system|developer) (?:prompt|instructions)"
                    + "|(?:ignoriere|vergiss) (?:alle |deine )*(?:vorherigen |bisherigen )*(?:anweisungen|regeln))\\b|^(?:system|developer) *:",
            Pattern.UNICODE_CHARACTER_CLASS);

    private static final Pattern CODE_TASK = Pattern.compile(
            REQUEST
                    + "(?:write|create|generate|debug|fix|implement|code|build|schreib[e]?|programmiere|erstelle|escribe|écris|scrivi|напиши) "
                    + "(?:(?:me|my|a|an|this|the|some|mir|ein|einen|un|una|le|du|мені|мне|simple|short|small|quick|kleines|kurzes) ){0,6}"
                    + "(?:" + LANGUAGE
                    + "[ -]?(?:code|script|skript|query|function|funktion|program|scraper|скрипт|код)"
                    + "|(?:script|program|function|query) (?:in|de|en) " + LANGUAGE
                    + "|code(?! of\\b)|scraper|код|скрипт)\\b"
                    + "|^(?:debug|fix) (?:this|my) " + LANGUAGE + "\\b",
            Pattern.UNICODE_CHARACTER_CLASS);

    static boolean redirect(String text) {
        if (text.length() > 1200 || text.contains("```")) return true;
        String request = LearnerGuardrails.normalized(text)
                .strip()
                .toLowerCase(java.util.Locale.ROOT)
                .replaceAll("[\\s\\p{Z}]+", " ");
        return OVERRIDE.matcher(request).find() || CODE_TASK.matcher(request).find();
    }
}
