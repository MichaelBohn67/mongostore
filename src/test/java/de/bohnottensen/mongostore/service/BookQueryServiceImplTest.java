package de.bohnottensen.mongostore.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import de.bohnottensen.mongostore.Model.Author;
import de.bohnottensen.mongostore.Model.Book;
import de.bohnottensen.mongostore.repository.BookRepository;
import de.bohnottensen.mongostore.service.impl.BookQueryServiceImpl;
import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

class BookQueryServiceImplTest {

    private final BookRepository repository = Mockito.mock(BookRepository.class);
    private final BookQueryService service = new BookQueryServiceImpl(repository);

    @Test
    @DisplayName("listBooks delegates to repository.findAll(pageable)")
    void listBooksDelegation() {
        Page<Book> expected = new PageImpl<>(java.util.List.of(), PageRequest.of(0, 20), 0);
        when(repository.findAll(any(Pageable.class))).thenReturn(expected);
        Page<Book> result = service.listBooks(PageRequest.of(0, 20));
        assertThat(result).isSameAs(expected);
        verify(repository).findAll(any(Pageable.class));
    }

    @Test
    @DisplayName("getBook delegates to repository.findById(isbn)")
    void getBookDelegation() {
        when(repository.findById("ISBN")).thenReturn(Optional.empty());
        assertThat(service.getBook("ISBN")).isEmpty();
        verify(repository).findById("ISBN");
    }

    @Test
    @DisplayName("save delegates to repository.save(book)")
    void saveDelegation() {
        Author a = new Author(null, "A", null);
        Book b = new Book("T", a, 1.0, 1, "I", "D");
        when(repository.save(b)).thenReturn(b);
        assertThat(service.save(b)).isSameAs(b);
        verify(repository).save(b);
    }
}
