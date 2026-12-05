package kz.iitu.springlab01.lab13;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "lab13_audit")
public class AuditEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "record_id", nullable = false)
    private long recordId;
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected AuditEntry() {}
    public AuditEntry(long recordId) {
        this.recordId = recordId;
        this.createdAt = Instant.now();
    }
}
