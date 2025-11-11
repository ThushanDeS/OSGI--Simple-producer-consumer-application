package library_producer2;

public interface AuthorService {
    String getAuthorDetails(String authorId);
	String searchAuthorByName(String name);
}
