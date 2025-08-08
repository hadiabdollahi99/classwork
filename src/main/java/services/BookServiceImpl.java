package services;

import model.Book;
import repository.BookRepository;
import repository.BookRepositoryImpl;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class BookServiceImpl implements BookService{
    private BookRepositoryImpl bookRepositoryImpl;

    public BookServiceImpl (BookRepositoryImpl bookRepository) {
        bookRepositoryImpl = bookRepository;
    }

    @Override
    public Long count (Predicate<Book> filter) {
        return bookRepositoryImpl.getBooks().stream()
                .filter(filter)
                .count();
    }

    @Override
    public List<Book> findBook(Predicate<Book> filter) {
        return bookRepositoryImpl.getBooks().stream()
                .filter(filter)
                .collect(Collectors.toList());
    }


}
