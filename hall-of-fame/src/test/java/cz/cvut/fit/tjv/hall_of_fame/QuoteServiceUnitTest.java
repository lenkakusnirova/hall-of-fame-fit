package cz.cvut.fit.tjv.hall_of_fame;

import cz.cvut.fit.tjv.hall_of_fame.domain.Lecture;
import cz.cvut.fit.tjv.hall_of_fame.domain.Quote;
import cz.cvut.fit.tjv.hall_of_fame.domain.User;
import cz.cvut.fit.tjv.hall_of_fame.repository.QuoteRepository;
import cz.cvut.fit.tjv.hall_of_fame.repository.UserRepository;
import cz.cvut.fit.tjv.hall_of_fame.service.QuoteService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class QuoteServiceUnitTest {
    @Test
    public void TestFindAll() {
        QuoteRepository quoteRepo = mock(QuoteRepository.class);
        UserRepository userRepo = mock(UserRepository.class);

        when(quoteRepo.findAll()).thenReturn(List.of(
                new Quote(0L, "quote0", "author0", new User(), Set.of(), new Lecture()),
                new Quote(1L, "quote1", "author1", new User(), Set.of(), new Lecture()),
                new Quote(2L, "quote2", "author2", new User(), Set.of(), new Lecture())
        ));

        QuoteService quoteService = new QuoteService(quoteRepo, userRepo);
        List<Quote> quotes = quoteService.findAll();
        Assertions.assertEquals(3, quotes.size());
        Assertions.assertEquals(0L, quotes.get(0).getId());
        Assertions.assertEquals("quote0", quotes.get(0).getContent());
        Assertions.assertEquals("author0", quotes.get(0).getAuthor());
        Assertions.assertEquals(1L, quotes.get(1).getId());
        Assertions.assertEquals("quote1", quotes.get(1).getContent());
        Assertions.assertEquals("author1", quotes.get(1).getAuthor());
        Assertions.assertEquals(2L, quotes.get(2).getId());
        Assertions.assertEquals("quote2", quotes.get(2).getContent());
        Assertions.assertEquals("author2", quotes.get(2).getAuthor());
    }

    @Test
    public void testFindById() {
        QuoteRepository quoteRepo = mock(QuoteRepository.class);
        UserRepository userRepo = mock(UserRepository.class);
        when(quoteRepo.findById(1L)).thenReturn(
                Optional.of(new Quote(1L, "quote", "author", new User(), Set.of(), new Lecture())));

        QuoteService quoteService = new QuoteService(quoteRepo, userRepo);
        Quote quote = quoteService.findById(1L);
        Assertions.assertEquals(1L, quote.getId());
        Assertions.assertEquals("quote", quote.getContent());
        Assertions.assertEquals("author", quote.getAuthor());
    }

    @Test
    public void testLikeByUser() {
        QuoteRepository quoteRepo = mock(QuoteRepository.class);
        UserRepository userRepo = mock(UserRepository.class);

        Quote quote = new Quote(1L, "quote", "author", new User(), new HashSet<>(), new Lecture());
        User user = new User(0L, "username", List.of(), Set.of());
        when(quoteRepo.findById(quote.getId())).thenReturn(Optional.of(quote));
        when(userRepo.findById(user.getId())).thenReturn(Optional.of(user));

        QuoteService quoteService = new QuoteService(quoteRepo, userRepo);
        quoteService.likeByUser(quote.getId(), user.getId());
        Assertions.assertEquals(Set.of(user), quote.getLikedBy());
    }

}
