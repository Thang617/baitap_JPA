package com.cybersoft.demospringjpa09.Mapper;

import com.cybersoft.demospringjpa09.DTO.UserDTO;
import com.cybersoft.demospringjpa09.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public static UserDTO toDTO(User user) {

        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setUsername(user.getUsername());
        userDTO.setEmail(user.getEmail());
        userDTO.setFullName(user.getFullname());

        return userDTO;
    }

}
