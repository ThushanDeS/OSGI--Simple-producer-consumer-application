package library_producer1;

public class BookServiceImpl implements BookService {

	 @Override
	    public String getBookDetails(String bookId) {
	        switch (bookId) {
            case "101":
                return "Book Details for ID: 101\nTitle: Gamperaliya\nAuthor: Martin Wickramasinghe\nGenre: Novel\nYear: 1944\n";
            case "102":
                return "Book Details for ID: 102\nTitle: Hamlet\nAuthor: William Shakespeare\nGenre: Tragedy\nYear: 1603\n";
            case "103":
                return "Book Details for ID: 103\nTitle: 1984\nAuthor: George Orwell\nGenre: Dystopian\nYear: 1949\n";
            case "104":
                return "Book Details for ID: 104\nTitle: Pride and Prejudice\nAuthor: Jane Austen\nGenre: Romance\nYear: 1813\n";
            default:
                return "Book Details for ID: " + bookId + "\nError: Book not found.\n";
        }
    }

	    @Override
	    public String searchBookByTitle(String title) {
	        switch (title.toLowerCase()) {
            case "gamperaliya":
                return "Search Results for Title: Gamperaliya\nBook ID: 101\nAuthor: Martin Wickramasinghe\nGenre: Novel\nYear: 1944\n";
            case "hamlet":
                return "Search Results for Title: Hamlet\nBook ID: 102\nAuthor: William Shakespeare\nGenre: Tragedy\nYear: 1603\n";
            case "1984":
                return "Search Results for Title: 1984\nBook ID: 103\nAuthor: George Orwell\nGenre: Dystopian\nYear: 1949\n";
            case "pride and prejudice":
                return "Search Results for Title: Pride and Prejudice\nBook ID: 104\nAuthor: Jane Austen\nGenre: Romance\nYear: 1813\n";
            default:
                return "Search Results for Title: " + title + "\nError: Book not found.\n";
        }
    }
}
