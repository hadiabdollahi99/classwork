package services;

import model.Book;

import java.util.List;
import java.util.function.Predicate;

public interface BookService {
    Long count (Predicate<Book> filter);
    List<Book> findBook(Predicate<Book> filter);
}
