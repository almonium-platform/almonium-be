package com.almonium.learning.book.model.entity;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.enums.EditionSpelling;
import java.util.UUID;

public interface BookMiniProjection {
    UUID getId();

    String getEditionSlug();

    Language getLanguage();

    String getEditionType();

    String getLiteraryRegister();

    String getCefrLevel();

    String getSourceEditionSlug();

    String getEditionNote();

    VocabularyProfile getVocabulary();

    EditionSpelling getSpelling();

    BookSample getSample();
}
