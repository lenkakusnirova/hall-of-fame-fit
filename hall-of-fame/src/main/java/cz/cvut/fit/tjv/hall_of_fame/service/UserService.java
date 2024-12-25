package cz.cvut.fit.tjv.hall_of_fame.service;

import cz.cvut.fit.tjv.hall_of_fame.domain.User;
import cz.cvut.fit.tjv.hall_of_fame.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class UserService implements UserServiceInterface {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User create(User user) {
        return userRepository.save(user);
    }

    @Override
    public User findById(Long id) throws EntityNotFoundException {
        return userRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("User with id " + id + " not found"));
    }

    @Override
    public Iterable<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User update(User user) {
        if (! userRepository.existsById(user.getId())) { throw new IllegalArgumentException("User with id " + user.getId() + " does not exist"); }
        return userRepository.save(user);
    }

    @Override
    public void delete(Long id) {
        if (! userRepository.existsById(id)) { throw new IllegalArgumentException("User with id " + id + " does not exist"); }
        userRepository.deleteById(id);
    }
}
