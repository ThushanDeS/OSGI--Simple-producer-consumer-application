package library_producer3;

public class LibraryServiceImpl implements LibraryService {
    @Override
    public String getLibraryDetails(String libraryId) {
        switch (libraryId) {
            case "301":
                return "Library Details for ID: 301\nName: Colombo Public Library\nLocation: Colombo\nBooks: 10,000";
            case "302":
                return "Library Details for ID: 302\nName: Kandy City Library\nLocation: Kandy\nBooks: 8,000";
            case "303":
                return "Library Details for ID: 303\nName: Galle Municipal Library\nLocation: Galle\nBooks: 5,000";
            default:
                return "Library Details for ID: " + libraryId + "\nError: Library not found.";
        }
    }

    @Override
    public String searchLibraryByName(String name) {
        switch (name.toLowerCase()) {
            case "colombo public library":
                return "Search Results for Name: Colombo Public Library\nLibrary ID: 301\nLocation: Colombo\nBooks: 10,000";
            case "kandy city library":
                return "Search Results for Name: Kandy City Library\nLibrary ID: 302\nLocation: Kandy\nBooks: 8,000";
            case "galle municipal library":
                return "Search Results for Name: Galle Municipal Library\nLibrary ID: 303\nLocation: Galle\nBooks: 5,000";
            default:
                return "Search Results for Name: " + name + "\nError: Library not found.";
        }
    }
}
