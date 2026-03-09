package com.hdmovies.video.dto;

import com.hdmovies.video.enums.Category;
import com.hdmovies.video.enums.VideoType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VideoRequestDTO {

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    private String thumbnailUrl;

    private String trailerUrl;

    private Integer duration;

    private Integer releaseYear;

    @NotNull(message = "Video type is required")
    private VideoType type;

    @NotNull(message = "Category is required")
    private Category category;

    private Double rating;

    private String director;

    private List<String> cast;
}
