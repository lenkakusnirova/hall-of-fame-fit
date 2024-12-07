package cz.cvut.fit.tjv.hall_of_fame.repository;

import cz.cvut.fit.tjv.hall_of_fame.domain.Quote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuoteRepository extends JpaRepository<Quote, Long> {
}
