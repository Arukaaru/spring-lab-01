package kz.iitu.springlab01.reviews;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    boolean existsByBookIdAndReader(long bookId, String reader);
    List<Review> findByBookIdOrderByRatingDesc(long bookId);
}
