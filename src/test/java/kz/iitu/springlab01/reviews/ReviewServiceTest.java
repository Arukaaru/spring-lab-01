package kz.iitu.springlab01.reviews;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ReviewServiceTest {

    @Mock ReviewRepository repository;
    @InjectMocks ReviewService service;

    @Test
    void newReviewIsSavedAndReturned() {
        given(repository.save(any(Review.class)))
                .willAnswer(invocation -> invocation.getArgument(0));

        Review saved = service.addReview(10L, "alice", 5, "Excellent");

        assertThat(saved.getBookId()).isEqualTo(10L);
        assertThat(saved.getRating()).isEqualTo(5);
        assertThat(saved.getReader()).isEqualTo("alice");
    }

    @Test
    void missingReviewThrowsNotFoundException() {
        given(repository.findById(999L)).willReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(999L))
                .isInstanceOf(ReviewNotFoundException.class)
                .hasMessageContaining("999");
    }

    @Test
    void newReviewPassesCorrectFieldsToRepository() {
        given(repository.save(any(Review.class)))
                .willAnswer(invocation -> invocation.getArgument(0));

        service.addReview(7L, "bob", 4, "Good");

        ArgumentCaptor<Review> captor = ArgumentCaptor.forClass(Review.class);
        verify(repository).save(captor.capture());
        assertThat(captor.getValue().getBookId()).isEqualTo(7L);
        assertThat(captor.getValue().getReader()).isEqualTo("bob");
        assertThat(captor.getValue().getRating()).isEqualTo(4);
        assertThat(captor.getValue().getComment()).isEqualTo("Good");
    }

    @Test
    void secondReviewBySameReaderIsRejected() {
        given(repository.existsByBookIdAndReader(7L, "bob")).willReturn(true);

        assertThatThrownBy(() -> service.addReview(7L, "bob", 3, "Again"))
                .isInstanceOf(ReviewAlreadyExistsException.class)
                .hasMessageContaining("already reviewed");
        verify(repository, never()).save(any(Review.class));
    }
}
