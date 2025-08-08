import model.Book;
import repository.BookRepositoryImpl;
import services.BookService;
import services.BookServiceImpl;

public class Main {
    public static void main(String[] args) {
        BookRepositoryImpl bookRepositoryImpl = new BookRepositoryImpl();
        BookServiceImpl bookServiceImpl = new BookServiceImpl(bookRepositoryImpl);

//        bookRepositoryImpl.createTable();
//
//
//        bookRepositoryImpl.addBook(1,new Book("Harry Potter","J.K. Rolling",500,10));
//        bookRepositoryImpl.addBook(2,new Book("Animal Farm","Gorge",20,40));
//        bookRepositoryImpl.addBook(3,new Book("Little Prince","Akbar abdi",40,50));
//        bookRepositoryImpl.addBook(4,new Book("J1009","Mehran modiri",300,60));

        bookServiceImpl.findBook(book -> book.getPrice() < 50)
                .forEach(bookRepositoryImpl::deleteBook);
        ;

        System.out.println(bookServiceImpl.count(book -> book.getPrice() < 200));

        bookServiceImpl.count(book -> book.getAuthor().startsWith("J"));


    }
}
