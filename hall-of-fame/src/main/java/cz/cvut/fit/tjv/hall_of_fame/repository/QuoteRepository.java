package cz.cvut.fit.tjv.hall_of_fame.repository;

import cz.cvut.fit.tjv.hall_of_fame.domain.Quote;
import cz.cvut.fit.tjv.hall_of_fame.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuoteRepository extends JpaRepository<Quote, Long> {
    @Query(value = "select q from Quote q order by size(q.likedBy) desc")
    List<Quote> findAllOrderByLikes();
}
