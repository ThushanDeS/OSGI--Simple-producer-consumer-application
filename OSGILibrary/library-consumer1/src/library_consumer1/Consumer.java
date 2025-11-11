package library_consumer1;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;
import java.util.Scanner;
import library_producer1.BookService;
import library_producer2.AuthorService;

public class Consumer implements BundleActivator {
	private ServiceReference<BookService> bookServiceRef;
    private ServiceReference<AuthorService> authorServiceRef;
    private Scanner scanner;

    @Override
    public void start(BundleContext context) throws Exception {
        // Get BookService
        bookServiceRef = context.getServiceReference(BookService.class);
        BookService bookService = context.getService(bookServiceRef);

        // Get AuthorService
        authorServiceRef = context.getServiceReference(AuthorService.class);
        AuthorService authorService = context.getService(authorServiceRef);

        scanner = new Scanner(System.in);

        //interactive menu
        while (true) {
            System.out.println("\n--- Online Library Menu ---");
            System.out.println("1. Get Book Details by ID");
            System.out.println("2. Search Book by Title");
            System.out.println("3. Get Author Details by ID");
            System.out.println("4. Search Author by Name");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    String bookId = scanner.nextLine();
                    System.out.println(bookService.getBookDetails(bookId));
                    break;

                case 2:
                    System.out.print("Enter Book Title: ");
                    String title = scanner.nextLine();
                    System.out.println(bookService.searchBookByTitle(title));
                    break;

                case 3:
                    System.out.print("Enter Author ID: ");
                    String authorId = scanner.nextLine();
                    System.out.println(authorService.getAuthorDetails(authorId));
                    break;

                case 4:
                    System.out.print("Enter Author Name: ");
                    String name = scanner.nextLine();
                    System.out.println(authorService.searchAuthorByName(name));
                    break;

                case 5:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    @Override
    public void stop(BundleContext context) throws Exception {
        context.ungetService(bookServiceRef);
        context.ungetService(authorServiceRef);
        System.out.println("Consumer 1: Stopped.");
    }
}
