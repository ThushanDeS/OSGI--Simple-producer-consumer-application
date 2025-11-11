package library_producer2;

public class AuthorServiceImpl implements AuthorService {

    @Override
    public String getAuthorDetails(String authorId) {
        switch (authorId) {
        case "201":
            return "Author Details for ID: 201\nName: Martin Wickramasinghe\nBooks: Gamperaliya\nGenre: Novel\nYear: 1944\n";
        case "202":
            return "Author Details for ID: 202\nName: William Shakespeare\nBooks: Hamlet\nGenre: Tragedy\nYear: 1603\n";
        case "203":
            return "Author Details for ID: 203\nName: George Orwell\nBooks: 1984\nGenre: Dystopian\nYear: 1949\n";
        case "204":
            return "Author Details for ID: 204\nName: Jane Austen\nBooks: Pride and Prejudice\nGenre: Romance\nYear: 1813\n";
        default:
            return "Author Details for ID: " + authorId + "\nError: Author not found.\n";
    }
}

    @Override
    public String searchAuthorByName(String name) {
        switch (name.toLowerCase()) {
        case "martin wickramasinghe":
            return "Search Results for Name: Martin Wickramasinghe\nAuthor ID: 201\nBooks: Gamperaliya\nGenre: Novel\nYear: 1944\n";
        case "william shakespeare":
            return "Search Results for Name: William Shakespeare\nAuthor ID: 202\nBooks: Hamlet\nGenre: Tragedy\nYear: 1603\n";
        case "george orwell":
            return "Search Results for Name: George Orwell\nAuthor ID: 203\nBooks: 1984\nGenre: Dystopian\nYear: 1949\n";
        case "jane austen":
            return "Search Results for Name: Jane Austen\nAuthor ID: 204\nBooks: Pride and Prejudice\nGenre: Romance\nYear: 1813\n";
        default:
            return "Search Results for Name: " + name + "\nError: Author not found.\n";
    }
}
}
