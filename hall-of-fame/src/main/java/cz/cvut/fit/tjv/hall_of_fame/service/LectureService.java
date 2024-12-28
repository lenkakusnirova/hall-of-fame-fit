package cz.cvut.fit.tjv.hall_of_fame.service;

import cz.cvut.fit.tjv.hall_of_fame.domain.Lecture;
import cz.cvut.fit.tjv.hall_of_fame.domain.Quote;
import cz.cvut.fit.tjv.hall_of_fame.repository.LectureRepository;
import cz.cvut.fit.tjv.hall_of_fame.repository.QuoteRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class LectureService implements LectureServiceInterface {
    private final LectureRepository lectureRepository;
    private final QuoteRepository quoteRepository;

    public LectureService(LectureRepository lectureRepository, QuoteRepository quoteRepository) {
        this.lectureRepository = lectureRepository;
        this.quoteRepository = quoteRepository;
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
    public List<Lecture> findAll() {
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

    @Override
    public Lecture addQuote(Long lectureId, Long quoteId) {
        Lecture lecture = lectureRepository.findById(lectureId).orElseThrow(()->new IllegalArgumentException("Lecture with id " + lectureId + " does not exist"));
        Quote quote = quoteRepository.findById(quoteId).orElseThrow(()->new IllegalArgumentException("Quote with id " + quoteId + " does not exist"));
        lecture.addQuote(quote);
        return lectureRepository.save(lecture);
    }

    @Override
    public Lecture removeQuote(Long lectureId, Long quoteId) {
        Lecture lecture = lectureRepository.findById(lectureId).orElseThrow(()->new IllegalArgumentException("Lecture with id " + lectureId + " does not exist"));
        Quote quote = quoteRepository.findById(quoteId).orElseThrow(()->new IllegalArgumentException("Quote with id " + quoteId + " does not exist"));
        lecture.removeQuote(quote);
        return lectureRepository.save(lecture);
    }
}
