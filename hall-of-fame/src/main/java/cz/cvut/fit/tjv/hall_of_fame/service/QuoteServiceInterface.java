package cz.cvut.fit.tjv.hall_of_fame.service;

import cz.cvut.fit.tjv.hall_of_fame.domain.Quote;

public interface QuoteServiceInterface extends CrudServiceInterface<Quote, Long> {
    public Quote likeByUser(Long quoteId, Long userId);
    public Quote unlikeByUser(Long quoteId, Long userId);
}
