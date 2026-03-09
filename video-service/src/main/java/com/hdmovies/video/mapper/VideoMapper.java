package com.hdmovies.video.mapper;

import com.hdmovies.video.dto.VideoRequestDTO;
import com.hdmovies.video.dto.VideoResponseDTO;
import com.hdmovies.video.entity.Video;
import org.springframework.stereotype.Component;

@Component
public class VideoMapper {

    public Video toEntity(VideoRequestDTO dto) {
        return Video.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .thumbnailUrl(dto.getThumbnailUrl())
                .trailerUrl(dto.getTrailerUrl())
                .duration(dto.getDuration())
                .releaseYear(dto.getReleaseYear())
                .type(dto.getType())
                .category(dto.getCategory())
                .rating(dto.getRating())
                .director(dto.getDirector())
                .cast(dto.getCast())
                .build();
    }

    public VideoResponseDTO toResponseDTO(Video video) {
        return VideoResponseDTO.builder()
                .id(video.getId())
                .title(video.getTitle())
                .description(video.getDescription())
                .thumbnailUrl(video.getThumbnailUrl())
                .trailerUrl(video.getTrailerUrl())
                .duration(video.getDuration())
                .releaseYear(video.getReleaseYear())
                .type(video.getType())
                .category(video.getCategory())
                .rating(video.getRating())
                .director(video.getDirector())
                .cast(video.getCast())
                .build();
    }

    public void updateEntity(Video video, VideoRequestDTO dto) {
        video.setTitle(dto.getTitle());
        video.setDescription(dto.getDescription());
        video.setThumbnailUrl(dto.getThumbnailUrl());
        video.setTrailerUrl(dto.getTrailerUrl());
        video.setDuration(dto.getDuration());
        video.setReleaseYear(dto.getReleaseYear());
        video.setType(dto.getType());
        video.setCategory(dto.getCategory());
        video.setRating(dto.getRating());
        video.setDirector(dto.getDirector());
        video.setCast(dto.getCast());
    }
}
