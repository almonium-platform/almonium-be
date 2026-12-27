package com.almonium.learning.book.service;

import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.catalog.model.CatalogAuthor;
import com.almonium.learning.catalog.model.entity.CatalogWork;
import com.almonium.learning.catalog.repository.CatalogStore;
import com.almonium.learning.catalog.repository.CatalogWorkRepository;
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

    public record Series(String slug, String name, String order, List<String> works) {}

    public record Directory(List<Author> authors, List<Series> series) {}

    private final BookRepository books;
    private final ReadingRights rights;
    private final CatalogWorkRepository catalog;
    private final CatalogStore store;
    private final Map<String, Author> people = new HashMap<>();
    private final Map<String, List<Author>> credits = new HashMap<>();
    private final List<Series> curated = new ArrayList<>();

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
        for (String[] row : rows("series"))
            curated.add(new Series(row[0], row[1], row[2], List.of(row[3].split("[|]"))));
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
        return build(rights.readable(books.findAll(), Book::getWorkSlug));
    }

    Directory build(List<Book> editions) {
        Map<String, List<Book>> works =
                editions.stream().collect(Collectors.groupingBy(Book::getWorkSlug, TreeMap::new, Collectors.toList()));
        if (works.isEmpty()) return new Directory(List.of(), List.of());
        List<CatalogWork> linked = catalog.findByWorkSlugIn(works.keySet());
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
        return new Directory(authors, series(works.keySet(), linked));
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

    private List<Series> series(Set<String> available, List<CatalogWork> linked) {
        List<Series> result = new ArrayList<>();
        Set<String> edited = new HashSet<>();
        for (Series s : curated) {
            edited.addAll(s.works());
            List<String> visible =
                    s.works().stream().filter(available::contains).toList();
            if (visible.size() > 1) result.add(new Series(s.slug(), s.name(), s.order(), visible));
        }
        var refs = store.seriesOf(linked.stream().map(CatalogWork::getId).toList());
        var groups = linked.stream()
                .filter(w -> refs.containsKey(w.getId()) && !edited.contains(w.getWorkSlug()))
                .collect(Collectors.groupingBy(w -> refs.get(w.getId()).id(), TreeMap::new, Collectors.toList()));
        groups.forEach((id, members) -> {
            String title = refs.get(members.getFirst().getId()).title();
            List<String> slugs = members.stream()
                    .sorted(Comparator.comparingDouble((CatalogWork w) ->
                                    position(refs.get(w.getId()).position()))
                            .thenComparing(CatalogWork::getPublicationYear, Comparator.nullsLast(Integer::compareTo))
                            .thenComparing(CatalogWork::getWorkSlug))
                    .map(CatalogWork::getWorkSlug)
                    .distinct()
                    .toList();
            if (title != null && slugs.size() > 1)
                result.add(new Series(id.toLowerCase(Locale.ROOT), title, "catalog", slugs));
        });
        return result;
    }

    // Series ordinals are free text. Match the catalogue's numeric ordering, with labels last.
    static double position(String value) {
        if (value == null || value.isEmpty() || value.length() > 32) return Double.POSITIVE_INFINITY;
        boolean decimal = false;
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c >= '0' && c <= '9') continue;
            if (c != '.' || decimal || i == 0 || i == value.length() - 1) return Double.POSITIVE_INFINITY;
            decimal = true;
        }
        return Double.parseDouble(value);
    }
}
