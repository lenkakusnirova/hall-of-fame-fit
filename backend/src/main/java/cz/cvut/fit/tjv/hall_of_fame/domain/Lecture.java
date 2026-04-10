package cz.cvut.fit.tjv.hall_of_fame.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Lecture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_lecture")
    private Long id;
    @Column(nullable = false)
    private Date date;
    @Column(nullable = false)
    private String subject;

    @OneToMany(mappedBy = "happenedOn"/*, orphanRemoval = true, cascade = CascadeType.ALL*/)
    private List<Quote> quotes;
}