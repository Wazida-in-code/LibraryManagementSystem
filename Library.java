import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;

public class Library {

    ArrayList<Book> books = new ArrayList<>();

    // Add book method
    void addBook(Book book) {
        books.add(book);
        saveBooks();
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
                saveBooks();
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

                saveBooks();

                System.out.println("Book deleted successfully!");
                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Save books to file
    void saveBooks() {

        try {
            FileWriter writer = new FileWriter("books.txt");

            for (Book book : books) {
                writer.write(
                        book.bookId + "|" +
                        book.title + "|" +
                        book.author + "|" +
                        book.price + "|" +
                        book.isAvailable + "\n");
            }

            writer.close();

            System.out.println("Books added and saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving books!");
        }
    }


    // Load books from file
    void loadBooks() {

        try {
            FileReader file = new FileReader("books.txt");
            BufferedReader reader = new BufferedReader(file);

            String line = reader.readLine();

            while (line != null) {

                String[] data = line.split("\\|");

                Book book = new Book(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Double.parseDouble(data[3]));
                book.isAvailable = Boolean.parseBoolean(data[4]);

                books.add(book);

                line = reader.readLine();
            }

            reader.close();

            System.out.println("Books loaded successfully!");

        } catch (IOException e) {
            System.out.println("No saved books found!");
        }
    }
}
