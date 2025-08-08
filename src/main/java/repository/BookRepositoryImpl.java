package repository;

import dbutil.DBUtil;
import model.Book;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookRepositoryImpl implements BookRepository {

    @Override
    public void createTable () {
        String sql = "create table book (\n" +
                "    id int primary key,\n" +
                "    title varchar (80),\n" +
                "    author varchar (50),\n" +
                "    price decimal,\n" +
                "    stock int\n" +
                ");";
        DBUtil.executeLine(sql);
    }


    @Override
    public void addBook(int id, Book book) {
        String sql = "insert into book (id,title, author, price, stock) values (?,?,?,?,?)";
        DBUtil.executeLine(sql,id,book.getTitle(),book.getAuthor(),book.getPrice(),book.getStock());
    }

    @Override
    public void updateBook(int id, Book book) {
        String sql = "update book set title = ?, author = ?, price = ?, stock = ? where id = ?";
        DBUtil.executeLine(sql,book.getTitle(),book.getAuthor(),book.getPrice(),book.getStock(),id);
    }

    @Override
    public void deleteBook(Book book) {
        String sql = "delete from book where price = ?";
        DBUtil.executeLine(sql,book.getPrice());
    }

    @Override
    public Book getBook(int id) {
        String sql = "select * from book where id = ?";
        ResultSet result = DBUtil.executeSelect(sql,id);
        try {
            if (result.next()){
                String title = result.getString(2);
                String author = result.getString(3);
                double price = result.getDouble(4);
                int stock = result.getInt(5);
                Book book = new Book(title,author,price,stock);
                return book;
            }
        } catch (SQLException exception) {
            System.out.println("By this id cannot find book");
        }
        return null;
    }

    @Override
    public List<Book> getBooks() {
        List<Book> bookList = new ArrayList<>();
        String sql = "select * from book";

        try (ResultSet result = DBUtil.executeSelect(sql)){
            while (result.next()){
                String title = result.getString(2);
                String author = result.getString(3);
                double price = result.getDouble(4);
                int stock = result.getInt(5);
                bookList.add(new Book(title,author,price,stock));
            }
            return bookList;
        } catch (SQLException exception) {
            System.out.println("Any Book is not exist" + exception.getMessage());
        }
        return List.of();
    }
}