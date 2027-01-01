import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Library library = new Library();

        System.out.println("===== ADD NEW BOOK =====");

        System.out.print("Enter Book ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter Book Title: ");
        String title = input.nextLine();

        System.out.print("Enter Author Name: ");
        String author = input.nextLine();

        System.out.print("Enter Book Price: ");
        double price = input.nextDouble();

        Book book = new Book(id, title, author, price);

        library.addBook(book);
    }
}
