package com.cybersoft.demospringjpa09.Service;

import com.cybersoft.demospringjpa09.DTO.UserDTO;
import com.cybersoft.demospringjpa09.entity.User;

import java.util.List;

public interface UserServices {

    List<UserDTO> getAllUsers();
    UserDTO findByEmailAndPassword(String email, String password);

}
