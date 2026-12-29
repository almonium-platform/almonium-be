package com.almonium.learning.cover.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

import com.almonium.learning.cover.dto.CoverPrint;
import com.almonium.learning.cover.model.WorkCover;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Random;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

class CoverPrintsTest {
    private final CoverPrints prints = new CoverPrints();

    @Test
    void aColouredPictureIsSentGreySmallerAndLighter() throws IOException {
        WorkCover cover = cover("a", png(500, 800, BufferedImage.TYPE_INT_RGB, 0xcc3322));

        CoverPrint print = prints.make(cover);

        assertThat(print.contentType()).isEqualTo("image/jpeg");
        assertThat(print.version()).isEqualTo("a");
        assertThat(print.bytes()).hasSizeLessThan(cover.getImage().length);
        BufferedImage picture = ImageIO.read(new ByteArrayInputStream(print.bytes()));
        assertThat(picture.getWidth()).isEqualTo(400);
        assertThat(picture.getHeight()).isEqualTo(640);
        assertThat(picture.getRaster().getNumBands()).isEqualTo(1);
        // CSS grayscale() of #cc3322.
        assertThat(picture.getRaster().getSample(5, 5, 0)).isCloseTo(82, within(3));
        assertThat(prints.kept("a")).containsSame(print);
    }

    @Test
    void aWidePictureKeepsTheHeightItsCropNeedsAndIsNeverEnlarged() throws IOException {
        BufferedImage wide = ImageIO.read(new ByteArrayInputStream(
                prints.make(cover("wide", png(500, 324, BufferedImage.TYPE_INT_RGB, 0x808080)))
                        .bytes()));

        assertThat(wide.getWidth()).isEqualTo(500);
        assertThat(wide.getHeight()).isEqualTo(324);
    }

    @Test
    void whatIsTransparentIsPaper() throws IOException {
        BufferedImage picture = ImageIO.read(new ByteArrayInputStream(
                prints.make(cover("clear", png(500, 500, BufferedImage.TYPE_INT_ARGB, 0)))
                        .bytes()));

        assertThat(picture.getRaster().getSample(5, 5, 0)).isGreaterThan(250);
    }

    @Test
    void aPictureThatCannotBeReadIsSentAsItCame() {
        WorkCover cover = cover("odd", new byte[] {1, 2, 3});

        CoverPrint print = prints.make(cover);

        assertThat(print.contentType()).isEqualTo("image/png");
        assertThat(print.bytes()).containsExactly(1, 2, 3);
    }

    private static WorkCover cover(String version, byte[] image) {
        WorkCover cover = new WorkCover();
        cover.setWorkSlug("work-" + version);
        cover.setContentType("image/png");
        cover.setImage(image);
        ReflectionTestUtils.setField(cover, "imageVersion", version);
        return cover;
    }

    /** One colour in the corner tested; noise elsewhere, so the PNG weighs what a picture does. */
    private static byte[] png(int width, int height, int type, int colour) throws IOException {
        BufferedImage image = new BufferedImage(width, height, type);
        Random noise = new Random(1);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                image.setRGB(x, y, x < 60 && y < 60 ? colour : 0xff000000 | noise.nextInt(0x1000000));
            }
        }
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        ImageIO.write(image, "png", bytes);
        return bytes.toByteArray();
    }
}
