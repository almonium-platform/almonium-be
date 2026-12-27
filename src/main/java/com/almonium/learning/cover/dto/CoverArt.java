package com.almonium.learning.cover.dto;

import com.almonium.learning.cover.model.WorkCover;

/** Approved artwork with CSS background-position percentages along the available crop travel. */
public record CoverArt(String workSlug, int focusX, int focusY, String imageVersion) {
    public static CoverArt from(WorkCover cover) {
        return new CoverArt(cover.getWorkSlug(), cover.getFocusX(), cover.getFocusY(), cover.getImageVersion());
    }
}
