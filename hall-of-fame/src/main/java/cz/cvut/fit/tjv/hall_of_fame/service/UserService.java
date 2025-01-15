package cz.cvut.fit.tjv.hall_of_fame.service;

import cz.cvut.fit.tjv.hall_of_fame.domain.Quote;
import cz.cvut.fit.tjv.hall_of_fame.domain.User;
import cz.cvut.fit.tjv.hall_of_fame.repository.QuoteRepository;
import cz.cvut.fit.tjv.hall_of_fame.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@Transactional
public class UserService implements UserServiceInterface {
    private final UserRepository userRepository;
    private final QuoteRepository quoteRepository;

    public UserService(UserRepository userRepository, QuoteRepository quoteRepository) {
        this.userRepository = userRepository;
        this.quoteRepository = quoteRepository;
    }

    @Override
    public User create(User user) {
        if (userRepository.findByUsername(user.getUsername()) != null) {
            throw new IllegalArgumentException("User with username " + user.getUsername() + " already exists");
        }
        user.setId(null);
        return userRepository.save(user);
    }

    @Override
    public User findById(Long id) throws EntityNotFoundException {
        return userRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("User with id " + id + " not found"));
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User update(User user) {
        if (! userRepository.existsById(user.getId())) { throw new IllegalArgumentException("User with id " + user.getId() + " does not exist"); }
        User checkName = userRepository.findByUsername(user.getUsername());
        if (checkName != null && !Objects.equals(checkName.getId(), user.getId())) {throw new IllegalArgumentException("User with username " + user.getUsername() + " already exists");}
        return userRepository.save(user);
    }

    @Override
    public void delete(Long id) {
        if (! userRepository.existsById(id)) { throw new IllegalArgumentException("User with id " + id + " does not exist"); }
        userRepository.deleteById(id);
    }

    @Override
    public User likeQuote(Long userId, Long quoteId) {
        User user = userRepository.findById(userId).orElseThrow(()-> new IllegalArgumentException("User with id " + userId + " does not exist"));
        Quote quote = quoteRepository.findById(quoteId).orElseThrow(()-> new IllegalArgumentException("Quote with id " + quoteId + " does not exist"));
        user.addLikedQuote(quote);
        return userRepository.save(user);
    }

    @Override
    public User unlikeQuote(Long userId, Long quoteId) {
        User user = userRepository.findById(userId).orElseThrow(()-> new IllegalArgumentException("User with id " + userId + " does not exist"));
        Quote quote = quoteRepository.findById(quoteId).orElseThrow(()-> new IllegalArgumentException("Quote with id " + quoteId + " does not exist"));
        user.removeLikedQuote(quote);
        return userRepository.save(user);
    }

}
