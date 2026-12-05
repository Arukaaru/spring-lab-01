package kz.iitu.springlab01.lab13;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "lab13_author")
public class AuthorEntity {
    @Id
    private Long id;
    @Column(nullable = false, length = 150)
    private String name;
    @Column(nullable = false, length = 500)
    private String bio;

    protected AuthorEntity() {}
    public AuthorEntity(Long id, String name, String bio) {
        this.id = id;
        this.name = name;
        this.bio = bio;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getBio() { return bio; }
    public void setName(String name) { this.name = name; }
    public void setBio(String bio) { this.bio = bio; }
}
