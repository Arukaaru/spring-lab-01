package kz.iitu.springlab01.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.test.util.ReflectionTestUtils;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(properties = {
        "spring.flyway.enabled=false",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class AppUserRepositoryTest {
    @Autowired TestEntityManager entityManager;
    @Autowired AppUserRepository repository;

    @Test
    void findByUsernameQueriesPersistedRow() {
        AppUser user = new AppUser();
        ReflectionTestUtils.setField(user, "username", "lab12_alice");
        ReflectionTestUtils.setField(user, "passwordHash", "not-a-real-password-test-only");
        user.getRoles().add("USER");
        entityManager.persist(user);
        entityManager.flush();
        entityManager.clear();
        assertThat(repository.findByUsername("lab12_alice"))
                .get().extracting(AppUser::getUsername).isEqualTo("lab12_alice");
    }

    @Test
    void findByUsernameExcludesDifferentName() {
        AppUser user = new AppUser();
        ReflectionTestUtils.setField(user, "username", "lab12_bob");
        ReflectionTestUtils.setField(user, "passwordHash", "not-a-real-password-test-only");
        entityManager.persist(user);
        entityManager.flush();
        entityManager.clear();
        assertThat(repository.findByUsername("lab12_alice")).isEmpty();
    }
}
