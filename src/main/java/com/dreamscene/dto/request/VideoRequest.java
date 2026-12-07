package com.dreamscene.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class VideoRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Video URL is required")
    private String videoUrl;

    private String description;

    private String thumbnailUrl;

    private Integer displayOrder;

    private Boolean active;
}
