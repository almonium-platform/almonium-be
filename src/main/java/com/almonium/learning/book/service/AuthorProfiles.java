package com.almonium.learning.book.service;

import com.almonium.learning.book.dto.response.AuthorCandidate;
import com.almonium.learning.book.repository.AuthorStore;
import com.almonium.learning.book.repository.AuthorStore.Profile;
import com.almonium.learning.book.repository.BookRepository;
import com.almonium.learning.book.service.LibraryDirectory.Author;
import com.almonium.learning.book.service.LibraryDirectory.AuthorShelf;
import com.almonium.learning.book.service.LibraryDirectory.Directory;
import com.almonium.learning.rights.model.entity.WorkRightsBlock;
import com.almonium.learning.rights.service.WorkRightsService;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthorProfiles {
    private final AuthorStore store;
    private final LibraryDirectory directory;
    private final BookRepository books;
    private final WorkRightsService rights;

    public Directory visible() {
        Directory visible = directory.visible();
        return new Directory(enrich(visible.authors()), visible.series());
    }

    public AuthorShelf authors() {
        AuthorShelf shelf = directory.visibleAuthors();
        return new AuthorShelf(enrich(shelf.authors()), shelf.titles());
    }

    private List<Author> enrich(List<Author> authors) {
        Map<String, Profile> profiles =
                store.profiles().stream().collect(Collectors.toMap(Profile::person, Function.identity()));
        return authors.stream()
                .map(a -> enrich(a, profiles.get(a.wikidataId())))
                .toList();
    }

    static Author enrich(Author author, Profile profile) {
        if (profile == null) return author;
        boolean written = author.guide().isBlank()
                && profile.guide() != null
                && !profile.guide().isBlank();
        boolean portrait = author.portrait() == null && profile.fileName() != null;
        return new Author(
                author.slug(),
                author.name(),
                author.wikidataId(),
                author.aliases(),
                written ? introduction(author.description(), profile.biography()) : author.description(),
                written ? profile.guide() : author.guide(),
                portrait ? profile.fileName() : author.portrait(),
                portrait ? profile.credit() : author.credit(),
                author.works());
    }

    private static String introduction(String dates, String biography) {
        if (dates.isBlank()) return biography;
        // Studio may give the years in prose or use a different dash from the catalogue.
        List<String> numbers = List.of(biography.split("\\D+"));
        return numbers.containsAll(List.of(dates.split("–"))) ? biography : dates + " · " + biography;
    }

    /** Called by Studio's quarter-hour pass. A retry gets the same facts even if another book arrived. */
    @Transactional
    public AuthorCandidate next() {
        List<Author> published = directory
                .build(books.findAll().stream()
                        .filter(b -> !rights.blockedCountries(b.getWorkSlug()).contains(WorkRightsBlock.EVERYWHERE))
                        .toList())
                .authors();
        List<String> pending = published.stream()
                .filter(a -> a.wikidataId() != null && a.guide().isBlank())
                .map(Author::wikidataId)
                .toList();
        for (Author author : published) {
            if (author.wikidataId() != null
                    && (author.portrait() == null || author.guide().isBlank()))
                store.register(new AuthorCandidate(author.wikidataId(), author.name(), author.description()));
        }
        return store.lease(pending);
    }

    @Transactional
    public void keep(String person, String bio, String tip) {
        // A mirror may receive the answer before its first pass.
        store.register(new AuthorCandidate(person, "", ""));
        store.introduce(person, bio, tip);
    }

    public byte[] portrait(String file) {
        return store.portrait(file);
    }
}
