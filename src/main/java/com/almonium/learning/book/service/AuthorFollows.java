package com.almonium.learning.book.service;

import com.almonium.infra.notification.service.NotificationService;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.repository.AuthorStore;
import com.almonium.user.core.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthorFollows {
    private final LibraryDirectory directory;
    private final AuthorStore store;
    private final UserRepository users;
    private final NotificationService notifications;

    public List<String> following(UUID user) {
        return store.following(user);
    }

    @Transactional
    public void follow(UUID user, String person) {
        if (directory.visible().authors().stream().noneMatch(a -> person.equals(a.wikidataId())))
            throw new EntityNotFoundException("Author not on the shelf");
        store.follow(user, person);
    }

    @Transactional
    public void unfollow(UUID user, String person) {
        store.unfollow(user, person);
    }

    record NewOriginal(Book book) {}

    @EventListener
    public void published(NewOriginal event) {
        var book = event.book();
        String work = book.getWorkSlug();
        if (!store.firstRelease(work, book.getId())) return;
        var authors = directory.writers(Set.of(work)).get(work);
        var people = authors.stream().map(LibraryDirectory.Author::wikidataId).toList();
        var recipients = store.followers(people);
        if (recipients.isEmpty()) return;
        for (var user : users.findAllById(recipients))
            notifications.notifyOfAuthorBook(
                    user, book.getId(), book.getAuthor(), book.getTitle(), "/books/" + book.getEditionSlug());
    }
}
