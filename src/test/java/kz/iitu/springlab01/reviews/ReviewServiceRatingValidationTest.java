
package kz.iitu.springlab01.reviews;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ReviewServiceRatingValidationTest {

    @Mock
    private ReviewRepository repository;

    @InjectMocks
    private ReviewService service;

    @Test
    void rejectsRatingBelowMinimum() {

        assertThatThrownBy(() ->
                service.addReview(
                        1L, "reader", 0, "Invalid rating"
                )
        )
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Rating must be from 1 to 5");

        verify(repository, never())
                .save(any(Review.class));
    }

    @Test
    void rejectsRatingAboveMaximum() {

        assertThatThrownBy(() ->
                service.addReview(
                        1L, "reader", 6, "Invalid rating"
                )
        )
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Rating must be from 1 to 5");

        verify(repository, never())
                .save(any(Review.class));
    }
}

