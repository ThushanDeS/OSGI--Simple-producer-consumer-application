package library_consumer4;

import java.util.Scanner;
import library_producer1.BookService;
import library_producer4.UserService;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;

public class Consumer implements BundleActivator {
	 private ServiceReference<BookService> bookServiceRef;
	    private ServiceReference<UserService> userServiceRef;
	    private Scanner scanner;

	    @Override
	    public void start(BundleContext context) throws Exception {
	        //Get LibraryService
	        bookServiceRef = context.getServiceReference(BookService.class);
	        BookService bookService = context.getService(bookServiceRef);

	        //Get UserService
	        userServiceRef = context.getServiceReference(UserService.class);
	        UserService userService = context.getService(userServiceRef);

	        scanner = new Scanner(System.in);

	        //interactive menu
	        while (true) {
	            System.out.println("\n--- Online Library Menu (Consumer 4) ---");
	            System.out.println("1. Get Book Details by ID");
	            System.out.println("2. Search Book by Title");
	            System.out.println("3. Get User Details by ID");
	            System.out.println("4. Search User by Name");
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
	        context.ungetService(bookServiceRef);
	        context.ungetService(userServiceRef);
	        System.out.println("Consumer 3: Stopped.");
	    }
	}