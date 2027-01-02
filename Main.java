import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Library library = new Library();

        library.loadBooks();
        
        while (true) {

            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = input.nextInt();

            switch (choice) {

                case 1:
                    input.nextLine();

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
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    if (library.books.isEmpty()) {
                        System.out.println("No books available to update!");
                    } else {
                        input.nextLine();

                        System.out.print("Enter Book ID to update: ");
                        int updateId = input.nextInt();
                        input.nextLine();

                        System.out.print("Enter New Title: ");
                        String newTitle = input.nextLine();

                        System.out.print("Enter New Author: ");
                        String newAuthor = input.nextLine();

                        System.out.print("Enter New Price: ");
                        double newPrice = input.nextDouble();

                        library.updateBook(updateId, newTitle, newAuthor, newPrice);
                    }
                    break;

                case 4:
                    if (library.books.isEmpty()) {
                        System.out.println("No books available to delete!");
                    } else {
                        System.out.print("Enter Book ID to delete: ");
                        int deleteId = input.nextInt();

                        library.deleteBook(deleteId);
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using the Library System!");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
