package cz.cvut.fit.tjv.hall_of_fame.service;

import cz.cvut.fit.tjv.hall_of_fame.domain.User;

public interface UserServiceInterface extends CrudServiceInterface<User, Long> {
    public User likeQuote(Long userId, Long quoteId);
    public User unlikeQuote(Long userId, Long quoteId);
}
