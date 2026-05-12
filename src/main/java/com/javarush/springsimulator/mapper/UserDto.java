package com.javarush.springsimulator.mapper;

import com.javarush.springsimulator.model.user.User;
import com.javarush.springsimulator.model.user.UserRequestTo;
import com.javarush.springsimulator.model.user.UserResponseTo;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserDto {
    UserResponseTo out(User entity);
    User in(UserRequestTo inputDto);
}
