package kz.iitu.springlab01.lab13;

import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/lab13")
public class Lab13Controller {
    private static final Logger log = LoggerFactory.getLogger(Lab13Controller.class);
    private final AuthorService authors;
    private final AuditAsyncService audit;
    private final PopularBooksJob popular;

    public Lab13Controller(AuthorService authors, AuditAsyncService audit, PopularBooksJob popular) {
        this.authors = authors; this.audit = audit; this.popular = popular;
    }
    public record AuthorUpdate(String name, String bio) {}

    @GetMapping("/authors/{id}")
    public ResponseEntity<AuthorDto> byId(@PathVariable long id) {
        AuthorDto dto = authors.byId(id);
        return dto == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(dto);
    }
    @PutMapping("/authors/{id}")
    public AuthorDto update(@PathVariable long id, @RequestBody AuthorUpdate change) {
        return authors.update(id, change.name(), change.bio());
    }
    @DeleteMapping("/authors/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        authors.delete(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/audit/async")
    public Map<String, Object> async(@RequestParam(defaultValue = "1") long id) {
        log.info("[LAB13] HTTP caller id={} thread={}", id, Thread.currentThread());
        audit.writeAudit(id);
        return Map.of("queued", true, "id", id);
    }
    @GetMapping("/audit/self")
    public Map<String, Object> self(@RequestParam(defaultValue = "1") long id) {
        log.info("[LAB13] HTTP self caller id={} thread={}", id, Thread.currentThread());
        audit.selfInvocation(id);
        return Map.of("queued", false, "id", id);
    }
    @GetMapping("/popular")
    public Map<String, List<Long>> popular() {
        return Map.of("bookIds", popular.currentPopularIds());
    }
}
