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
@Table(name = "user_account")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_user")
    Long id;
    @Column(nullable = false, unique = true)
    String username;

    @OneToMany(mappedBy = "addedBy", orphanRemoval = true, cascade = CascadeType.ALL)
    List<Quote> addedQuotes;

    @ManyToMany
    @JoinTable(
            name = "user_quote_likes",
            joinColumns = @JoinColumn(name = "id_quote"),
            inverseJoinColumns = @JoinColumn(name = "id_user")
    )
    Set<Quote> likedQuotes;
}
