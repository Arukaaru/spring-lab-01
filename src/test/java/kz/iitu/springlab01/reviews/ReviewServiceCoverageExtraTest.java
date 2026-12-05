package kz.iitu.springlab01.reviews;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

class ReviewServiceCoverageExtraTest {
    @Test
    void existingReviewCanBeFoundById() {
        ReviewRepository repository = Mockito.mock(ReviewRepository.class);
        ReviewService service = new ReviewService(repository);
        Review review = new Review(10L, "alice", 5, "Great");
        Mockito.when(repository.findById(8L)).thenReturn(Optional.of(review));
        assertThat(service.findById(8L)).isSameAs(review);
    }
}
