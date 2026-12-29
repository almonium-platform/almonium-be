package com.almonium.learning.cover.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.almonium.config.PostgresContainer;
import com.almonium.learning.cover.controller.open.CoverOpenController;
import com.almonium.learning.cover.dto.CoverArt;
import com.almonium.learning.cover.model.CoverStatus;
import com.almonium.learning.cover.model.WorkCover;
import com.almonium.learning.cover.service.CoverPrints;
import com.almonium.learning.cover.service.CoverService;
import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import tools.jackson.databind.ObjectMapper;

@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
class CoverVersionTest {
    @Autowired
    WorkCoverRepository covers;

    @Autowired
    TestEntityManager entities;

    @Test
    void onlyTheImageBytesDetermineTheVersionAndOnlyMatchingUrlsAreCacheable() {
        var cover = new WorkCover();
        cover.setWorkSlug("cover-version-test");
        cover.setStatus(CoverStatus.APPROVED);
        cover.setCheckedAt(Instant.EPOCH);
        cover.setContentType("image/png");
        cover.setImage(new byte[] {1, 2});
        entities.persistAndFlush(cover);
        String first = art().imageVersion();
        assertThat(first).hasSize(24);

        cover.setFocusX(80);
        cover.setCheckedAt(Instant.EPOCH.plusSeconds(1));
        entities.flush();
        assertThat(art()).isEqualTo(new CoverArt(cover.getWorkSlug(), 80, 0, first));

        cover.setImage(new byte[] {1, 3});
        entities.flush();
        entities.clear();
        var art = art();
        assertThat(art.imageVersion()).isNotEqualTo(first);
        assertThat(covers.rows())
                .filteredOn(row -> row.workSlug().equals(art.workSlug()))
                .singleElement()
                .satisfies(row -> assertThat(row.imageVersion()).isEqualTo(art.imageVersion()));

        var service = mock(CoverService.class);
        when(service.print(art.workSlug()))
                .thenReturn(covers.findById(art.workSlug()).map(new CoverPrints()::make));
        assertThat(covers.approvedVersion(art.workSlug())).contains(art.imageVersion());
        var controller = new CoverOpenController(service, new ObjectMapper());
        assertThat(controller
                        .image(art.workSlug(), art.imageVersion())
                        .getHeaders()
                        .getCacheControl())
                .contains("max-age=31536000", "public", "immutable");
        var stale = controller.image(art.workSlug(), first);
        assertThat(stale.getHeaders().getCacheControl()).isEqualTo("no-store");
        assertThat(stale.getBody()).containsExactly(1, 3);
        assertThat(controller.image(art.workSlug(), null).getHeaders().getCacheControl())
                .isEqualTo("no-store");
    }

    private CoverArt art() {
        return covers.approved().stream()
                .filter(art -> art.workSlug().equals("cover-version-test"))
                .findFirst()
                .orElseThrow();
    }
}
