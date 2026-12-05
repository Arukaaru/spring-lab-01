package kz.iitu.springlab01.reviews;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository repository;

    public ReviewService(ReviewRepository repository) {
        this.repository = repository;
    }

    public Review addReview(long bookId, String reader, int rating, String comment) {
        if (repository.existsByBookIdAndReader(bookId, reader)) {
            throw new ReviewAlreadyExistsException(bookId, reader);
        }
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be from 1 to 5");
        }
        return repository.save(new Review(bookId, reader, rating, comment));
    }

    public Review findById(long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ReviewNotFoundException(id));
    }

    public List<Review> findForBook(long bookId) {
        return repository.findByBookIdOrderByRatingDesc(bookId);
    }
}
