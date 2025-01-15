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
@RequestMapping("/users")
public class UserController {
    private final UserServiceInterface userService;
    private final QuoteServiceInterface quoteService;
    private final LectureServiceInterface lectureService;
    private final MapperInterface<User, UserDto> userMapper;
    private final MapperInterface<Quote, QuoteDto> quoteMapper;
    private final MapperInterface<Lecture, LectureDto> lectureMapper;

    public UserController(UserServiceInterface userService, QuoteServiceInterface quoteService, LectureServiceInterface lectureService, MapperInterface<User, UserDto> userMapper, MapperInterface<Quote, QuoteDto> quoteMapper, MapperInterface<Lecture, LectureDto> lectureMapper) {
        this.userService = userService;
        this.quoteService = quoteService;
        this.lectureService = lectureService;
        this.userMapper = userMapper;
        this.quoteMapper = quoteMapper;
        this.lectureMapper = lectureMapper;
    }

    @GetMapping
    public List<UserDto> getUsers() {
        return userService.findAll().stream().map(userMapper::toDto).toList();
    }

    @GetMapping(path = "{id}")
    public UserDto getUserById(@PathVariable ("id") Long id) {
        return userMapper.toDto(userService.findById(id));
    }

    @GetMapping(path = "{id}/added-quotes")
    public List<QuoteDto> getUserAddedQuotes(@PathVariable ("id") Long id) {
        return userService.findById(id).getAddedQuotes().stream().map(quoteMapper::toDto).toList();
    }

    @GetMapping(path = "{id}/liked-quotes")
    public List<QuoteDto> getUserLikedQuotes(@PathVariable ("id") Long id) {
        return userService.findById(id).getLikedQuotes().stream().map(quoteMapper::toDto).toList();
    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "400", description = "Bad Request"),
            @ApiResponse(responseCode = "422", description = "Supplied entity was not found")
    })
    @PostMapping
    public UserDto createUser(@RequestBody UserDto userDto) {
        return userMapper.toDto(userService.create(userMapper.toEntity(userDto)));
    }

    @PutMapping(path = "{id}")
    public UserDto updateUser(@PathVariable ("id") Long id, @RequestBody UserDto userDto) {
        User user = userMapper.toEntity(userDto);
        user.setId(id);
        user.setAddedQuotes(userService.findById(id).getAddedQuotes());
        user.setLikedQuotes(userService.findById(id).getLikedQuotes());
        return userMapper.toDto(userService.update(user));
    }

    @DeleteMapping(path = "{id}")
    public void deleteUser(@PathVariable ("id") Long id) {
        userService.delete(id);
    }

}