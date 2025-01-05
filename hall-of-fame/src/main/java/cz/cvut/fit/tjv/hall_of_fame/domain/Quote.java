package cz.cvut.fit.tjv.hall_of_fame.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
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
        if (! likedBy.remove(user)) { throw new IllegalArgumentException("User does not exist in liked by"); };
    }
}
