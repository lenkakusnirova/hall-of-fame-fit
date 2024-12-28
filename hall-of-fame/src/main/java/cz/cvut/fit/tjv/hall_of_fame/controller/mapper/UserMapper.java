package cz.cvut.fit.tjv.hall_of_fame.controller.mapper;

import cz.cvut.fit.tjv.hall_of_fame.controller.dto.UserDto;
import cz.cvut.fit.tjv.hall_of_fame.domain.User;
import cz.cvut.fit.tjv.hall_of_fame.service.UserServiceInterface;
import org.springframework.stereotype.Component;

@Component
public class UserMapper implements MapperInterface<User, UserDto> {;

    @Override
    public UserDto toDto(User user) {
        return new UserDto(user.getId(), user.getUsername());
    }

    @Override
    public User toEntity(UserDto userDto) {
        User user = new User();
        user.setId(userDto.getId());
        user.setUsername(userDto.getUsername());
        return user;
    }
}
