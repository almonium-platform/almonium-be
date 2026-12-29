package com.almonium.learning.cover.service;

import com.almonium.learning.cover.dto.CoverPrint;
import com.almonium.learning.cover.model.WorkCover;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.MemoryCacheImageOutputStream;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Cover art made light for the shelf. The clients print every cover in one ink, so its colours are never seen: the
 * picture is sent in grey, no larger than the cover's square plate needs. The original stays in the database.
 *
 * <p>Browsers keep a print for a year under its original's version. A change to how prints are made reaches them only
 * if it changes that version too.
 */
@Slf4j
@Component
public class CoverPrints {
    /** The plate is a square under 200 px wide on the shelf; twice that for dense screens. */
    static final int SHORT_SIDE = 400;

    private static final float QUALITY = 0.7f;
    /** About 35 KB each. The least recently asked for goes first. */
    private static final int KEPT = 600;

    private final Map<String, CoverPrint> kept = new LinkedHashMap<>(16, 0.75f, true) {
        @Override
        protected boolean removeEldestEntry(Map.Entry<String, CoverPrint> eldest) {
            return size() > KEPT;
        }
    };

    public Optional<CoverPrint> kept(String version) {
        synchronized (kept) {
            return Optional.ofNullable(kept.get(version));
        }
    }

    public CoverPrint make(WorkCover cover) {
        CoverPrint print = print(cover);
        synchronized (kept) {
            kept.put(print.version(), print);
        }
        return print;
    }

    /** A picture Java cannot read, or one that would only get heavier, is sent as it came. */
    private static CoverPrint print(WorkCover cover) {
        byte[] original = cover.getImage();
        try {
            BufferedImage picture = ImageIO.read(new ByteArrayInputStream(original));
            if (picture != null) {
                byte[] light = jpeg(grey(shrunk(picture)));
                if (light.length < original.length) {
                    return new CoverPrint(cover.getImageVersion(), "image/jpeg", light);
                }
            }
        } catch (IOException | RuntimeException e) {
            log.warn("Cover of {} is sent as it came: {}", cover.getWorkSlug(), e.getMessage());
        }
        return new CoverPrint(cover.getImageVersion(), cover.getContentType(), original);
    }

    /** The whole picture, for the clients choose the crop; on white, which the ink's multiply turns into paper. */
    private static BufferedImage shrunk(BufferedImage picture) {
        double scale = Math.min(1, (double) SHORT_SIDE / Math.min(picture.getWidth(), picture.getHeight()));
        int width = (int) Math.round(picture.getWidth() * scale);
        int height = (int) Math.round(picture.getHeight() * scale);
        BufferedImage shrunk = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = shrunk.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g.drawImage(picture, 0, 0, width, height, Color.WHITE, null);
        g.dispose();
        return shrunk;
    }

    /** The weights of CSS {@code grayscale()}, so a print looks as the coloured original did under that filter. */
    private static BufferedImage grey(BufferedImage picture) {
        BufferedImage grey = new BufferedImage(picture.getWidth(), picture.getHeight(), BufferedImage.TYPE_BYTE_GRAY);
        WritableRaster raster = grey.getRaster();
        for (int y = 0; y < picture.getHeight(); y++) {
            for (int x = 0; x < picture.getWidth(); x++) {
                int rgb = picture.getRGB(x, y);
                double level = 0.2126 * (rgb >> 16 & 0xff) + 0.7152 * (rgb >> 8 & 0xff) + 0.0722 * (rgb & 0xff);
                raster.setSample(x, y, 0, (int) Math.round(level));
            }
        }
        return grey;
    }

    private static byte[] jpeg(BufferedImage picture) throws IOException {
        ImageWriter writer = ImageIO.getImageWritersByFormatName("jpeg").next();
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (MemoryCacheImageOutputStream out = new MemoryCacheImageOutputStream(bytes)) {
            ImageWriteParam param = writer.getDefaultWriteParam();
            param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
            param.setCompressionQuality(QUALITY);
            param.setProgressiveMode(ImageWriteParam.MODE_DEFAULT);
            writer.setOutput(out);
            writer.write(null, new IIOImage(picture, null, null), param);
        } finally {
            writer.dispose();
        }
        return bytes.toByteArray();
    }
}
