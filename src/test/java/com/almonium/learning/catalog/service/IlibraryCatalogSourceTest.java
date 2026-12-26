package com.almonium.learning.catalog.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.learning.catalog.service.LibraryCatalogSource.LibraryText;
import org.junit.jupiter.api.Test;

class IlibraryCatalogSourceTest {
    static final String TABLE = String.join(
            "\n",
            "text\ttitle\tauthor\tauthor-birth\tauthor-death",
            "1199\tБратья Карамазовы\tФедор Михайлович Достоевский\t1821\t1881",
            "1070/p.3\tТарас Бульба\tНиколай Васильевич Гоголь\t1809\t1852",
            "1088/p.16\tМайская ночь, или утопленница\tНиколай Васильевич Гоголь\t1809\t1852",
            "author/gogol\tНе текст\tНиколай Васильевич Гоголь\t1809\t1852",
            "12\t\tБез названия\t1800\t1900",
            "");

    @Test
    void aTextIsTheSitesNumberOrThePageOfACollectionItsPartStartsOn() {
        String gogol = "Николай Васильевич Гоголь";
        assertThat(IlibraryCatalogSource.parse(TABLE))
                .containsExactly(
                        new LibraryText(
                                "ILIBRARY",
                                "1199",
                                "Братья Карамазовы",
                                "Федор Михайлович Достоевский",
                                "ru",
                                1821,
                                1881),
                        new LibraryText("ILIBRARY", "1070/p.3", "Тарас Бульба", gogol, "ru", 1809, 1852),
                        new LibraryText(
                                "ILIBRARY", "1088/p.16", "Майская ночь, или утопленница", gogol, "ru", 1809, 1852),
                        new LibraryText("ILIBRARY", "1088/p.16", "Майская ночь", gogol, "ru", 1809, 1852));
    }

    @Test
    void theTableInTheApplicationIsReadWholeAndEveryAuthorHasBothYears() {
        var texts = new IlibraryCatalogSource().fetch();

        assertThat(texts.stream().map(LibraryText::reference).distinct()).hasSizeGreaterThan(1000);
        assertThat(texts).allSatisfy(text -> {
            assertThat(text.authorBirthYear()).isNotNull();
            // the site carries authors still protected everywhere; none of theirs is in the table
            assertThat(text.authorDeathYear()).isNotNull().isLessThanOrEqualTo(1955);
        });
        assertThat(texts)
                .contains(
                        new LibraryText("ILIBRARY", "96", "Отцы и дети", "Иван Сергеевич Тургенев", "ru", 1818, 1883));
    }
}
