package cz.cvut.fit.tjv.hall_of_fame.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Lecture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_lecture")
    private Long id;
    private Date date;
    private String subject;

    @OneToMany(mappedBy = "happenedOn", orphanRemoval = true, cascade = CascadeType.ALL)
    private List<Quote> quotes;

    public void addQuote(Quote quote) {
        if (quotes.contains(quote)) { throw new IllegalArgumentException("Quote already exists in this lecture"); }
        quotes.add(quote);
    }
    public void removeQuote(Quote quote) {
        if (! quotes.remove(quote)) { throw new IllegalArgumentException("Quote does not exist in this lecture"); }
    }
}
