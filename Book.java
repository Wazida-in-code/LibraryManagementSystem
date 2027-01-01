public class Book {
    int bookId;
    String title;
    String author;
    double price;
    boolean isAvailable;

    // Constructor
    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        this.isAvailable = true;
    }
}
