package com.social.media.mappers;

import com.social.media.dto.UserRequestDTO;
import com.social.media.dto.UserResponseDTO;
import com.social.media.entities.User;

public class UserMapper {

    private User user;

    private UserResponseDTO userResponseDTO;




    public UserResponseDTO buildUserResponseDTO(User user){
        userResponseDTO.setEmail(user.getEmail());
        userResponseDTO.setId(user.getId());
        userResponseDTO.setUsername(user.getUsername());

        return userResponseDTO;
    }


    public User buildUser(UserRequestDTO userRequestDTO){
        user.setEmail(userRequestDTO.getEmail());
        user.setPassword(userRequestDTO.getPassword());
        user.setUsername(userRequestDTO.getUsername());


        return user;
    }
}
