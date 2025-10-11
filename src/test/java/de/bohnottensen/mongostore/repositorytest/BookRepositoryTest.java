package de.bohnottensen.mongostore.repositorytest;

import static org.assertj.core.api.Assertions.assertThat;

import de.bohnottensen.mongostore.Model.Author;
import de.bohnottensen.mongostore.Model.Book;
import de.bohnottensen.mongostore.repository.BookRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@DataMongoTest
@Testcontainers
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@EnabledIfEnvironmentVariable(named = "ENABLE_DOCKER_TESTS", matches = "true")
class BookRepositoryTest {

    @Container
    @ServiceConnection
    static MongoDBContainer mongoDBContainer = new MongoDBContainer("mongo:7.0.14");

    private final BookRepository repository;

    BookRepositoryTest(BookRepository repository) {
        this.repository = repository;
    }

    private Book book1;
    private Book book2;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
        book1 = new Book("Clean Code", new Author(null, "Robert C. Martin", null), 42.0, 10, "9780132350884", "Craftsmanship");
        book2 = new Book("Effective Java", new Author(null, "Joshua Bloch", null), 55.0, 7, "9780134685991", "Best practices");
    }

    @Test
    @DisplayName("save and find by id/isbn")
    void saveAndFind() {
        repository.save(book1);

        Optional<Book> byId = repository.findById(book1.getIsbn());
        Optional<Book> byIsbn = repository.findByIsbn(book1.getIsbn());

        assertThat(byId).isPresent();
        assertThat(byIsbn).isPresent();
        assertThat(byIsbn.get().getTitle()).isEqualTo("Clean Code");
    }

    @Test
    @DisplayName("custom finders by title/author/description")
    void customFinders() {
        repository.save(book1);
        repository.save(book2);

        assertThat(repository.findByTitle("Effective Java")).isPresent();
        assertThat(repository.findByAuthor_Name("Robert C. Martin")).isPresent();
        assertThat(repository.findByDescription("Best practices")).isPresent();
    }

    @Test
    @DisplayName("delete and count")
    void deleteAndCount() {
        repository.save(book1);
        repository.save(book2);

        assertThat(repository.count()).isEqualTo(2);
        repository.deleteById(book1.getIsbn());
        assertThat(repository.count()).isEqualTo(1);
        assertThat(repository.findById(book1.getIsbn())).isNotPresent();
    }
}
