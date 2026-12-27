package com.almonium.learning.book.service;

import com.almonium.learning.book.library.LibraryRead;
import com.almonium.learning.book.library.LibraryRead.Matches;
import com.almonium.learning.book.library.LibraryRead.Operation;
import com.almonium.learning.book.library.LibraryRead.Shelf;
import com.almonium.learning.book.library.LibraryReader;
import com.almonium.learning.book.repository.LocalLibraryStore;
import com.almonium.learning.catalog.dto.response.RankedWork;
import com.almonium.learning.rights.service.WorkRightsService;
import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

/** Check on use. Idle laptops do no work. A failed refresh cannot advance the version or partially replace a shelf. */
@Service
@Profile("local")
public class LocalLibrary {
    private final LibraryReader reader;
    private final LocalLibraryStore store;
    private final WorkRightsService rights;
    private final Clock clock;
    private final TransactionTemplate write;
    private Instant checkAt = Instant.MIN;
    private String version;

    public LocalLibrary(
            LibraryReader reader,
            LocalLibraryStore store,
            WorkRightsService rights,
            Clock clock,
            PlatformTransactionManager manager) {
        this.reader = reader;
        this.store = store;
        this.rights = rights;
        this.clock = clock;
        this.write = new TransactionTemplate(manager);
        // A read-only catalogue request can discover works whose IDs the next local want must reference.
        write.setPropagationBehavior(TransactionDefinition.PROPAGATION_REQUIRES_NEW);
    }

    public synchronized void refresh() {
        if (clock.instant().isBefore(checkAt)) return;
        try {
            var response = reader.read(new LibraryRead(Operation.SHELF, version, 0, 0, null, null), Shelf.class);
            if (response.getStatusCode() != HttpStatus.NO_CONTENT) {
                Shelf shelf = Objects.requireNonNull(response.getBody());
                String received = Objects.requireNonNull(response.getHeaders().getFirst("X-Library-Version"));
                write.executeWithoutResult(status -> store.replace(shelf));
                rights.reload();
                version = received;
            } else if (version == null) {
                throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Missing library snapshot");
            }
            checkAt = clock.instant().plusSeconds(30);
        } catch (RestClientException unavailable) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE, "Cannot check the published library", unavailable);
        }
    }

    public List<RankedWork> search(String folded, int limit) {
        return lookup(new LibraryRead(Operation.TITLES, folded, limit, 0, null, null));
    }

    public List<RankedWork> comingFree(int year, String country, int limit) {
        return lookup(new LibraryRead(Operation.COMING_FREE, country, limit, year, null, null));
    }

    public void work(UUID id) {
        lookup(new LibraryRead(Operation.WORK, null, 0, 0, id, null));
    }

    private List<RankedWork> lookup(LibraryRead request) {
        Matches matches;
        try {
            matches = Objects.requireNonNull(reader.read(request, Matches.class).getBody());
        } catch (RestClientException unavailable) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Catalogue unavailable", unavailable);
        }
        if (request.work() != null && "[]".equals(matches.works()))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Work not found");
        synchronized (this) {
            write.executeWithoutResult(status -> store.remember(matches, request.work()));
        }
        return matches.hits();
    }
}
