package cz.cvut.fit.tjv.hall_of_fame.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class LectureDto {
    private final Long id;
    private final String date;
    private final String subject;
}
