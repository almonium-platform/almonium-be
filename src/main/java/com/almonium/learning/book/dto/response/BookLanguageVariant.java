package com.almonium.learning.book.dto.response;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.entity.BookSample;
import com.almonium.learning.book.model.entity.VocabularyProfile;
import com.almonium.learning.book.model.enums.EditionSpelling;
import java.util.UUID;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BookLanguageVariant {
    UUID id;
    String editionSlug;
    Language language;
    String editionType;
    String literaryRegister;
    String cefrLevel;
    String sourceEditionSlug;
    String editionNote;
    /** True when Studio can open this exact pair in parallel, relative to the requested edition. */
    boolean aligned;
    /** Null until the edition's words are counted; compare only with editions in the same language. */
    VocabularyProfile vocabulary;
    /** British, American or both, for an English text; null when it cannot be said. */
    EditionSpelling spelling;
    /** This level holds only the first chapter; null for a whole edition. */
    BookSample sample;

    public BookLanguageVariant(UUID id, String editionSlug, Language language) {
        this.id = id;
        this.editionSlug = editionSlug;
        this.language = language;
    }
}
