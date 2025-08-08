package repository;

import model.Book;

import java.util.List;

public interface BookRepository {
    void createTable();
    void addBook(int id, Book book);
    void updateBook(int id, Book book);
    void deleteBook(Book book);
    Book getBook(int id);
    List<Book> getBooks();
}
