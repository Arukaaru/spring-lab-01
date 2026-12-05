package kz.iitu.springlab01.reviews;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(properties = {
        "spring.flyway.enabled=false",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class ReviewRepositoryTest {

    @Autowired TestEntityManager entityManager;
    @Autowired ReviewRepository repository;

    @Test
    void bookReviewsAreReturnedSortedByRatingDescending() {
        entityManager.persist(new Review(10L, "alice", 2, "Okay"));
        entityManager.persist(new Review(10L, "bob", 5, "Great"));
        entityManager.persist(new Review(10L, "cara", 1, "Poor"));
        entityManager.persist(new Review(20L, "dan", 4, "Other book"));
        entityManager.flush();
        entityManager.clear();

        assertThat(repository.findByBookIdOrderByRatingDesc(10L))
                .extracting(Review::getRating)
                .containsExactly(5, 2, 1);
    }

    @Test
    void queryExcludesReviewsForOtherBooks() {
        entityManager.persist(new Review(10L, "alice", 5, "Only book 10"));
        entityManager.flush();
        entityManager.clear();

        assertThat(repository.findByBookIdOrderByRatingDesc(99L)).isEmpty();
    }
}
