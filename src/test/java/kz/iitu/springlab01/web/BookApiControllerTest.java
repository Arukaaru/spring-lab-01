package kz.iitu.springlab01.web;

import kz.iitu.springlab01.catalog.Book;
import kz.iitu.springlab01.catalog.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Optional;
import static org.mockito.BDDMockito.given;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookApiController.class)
@Import(BookApiExceptionHandler.class)
@WithMockUser(username = "admin", roles = {"USER", "ADMIN"})
class BookApiControllerTest {
    @Autowired MockMvc mockMvc;
    @MockitoBean BookService service;

    @Test
    void existingBookReturns200AndTitle() throws Exception {
        given(service.findById(1L))
                .willReturn(Optional.of(new Book(1L, "Dune", "Herbert", 1965, "admin")));
        mockMvc.perform(get("/api/lab12/books/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Dune"));
    }

    @Test
    void missingBookReturns404WithProblemDetail() throws Exception {
        given(service.findById(404L)).willReturn(Optional.empty());
        mockMvc.perform(get("/api/lab12/books/404"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail").value("Book 404 not found"));
    }

    @Test
    void invalidPostBodyReturns400() throws Exception {
        mockMvc.perform(post("/api/lab12/books").with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"\",\"author\":\"\",\"year\":0}"))
                .andExpect(status().isBadRequest());
    }
}
