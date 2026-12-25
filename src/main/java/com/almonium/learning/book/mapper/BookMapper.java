package com.almonium.learning.book.mapper;

import com.almonium.learning.book.dto.response.BookDetails;
import com.almonium.learning.book.dto.response.BookDto;
import com.almonium.learning.book.dto.response.BookLanguageVariant;
import com.almonium.learning.book.dto.response.TranslationOrderDto;
import com.almonium.learning.book.model.entity.Book;
import com.almonium.learning.book.model.entity.BookDetailsProjection;
import com.almonium.learning.book.model.entity.BookFavorite;
import com.almonium.learning.book.model.entity.BookMiniProjection;
import com.almonium.learning.book.model.entity.TranslationOrder;
import java.util.List;
import java.util.Optional;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface BookMapper {
    @Mapping(target = "bookId", source = "book.id")
    @Mapping(target = "bookTitle", source = "book.title")
    @Mapping(target = "bookAuthor", source = "book.author")
    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "bookEditionSlug", source = "book.editionSlug")
    @Mapping(target = "fulfilledBookId", source = "fulfilledBook.id")
    @Mapping(target = "fulfilledEditionSlug", source = "fulfilledBook.editionSlug")
    TranslationOrderDto toDto(TranslationOrder order);

    List<TranslationOrderDto> toOrderDtos(List<TranslationOrder> orders);

    @Mapping(target = "hasTranslation", ignore = true)
    @Mapping(target = "hasParallelTranslation", ignore = true)
    @Mapping(target = "isTranslation", ignore = true)
    @Mapping(target = "progressPercentage", ignore = true)
    @Mapping(target = "currentChapter", ignore = true)
    @Mapping(target = "place", ignore = true)
    @Mapping(target = "otherTitles", ignore = true)
    @Mapping(target = "hook", ignore = true)
    BookDto toDto(Book book);

    BookDto toDto(BookDetailsProjection book, List<String> otherTitles, boolean hasParallelTranslation, String hook);

    @Mapping(target = "aligned", ignore = true)
    BookLanguageVariant toDto(BookMiniProjection projection);

    List<BookLanguageVariant> toMiniDto(List<BookMiniProjection> projection);

    @Mapping(target = "hasParallelTranslation", ignore = true)
    @Mapping(target = "languageVariants", ignore = true)
    @Mapping(target = "favorite", ignore = true)
    @Mapping(target = "hook", ignore = true)
    @Mapping(target = "whyRead", ignore = true)
    BookDetails toDetailsDto(BookDetailsProjection book);

    // New method that handles languages too
    default BookDetails toDetailsDto(
            BookDetailsProjection book, List<BookLanguageVariant> languageVariants, Optional<BookFavorite> favorite) {
        BookDetails details = toDetailsDto(book);
        details.setLanguageVariants(languageVariants);
        favorite.ifPresent(fav -> details.setFavorite(true));
        return details;
    }

    List<BookDto> toBookDtos(List<Book> entities);
}
