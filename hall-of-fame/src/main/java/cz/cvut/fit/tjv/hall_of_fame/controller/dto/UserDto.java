package cz.cvut.fit.tjv.hall_of_fame.controller.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class UserDto {
    @Schema(hidden = true)
    private final Long id;
    @Schema(example = "zafphod beeblebrox", required = true)
    private final String username;
}
