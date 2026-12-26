package com.almonium.learning.catalog.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.learning.catalog.service.LibraryCatalogSource.LibraryText;
import org.junit.jupiter.api.Test;

class UkrlibCatalogSourceTest {
    static final String TABLE = String.join(
            "\n",
            "tid\ttitle\tauthor\tauthor-birth\tauthor-death",
            "907\tКайдашева сім'я\tІван Нечуй-Левицький\t1838\t1918",
            "983\tХіба ревуть воли, як ясла повні?\tПанас Мирний\t1849\t1920",
            "\tБез номера\tНіхто\t1800\t1900",
            "12\t\tБез назви\t1800\t1900",
            "");

    @Test
    void aTextIsReferencedByTheSitesNumberAndCarriesItsAuthorsYears() {
        assertThat(UkrlibCatalogSource.parse(TABLE))
                .containsExactly(
                        new LibraryText("UKRLIB", "907", "Кайдашева сім'я", "Іван Нечуй-Левицький", "uk", 1838, 1918),
                        new LibraryText(
                                "UKRLIB", "983", "Хіба ревуть воли, як ясла повні?", "Панас Мирний", "uk", 1849, 1920),
                        new LibraryText("UKRLIB", "983", "Хіба ревуть воли", "Панас Мирний", "uk", 1849, 1920));
    }

    @Test
    void theTableInTheApplicationIsReadWholeAndEveryAuthorHasBothYears() {
        var texts = new UkrlibCatalogSource().fetch();

        assertThat(texts.stream().map(LibraryText::reference).distinct()).hasSizeGreaterThan(200);
        assertThat(texts).allSatisfy(text -> {
            assertThat(text.authorBirthYear()).isNotNull();
            // the site carries living authors too; none of theirs is in the table
            assertThat(text.authorDeathYear()).isNotNull().isLessThanOrEqualTo(1956);
        });
        assertThat(texts).contains(new LibraryText("UKRLIB", "76", "Місто", "Валер'ян Підмогильний", "uk", 1901, 1937));
    }
}
