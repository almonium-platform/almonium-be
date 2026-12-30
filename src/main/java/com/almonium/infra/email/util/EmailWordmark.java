package com.almonium.infra.email.util;

import com.almonium.infra.email.exception.EmailConfigurationException;
import java.io.IOException;
import java.util.Base64;
import java.util.Map;
import org.springframework.core.io.ClassPathResource;

public final class EmailWordmark {
    private static final String CID = "almonium-wordmark";
    public static final String SOURCE = "cid:" + CID;
    private static final String SOURCE_ATTRIBUTE = "src=\"" + SOURCE + "\"";
    private static final String FILE = "wordmark-white.png";
    private static final String CONTENT = loadContent();

    private EmailWordmark() {}

    public static boolean isReferencedIn(String html) {
        return html.contains(SOURCE_ATTRIBUTE);
    }

    public static Map<String, String> inlineImage() {
        return Map.of("cid", CID, "mime_type", "image/png", "name", FILE, "content", CONTENT);
    }

    /** A standalone dry-run HTML file has no MIME parts for the browser to resolve. */
    public static String forPreview(String html) {
        return html.replace(SOURCE_ATTRIBUTE, "src=\"data:image/png;base64," + CONTENT + "\"");
    }

    private static String loadContent() {
        try {
            var resource = new ClassPathResource("email-templates/_fragments/" + FILE);
            return Base64.getEncoder().encodeToString(resource.getContentAsByteArray());
        } catch (IOException e) {
            throw new EmailConfigurationException("Cannot read email wordmark", e);
        }
    }
}
