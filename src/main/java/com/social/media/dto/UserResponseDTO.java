package com.social.media.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.UUID;

@Data
public class UserResponseDTO {

    private UUID id;

    private String username;


    private String email;
}
