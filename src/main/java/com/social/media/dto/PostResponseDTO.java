package com.social.media.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class PostResponseDTO {

    private String title;

    private String content;

    private LocalDateTime createdAt;

    private UUID authorId;

    private String authorName;
}
