package cz.cvut.fit.tjv.hall_of_fame.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class QuoteDto {
    private final Long id;
    private final String content;
    private final String author;
    private final Long addedById;
    private final Long happenedOnId;
}
