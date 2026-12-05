package kz.iitu.springlab01.catalog;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class BookServiceCoverageExtraTest {
    @Mock BookRepository repository;
    @InjectMocks BookService service;

    @Test
    void nullAuthorReturnsAllBooks() {
        given(repository.findAll()).willReturn(List.of(
                new Book(2L, "Second", "A", 2022, "admin"),
                new Book(1L, "First", "B", 2021, "user")
        ));
        assertThat(service.findAll(null)).extracting(Book::id).containsExactly(1L, 2L);
    }
}
