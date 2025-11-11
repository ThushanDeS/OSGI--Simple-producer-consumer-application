package library_producer4;

public class UserServiceImpl implements UserService {

    @Override
    public String getUserDetails(String userId) {
        switch (userId) {
        case "401":
            return "User Details for ID: 401\nName: Thushan\nRole: Member\nLibrary: Colombo Public Library";
        case "402":
            return "User Details for ID: 402\nName: Matheesha\nRole: Librarian\nLibrary: Kandy City Library";
        case "403":
            return "User Details for ID: 403\nName: Sadan\nRole: Member\nLibrary: Galle Municipal Library";
        case "404":
            return "User Details for ID: 404\nName: Awandya\nRole: Member\nLibrary: Colombo Municipal Library";
        default:
            return "User Details for ID: " + userId + "\nError: User not found.";
    }
}
    @Override
    public String searchUserByName(String userName) {
        switch (userName.toLowerCase()) {
            case "thushan":
                return "Search Results for Name: Thushan\nUser ID: 401\nRole: Member\nLibrary: Colombo Public Library";
            case "matheesha":
                return "Search Results for Name: Matheesha\nUser ID: 402\nRole: Librarian\nLibrary: Kandy City Library";
            case "sadan":
                return "Search Results for Name: Sadan\nUser ID: 403\nRole: Member\nLibrary: Galle Municipal Library";
            case "a4wandya":
                return "Search Results for Name: Awandya\nUser ID: 404\nRole: Member\nLibrary: Colombo Municipal Library";
            default:
                return "Search Results for Name: " + userName + "\nError: User not found.";
        }
    }
}


