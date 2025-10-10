package de.bohnottensen.mongostore.controller;

import de.bohnottensen.mongostore.Model.Book;
import de.bohnottensen.mongostore.service.BookQueryService;
import jakarta.validation.Valid;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class BookController {

    private static final int PAGE_SIZE = 20;

    private final BookQueryService bookQueryService;

    public BookController(BookQueryService bookQueryService) {
        this.bookQueryService = bookQueryService;
    }

    @GetMapping("/books")
    public String listBooks(
            @RequestParam(name = "page", defaultValue = "0") int page,
            Model model) {
        if (page < 0) {
            page = 0;
        }
        Pageable pageable = PageRequest.of(page, PAGE_SIZE, Sort.by(Sort.Order.asc("title")));
        Page<Book> bookPage = bookQueryService.listBooks(pageable);

        model.addAttribute("books", bookPage.getContent());
        model.addAttribute("page", bookPage);
        model.addAttribute("currentPage", bookPage.getNumber());
        model.addAttribute("totalPages", bookPage.getTotalPages());
        model.addAttribute("hasNext", bookPage.hasNext());
        model.addAttribute("hasPrevious", bookPage.hasPrevious());
        model.addAttribute("pageSize", PAGE_SIZE);
        return "books/list";
    }

    @GetMapping("/books/new")
    public String createForm(Model model) {
        model.addAttribute("book", new Book());
        return "books/form";
    }

    @PostMapping("/books")
    public String createBook(@Valid @ModelAttribute("book") Book book,
                             BindingResult bindingResult,
                             RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "books/form";
        }
        bookQueryService.save(book);
        redirectAttributes.addFlashAttribute("message", "Book created");
        return "redirect:/books/" + book.getIsbn();
    }

    @GetMapping("/books/{isbn}")
    public String viewBook(@PathVariable String isbn, Model model) {
        Optional<Book> opt = bookQueryService.getBook(isbn);
        if (opt.isEmpty()) {
            // redirect to list if not found
            return "redirect:/books";
        }
        model.addAttribute("book", opt.get());
        return "books/view";
    }

    @GetMapping("/books/{isbn}/edit")
    public String editForm(@PathVariable String isbn, Model model) {
        Optional<Book> opt = bookQueryService.getBook(isbn);
        if (opt.isEmpty()) {
            return "redirect:/books";
        }
        model.addAttribute("book", opt.get());
        return "books/form";
    }

    @PostMapping("/books/{isbn}")
    public String saveBook(@PathVariable String isbn,
                           @Valid @ModelAttribute("book") Book book,
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "books/form";
        }
        // Delegate saving to service; ISBN comes from form (readonly in template when editing)
        bookQueryService.save(book);
        redirectAttributes.addFlashAttribute("message", "Book saved");
        return "redirect:/books/" + isbn;
    }
}
