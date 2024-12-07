package cz.cvut.fit.tjv.hall_of_fame.repository;

import cz.cvut.fit.tjv.hall_of_fame.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
