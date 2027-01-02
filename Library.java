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


    // Update book method
    void updateBook(int id, String newTitle, String newAuthor, double newPrice) {

        if (books.isEmpty()) {
            System.out.println("No books available to update!");
            return;
        }

        for (Book book : books) {

            if (book.bookId == id) {

                book.title = newTitle;
                book.author = newAuthor;
                book.price = newPrice;

                System.out.println("Book updated successfully!");
                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Delete book method
    void deleteBook(int id) {

        if (books.isEmpty()) {
            System.out.println("No books available to delete!");
            return;
        }

        for (int i = 0; i < books.size(); i++) {

            if (books.get(i).bookId == id) {

                books.remove(i);

                System.out.println("Book deleted successfully!");
                return;
            }
        }

        System.out.println("Book not found!");
    }

}
