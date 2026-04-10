package cz.cvut.fit.tjv.hall_of_fame.service;

import cz.cvut.fit.tjv.hall_of_fame.domain.Quote;
import cz.cvut.fit.tjv.hall_of_fame.domain.User;
import cz.cvut.fit.tjv.hall_of_fame.repository.QuoteRepository;
import cz.cvut.fit.tjv.hall_of_fame.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class QuoteService implements QuoteServiceInterface {
    private final QuoteRepository quoteRepository;
    private final UserRepository userRepository;

    public QuoteService(QuoteRepository quoteRepository, UserRepository userRepository) {
        this.quoteRepository = quoteRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Quote create(Quote quote) {
        if (quote.getAddedBy() == null) {
            throw new IllegalArgumentException("Quote has no addedBy");
        }
        quote.setId(null);
        return quoteRepository.save(quote);
    }

    @Override
    public Quote findById(Long id) {
        return quoteRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Quote with id " + id + " not found"));
    }

    @Override
    public List<Quote> findAll() {
        return quoteRepository.findAll();
    }

    @Override
    public Quote update(Quote quote) {
        if (! quoteRepository.existsById(quote.getId())) {throw new IllegalArgumentException("Quote with id " + quote.getId() + " does not exist");}
        return quoteRepository.save(quote);
    }

    @Override
    public void delete(Long id) {
        if (! quoteRepository.existsById(id)) {throw new IllegalArgumentException("Quote with id " + id + " does not exist");}
        quoteRepository.deleteById(id);
    }

    @Override
    public Quote likeByUser(Long quoteId, Long userId) {
        Quote quote = quoteRepository.findById(quoteId).orElseThrow(()->new IllegalArgumentException("Quote with id " + quoteId + " does not exist"));
        User user = userRepository.findById(userId).orElseThrow(()->new IllegalArgumentException("User with id " + userId + " does not exist"));
        quote.addLikedBy(user);
        return quoteRepository.save(quote);
    }

    @Override
    public Quote unlikeByUser(Long quoteId, Long userId) {
        Quote quote = quoteRepository.findById(quoteId).orElseThrow(()->new IllegalArgumentException("Quote with id " + quoteId + " does not exist"));
        User user = userRepository.findById(userId).orElseThrow(()->new IllegalArgumentException("User with id " + userId + " does not exist"));
        quote.removeLikedBy(user);
        return quoteRepository.save(quote);
    }

    @Override
    public List<Quote> finaAllOrderByLikes() {
        return quoteRepository.findAllOrderByLikes();
    }
}
