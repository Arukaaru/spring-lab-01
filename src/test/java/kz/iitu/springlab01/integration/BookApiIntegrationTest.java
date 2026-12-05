package kz.iitu.springlab01.integration;

import kz.iitu.springlab01.security.AppUserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@Testcontainers(disabledWithoutDocker = true)
class BookApiIntegrationTest {
    // This class is skipped when Docker is absent. A skip is NOT a successful integration run.
    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:17-alpine");

    @Autowired MockMvc mvc;
    @Autowired AppUserRepository users;

    @Test
    void flywayDatabaseAndBookApiWorkWithRealPostgres() throws Exception {
        assertThat(users.findByUsername("admin")).isPresent();
        mvc.perform(post("/api/lab12/books")
                        .with(user("admin").roles("ADMIN", "USER"))
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Lab12 Integration\",\"author\":\"Test\",\"year\":2026}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Lab12 Integration"));
        mvc.perform(get("/api/lab12/books")
                        .with(user("admin").roles("ADMIN", "USER")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[3].title").value("Lab12 Integration"));
    }
}
