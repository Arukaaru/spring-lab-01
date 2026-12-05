package kz.iitu.springlab01.catalog;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.TestingAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.List;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {
    @Mock BookRepository repository;
    @InjectMocks BookService service;

    @Test
    void matchingAuthorReturnsBooksSortedById() {
        given(repository.findAll()).willReturn(List.of(
                new Book(3L, "Third", "Joshua Bloch", 2020, "admin"),
                new Book(1L, "First", "Joshua Bloch", 2018, "user"),
                new Book(2L, "Other", "Robert Martin", 2008, "admin")
        ));
        assertThat(service.findAll("joshua"))
                .extracting(Book::id).containsExactly(1L, 3L);
    }

    @Test
    void missingBookReturnsEmptyOptional() {
        given(repository.findById(404L)).willReturn(Optional.empty());
        assertThat(service.findById(404L)).isEmpty();
        verify(repository).findById(404L);
    }

    @Test
    void creatingBookPassesAuthenticatedOwnerToRepository() {
        SecurityContextHolder.getContext().setAuthentication(
                new TestingAuthenticationToken("admin", "unused", "ROLE_ADMIN"));
        try {
            given(repository.save(any(Book.class))).willAnswer(inv -> inv.getArgument(0));
            Book saved = service.create(new Book(null, "Dune", "Frank Herbert", 1965));
            ArgumentCaptor<Book> captor = ArgumentCaptor.forClass(Book.class);
            verify(repository).save(captor.capture());
            assertThat(captor.getValue().owner()).isEqualTo("admin");
            assertThat(saved.title()).isEqualTo("Dune");
        } finally {
            SecurityContextHolder.clearContext();
        }
    }

    @Test
    void replacingExistingBookKeepsOriginalOwner() {
        given(repository.findById(7L))
                .willReturn(Optional.of(new Book(7L, "Old", "A", 2000, "user")));
        given(repository.save(any(Book.class))).willAnswer(inv -> inv.getArgument(0));
        Book updated = service.replace(7L, new Book(7L, "Updated", "B", 2026)).orElseThrow();
        ArgumentCaptor<Book> captor = ArgumentCaptor.forClass(Book.class);
        verify(repository).save(captor.capture());
        assertThat(updated.owner()).isEqualTo("user");
        assertThat(captor.getValue().title()).isEqualTo("Updated");
    }
}
