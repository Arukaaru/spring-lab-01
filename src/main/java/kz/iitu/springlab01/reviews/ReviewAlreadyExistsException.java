package kz.iitu.springlab01.reviews;

public class ReviewAlreadyExistsException extends IllegalStateException {
    public ReviewAlreadyExistsException(long bookId, String reader) {
        super("Reader " + reader + " has already reviewed book " + bookId);
    }
}
