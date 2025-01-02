package cz.cvut.fit.tjv.hall_of_fame.controller.mapper;

import cz.cvut.fit.tjv.hall_of_fame.controller.dto.QuoteDto;
import cz.cvut.fit.tjv.hall_of_fame.domain.Quote;
import cz.cvut.fit.tjv.hall_of_fame.service.*;
import org.springframework.stereotype.Component;

@Component
public class QuoteMapper implements MapperInterface<Quote, QuoteDto> {
    private final UserServiceInterface userService;
    private final LectureServiceInterface lectureService;

    public QuoteMapper(UserServiceInterface userService, LectureServiceInterface lectureService) {
        this.userService = userService;
        this.lectureService = lectureService;
    }

    @Override
    public QuoteDto toDto(Quote quote) {
        Long happenedOnId;
        if (quote.getHappenedOn() == null) {
            happenedOnId = null;
        }
        else {
            happenedOnId = quote.getHappenedOn().getId();
        }
        return new QuoteDto(
                quote.getId(),
                quote.getContent(),
                quote.getAuthor(),
                quote.getAddedBy().getId(),
                happenedOnId);
    }

    @Override
    public Quote toEntity(QuoteDto quoteDto) {
        Quote quote = new Quote();
        quote.setId(quoteDto.getId());
        quote.setContent(quoteDto.getContent());
        quote.setAuthor(quoteDto.getAuthor());
        if (quoteDto.getAddedById() != null) {
            quote.setAddedBy(userService.findById(quoteDto.getAddedById()));
        }
        if (quoteDto.getHappenedOnId() != null)
            quote.setHappenedOn(lectureService.findById(quoteDto.getHappenedOnId()));
        return quote;
    }
}
