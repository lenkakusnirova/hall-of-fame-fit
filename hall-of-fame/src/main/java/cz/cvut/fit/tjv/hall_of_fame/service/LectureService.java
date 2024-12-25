package cz.cvut.fit.tjv.hall_of_fame.service;

import cz.cvut.fit.tjv.hall_of_fame.domain.Lecture;
import cz.cvut.fit.tjv.hall_of_fame.repository.LectureRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class LectureService implements LectureServiceInterface {
    private final LectureRepository lectureRepository;

    public LectureService(LectureRepository lectureRepository) {
        this.lectureRepository = lectureRepository;
    }

    @Override
    public Lecture create(Lecture lecture) {
        return lectureRepository.save(lecture);
    }

    @Override
    public Lecture findById(Long id) {
        return lectureRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Lecture with id " + id + " not found"));
    }

    @Override
    public Iterable<Lecture> findAll() {
        return lectureRepository.findAll();
    }

    @Override
    public Lecture update(Lecture lecture) {
        if (! lectureRepository.existsById(lecture.getId())) { throw new IllegalArgumentException("Lecture with id " + lecture.getId() + " does not exist"); }
        return lectureRepository.save(lecture);
    }

    @Override
    public void delete(Long id) {
        if (lectureRepository.existsById(id)) { throw new IllegalArgumentException("Lecture with id " + id + " does not exist"); }
        lectureRepository.deleteById(id);
    }
}
