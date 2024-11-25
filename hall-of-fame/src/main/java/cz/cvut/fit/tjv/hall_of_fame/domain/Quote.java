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
    Long id;
    @Column(nullable = false)
    String content;
    String author;

    @ManyToOne
    User addedBy;

    @ManyToMany(mappedBy = "likedQuotes")
    Set<User> likedBy;

    @ManyToOne
    Lecture happenedOn;
}
