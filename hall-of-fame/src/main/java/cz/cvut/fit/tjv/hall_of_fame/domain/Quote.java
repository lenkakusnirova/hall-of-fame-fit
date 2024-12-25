package cz.cvut.fit.tjv.hall_of_fame.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Quote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_quote")
    private Long id;
    @Column(nullable = false)
    private String content;
    private String author;

    @ManyToOne
    private User addedBy;

    @ManyToMany(mappedBy = "likedQuotes")
    private Set<User> likedBy;

    @ManyToOne
    private Lecture happenedOn;

    public void addLikedBy(User user) {
        likedBy.add(user);
    }
    public void removeLikedBy(User user) {
        likedBy.remove(user);
    }
}
