package com.almonium.learning.book.service;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.catalog.model.CatalogAuthor;
import com.almonium.learning.catalog.model.entity.CatalogWork;
import com.almonium.learning.catalog.repository.CatalogStore;
import com.almonium.learning.catalog.repository.CatalogWorkRepository;
import com.almonium.learning.rights.model.RightsStatus;
import com.almonium.learning.rights.service.ReadingRights;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** An author belongs to a work. The bylines of its editions remain searchable in their own languages. */
@Service
public class LibraryDirectory {
    public record Author(
            String slug,
            String name,
            String wikidataId,
            Set<String> aliases,
            String description,
            String guide,
            String portrait,
            String credit,
            List<String> works) {}

    public record Volume(String workSlug, UUID catalogWorkId, String title, boolean requestable) {}

    public record Series(String slug, String name, String order, List<String> works, List<Volume> volumes) {}

    private record Entry(String id, String slug) {
        static Entry parse(String value) {
            int separator = value.indexOf(':');
            return separator < 0
                    ? new Entry(value, null)
                    : new Entry(value.substring(0, separator), value.substring(separator + 1));
        }
    }

    private record Sequence(String slug, String name, String order, List<Entry> entries) {}

    public record Directory(List<Author> authors, List<Series> series) {}

    public record Title(String workSlug, String title, Language language, String editionType) {}

    public record AuthorShelf(List<Author> authors, List<Title> titles) {}

    private final BookRepository books;
    private final ReadingRights rights;
    private final CatalogWorkRepository catalog;
    private final CatalogStore store;
    private final Map<String, Author> people = new HashMap<>();
    private final Map<String, List<Author>> credits = new HashMap<>();
    private final List<Sequence> curated = new ArrayList<>();
    /** Reading advice for a series whose books and name come from the catalogue, which knows no order. */
    private final Map<String, String> advice = new HashMap<>();

    public LibraryDirectory(
            BookRepository books, ReadingRights rights, CatalogWorkRepository catalog, CatalogStore store) {
        this.books = books;
        this.rights = rights;
        this.catalog = catalog;
        this.store = store;
        for (String[] row : rows("authors")) {
            String photo = row[6].equals("-")
                    ? null
                    : row[0]
                            + (new ClassPathResource("library/portraits/" + row[0] + ".jpg").exists()
                                    ? ".jpg"
                                    : ".png");
            Author person = new Author(
                    Slugs.slugify(row[1]),
                    row[1],
                    row[0],
                    row[2].isBlank() ? Set.of() : Set.of(row[2].split("[|]")),
                    row[4],
                    row[5],
                    photo,
                    photo == null ? null : row[6],
                    List.of());
            people.put(row[0], person);
            for (String work : row[3].split("[|]"))
                credits.computeIfAbsent(work, k -> new ArrayList<>()).add(person);
        }
        for (String[] row : rows("series")) {
            if (row[3].isBlank()) {
                advice.put(row[0], row[2]);
                continue;
            }
            curated.add(new Sequence(
                    row[0],
                    row[1],
                    row[2],
                    java.util.Arrays.stream(row[3].split("[|]"))
                            .map(Entry::parse)
                            .toList()));
        }
    }

    static List<String[]> rows(String file) {
        try {
            return new ClassPathResource("library/" + file + ".tsv")
                    .getContentAsString(StandardCharsets.UTF_8)
                    .lines()
                    .map(line -> line.split("\\t", -1))
                    .toList();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Transactional(readOnly = true)
    public Directory visible() {
        return build(rights.readable(books.findShelfBy(), Book::getWorkSlug));
    }

    /** The author filters need titles and languages, without loading the full public shelf or resolving series. */
    @Transactional(readOnly = true)
    public AuthorShelf visibleAuthors() {
        var editions = rights.readable(books.findShelfBy(), Book::getWorkSlug);
        var works = byWork(editions);
        if (works.isEmpty()) return new AuthorShelf(List.of(), List.of());
        var titles = editions.stream()
                .map(b -> new Title(b.getWorkSlug(), b.getTitle(), b.getLanguage(), b.getEditionType()))
                .distinct()
                .toList();
        return new AuthorShelf(authors(works, catalog.findByWorkSlugIn(works.keySet())), titles);
    }

    private static Map<String, List<Book>> byWork(List<Book> editions) {
        return editions.stream().collect(Collectors.groupingBy(Book::getWorkSlug, TreeMap::new, Collectors.toList()));
    }

    Directory build(List<Book> editions) {
        var works = byWork(editions);
        if (works.isEmpty()) return new Directory(List.of(), List.of());
        List<CatalogWork> linked = catalog.findByWorkSlugIn(works.keySet());
        return new Directory(authors(works, linked), series(works.keySet(), linked));
    }

    private List<Author> authors(Map<String, List<Book>> works, List<CatalogWork> linked) {
        Map<String, List<Author>> byWork = writers(works.keySet(), linked);
        Map<Author, List<String>> bibliography = new HashMap<>();
        works.forEach((slug, variants) -> {
            List<Author> writers = byWork.get(slug);
            if (writers.isEmpty()) {
                // A byline alone cannot disambiguate namesakes. Keep unlinked credits scoped to their work.
                String name = variants.stream()
                        .sorted(Comparator.comparing(b -> !"original".equals(b.getEditionType())))
                        .map(Book::getAuthor)
                        .filter(Objects::nonNull)
                        .filter(s -> !s.isBlank())
                        .findFirst()
                        .orElse(null);
                if (name != null)
                    writers = List.of(new Author("by-" + slug, name, null, Set.of(), "", "", null, null, List.of()));
            }
            for (Author author : writers)
                bibliography.computeIfAbsent(author, k -> new ArrayList<>()).add(slug);
        });
        List<Author> authors = new ArrayList<>();
        bibliography.forEach((a, titles) -> {
            Set<String> aliases = new TreeSet<>(a.aliases());
            titles.stream()
                    .flatMap(t -> works.get(t).stream())
                    .map(Book::getAuthor)
                    .filter(Objects::nonNull)
                    .forEach(aliases::add);
            aliases.remove(a.name());
            authors.add(new Author(
                    a.slug(),
                    a.name(),
                    a.wikidataId(),
                    aliases,
                    a.description(),
                    a.guide(),
                    a.portrait(),
                    a.credit(),
                    titles));
        });
        authors.sort(Comparator.comparing(Author::slug));
        return authors;
    }

    Map<String, List<Author>> writers(Set<String> slugs) {
        return writers(slugs, catalog.findByWorkSlugIn(slugs));
    }

    private Map<String, List<Author>> writers(Set<String> slugs, List<CatalogWork> linked) {
        Map<String, List<CatalogWork>> matches =
                linked.stream().collect(Collectors.groupingBy(CatalogWork::getWorkSlug));
        Map<String, Author> identities = new HashMap<>(people);
        Map<String, List<Author>> result = new HashMap<>();
        for (String slug : slugs) {
            List<Author> writers = credits.get(slug);
            if (writers == null) {
                writers = matches.getOrDefault(slug, List.of()).stream()
                        .flatMap(w -> w.getAuthors().stream())
                        .filter(a -> a.wikidataId() != null && a.name() != null)
                        .map(a -> identities.computeIfAbsent(a.wikidataId(), id -> identify(a)))
                        .distinct()
                        .toList();
            }
            result.put(slug, writers);
        }
        return result;
    }

    private Author identify(CatalogAuthor author) {
        String id = author.wikidataId();
        String dates =
                author.birthYear() == null ? "" : author.birthYear() + "–" + Objects.toString(author.deathYear(), "");
        return new Author(id.toLowerCase(Locale.ROOT), author.name(), id, Set.of(), dates, "", null, null, List.of());
    }

    List<String> curatedIds() {
        return curated.stream()
                .flatMap(s -> s.entries().stream())
                .map(Entry::id)
                .toList();
    }

    private List<Series> series(Set<String> available, List<CatalogWork> linked) {
        List<Series> result = new ArrayList<>();
        Set<String> edited = new HashSet<>();
        var ids = curatedIds();
        var known =
                catalog.findByWikidataIdIn(ids).stream().collect(Collectors.toMap(CatalogWork::getWikidataId, w -> w));
        for (Sequence s : curated) {
            List<Volume> volumes = new ArrayList<>();
            for (Entry entry : s.entries()) {
                CatalogWork w = known.get(entry.id());
                if (entry.slug() != null && available.contains(entry.slug())) {
                    edited.add(entry.slug());
                    volumes.add(new Volume(entry.slug(), null, null, false));
                } else if (w != null) {
                    if (w.getWorkSlug() != null) edited.add(w.getWorkSlug());
                    addVolume(volumes, available, w.getWorkSlug(), w.getId(), w.getTitle(), w.getProductionStatus());
                }
            }
            addSeries(result, s.slug(), s.name(), s.order(), volumes);
        }
        var refs = store.seriesOf(linked.stream().map(CatalogWork::getId).toList());
        var groups = linked.stream()
                .filter(w -> refs.containsKey(w.getId()) && !edited.contains(w.getWorkSlug()))
                .collect(Collectors.groupingBy(w -> refs.get(w.getId()).id(), TreeMap::new, Collectors.toList()));
        groups.forEach((id, members) -> {
            String title = refs.get(members.getFirst().getId()).title();
            var slugs = members.stream().map(CatalogWork::getWorkSlug).collect(Collectors.toSet());
            if (title == null || slugs.size() < 2) return;
            List<Volume> volumes = new ArrayList<>();
            // The catalogue already sorts numeric positions, then publication year and title.
            for (var hit : store.seriesMembers(id)) {
                addVolume(volumes, slugs, hit.workSlug(), hit.id(), hit.title(), hit.productionStatus());
            }
            String slug = id.toLowerCase(Locale.ROOT);
            addSeries(result, slug, title, advice.getOrDefault(slug, "catalog"), volumes);
        });
        return result;
    }

    private static void addVolume(
            List<Volume> volumes, Set<String> available, String slug, UUID id, String title, RightsStatus status) {
        if (slug == null) volumes.add(new Volume(null, id, title, status != RightsStatus.PROTECTED));
        else if (available.contains(slug)) volumes.add(new Volume(slug, null, null, false));
    }

    private static void addSeries(List<Series> result, String slug, String name, String order, List<Volume> volumes) {
        var sequence = volumes.stream().distinct().toList();
        var works =
                sequence.stream().map(Volume::workSlug).filter(Objects::nonNull).toList();
        if (!works.isEmpty() && sequence.size() > 1) result.add(new Series(slug, name, order, works, sequence));
    }
}
