package com.almonium.learning.catalog.service;

import com.almonium.learning.catalog.dto.response.FoundYear;
import com.almonium.learning.catalog.model.CatalogAuthor;
import com.almonium.learning.catalog.model.entity.CatalogWork;
import com.almonium.learning.catalog.repository.CatalogWorkRepository;
import com.almonium.learning.rights.model.CountryVerdict;
import com.almonium.learning.rights.service.ProductionRights;
import com.almonium.user.core.exception.ResourceConflictException;
import jakarta.persistence.EntityNotFoundException;
import java.util.Objects;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * A year of first publication for a work Wikidata gives none, found by the studio as it brings the book in. Almost
 * two works in three have no year, and a work without one cannot go to the shelf. The studio asks for the year only
 * for the book in hand; here it is checked against the authors' lives, since a year outside them is another edition,
 * a translation or a film, and kept apart from the catalogue's own so an import does not lose it.
 */
@Service
@RequiredArgsConstructor
public class CatalogYears {
    /** Nobody published before this age. */
    static final int YOUNGEST_AUTHOR = 10;

    /** A first publication this long after the author's death is more likely a later edition than a find. */
    static final int LONGEST_AFTER_DEATH = 50;

    private final CatalogWorkRepository works;
    private final ProductionRights productionRights;

    @Transactional
    public FoundYear record(UUID catalogWorkId, int year) {
        CatalogWork work =
                works.findById(catalogWorkId).orElseThrow(() -> new EntityNotFoundException("Work not found"));
        if (work.getPublicationYear() != null && work.getFoundPublicationYear() == null) {
            return new FoundYear(work.getPublicationYear(), false);
        }
        if (year > productionRights.currentYear()) {
            throw new ResourceConflictException("The year " + year + " has not come yet.");
        }
        Integer firstBorn = work.getAuthors().stream()
                .map(CatalogAuthor::birthYear)
                .filter(Objects::nonNull)
                .min(Integer::compare)
                .orElse(null);
        Integer lastDied = work.getAuthors().stream().allMatch(author -> author.deathYear() != null)
                ? work.getAuthors().stream()
                        .map(CatalogAuthor::deathYear)
                        .max(Integer::compare)
                        .orElse(null)
                : null;
        if (firstBorn != null && year < firstBorn + YOUNGEST_AUTHOR) {
            throw new ResourceConflictException(
                    "The year " + year + " does not fit the author's life: born in " + firstBorn + ".");
        }
        if (lastDied != null && year > lastDied + LONGEST_AFTER_DEATH) {
            throw new ResourceConflictException(
                    "The year " + year + " does not fit the author's life: died in " + lastDied + ".");
        }
        work.setPublicationYear(year);
        work.setFoundPublicationYear(year);
        CountryVerdict verdict = productionRights.verdict(work.rightsFacts(), productionRights.currentYear());
        work.setProductionStatus(verdict.status());
        work.setProductionFreeFrom(verdict.exactYear());
        works.save(work);
        return new FoundYear(year, true);
    }
}
