-- Lab 12, individual variant 4: persistent book reviews.
-- book_id is not an FK because the legacy BookRepository stores books in a ConcurrentHashMap.
CREATE TABLE book_review (
    id BIGSERIAL PRIMARY KEY,
    book_id BIGINT NOT NULL,
    reader VARCHAR(60) NOT NULL,
    rating INTEGER NOT NULL CHECK (rating BETWEEN 1 AND 5),
    comment_text VARCHAR(500),
    CONSTRAINT uq_book_review_reader UNIQUE (book_id, reader)
);
CREATE INDEX ix_book_review_book_id ON book_review (book_id);
