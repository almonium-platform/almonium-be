package com.almonium.learning.cover.dto;

import com.almonium.learning.cover.model.CoverStatus;
import com.almonium.learning.cover.model.WorkCover;
import java.time.Instant;

/** An already approved image and its provenance, read together from one row. */
public record CoverCopy(
        CoverArt art,
        byte[] image,
        String contentType,
        String sourcePageUrl,
        String artist,
        String licence,
        String licenceBasis,
        String reason,
        String model,
        Instant checkedAt) {
    public static CoverCopy from(WorkCover cover) {
        return new CoverCopy(
                CoverArt.from(cover),
                cover.getImage(),
                cover.getContentType(),
                cover.getSourcePageUrl(),
                cover.getArtist(),
                cover.getLicence(),
                cover.getLicenceBasis(),
                cover.getReason(),
                cover.getModel(),
                cover.getCheckedAt());
    }

    public WorkCover approved() {
        WorkCover cover = new WorkCover();
        cover.setWorkSlug(art.workSlug());
        cover.setStatus(CoverStatus.APPROVED);
        cover.setFocusX(art.focusX());
        cover.setFocusY(art.focusY());
        cover.setImage(image);
        cover.setContentType(contentType);
        cover.setSourcePageUrl(sourcePageUrl);
        cover.setArtist(artist);
        cover.setLicence(licence);
        cover.setLicenceBasis(licenceBasis);
        cover.setReason(reason);
        cover.setModel(model);
        cover.setCheckedAt(checkedAt);
        return cover;
    }
}
