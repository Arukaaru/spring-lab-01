package kz.iitu.springlab01.reviews;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "book_review", uniqueConstraints =
        @UniqueConstraint(name = "uq_book_review_reader", columnNames = {"book_id", "reader"}))
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "book_id", nullable = false)
    private long bookId;

    @Column(nullable = false, length = 60)
    private String reader;

    @Column(nullable = false)
    private int rating;

    @Column(name = "comment_text", length = 500)
    private String comment;

    protected Review() { }

    public Review(long bookId, String reader, int rating, String comment) {
        this.bookId = bookId;
        this.reader = reader;
        this.rating = rating;
        this.comment = comment;
    }

    public Long getId() { return id; }
    public long getBookId() { return bookId; }
    public String getReader() { return reader; }
    public int getRating() { return rating; }
    public String getComment() { return comment; }
}
