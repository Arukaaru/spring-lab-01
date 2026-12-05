package kz.iitu.springlab01.reviews;

import java.util.NoSuchElementException;

public class ReviewNotFoundException extends NoSuchElementException {
    public ReviewNotFoundException(long id) {
        super("Review not found: " + id);
    }
}
