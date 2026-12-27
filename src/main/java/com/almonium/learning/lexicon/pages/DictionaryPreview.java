package com.almonium.learning.lexicon.pages;

import com.almonium.util.LinkPreview;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.List;
import org.springframework.stereotype.Component;

/**
 * The picture a chat or a feed shows for a dictionary link: the word, one meaning and its example, readable at the
 * size of a phone's message bubble. The pronunciation is left out, because the bundled faces cannot draw all of it.
 */
@Component
public class DictionaryPreview {
    private static final Color GROUND = new Color(0xF9F6F5);
    private static final Color INK = new Color(0x2C2530);
    private static final Color SOFT = new Color(0x5F5560);
    private static final Color RASPBERRY = new Color(0x872657);
    private static final Color CHIP = new Color(0xF3EDF6);
    private static final Color PLUM = new Color(0x5A1A74);

    private static final int EDGE = 76;
    private static final int COLUMN = LinkPreview.WIDTH - 2 * EDGE;
    private static final int TOP = 70;
    private static final int FOOT = LinkPreview.HEIGHT - 66;
    private static final int LINE_WORD = 108;
    private static final int LINE_MEANING = 54;
    private static final int LINE_EXAMPLE = 42;

    private final Font serif = LinkPreview.load("certificate/fonts/Literata-Regular.ttf");
    private final Font semibold = LinkPreview.load("certificate/fonts/Literata-SemiBold.ttf");
    private final Font italic = LinkPreview.load("certificate/fonts/Literata-Italic.ttf");
    private final BufferedImage mark = LinkPreview.image("certificate/logo-mark.png");
    private final BufferedImage wordmark = LinkPreview.image("certificate/wordmark.png");

    /** {@code kind} says what the word is ("noun · English"); {@code level} and {@code example} may be absent. */
    public byte[] render(String word, String kind, String level, String definition, String example) {
        var image = new BufferedImage(LinkPreview.WIDTH, LinkPreview.HEIGHT, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        try {
            LinkPreview.smooth(g);
            g.setColor(GROUND);
            g.fillRect(0, 0, LinkPreview.WIDTH, LinkPreview.HEIGHT);

            int y = TOP;
            line(g, italic.deriveFont(30f), RASPBERRY, kind, EDGE, y, 40);
            if (level != null && !level.isBlank()) level(g, level, y);
            y += 52;
            Font head = LinkPreview.fitted(g, semibold, 100f, 36f, word, COLUMN);
            line(
                    g,
                    head,
                    INK,
                    LinkPreview.wrap(g.getFontMetrics(head), word, COLUMN, 1).getFirst(),
                    EDGE,
                    y,
                    LINE_WORD);
            y += LINE_WORD + 26;
            boolean hasExample = example != null && !example.isBlank();
            y = lines(g, serif.deriveFont(40f), INK, definition, y, LINE_MEANING, hasExample ? 2 : 3);
            if (hasExample) lines(g, italic.deriveFont(30f), SOFT, example, y + 18, LINE_EXAMPLE, 2);

            g.drawImage(mark, EDGE, FOOT - 40, 40, 40, null);
            int nameHeight = 26;
            int nameWidth = Math.round((float) nameHeight * wordmark.getWidth() / wordmark.getHeight());
            g.drawImage(wordmark, EDGE + 56, FOOT - 33, nameWidth, nameHeight, null);
        } finally {
            g.dispose();
        }
        return LinkPreview.toPng(image);
    }

    private void level(Graphics2D g, String level, int y) {
        Font font = semibold.deriveFont(26f);
        int width = g.getFontMetrics(font).stringWidth(level) + 36;
        int left = LinkPreview.WIDTH - EDGE - width;
        g.setColor(CHIP);
        g.fillRoundRect(left, y - 3, width, 46, 46, 46);
        line(g, font, PLUM, level, left + 18, y, 40);
    }

    private static int lines(Graphics2D g, Font font, Color color, String text, int y, int height, int most) {
        List<String> lines = LinkPreview.wrap(g.getFontMetrics(font), text, COLUMN, most);
        for (String line : lines) {
            line(g, font, color, line, EDGE, y, height);
            y += height;
        }
        return y;
    }

    private static void line(Graphics2D g, Font font, Color color, String text, int x, int top, int height) {
        g.setFont(font);
        g.setColor(color);
        FontMetrics metrics = g.getFontMetrics();
        g.drawString(text, x, top + (height + metrics.getAscent() - metrics.getDescent()) / 2f);
    }
}
