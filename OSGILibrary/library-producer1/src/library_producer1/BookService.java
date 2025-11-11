package library_producer1;

public interface BookService {
    String getBookDetails(String bookId);
    String searchBookByTitle(String title);
}
