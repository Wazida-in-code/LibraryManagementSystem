import java.util.ArrayList;

public class Library {

    ArrayList<Book> books = new ArrayList<>();

    // Add book method
    void addBook(Book book) {
        books.add(book);

        System.out.println("Book added successfully!");
    }
}
