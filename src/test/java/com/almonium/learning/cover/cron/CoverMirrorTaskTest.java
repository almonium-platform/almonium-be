package com.almonium.learning.cover.cron;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.almonium.config.PostgresContainer;
import com.almonium.learning.cover.client.ProductionCovers;
import com.almonium.learning.cover.dto.CoverArt;
import com.almonium.learning.cover.dto.CoverCopy;
import com.almonium.learning.cover.model.CoverStatus;
import com.almonium.learning.cover.repository.WorkCoverRepository;
import com.almonium.learning.cover.service.CoverStore;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.web.client.ResourceAccessException;

@DataJpaTest
@ImportTestcontainers(PostgresContainer.class)
class CoverMirrorTaskTest {
    @Autowired
    WorkCoverRepository covers;

    @Autowired
    TestEntityManager entities;

    ProductionCovers production = mock(ProductionCovers.class);

    private static CoverArt art(String slug, int y) {
        return new CoverArt(slug, 50, y, "a12871fee210fb8619291eae");
    }

    private static CoverCopy copy(CoverArt art) {
        return new CoverCopy(
                art,
                new byte[] {1, 2},
                "image/jpeg",
                "https://example.org/" + art.workSlug(),
                "Artist",
                "Public domain",
                "PD-old",
                "Approved",
                "by hand",
                Instant.EPOCH);
    }

    void pass() {
        new CoverMirrorTask(production, covers, new CoverStore(covers)).reconcile();
        entities.flush();
        entities.clear();
    }

    @Test
    void recoversMissedPushesOnTheNextPassAndRepairsCropsEvenWhenTheImageIsUnchanged() {
        var missing = art("missing", 60);
        var crop = art("crop", 80);
        var changed = art("changed", 30);
        var same = art("same", 50);
        var blocked = art("blocked", 50);
        entities.persist(copy(art("crop", 20)).approved());
        var old = copy(changed).approved();
        old.setImage(new byte[] {9});
        entities.persist(old);
        entities.persist(copy(same).approved());
        var rejected = copy(blocked).approved();
        rejected.setImage(null);
        rejected.setStatus(CoverStatus.REJECTED);
        entities.persistAndFlush(rejected);
        entities.clear();

        when(production.index()).thenReturn(List.of(missing, crop, changed, same, blocked));
        when(production.copy("missing"))
                .thenThrow(new ResourceAccessException("offline"))
                .thenReturn(copy(missing));
        when(production.copy("crop")).thenReturn(copy(crop));
        when(production.copy("changed")).thenReturn(copy(changed));
        pass();
        assertThat(covers.approved()).contains(crop, changed, same).doesNotContain(missing, blocked);
        pass();
        assertThat(covers.approved()).contains(missing, crop, changed, same).doesNotContain(blocked);
        var restored = covers.findById("missing").orElseThrow();
        assertThat(CoverCopy.from(restored)).usingRecursiveComparison().isEqualTo(copy(missing));
        verify(production).copy("crop");
        verify(production).copy("changed");
        verify(production, never()).copy("same");
        verify(production, never()).copy("blocked");
    }

    @Test
    void aStaleIndexOrCorruptImageCannotOverwriteAnApproval() {
        var stale = art("stale", 50);
        var bad = new CoverArt("bad", 50, 50, "000000000000000000000000");
        when(production.index()).thenReturn(List.of(stale, bad));
        when(production.copy("stale")).thenReturn(copy(art("stale", 70)));
        when(production.copy("bad")).thenReturn(copy(bad));
        pass();
        assertThat(covers.findById("stale")).isEmpty();
        assertThat(covers.findById("bad")).isEmpty();
    }

    @Test
    void concurrentPushAndTakedownWinOverAnInFlightCopy() {
        var newer = art("race", 90);
        entities.persistAndFlush(copy(newer).approved());
        entities.clear();
        var store = new CoverStore(covers);
        var older = copy(art("race", 60));
        assertThat(store.restore(older, null)).isFalse();
        assertThat(store.restore(older, art("race", 20))).isFalse();
        assertThat(covers.approved()).contains(newer);
        var takenDown = covers.findById("race").orElseThrow();
        takenDown.setImage(null);
        takenDown.setStatus(CoverStatus.REJECTED);
        assertThat(store.restore(older, null)).isFalse();
        assertThat(takenDown.getImage()).isNull();
    }
}
