package com.almonium.learning.lexicon.door;

import com.almonium.infra.stats.repository.LanguagePulseStore;
import com.almonium.learning.lexicon.repository.EntryReportStore;
import com.almonium.learning.lexicon.repository.SenseComparisonStore;
import com.almonium.learning.lexicon.service.SenseVersions;
import com.almonium.learning.play.repository.HigherLowerWordStore;
import com.almonium.learning.play.repository.SpellTheSoundStore;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Import;

/**
 * The dictionary of the test database for a sliced context: {@link LocalDictionary} and the queries behind it, bar
 * the lookup service and what it needs, which a flow test names for itself.
 */
@TestConfiguration
@Import({
    LocalDictionary.class,
    HigherLowerWordStore.class,
    SpellTheSoundStore.class,
    LanguagePulseStore.class,
    EntryReportStore.class,
    SenseComparisonStore.class,
    SenseVersions.class
})
public class LocalDictionaryParts {}
