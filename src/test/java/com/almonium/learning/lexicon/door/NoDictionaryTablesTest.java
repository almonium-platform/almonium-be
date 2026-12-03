package com.almonium.learning.lexicon.door;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

/**
 * The dictionary is the almonium-lexicon service's, in a database this backend has no login to. No query here and
 * no change set names its schema: what the backend wants of the dictionary it asks through {@link Dictionary}.
 */
class NoDictionaryTablesTest {
    private static final Pattern IN_A_QUERY =
            Pattern.compile("\\b(from|join|into|update|table)\\s+lexicon\\.", Pattern.CASE_INSENSITIVE);
    private static final Pattern IN_A_CHANGE_SET =
            Pattern.compile("\\blexicon\\.[a-z_]+|schemaName:\\s*lexicon", Pattern.CASE_INSENSITIVE);

    @Test
    void noQueryReadsTheDictionarysSchema() throws IOException {
        assertThat(naming(Path.of("src", "main", "java"), IN_A_QUERY)).isEmpty();
    }

    @Test
    void noChangeSetTouchesTheDictionarysSchema() throws IOException {
        assertThat(naming(Path.of("src", "main", "resources", "db"), IN_A_CHANGE_SET))
                .isEmpty();
    }

    private static List<String> naming(Path root, Pattern pattern) throws IOException {
        try (Stream<Path> files = Files.walk(root)) {
            return files.filter(Files::isRegularFile)
                    .filter(file -> {
                        try {
                            return pattern.matcher(Files.readString(file)).find();
                        } catch (IOException exception) {
                            return false;
                        }
                    })
                    .map(Path::toString)
                    .toList();
        }
    }
}
