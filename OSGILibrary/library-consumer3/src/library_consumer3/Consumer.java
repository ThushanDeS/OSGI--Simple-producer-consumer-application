package library_consumer3;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;
import java.util.Scanner;
import library_producer3.LibraryService;
import library_producer4.UserService;

public class Consumer implements BundleActivator {
    private ServiceReference<LibraryService> libraryServiceRef;
    private ServiceReference<UserService> userServiceRef;
    private Scanner scanner;

    @Override
    public void start(BundleContext context) throws Exception {
        //Get LibraryService
        libraryServiceRef = context.getServiceReference(LibraryService.class);
        LibraryService libraryService = context.getService(libraryServiceRef);

        //Get UserService
        userServiceRef = context.getServiceReference(UserService.class);
        UserService userService = context.getService(userServiceRef);

        scanner = new Scanner(System.in);

        //interactive menu
        while (true) {
            System.out.println("\n--- Online Library Menu (Consumer 3) ---");
            System.out.println("1. Get Library Details by ID");
            System.out.println("2. Search Library by Name");
            System.out.println("3. Get User Details by ID");
            System.out.println("4. Search User by Name");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter Library ID: ");
                    String libraryId = scanner.nextLine();
                    System.out.println(libraryService.getLibraryDetails(libraryId));
                    break;

                case 2:
                    System.out.print("Enter Library Name: ");
                    String libraryName = scanner.nextLine();
                    System.out.println(libraryService.searchLibraryByName(libraryName));
                    break;

                case 3:
                    System.out.print("Enter User ID: ");
                    String userId = scanner.nextLine();
                    System.out.println(userService.getUserDetails(userId));
                    break;

                case 4:
                    System.out.print("Enter User Name: ");
                    String userName = scanner.nextLine();
                    System.out.println(userService.searchUserByName(userName));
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
        context.ungetService(libraryServiceRef);
        context.ungetService(userServiceRef);
        System.out.println("Consumer 3: Stopped.");
    }
}