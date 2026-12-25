package com.almonium.learning.book.repository;

import com.almonium.learning.book.model.entity.BookPitch;
import java.util.Collection;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookPitchRepository extends JpaRepository<BookPitch, BookPitch.Key> {
    List<BookPitch> findByIdLanguageAndIdWorkSlugIn(String language, Collection<String> workSlugs);
}
