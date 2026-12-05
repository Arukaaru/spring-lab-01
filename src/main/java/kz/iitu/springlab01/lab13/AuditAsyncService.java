package kz.iitu.springlab01.lab13;

import java.util.concurrent.CompletableFuture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class AuditAsyncService {
    private static final Logger log = LoggerFactory.getLogger(AuditAsyncService.class);
    private final AuditEntryRepository repository;
    public AuditAsyncService(AuditEntryRepository repository) { this.repository = repository; }

    @Async("lab13Executor")
    public CompletableFuture<Void> writeAudit(long id) {
        log.info("[LAB13] writing audit id={} on thread={}", id, Thread.currentThread());
        try { Thread.sleep(2_000); }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return CompletableFuture.failedFuture(e);
        }
        repository.save(new AuditEntry(id));
        log.info("[LAB13] finished audit id={} on thread={}", id, Thread.currentThread());
        return CompletableFuture.completedFuture(null);
    }

    // Deliberate self-invocation: bypasses Spring proxy, so @Async does NOT work.
    public void selfInvocation(long id) {
        log.info("[LAB13] self-invocation caller thread={}", Thread.currentThread());
        writeAudit(id);
    }
}
