import java.util.ArrayList;

public class Library {

    ArrayList<Book> books = new ArrayList<>();

    // Add book method
    void addBook(Book book) {
        books.add(book);

        System.out.println("Book added successfully!");
    }


    // View all books
    void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available!");
        } else {

            System.out.println("\n===== ALL BOOKS =====");

            for (Book book : books) {

                System.out.println("Book ID: " + book.bookId);
                System.out.println("Title: " + book.title);
                System.out.println("Author: " + book.author);
                System.out.println("Price: " + book.price);
                System.out.println("Available: " + book.isAvailable);

                System.out.println("----------------------");
            }
        }
    }

}
