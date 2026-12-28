package com.social.media.services;

import com.social.media.dto.PostResponseDTO;
import com.social.media.dto.UserResponseDTO;
import com.social.media.entities.Post;
import com.social.media.mappers.UserMapper;
import com.social.media.repositories.PostRepository;
import com.social.media.repositories.UserRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PostRepository postRepository;

    private UserMapper userMapper;

    public UserResponseDTO  getUser(UUID id){

        return userMapper.buildUserResponseDTO(userRepository.findById(id).orElseThrow(()-> new RuntimeException("Cannot find user with id:" + id)));
    }

    public List<PostResponseDTO> getAllPosts(UUID id){
        return postRepository.findByAuthorId(id);
    }


}
