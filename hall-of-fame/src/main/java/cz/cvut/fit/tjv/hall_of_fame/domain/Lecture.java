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
    Long id;
    Date date;
    String subject;

    @OneToMany(mappedBy = "happenedOn", orphanRemoval = true, cascade = CascadeType.ALL)
    List<Quote> quotes;
}
