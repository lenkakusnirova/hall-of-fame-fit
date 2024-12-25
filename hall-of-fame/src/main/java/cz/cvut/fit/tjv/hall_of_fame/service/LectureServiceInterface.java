package cz.cvut.fit.tjv.hall_of_fame.service;

import cz.cvut.fit.tjv.hall_of_fame.domain.Lecture;

public interface LectureServiceInterface extends CrudServiceInterface<Lecture, Long> {
    public Lecture addQuote(Long lectureId, Long quoteId);
    public Lecture removeQuote(Long lectureId, Long quoteId);
}
