package cz.cvut.fit.tjv.hall_of_fame.service;

import cz.cvut.fit.tjv.hall_of_fame.domain.Quote;
import cz.cvut.fit.tjv.hall_of_fame.repository.QuoteRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class QuoteService implements QuoteServiceInterface {
    private final QuoteRepository quoteRepository;

    public QuoteService(QuoteRepository quoteRepository) {
        this.quoteRepository = quoteRepository;
    }

    @Override
    public Quote create(Quote quote) {
        return quoteRepository.save(quote);
    }

    @Override
    public Quote findById(Long id) {
        return quoteRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Quote with id " + id + " not found"));
    }

    @Override
    public Iterable<Quote> findAll() {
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
}
