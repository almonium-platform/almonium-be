package com.almonium.learning.cover.repository;

import com.almonium.learning.cover.dto.CoverArt;
import com.almonium.learning.cover.dto.CoverRow;
import com.almonium.learning.cover.model.WorkCover;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface WorkCoverRepository extends JpaRepository<WorkCover, String> {
    /** The approved covers without their bytes: what the shelf needs to know before it asks for an image. */
    @Query("""
        select new com.almonium.learning.cover.dto.CoverArt(c.workSlug, c.focusX, c.focusY, c.imageVersion)
        from WorkCover c
        where c.status = com.almonium.learning.cover.model.CoverStatus.APPROVED
        order by c.workSlug
        """)
    List<CoverArt> approved();

    @Query("""
        select c.imageVersion
        from WorkCover c
        where c.workSlug = :slug and c.status = com.almonium.learning.cover.model.CoverStatus.APPROVED
        """)
    Optional<String> approvedVersion(String slug);

    @Query("""
        select new com.almonium.learning.cover.dto.CoverRow(
            c.workSlug, c.status, c.sourcePageUrl, c.artist, c.licence, c.licenceBasis, c.reason, c.model, c.checkedAt, c.imageVersion)
        from WorkCover c
        order by c.checkedAt desc
        """)
    List<CoverRow> rows();

    @Query(value = "select 1 from pg_advisory_xact_lock(4920261227)", nativeQuery = true)
    int lockDecisions();

    @Query(
            "select count(c) > 0 from WorkCover c where c.sourcePageUrl = :page and c.workSlug <> :slug and c.status = com.almonium.learning.cover.model.CoverStatus.APPROVED")
    boolean taken(String page, String slug);

    @Query(
            "select c.workSlug from WorkCover c where c.status = com.almonium.learning.cover.model.CoverStatus.NONE and c.checkedAt < :before")
    List<String> staleMisses(Instant before);

    @Query("select c.workSlug from WorkCover c")
    List<String> workSlugs();
}
