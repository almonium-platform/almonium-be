package com.almonium.learning.cover.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.tuple;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.almonium.config.properties.CoverProperties;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.catalog.model.entity.CatalogWork;
import com.almonium.learning.catalog.repository.CatalogWorkRepository;
import com.almonium.learning.cover.client.CommonsClient;
import com.almonium.learning.cover.client.CommonsClient.CommonsFile;
import com.almonium.learning.cover.client.CoverJudge;
import com.almonium.learning.cover.client.WikimediaBusyException;
import com.almonium.learning.cover.dto.CoverCandidate;
import com.almonium.learning.cover.dto.CoverCandidates;
import com.almonium.learning.cover.dto.CoverDecision;
import com.almonium.learning.cover.model.CoverStatus;
import com.almonium.learning.cover.model.WorkCover;
import com.almonium.learning.cover.repository.WorkCoverRepository;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

class CoverServiceTest {
    static final Clock CLOCK = Clock.fixed(Instant.parse("2026-11-27T00:00:00Z"), ZoneOffset.UTC);

    WorkCoverRepository covers = mock(WorkCoverRepository.class);
    BookRepository books = mock(BookRepository.class);
    CatalogWorkRepository works = mock(CatalogWorkRepository.class);
    CommonsClient commons = mock(CommonsClient.class);
    CoverJudge judge = mock(CoverJudge.class);
    CoverProperties properties = new CoverProperties();
    CoverService service = new CoverService(
            covers, books, works, commons, judge, properties, CLOCK, new CoverStore(covers), new CoverPrints());

    @BeforeEach
    void aBookLinkedToTheCatalogue() {
        properties.setApiKey("key");
        properties.setApiJudge(true);
        Book book = new Book();
        book.setTitle("Frankenstein");
        book.setAuthor("Mary Shelley");
        when(books.findByWorkSlug("frankenstein")).thenReturn(List.of(book));
        CatalogWork work = mock(CatalogWork.class);
        when(work.getWikidataId()).thenReturn("Q150827");
        when(works.findByWorkSlug("frankenstein")).thenReturn(List.of(work));
        when(covers.findById("frankenstein")).thenReturn(Optional.empty());
    }

    static CommonsFile file(String title, String mime, boolean copyrighted, String... categories) {
        return new CommonsFile(
                title,
                "https://commons.wikimedia.org/wiki/" + title,
                "https://upload.wikimedia.org/" + title.replace(' ', '_'),
                mime,
                1200,
                1800,
                "Theodor von Holst",
                "Public domain",
                copyrighted,
                List.of(categories),
                "Frankenstein");
    }

    WorkCover saved() {
        ArgumentCaptor<WorkCover> captor = ArgumentCaptor.forClass(WorkCover.class);
        verify(covers).save(captor.capture());
        return captor.getValue();
    }

    @Test
    void onlyFilesThatPassTheLicenceRuleAreShownAndThePickIsKeptWithItsRecord() {
        when(commons.filesFor("Q150827"))
                .thenReturn(List.of(
                        file("File:Scan.djvu", "image/vnd.djvu", false, "PD-old-100-expired"),
                        file("File:Poster 1931.jpg", "image/jpeg", true, "PD US"),
                        file("File:Recent.jpg", "image/jpeg", false, "PD US expired"),
                        file("File:Title page.jpg", "image/jpeg", false, "PD-old-100-expired"),
                        file("File:Frontispiece 1831.jpg", "image/jpeg", false, "PD-Art (PD-old-100)")));
        when(commons.download(any())).thenReturn(new byte[] {1, 2, 3});
        when(judge.choose(eq("Frankenstein"), eq("Mary Shelley"), anyList()))
                .thenReturn(new CoverJudge.Verdict(0, 50, 20, "The creature and its maker.", "sonnet"));

        assertThat(service.prepare("frankenstein")).isEqualTo(CoverStatus.APPROVED);

        ArgumentCaptor<List<CoverJudge.Shown>> shown = ArgumentCaptor.captor();
        verify(judge).choose(any(), any(), shown.capture());
        assertThat(shown.getValue())
                .extracting(CoverJudge.Shown::title)
                // the frontispiece leads: its name promises a picture, a title page's does not
                .containsExactly("File:Frontispiece 1831.jpg", "File:Title page.jpg");
        WorkCover cover = saved();
        assertThat(cover.getStatus()).isEqualTo(CoverStatus.APPROVED);
        assertThat(cover.getImage()).containsExactly(1, 2, 3);
        assertThat(cover.getSourcePageUrl()).endsWith("File:Frontispiece 1831.jpg");
        assertThat(cover.getLicenceBasis()).isEqualTo("PD-Art (PD-old-100)");
        assertThat(cover.getFocusY()).isEqualTo(20);
        assertThat(cover.getArtist()).isEqualTo("Theodor von Holst");
    }

    @Test
    void additionalIllustrationsStillNeedClearanceAndTheJudgesApproval() {
        var first = List.of(file("File:First.jpg", "image/jpeg", true, "PD Old"));
        when(commons.filesFor("Q150827")).thenReturn(first);
        when(commons.alternativeIllustrations("Q150827", null, first))
                .thenReturn(List.of(
                        file("File:Scene.jpg", "image/jpeg", false, "PD-old-100-expired"),
                        file("File:Modern.jpg", "image/jpeg", true, "PD Old"),
                        file("File:Unknown.jpg", "image/jpeg", false, "CC-PD-Mark")));
        var offered = service.candidates("frankenstein");
        assertThat(offered.candidates()).extracting(CoverCandidate::title).containsExactly("File:Scene.jpg");
        verify(covers, never()).save(any());
    }

    @Test
    void aFullSetOfIllustrationsNeedsNoExtraLookup() {
        var files = java.util.stream.IntStream.range(0, 24)
                .mapToObj(i -> file("File:Plate " + i + ".jpg", "image/jpeg", false, "PD Old"))
                .toList();
        when(commons.filesFor("Q150827")).thenReturn(files);
        assertThat(service.candidates("frankenstein").candidates()).hasSize(24);
        verify(commons, never()).alternativeIllustrations(any(), any(), anyList());
    }

    @Test
    void aWorkWithNothingFreeToTakeNeverReachesTheModel() {
        when(commons.filesFor("Q150827"))
                .thenReturn(List.of(file("File:Poster 1931.jpg", "image/jpeg", true, "PD US")));

        assertThat(service.prepare("frankenstein")).isEqualTo(CoverStatus.NONE);

        verify(judge, never()).choose(any(), any(), anyList());
        assertThat(saved().getImage()).isNull();
    }

    @Test
    void theModelMayChooseNothingAndTheBookKeepsItsTypographicCover() {
        when(commons.filesFor("Q150827"))
                .thenReturn(List.of(file("File:Title page.jpg", "image/jpeg", false, "PD-old-100-expired")));
        when(commons.download(any())).thenReturn(new byte[] {1});
        when(judge.choose(any(), any(), anyList()))
                .thenReturn(new CoverJudge.Verdict(-1, 50, 50, "Only a title page.", "sonnet"));

        assertThat(service.prepare("frankenstein")).isEqualTo(CoverStatus.NONE);

        WorkCover cover = saved();
        assertThat(cover.getImage()).isNull();
        assertThat(cover.getReason()).isEqualTo("Only a title page.");
    }

    @Test
    void unlessToldToJudgeFromHereNothingIsBoughtAndThePlanScriptChooses() {
        properties.setApiJudge(false);
        when(covers.workSlugs()).thenReturn(List.of());
        when(books.findWorkSlugs()).thenReturn(List.of("frankenstein"));

        assertThat(service.prepareMissing()).isZero();
        assertThat(service.pending()).containsExactly("frankenstein");

        verify(commons, never()).filesFor(any());
        verify(judge, never()).choose(any(), any(), anyList());
    }

    @Test
    void anOutsideJudgeIsOfferedOnlyWhatPassesTheLicenceRule() {
        properties.setApiJudge(false);
        when(commons.filesFor("Q150827"))
                .thenReturn(List.of(
                        file("File:Poster 1931.jpg", "image/jpeg", true, "PD US"),
                        file("File:Frontispiece 1831.jpg", "image/jpeg", false, "PD Old")));

        CoverCandidates offered = service.candidates("frankenstein");

        assertThat(offered.title()).isEqualTo("Frankenstein");
        assertThat(offered.candidates())
                .extracting(CoverCandidate::title, CoverCandidate::licenceBasis)
                .containsExactly(tuple("File:Frontispiece 1831.jpg", "PD Old"));
    }

    @Test
    void aFileFreeOnlyInTheUnitedStatesPassesWhenItsArtistDiedLongEnoughAgoAndNotOnTheAuthorsName() {
        properties.setApiJudge(false);
        CommonsFile byBull = new CommonsFile(
                "File:Plate 3.jpg",
                "p",
                "https://upload.wikimedia.org/3.jpg",
                "image/jpeg",
                900,
                1200,
                "Charles Livingston Bull",
                "Public domain",
                false,
                List.of("PD US expired"),
                "Frankenstein");
        CommonsFile byCugat = new CommonsFile(
                "File:Jacket.jpg",
                "p",
                "https://upload.wikimedia.org/j.jpg",
                "image/jpeg",
                900,
                1200,
                "Francis Cugat",
                "Public domain",
                false,
                List.of("PD US not renewed"),
                "Frankenstein");
        CommonsFile creditedToTheAuthor = new CommonsFile(
                "File:Page.jpg",
                "p",
                "https://upload.wikimedia.org/p.jpg",
                "image/jpeg",
                900,
                1200,
                "Mary Shelley",
                "Public domain",
                false,
                List.of("PD US expired"),
                "Frankenstein");
        when(commons.filesFor("Q150827")).thenReturn(List.of(byBull, byCugat, creditedToTheAuthor));
        when(commons.deathYear("Charles Livingston Bull")).thenReturn(Optional.of(1932));
        when(commons.deathYear("Francis Cugat")).thenReturn(Optional.of(1981));

        assertThat(service.candidates("frankenstein").candidates())
                .extracting(CoverCandidate::title, CoverCandidate::licenceBasis)
                .containsExactly(tuple("File:Plate 3.jpg", "PD US; Charles Livingston Bull died in 1932"));
        verify(commons, never()).deathYear("Mary Shelley");
    }

    @Test
    void aWorkTheCatalogueHasNoWikidataItemForIsLookedUpByTitleAndAuthor() {
        properties.setApiJudge(false);
        when(works.findByWorkSlug("frankenstein")).thenReturn(List.of());
        when(commons.findWork("Frankenstein", "Mary Shelley")).thenReturn(Optional.of("Q150827"));
        when(commons.filesFor("Q150827"))
                .thenReturn(List.of(file("File:Frontispiece 1831.jpg", "image/jpeg", false, "PD Old")));

        assertThat(service.candidates("frankenstein").candidates()).hasSize(1);
    }

    @Test
    void anOutsideDecisionIsFetchedFromCommonsHereAndNeverFromAnotherHost() {
        CoverCandidate chosen = new CoverCandidate(
                "File:Frontispiece 1831.jpg",
                "https://commons.wikimedia.org/wiki/File:Frontispiece_1831.jpg",
                "https://thumb.wikimedia.org/wikipedia/commons/thumb/f.jpg",
                "image/jpeg",
                "Theodor von Holst",
                "Public domain",
                "PD Old",
                "Frankenstein");
        when(commons.download(chosen.imageUrl())).thenReturn(new byte[] {7});

        assertThat(service.decide(new CoverDecision("frankenstein", chosen, 45, 20, "The creature.", "plan")))
                .isEqualTo(CoverStatus.APPROVED);
        assertThat(saved().getImage()).containsExactly(7);

        CoverCandidate elsewhere = new CoverCandidate(
                "File:x.jpg",
                "https://example.com/x",
                "https://upload.wikimedia.org.example.com/x.jpg",
                "image/jpeg",
                "",
                "",
                "PD Old",
                "");
        assertThatThrownBy(() -> service.decide(new CoverDecision("frankenstein", elsewhere, 50, 50, "", "plan")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void aBusySupplementDoesNotLoseIllustrationsOrRecordAnEmptySearch() {
        when(commons.filesFor("Q150827")).thenReturn(List.of(file("File:Art.jpg", "image/jpeg", false, "PD Old")));
        when(commons.search(any())).thenThrow(new WikimediaBusyException("wait", Duration.ofSeconds(80)));
        CoverCandidates offer = service.candidates("frankenstein");
        assertThat(offer.candidates()).hasSize(1);
        assertThat(offer.retryAfterSeconds()).isEqualTo(80);
        assertThatThrownBy(() -> service.prepare("frankenstein")).isInstanceOf(WikimediaBusyException.class);
        verify(covers, never()).save(any());
    }

    @Test
    void aMissCanBeRetriedAfterAMonth() {
        when(books.findWorkSlugs()).thenReturn(List.of("new", "miss", "approved", "rejected"));
        when(covers.workSlugs()).thenReturn(List.of("miss", "approved", "rejected"));
        when(covers.staleMisses(CLOCK.instant().minus(Duration.ofDays(30)))).thenReturn(List.of("miss"));
        assertThat(service.pending()).containsExactly("miss", "new");
    }

    @Test
    void onlyMuseumUrlsMatchingTheirSignedSourceAreAccepted() {
        String met = "https://images.metmuseum.org/CRDImages/dp/web-large/DP123.jpg";
        String page = "https://www.metmuseum.org/art/collection/search/123";
        String chicago =
                "https://huggingface.co/datasets/bruel/aic-artworks/resolve/84b4ee9d510308afaed96db84e03ee10d66f9f43/images/3/123.jpg";
        String object = "https://www.artic.edu/artworks/123";
        assertThat(CoverSource.allowed(museum(page, met, "The Met Open Access")))
                .isTrue();
        assertThat(CoverSource.allowed(museum(object, chicago, "Art Institute of Chicago Open Access")))
                .isTrue();
        assertThat(CoverSource.allowed(
                        museum(object, chicago.replace("123.jpg", "124.jpg"), "Art Institute of Chicago Open Access")))
                .isFalse();
        assertThat(CoverSource.allowed(museum(page, met.replace(".org/", ".org.example.com/"), "The Met Open Access")))
                .isFalse();
        assertThat(CoverSource.allowed(museum(object, met, "The Met Open Access")))
                .isFalse();
    }

    private static CoverCandidate museum(String page, String url, String basis) {
        return new CoverCandidate("Art", page, url, "image/jpeg", "Artist", "CC0", basis, "Painting");
    }

    @Test
    void theFinalWriteCannotTakeAnotherWorksArtOrClearAnApproval() {
        WorkCover existing = new WorkCover();
        existing.setStatus(CoverStatus.APPROVED);
        when(covers.findById("frankenstein")).thenReturn(Optional.of(existing));
        assertThatThrownBy(() -> service.decide(new CoverDecision("frankenstein", null, 50, 50, "empty", "plan")))
                .isInstanceOf(IllegalArgumentException.class);
        WorkCover duplicate = new WorkCover();
        duplicate.setWorkSlug("another");
        duplicate.setSourcePageUrl("used");
        when(covers.taken("used", "another")).thenReturn(true);
        assertThatThrownBy(() -> new CoverStore(covers).save(duplicate)).isInstanceOf(IllegalArgumentException.class);
        verify(covers, never()).save(any());
    }

    @Test
    void movingTheCropKeepsTheSameArtworkButCannotIntroduceADuplicate() {
        WorkCover current = new WorkCover();
        current.setWorkSlug("frankenstein");
        current.setStatus(CoverStatus.APPROVED);
        current.setImage(new byte[] {1, 2});
        current.setSourcePageUrl("plate");
        current.setArtist("Holst");
        when(covers.findById("frankenstein")).thenReturn(Optional.of(current));
        when(covers.taken("plate", "frankenstein")).thenReturn(true);
        WorkCover crop = new WorkCover();
        crop.setWorkSlug("frankenstein");
        crop.setStatus(CoverStatus.APPROVED);
        crop.setImage(new byte[] {1, 2});
        crop.setSourcePageUrl("plate");
        crop.setFocusX(50);
        crop.setFocusY(5);
        crop.setCheckedAt(CLOCK.instant());
        CoverStore store = new CoverStore(covers);
        assertThat(store.save(crop)).isEqualTo(CoverStatus.APPROVED);
        verify(covers).save(current);
        assertThat(current.getArtist()).isEqualTo("Holst");
        assertThat(current.getFocusX()).isEqualTo(50);
        assertThat(current.getFocusY()).isEqualTo(5);
        assertThat(current.getCheckedAt()).isEqualTo(CLOCK.instant());

        crop.setImage(new byte[] {3});
        assertThatThrownBy(() -> store.save(crop)).isInstanceOf(IllegalArgumentException.class);
        crop.setImage(current.getImage());
        current.setStatus(CoverStatus.REJECTED);
        assertThatThrownBy(() -> store.save(crop)).isInstanceOf(IllegalArgumentException.class);
    }
}
