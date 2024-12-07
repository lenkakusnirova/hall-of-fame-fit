package cz.cvut.fit.tjv.hall_of_fame.repository;

import cz.cvut.fit.tjv.hall_of_fame.domain.Lecture;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LectureRepository extends JpaRepository<Lecture, Long> {
}
