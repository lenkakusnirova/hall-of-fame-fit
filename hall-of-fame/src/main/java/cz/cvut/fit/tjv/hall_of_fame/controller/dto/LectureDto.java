package cz.cvut.fit.tjv.hall_of_fame.controller.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class LectureDto {
    @Schema(hidden = true)
    private final Long id;
    @Schema(example = "29-2-2000", required = true)
    private final String date;
    @Schema(example = "BI-PPT", required = true)
    private final String subject;
}
