package com.social.media.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class PostRequestDTO {
    @NotBlank
    private String title;
    @NotBlank
    private String content;

    @NotNull
    private UUID authorId;
}
