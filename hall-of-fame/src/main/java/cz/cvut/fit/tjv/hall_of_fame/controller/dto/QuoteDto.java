package cz.cvut.fit.tjv.hall_of_fame.controller.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class QuoteDto {
    @Schema(hidden = true)
    private final Long id;
    @Schema(example = "Ford... you're turning into a penguin. Stop it.", required = true)
    private final String content;
    @Schema(example = "Douglas Adams")
    private final String author;
    @Schema(required = true)
    private final Long addedById;
    private final Long happenedOnId;
}
