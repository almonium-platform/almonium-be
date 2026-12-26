package com.almonium.learning.catalog.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.almonium.learning.catalog.dto.response.FoundYear;
import com.almonium.learning.catalog.model.CatalogAuthor;
import com.almonium.learning.catalog.model.entity.CatalogWork;
import com.almonium.learning.catalog.repository.CatalogWorkRepository;
import com.almonium.learning.rights.model.CountryVerdict;
import com.almonium.learning.rights.model.RightsStatus;
import com.almonium.learning.rights.service.ProductionRights;
import com.almonium.user.core.exception.ResourceConflictException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CatalogYearsTest {
    CatalogWorkRepository works = mock(CatalogWorkRepository.class);
    ProductionRights rights = mock(ProductionRights.class);
    CatalogYears years = new CatalogYears(works, rights);
    CatalogWork inspector = new CatalogWork();

    @BeforeEach
    void setUp() {
        inspector.setId(UUID.randomUUID());
        inspector.setTitle("The Government Inspector");
        inspector.setAuthors(List.of(new CatalogAuthor("Nikolai Gogol", "Q43718", 1809, 1852, false, null)));
        when(works.findById(inspector.getId())).thenReturn(Optional.of(inspector));
        when(rights.currentYear()).thenReturn(2026);
        CountryVerdict free = mock(CountryVerdict.class);
        when(free.status()).thenReturn(RightsStatus.FREE);
        when(free.exactYear()).thenReturn(1923);
        when(rights.verdict(any(), anyInt())).thenReturn(free);
    }

    @Test
    void aWorkWithNoYearTakesTheOneTheStudioFoundAndIsJudgedAgain() {
        assertThat(years.record(inspector.getId(), 1836)).isEqualTo(new FoundYear(1836, true));

        assertThat(inspector.getPublicationYear()).isEqualTo(1836);
        assertThat(inspector.getFoundPublicationYear()).isEqualTo(1836);
        assertThat(inspector.getProductionStatus()).isEqualTo(RightsStatus.FREE);
        assertThat(inspector.getProductionFreeFrom()).isEqualTo(1923);
        verify(works).save(inspector);

        // a second finding replaces the first: both were the studio's
        assertThat(years.record(inspector.getId(), 1835)).isEqualTo(new FoundYear(1835, true));
    }

    @Test
    void theCataloguesOwnYearIsKept() {
        inspector.setPublicationYear(1836);

        assertThat(years.record(inspector.getId(), 1842)).isEqualTo(new FoundYear(1836, false));
        assertThat(inspector.getFoundPublicationYear()).isNull();
        verify(works, never()).save(any());
    }

    @Test
    void aYearOutsideTheAuthorsLifeIsRefused() {
        // before the author could write, long after the death (a later edition or a film), and not yet come
        for (int year : new int[] {1815, 1952, 2027}) {
            assertThatThrownBy(() -> years.record(inspector.getId(), year))
                    .isInstanceOf(ResourceConflictException.class)
                    .hasMessageContaining(String.valueOf(year));
        }
        // published soon after the death, as a first publication often is
        assertThat(years.record(inspector.getId(), 1855).taken()).isTrue();
        verify(works).save(inspector);
    }

    @Test
    void aWorkWhoseAuthorsLivesAreNotKnownTakesTheYearAsGiven() {
        inspector.setAuthors(List.of(new CatalogAuthor("Somebody", null, null, null, false, null)));

        assertThat(years.record(inspector.getId(), 1700).taken()).isTrue();
    }
}
