package de.bohnottensen.mongostore.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "books")
public class Book {
    @NotBlank(message = "Title is required")
    private String title;

    @NotNull(message = "Author is required")
    @DBRef
    private Author author;

    @PositiveOrZero(message = "Price must be zero or positive")
    private double price;

    @PositiveOrZero(message = "Stock must be zero or positive")
    private int stock;

    @Id
    @NotBlank(message = "ISBN is required")
    private String isbn;

    private String description;
}
