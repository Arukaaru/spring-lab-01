-- Variant 4: JPA-backed AuthorService and asynchronous audit log.
CREATE TABLE lab13_author (
    id BIGINT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    bio VARCHAR(500) NOT NULL
);
INSERT INTO lab13_author (id, name, bio) VALUES
    (1, 'Joshua Bloch', 'Author of Effective Java'),
    (2, 'Robert C. Martin', 'Author of Clean Code');

CREATE TABLE lab13_audit (
    id BIGSERIAL PRIMARY KEY,
    record_id BIGINT NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL
);
