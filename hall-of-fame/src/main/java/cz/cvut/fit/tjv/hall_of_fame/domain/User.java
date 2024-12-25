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
    private Long id;
    @Column(nullable = false, unique = true)
    private String username;

    @OneToMany(mappedBy = "addedBy", orphanRemoval = true, cascade = CascadeType.ALL)
    private List<Quote> addedQuotes;

    @ManyToMany
    @JoinTable(
            name = "user_quote_likes",
            joinColumns = @JoinColumn(name = "id_quote"),
            inverseJoinColumns = @JoinColumn(name = "id_user")
    )
    private Set<Quote> likedQuotes;

    public void addQuote(Quote quote) {
        addedQuotes.add(quote);
    }

    public void removeQuote(Quote quote) {
        addedQuotes.remove(quote);
    }

    public void addLikedQuote(Quote quote) {
        likedQuotes.add(quote);
    }
    public void removeLikedQuote(Quote quote) {
        likedQuotes.remove(quote);
    }
}
