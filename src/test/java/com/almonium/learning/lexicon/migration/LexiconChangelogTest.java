package com.almonium.learning.lexicon.migration;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.yaml.snakeyaml.Yaml;

/**
 * The two changelogs keep apart, and the dictionary's only adds.
 *
 * <p>The dictionary is read by more than the code that ships a change to it: the other slot for the length of a
 * rollout, and other backends once it is a service of its own. So a change set of the dictionary reaches data that
 * code of before still reads and writes: a dropped column or a renamed table breaks it, and a column that must be
 * filled refuses its writes. Such a change is made in two releases, and the second, which removes what nothing
 * reads any more, is named in {@link #REMOVES_WHAT_NOTHING_READS} with the release that stopped reading it.
 */
class LexiconChangelogTest {
    static final Path RESOURCES = Path.of("src/main/resources");
    static final Path MASTER = RESOURCES.resolve("db/changelog/db.changelog-master.yaml");
    static final Path LEXICON = RESOURCES.resolve("db/changelog/db.changelog-lexicon.yaml");
    static final Path NEW_LEXICON_FILES = RESOURCES.resolve("db/changelog/changes/lexicon");

    /** The environment's change sets that may name the lexicon: they make the schema and hand its history over. */
    static final Set<String> HANDS_THE_LEXICON_OVER =
            Set.of("db/changelog/changes/patches/20261203-lexicon-own-changelog.yaml");

    /** Change set id to the reason it may remove: the release since which nothing reads what it drops. */
    static final Map<String, String> REMOVES_WHAT_NOTHING_READS = Map.of();

    static final Set<String> REMOVING_CHANGES = Set.of(
            "dropTable",
            "dropColumn",
            "dropView",
            "renameTable",
            "renameColumn",
            "renameView",
            "modifyDataType",
            "addNotNullConstraint",
            "delete");
    static final Pattern REMOVING_SQL = Pattern.compile(
            "\\b(drop\\s+(table|column|schema|view|function|type)|rename\\s+(to|column)|alter\\s+column\\s+\\S+\\s+(set\\s+data\\s+)?type"
                    + "|set\\s+not\\s+null|truncate|delete\\s+from)\\b",
            Pattern.CASE_INSENSITIVE);
    static final Pattern NAMES_THE_LEXICON =
            Pattern.compile("(?m)^\\s*\\w*[sS]chemaName:\\s*lexicon\\b|\\blexicon\\.[a-z_]+");

    @Test
    void anEnvironmentsChangelogLeavesTheDictionaryAlone() throws IOException {
        for (String file : included(MASTER)) {
            if (HANDS_THE_LEXICON_OVER.contains(file)) {
                continue;
            }
            String text = withoutComments(Files.readString(RESOURCES.resolve(file)));
            assertThat(NAMES_THE_LEXICON.matcher(text).find())
                    .as("%s changes the lexicon schema; it belongs in db.changelog-lexicon.yaml", file)
                    .isFalse();
        }
    }

    @Test
    void everyNewFileOfTheDictionaryIsIncludedAndNoFileIsInBothChangelogs() throws IOException {
        List<String> lexicon = included(LEXICON);
        try (Stream<Path> files = Files.list(NEW_LEXICON_FILES)) {
            assertThat(files.map(file -> RESOURCES.relativize(file).toString().replace('\\', '/')))
                    .allSatisfy(file -> assertThat(lexicon).contains(file));
        }
        assertThat(included(MASTER)).doesNotContainAnyElementsOf(lexicon);
    }

    @Test
    void aNewChangeSetOfTheDictionaryOnlyAddsAndNamesItsSchema() throws IOException {
        try (Stream<Path> files = Files.list(NEW_LEXICON_FILES)) {
            for (Path file : files.toList()) {
                for (Map<String, Object> changeSet : changeSets(file)) {
                    String id = String.valueOf(changeSet.get("id"));
                    for (Map<String, Object> change : changes(changeSet)) {
                        String type = change.keySet().iterator().next();
                        Map<String, Object> body = body(change.get(type));
                        assertThat(tableSchemas(body))
                                .as(
                                        "%s, %s: a table without schemaName lands in the schema of whichever environment ran it",
                                        id, type)
                                .allMatch("lexicon"::equals);
                        if (REMOVES_WHAT_NOTHING_READS.containsKey(id)) {
                            continue;
                        }
                        assertThat(REMOVING_CHANGES)
                                .as("%s removes or tightens what the older release may still use", id)
                                .doesNotContain(type);
                        if ("sql".equals(type)) {
                            assertThat(REMOVING_SQL
                                            .matcher(String.valueOf(body.get("sql")))
                                            .find())
                                    .as("%s removes or tightens what the older release may still use", id)
                                    .isFalse();
                        }
                        if ("addColumn".equals(type)) {
                            assertThat(columnsThatMustBeFilled(body))
                                    .as("%s adds a column the older release would have to fill", id)
                                    .isEmpty();
                        }
                    }
                }
            }
        }
    }

    private static List<String> included(Path changelog) throws IOException {
        List<String> files = new ArrayList<>();
        for (Object entry : entries(changelog)) {
            if (body(entry).get("include") instanceof Map<?, ?> include) {
                files.add(String.valueOf(include.get("file")));
            }
        }
        return files;
    }

    private static List<Map<String, Object>> changeSets(Path changelog) throws IOException {
        List<Map<String, Object>> changeSets = new ArrayList<>();
        for (Object entry : entries(changelog)) {
            if (body(entry).get("changeSet") != null) {
                changeSets.add(body(body(entry).get("changeSet")));
            }
        }
        return changeSets;
    }

    private static List<?> entries(Path changelog) throws IOException {
        Map<String, Object> document = new Yaml().load(Files.readString(changelog));
        return (List<?>) document.get("databaseChangeLog");
    }

    private static List<Map<String, Object>> changes(Map<String, Object> changeSet) {
        List<Map<String, Object>> changes = new ArrayList<>();
        for (Object change : (List<?>) changeSet.get("changes")) {
            changes.add(body(change));
        }
        return changes;
    }

    /** The schema given for every table a change names; a table named without one is reported as "none". */
    private static List<String> tableSchemas(Map<String, Object> change) {
        List<String> schemas = new ArrayList<>();
        Map<String, String> schemaKeyOfTableKey = Map.of(
                "tableName", "schemaName",
                "baseTableName", "baseTableSchemaName",
                "referencedTableName", "referencedTableSchemaName");
        schemaKeyOfTableKey.forEach((table, schema) -> {
            if (change.containsKey(table)) {
                schemas.add(String.valueOf(change.getOrDefault(schema, "none")));
            }
        });
        return schemas;
    }

    private static List<String> columnsThatMustBeFilled(Map<String, Object> addColumn) {
        List<String> columns = new ArrayList<>();
        for (Object entry : (List<?>) addColumn.get("columns")) {
            Map<String, Object> column = body(body(entry).get("column"));
            boolean required =
                    Boolean.FALSE.equals(body(column.get("constraints")).get("nullable"));
            boolean defaulted = column.keySet().stream().anyMatch(key -> key.startsWith("defaultValue"));
            if (required && !defaulted) {
                columns.add(String.valueOf(column.get("name")));
            }
        }
        return columns;
    }

    private static String withoutComments(String yaml) {
        // a change set's comment may speak of the dictionary; only its changes count
        return yaml.replaceAll("(?ms)^\\s*comment: >-\\n.*?(?=^\\s*(preConditions|changes):)", "");
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> body(Object node) {
        return node instanceof Map<?, ?> map ? (Map<String, Object>) map : Map.of();
    }
}
