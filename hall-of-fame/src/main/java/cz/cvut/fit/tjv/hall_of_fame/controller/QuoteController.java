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
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/quote")
public class QuoteController {
    private final UserServiceInterface userService;
    private final QuoteServiceInterface quoteService;
    private final LectureServiceInterface lectureService;
    private final MapperInterface<User, UserDto> userMapper;
    private final MapperInterface<Quote, QuoteDto> quoteMapper;
    private final MapperInterface<Lecture, LectureDto> lectureMapper;

    public QuoteController(UserServiceInterface userService, QuoteServiceInterface quoteService, LectureServiceInterface lectureService, MapperInterface<User, UserDto> userMapper, MapperInterface<Quote, QuoteDto> quoteMapper, MapperInterface<Lecture, LectureDto> lectureMapper) {
        this.userService = userService;
        this.quoteService = quoteService;
        this.lectureService = lectureService;
        this.userMapper = userMapper;
        this.quoteMapper = quoteMapper;
        this.lectureMapper = lectureMapper;
    }

    @GetMapping
    public List<QuoteDto> getQuotes() {
        return quoteService.findAll().stream().map(quoteMapper::toDto).toList();
    }

    @GetMapping(path = "{id}")
    public QuoteDto getQuoteById(@PathVariable("id") Long id) {
        return quoteMapper.toDto(quoteService.findById(id));
    }

    @GetMapping(path = "{id}/liked_by")
    public List<UserDto> getLikedBy(@PathVariable("id") Long id) {
        return quoteService.findById(id).getLikedBy().stream().map(userMapper::toDto).toList();
    }

    @PostMapping
    public QuoteDto createQuote(@RequestBody QuoteDto quoteDto) {
        Quote quote = quoteService.create(quoteMapper.toEntity(quoteDto));
        userService.addQuote(quoteDto.getAddedById(), quote.getId());
        lectureService.addQuote(quoteDto.getHappenedOnId(), quote.getId());
        return quoteMapper.toDto(quote);
    }

    @PutMapping(path = "{id}")
    public QuoteDto updateQuote(@PathVariable("id") Long id, @RequestBody QuoteDto quoteDto) {
        Quote quote = quoteMapper.toEntity(quoteDto);
        quote.setId(id);
        quote.setLikedBy(quoteService.findById(id).getLikedBy());
        return quoteMapper.toDto(quoteService.update(quote));
    }

    @DeleteMapping(path = "{id}")
    public void deleteQuote(@PathVariable("id") Long id) {
        Quote quote = quoteService.findById(id);
        userService.removeQuote(quote.getAddedBy().getId(), quote.getId());
        lectureService.removeQuote(quote.getHappenedOn().getId(), quote.getId());
        quoteService.delete(id);
    }

    @PutMapping(path = "{quoteId}/liked_by/{userId}")
    public void like(@PathVariable("quoteId") Long quoteId, @PathVariable("userId") Long userId) {
        quoteService.likeByUser(quoteId, userId);
        userService.likeQuote(userId, quoteId);
    }

    @DeleteMapping(path = "{quoteId}/liked_by/{userId}")
    public void unlike(@PathVariable("quoteId") Long quoteId, @PathVariable("userId") Long userId) {
        quoteService.unlikeByUser(quoteId, userId);
        userService.unlikeQuote(userId, quoteId);
    }
}
