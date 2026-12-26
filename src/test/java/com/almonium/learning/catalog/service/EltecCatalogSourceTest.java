package com.almonium.learning.catalog.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.learning.catalog.service.LibraryCatalogSource.LibraryText;
import org.junit.jupiter.api.Test;

class EltecCatalogSourceTest {
    static final String FOLDER = "https://raw.githubusercontent.com/COST-ELTeC/ELTeC-ukr/master/level1/";
    static final String TABLE = String.join(
            "\n",
            "corpus-id\tfilename\txmlid\tauthor-name\ttitle\tauthor-birth\tauthor-death\tauthor-gender"
                    + "\tauthor-ids\treference-year\tlanguage\tnumwords",
            "ELTeC-ukr\tUKR18571_KulishChornaRada\tUKR18571\tКуліш, Пантелеймон\tЧорна рада, хроніка 1663 року"
                    + "\t1819\t1897\tM\tviaf:62360468\t1857\tuk\t51378",
            "ELTeC-ukr\tUKR18621_VovchokInstytutka\tUKR18621\tВовчок, Марко [Марія Вілінська]\tІнститутка"
                    + "\t1833\t1907\tF\tNA\t1862\tuk\t11695",
            "ELTeC-ukr\tUKR18993_LevytskyiHetmanIvanVyhovskyi\tUKR18993\tNA"
                    + "\tГетьман Іван Виговський. Історична повість\t1837\t1918\tM\tNA\t1899\tuk\t82525",
            "ELTeC-ukr\t\tUKR00000\tНіхто\tБез файлу\t1800\t1900\tM\tNA\t1850\tuk\t1",
            "");

    @Test
    void aNovelIsReferencedByItsFileAndCarriesItsAuthorsYears() {
        var texts = EltecCatalogSource.parse(TABLE, FOLDER);

        assertThat(texts)
                .containsExactly(
                        new LibraryText(
                                "ELTEC",
                                FOLDER + "UKR18571_KulishChornaRada.xml",
                                "Чорна рада, хроніка 1663 року",
                                "Пантелеймон Куліш",
                                "uk",
                                1819,
                                1897),
                        new LibraryText(
                                "ELTEC",
                                FOLDER + "UKR18571_KulishChornaRada.xml",
                                "Чорна рада",
                                "Пантелеймон Куліш",
                                "uk",
                                1819,
                                1897),
                        new LibraryText(
                                "ELTEC",
                                FOLDER + "UKR18621_VovchokInstytutka.xml",
                                "Інститутка",
                                "Марко Вовчок",
                                "uk",
                                1833,
                                1907),
                        // the table names no author here ("NA"), only the years
                        new LibraryText(
                                "ELTEC",
                                FOLDER + "UKR18993_LevytskyiHetmanIvanVyhovskyi.xml",
                                "Гетьман Іван Виговський. Історична повість",
                                "",
                                "uk",
                                1837,
                                1918),
                        new LibraryText(
                                "ELTEC",
                                FOLDER + "UKR18993_LevytskyiHetmanIvanVyhovskyi.xml",
                                "Гетьман Іван Виговський.",
                                "",
                                "uk",
                                1837,
                                1918));
    }

    @Test
    void aTitleIsOfferedWholeAndWithoutWhatKindOfBookItIs() {
        assertThat(EltecCatalogSource.titles("Земля. Оповідання")).containsExactly("Земля. Оповідання", "Земля.");
        assertThat(EltecCatalogSource.titles("Хіба ревуть воли, як ясла повні? Роман з народнього життя"))
                .containsExactly(
                        "Хіба ревуть воли, як ясла повні? Роман з народнього життя",
                        "Хіба ревуть воли, як ясла повні?",
                        "Хіба ревуть воли");
        assertThat(EltecCatalogSource.titles("Хвора душа (споминки баби Оришки Прядчихи)"))
                .containsExactly("Хвора душа (споминки баби Оришки Прядчихи)", "Хвора душа");
        assertThat(EltecCatalogSource.titles("Тіні забутих предків.")).containsExactly("Тіні забутих предків.");
        assertThat(EltecCatalogSource.titles("Vittoria Accorombona")).containsExactly("Vittoria Accorombona");
    }

    @Test
    void anAuthorIsNamedAsTheBookWasSignedGivenNameFirst() {
        assertThat(EltecCatalogSource.author("Вовчок, Марко [Марія Вілінська]")).isEqualTo("Марко Вовчок");
        assertThat(EltecCatalogSource.author("Arnim, Bettina von")).isEqualTo("Bettina von Arnim");
        assertThat(EltecCatalogSource.author("")).isEmpty();
    }

    @Test
    void anEmptyTableHasNoNovels() {
        assertThat(EltecCatalogSource.parse("", FOLDER)).isEmpty();
    }
}
