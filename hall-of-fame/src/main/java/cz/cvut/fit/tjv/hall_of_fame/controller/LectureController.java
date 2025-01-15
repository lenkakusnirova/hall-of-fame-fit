package cz.cvut.fit.tjv.hall_of_fame.controller;

import cz.cvut.fit.tjv.hall_of_fame.controller.dto.LectureDto;
import cz.cvut.fit.tjv.hall_of_fame.controller.dto.QuoteDto;
import cz.cvut.fit.tjv.hall_of_fame.controller.dto.UserDto;
import cz.cvut.fit.tjv.hall_of_fame.controller.mapper.MapperInterface;
import cz.cvut.fit.tjv.hall_of_fame.domain.Lecture;
import cz.cvut.fit.tjv.hall_of_fame.domain.Quote;
import cz.cvut.fit.tjv.hall_of_fame.domain.User;
import cz.cvut.fit.tjv.hall_of_fame.service.LectureServiceInterface;
import cz.cvut.fit.tjv.hall_of_fame.service.QuoteServiceInterface;
import cz.cvut.fit.tjv.hall_of_fame.service.UserServiceInterface;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lectures")
public class LectureController {
    private final UserServiceInterface userService;
    private final QuoteServiceInterface quoteService;
    private final LectureServiceInterface lectureService;
    private final MapperInterface<User, UserDto> userMapper;
    private final MapperInterface<Quote, QuoteDto> quoteMapper;
    private final MapperInterface<Lecture, LectureDto> lectureMapper;

    public LectureController(UserServiceInterface userService, QuoteServiceInterface quoteService, LectureServiceInterface lectureService, MapperInterface<User, UserDto> userMapper, MapperInterface<Quote, QuoteDto> quoteMapper, MapperInterface<Lecture, LectureDto> lectureMapper) {
        this.userService = userService;
        this.quoteService = quoteService;
        this.lectureService = lectureService;
        this.userMapper = userMapper;
        this.quoteMapper = quoteMapper;
        this.lectureMapper = lectureMapper;
    }

    @GetMapping
    public List<LectureDto> getLectures() {
        return lectureService.findAll().stream().map(lectureMapper::toDto).toList();
    }

    @GetMapping(path = "{id}")
    public LectureDto getLectureById(@PathVariable("id") Long id) {
        return lectureMapper.toDto(lectureService.findById(id));
    }

    @GetMapping(path = "{id}/quotes")
    public List<QuoteDto> getLectureQuotes(@PathVariable("id") Long id) {
        return lectureService.findById(id).getQuotes().stream().map(quoteMapper::toDto).toList();
    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "400", description = "Bad Request"),
            @ApiResponse(responseCode = "422", description = "Supplied entity was not found")
    })
    @PostMapping
    public LectureDto createLecture(@RequestBody LectureDto lectureDto) {
        return lectureMapper.toDto(lectureService.create(lectureMapper.toEntity(lectureDto)));
    }

    @PutMapping(path = "{id}")
    public LectureDto updateLecture(@PathVariable("id") Long id, @RequestBody LectureDto lectureDto) {
        Lecture lecture = lectureMapper.toEntity(lectureDto);
        lecture.setId(id);
        lecture.setQuotes(lectureService.findById(id).getQuotes());
        return lectureMapper.toDto(lectureService.update(lecture));
    }

    @DeleteMapping(path = "{id}")
    public void deleteLecture(@PathVariable("id") Long id) {
        lectureService.delete(id);
    }

}
