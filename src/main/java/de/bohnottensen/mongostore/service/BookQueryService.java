package de.bohnottensen.mongostore.service;

import de.bohnottensen.mongostore.Model.Book;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookQueryService {
    Page<Book> listBooks(Pageable pageable);
    Optional<Book> getBook(String isbn);
    Book save(Book book);
}
