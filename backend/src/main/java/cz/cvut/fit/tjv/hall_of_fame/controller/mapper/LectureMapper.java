package cz.cvut.fit.tjv.hall_of_fame.controller.mapper;

import cz.cvut.fit.tjv.hall_of_fame.controller.dto.LectureDto;
import cz.cvut.fit.tjv.hall_of_fame.domain.Lecture;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.text.SimpleDateFormat;

@Component
public class LectureMapper implements MapperInterface<Lecture, LectureDto> {
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

    @Override
    public LectureDto toDto(Lecture lecture) {
        return new LectureDto(lecture.getId(), dateFormat.format(lecture.getDate()), lecture.getSubject());
    }

    @Override
    public Lecture toEntity(LectureDto lectureDto) {
        Lecture lecture = new Lecture();
        lecture.setId(lectureDto.getId());
        try {
            lecture.setDate(dateFormat.parse(lectureDto.getDate()));
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid date format");
        }
        lecture.setSubject(lectureDto.getSubject());
        return lecture;
    }
}
