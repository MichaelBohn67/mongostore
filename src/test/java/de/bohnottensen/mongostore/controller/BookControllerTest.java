package de.bohnottensen.mongostore.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import de.bohnottensen.mongostore.Model.Author;
import de.bohnottensen.mongostore.Model.Book;
import de.bohnottensen.mongostore.service.BookQueryService;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(controllers = BookController.class)
class BookControllerTest {

    @Autowired MockMvc mockMvc;

    @Autowired BookQueryService bookQueryService;

    @TestConfiguration
    static class TestConfig {
        @Bean
        BookQueryService bookQueryService() {
            return Mockito.mock(BookQueryService.class);
        }
    }

    @BeforeEach
    void resetMock() {
        Mockito.reset(bookQueryService);
    }

    @Test
    @DisplayName("GET /books returns list view with paging model attributes")
    void getBooksList() throws Exception {
        List<Book> content = List.of(
                new Book("Title 1", new Author(null, "Author 1", null), 10.0, 1, "ISBN-1", "desc"),
                new Book("Title 2", new Author(null, "Author 2", null), 12.5, 2, "ISBN-2", "desc2"));
        Page<Book> page = new PageImpl<>(content, PageRequest.of(0, 20), 2);
        given(bookQueryService.listBooks(any(Pageable.class))).willReturn(page);

        mockMvc.perform(get("/books"))
                .andExpect(status().isOk())
                .andExpect(view().name("books/list"))
                .andExpect(model().attributeExists("books", "page", "currentPage", "totalPages", "hasNext", "hasPrevious", "pageSize"))
                .andExpect(model().attribute("currentPage", 0))
                .andExpect(model().attribute("totalPages", 1));
    }

    @Test
    @DisplayName("GET /books/{isbn} shows book view when found, otherwise redirects")
    void getBookView() throws Exception {
        Book b = new Book("Title 1", new Author(null, "Author 1", null), 10.0, 1, "ISBN-1", "desc");
        given(bookQueryService.getBook("ISBN-1")).willReturn(Optional.of(b));

        mockMvc.perform(get("/books/ISBN-1"))
                .andExpect(status().isOk())
                .andExpect(view().name("books/view"))
                .andExpect(model().attributeExists("book"));

        given(bookQueryService.getBook("MISSING")).willReturn(Optional.empty());
        mockMvc.perform(get("/books/MISSING"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/books"));
    }

    @Test
    @DisplayName("GET /books/new returns empty form")
    void getCreateForm() throws Exception {
        mockMvc.perform(get("/books/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("books/form"))
                .andExpect(model().attributeExists("book"));
    }

    @Test
    @DisplayName("POST /books validates required fields and stays on form when invalid")
    void createBookValidationErrors() throws Exception {
        mockMvc.perform(post("/books")
                        .param("isbn", "")
                        .param("title", "")
                        .param("author.name", "")
                        .param("price", "-1")
                        .param("stock", "-5"))
                .andExpect(status().isOk())
                .andExpect(view().name("books/form"))
                .andExpect(model().attributeHasFieldErrors("book", "isbn", "title", "author.name", "price", "stock"));
    }

    @Test
    @DisplayName("POST /books creates and redirects to view when valid")
    void createBookSuccess() throws Exception {
        Book saved = new Book("Title 1", new Author(null, "Author 1", null), 10.0, 1, "ISBN-1", "desc");
        given(bookQueryService.save(any(Book.class))).willReturn(saved);

        mockMvc.perform(post("/books")
                        .param("isbn", "ISBN-1")
                        .param("title", "Title 1")
                        .param("author.name", "Author 1")
                        .param("price", "10.00")
                        .param("stock", "1")
                        .param("description", "desc"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/books/ISBN-1"));

        verify(bookQueryService).save(any(Book.class));
    }

    @Test
    @DisplayName("GET /books/{isbn}/edit shows form when book exists")
    void editForm() throws Exception {
        Book b = new Book("Title 1", new Author(null, "Author 1", null), 10.0, 1, "ISBN-1", "desc");
        given(bookQueryService.getBook("ISBN-1")).willReturn(Optional.of(b));

        mockMvc.perform(get("/books/ISBN-1/edit"))
                .andExpect(status().isOk())
                .andExpect(view().name("books/form"))
                .andExpect(model().attributeExists("book"));
    }

    @Test
    @DisplayName("POST /books/{isbn} validates and saves edits")
    void saveEdit() throws Exception {
        Book saved = new Book("Title 1", new Author(null, "Author 1", null), 10.0, 1, "ISBN-1", "desc");
        given(bookQueryService.save(any(Book.class))).willReturn(saved);

        mockMvc.perform(post("/books/ISBN-1")
                        .param("isbn", "ISBN-1")
                        .param("title", "Title 1")
                        .param("author.name", "Author 1")
                        .param("price", "10.00")
                        .param("stock", "1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/books/ISBN-1"));

        verify(bookQueryService).save(any(Book.class));
    }

    @Test
    @DisplayName("POST /books/{isbn} returns to form on validation errors")
    void saveEditValidationErrors() throws Exception {
        mockMvc.perform(post("/books/ISBN-1")
                        .param("isbn", "ISBN-1")
                        .param("title", "") // invalid
                        .param("author.name", "") // invalid
                        .param("price", "-1") // invalid
                        .param("stock", "-2")) // invalid
                .andExpect(status().isOk())
                .andExpect(view().name("books/form"))
                .andExpect(model().attributeHasFieldErrors("book", "title", "author.name", "price", "stock"));
    }
}
