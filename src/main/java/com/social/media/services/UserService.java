package com.social.media.services;

import com.social.media.dto.PostResponseDTO;
import com.social.media.dto.UserResponseDTO;
import com.social.media.entities.Post;
import com.social.media.repositories.PostRepository;
import com.social.media.repositories.UserRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public UserResponseDTO  getUser(UUID id){
        return userRepository.findById(id).orElseThrow(NullPointerException::new);
    }

    public List<PostResponseDTO> getAllPosts(UUID id){
        return postRepository.findByAuthorId(id);
    }


}
