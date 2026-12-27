package com.almonium.learning.catalog.dto.response;

import com.almonium.learning.rights.model.RightsStatus;
import java.util.UUID;

/** A work as search returns it, with how well it matched. */
public record RankedWork(
        UUID id,
        String title,
        String originalTitle,
        String originalLanguage,
        Integer publicationYear,
        String authorDisplay,
        int popularity,
        String workSlug,
        RightsStatus productionStatus,
        Integer productionFreeFrom,
        double score) {}
