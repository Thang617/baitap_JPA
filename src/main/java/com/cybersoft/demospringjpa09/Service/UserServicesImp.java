package com.cybersoft.demospringjpa09.Service;

import com.cybersoft.demospringjpa09.DTO.UserDTO;
import com.cybersoft.demospringjpa09.Mapper.UserMapper;
import com.cybersoft.demospringjpa09.Repository.UserRepository;
import com.cybersoft.demospringjpa09.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServicesImp implements UserServices {


    @Autowired
    private UserRepository userRepository;

    @Override
    public List<UserDTO> getAllUsers() {
//    List<UserDTO> userDTOS = new ArrayList<>();
//    List<User> listUsers = userRepository.findAll();
//    listUsers.forEach(user -> {
//        UserDTO userDTO = new UserDTO();
//        userDTO.setId(user.getId());
//        userDTO.setUsername(user.getUsername());
//        userDTO.setEmail(user.getEmail());
//        userDTO.setRoleName(user.getRole().getName());
//        userDTOS.add(userDTO);
//    });
//
//        return userDTOS;
        return userRepository.findAll().stream().map(UserMapper::toDTO).toList();
    }

    @Override
    public UserDTO findByEmailAndPassword(String email, String password) {
        Optional<User> optionalUser = userRepository.findByEmailAndPassword(email, password);
        UserDTO userDTO = new UserDTO();
        if(optionalUser.isPresent()) {
            User user = optionalUser.get();
            userDTO.setId(user.getId());
            userDTO.setUsername(user.getUsername());
            userDTO.setEmail(user.getEmail());
            userDTO.setRoleName(user.getRole().getName());
        }
        return userDTO;

//        Optional<User> optionalUser = userRepository.findByEmailAndPassword(email, password);
//        User user = optionalUser.orElse(new User());
//        return UserMapper.toDTO(user);
    }
}
