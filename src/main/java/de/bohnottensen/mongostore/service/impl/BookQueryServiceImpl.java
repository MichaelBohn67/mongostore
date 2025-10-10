package de.bohnottensen.mongostore.service.impl;

import de.bohnottensen.mongostore.Model.Book;
import de.bohnottensen.mongostore.repository.BookRepository;
import de.bohnottensen.mongostore.service.BookQueryService;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class BookQueryServiceImpl implements BookQueryService {

    private final BookRepository bookRepository;

    public BookQueryServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Page<Book> listBooks(Pageable pageable) {
        return bookRepository.findAll(pageable);
    }

    @Override
    public Optional<Book> getBook(String isbn) {
        return bookRepository.findById(isbn);
    }

    @Override
    public Book save(Book book) {
        return bookRepository.save(book);
    }
}
