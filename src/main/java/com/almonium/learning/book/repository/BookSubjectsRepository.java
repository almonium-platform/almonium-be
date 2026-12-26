package com.almonium.learning.book.repository;

import com.almonium.learning.book.model.entity.BookSubjects;
import java.util.Collection;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookSubjectsRepository extends JpaRepository<BookSubjects, String> {
    List<BookSubjects> findByWorkSlugIn(Collection<String> workSlugs);
}
