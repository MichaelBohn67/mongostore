package de.bohnottensen.mongostore.repository;

import de.bohnottensen.mongostore.Model.Book;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends MongoRepository<Book, String> {
    Optional<Book> findByIsbn(String isbn);
    Optional<Book> findByTitle(String title);
    Optional<Book> findByAuthor_Name(String name);
    Optional<Book> findByDescription(String description);

}
