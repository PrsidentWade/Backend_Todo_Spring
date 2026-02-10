package org.president.todoappsecurity.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.president.todoappsecurity.DTO.UserDTO;
import org.president.todoappsecurity.Entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(source = "role", target = "role")
    UserDTO toDT0(User user);

    @Mapping(target = "password", ignore = true)
    User toEntity(UserDTO userDTO);

}
