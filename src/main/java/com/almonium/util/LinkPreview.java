package com.almonium.util;

import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;
import org.springframework.core.io.ClassPathResource;

/** What every link preview picture is drawn with: its size, and the text and image helpers. */
public final class LinkPreview {
    /** The size every feed and messenger shows whole. */
    public static final int WIDTH = 1200;

    public static final int HEIGHT = 630;

    private LinkPreview() {}

    public static void smooth(Graphics2D g) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
    }

    /** Greedy word wrap into at most {@code maxLines}; whatever does not fit ends the last line with an ellipsis. */
    public static List<String> wrap(FontMetrics metrics, String text, int width, int maxLines) {
        List<String> lines = new ArrayList<>();
        StringBuilder line = new StringBuilder();
        for (String word : text.trim().split("\\s+")) {
            String candidate = line.isEmpty() ? word : line + " " + word;
            if (metrics.stringWidth(candidate) <= width || line.isEmpty()) {
                line = new StringBuilder(candidate);
            } else {
                lines.add(line.toString());
                line = new StringBuilder(word);
            }
        }
        lines.add(line.toString());
        if (lines.size() > maxLines) {
            lines = new ArrayList<>(lines.subList(0, maxLines));
            String last = lines.get(maxLines - 1);
            while (!last.isEmpty() && metrics.stringWidth(last + "…") > width) {
                last = last.substring(0, last.length() - 1).stripTrailing();
            }
            lines.set(maxLines - 1, last + "…");
        }
        return lines;
    }

    /** A font shrunk until the text fits the width, never below the smallest size: a long word is drawn whole, not cut. */
    public static Font fitted(Graphics2D g, Font base, float size, float smallest, String text, int width) {
        Font font = base.deriveFont(size);
        while (size > smallest && g.getFontMetrics(font).stringWidth(text) > width) {
            size -= 1f;
            font = base.deriveFont(size);
        }
        return font;
    }

    public static Font load(String path) {
        try (InputStream stream = new ClassPathResource(path).getInputStream()) {
            return Font.createFont(Font.TRUETYPE_FONT, stream);
        } catch (Exception e) {
            throw new IllegalStateException("Font missing: " + path, e);
        }
    }

    public static BufferedImage image(String path) {
        try (InputStream stream = new ClassPathResource(path).getInputStream()) {
            BufferedImage image = ImageIO.read(stream);
            if (image == null) throw new IllegalStateException("Not an image: " + path);
            return image;
        } catch (IOException e) {
            throw new IllegalStateException("Image missing: " + path, e);
        }
    }

    public static byte[] toPng(BufferedImage image) {
        try (ByteArrayOutputStream stream = new ByteArrayOutputStream()) {
            ImageIO.write(image, "png", stream);
            return stream.toByteArray();
        } catch (IOException e) {
            throw new IllegalStateException("Could not encode the preview image", e);
        }
    }
}
