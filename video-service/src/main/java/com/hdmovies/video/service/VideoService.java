package com.hdmovies.video.service;

import com.hdmovies.video.dto.VideoRequestDTO;
import com.hdmovies.video.dto.VideoResponseDTO;
import com.hdmovies.video.enums.Category;
import com.hdmovies.video.enums.VideoType;

import java.util.List;

public interface VideoService {

    VideoResponseDTO createVideo(VideoRequestDTO request);

    VideoResponseDTO getVideoById(Long id);

    List<VideoResponseDTO> getAllVideos();

    VideoResponseDTO updateVideo(Long id, VideoRequestDTO request);

    void deleteVideo(Long id);

    List<VideoResponseDTO> searchByTitle(String title);

    List<VideoResponseDTO> getByCategory(Category category);

    List<VideoResponseDTO> getByType(VideoType type);

    List<VideoResponseDTO> getByCategoryAndType(Category category, VideoType type);

    List<VideoResponseDTO> getByDirector(String director);

    List<VideoResponseDTO> getByReleaseYear(Integer releaseYear);
}
