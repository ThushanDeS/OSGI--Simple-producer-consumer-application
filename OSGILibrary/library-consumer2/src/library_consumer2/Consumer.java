package library_consumer2;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;
import java.util.Scanner;
import library_producer2.AuthorService;
import library_producer3.LibraryService;

public class Consumer implements BundleActivator {
    private ServiceReference<AuthorService> authorServiceRef;
    private ServiceReference<LibraryService> libraryServiceRef;
    private Scanner scanner;

    @Override
    public void start(BundleContext context) throws Exception {
        // Get AuthorService
        authorServiceRef = context.getServiceReference(AuthorService.class);
        AuthorService authorService = context.getService(authorServiceRef);

        // Get LibraryService
        libraryServiceRef = context.getServiceReference(LibraryService.class);
        LibraryService libraryService = context.getService(libraryServiceRef);


        scanner = new Scanner(System.in);

        // interactive menu
        while (true) {
            System.out.println("\n--- Online Library Menu (Consumer 2) ---");
            System.out.println("1. Get Author Details by ID");
            System.out.println("2. Search Author by Name");
            System.out.println("3. Get Library Details by ID");
            System.out.println("4. Search Library by Name");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter Author ID: ");
                    String authorId = scanner.nextLine();
                    System.out.println(authorService.getAuthorDetails(authorId));
                    break;

                case 2:
                    System.out.print("Enter Author Name: ");
                    String authorName = scanner.nextLine();
                    System.out.println(authorService.searchAuthorByName(authorName));
                    break;

                case 3:
                    System.out.print("Enter Library ID: ");
                    String libraryId = scanner.nextLine();
                    System.out.println(libraryService.getLibraryDetails(libraryId));
                    break;

                case 4:
                    System.out.print("Enter Library Name: ");
                    String libraryName = scanner.nextLine();
                    System.out.println(libraryService.searchLibraryByName(libraryName));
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
        context.ungetService(authorServiceRef);
        context.ungetService(libraryServiceRef);
        System.out.println("Consumer 2: Stopped.");
    }
}