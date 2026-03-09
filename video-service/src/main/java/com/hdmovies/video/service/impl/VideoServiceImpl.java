package com.hdmovies.video.service.impl;

import com.hdmovies.video.dto.VideoRequestDTO;
import com.hdmovies.video.dto.VideoResponseDTO;
import com.hdmovies.video.entity.Video;
import com.hdmovies.video.enums.Category;
import com.hdmovies.video.enums.VideoType;
import com.hdmovies.video.exception.ResourceNotFoundException;
import com.hdmovies.video.mapper.VideoMapper;
import com.hdmovies.video.repository.VideoRepository;
import com.hdmovies.video.service.VideoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class VideoServiceImpl implements VideoService {

    private final VideoRepository videoRepository;
    private final VideoMapper videoMapper;

    @Override
    public VideoResponseDTO createVideo(VideoRequestDTO request) {
        Video video = videoMapper.toEntity(request);
        Video saved = videoRepository.save(video);
        return videoMapper.toResponseDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public VideoResponseDTO getVideoById(Long id) {
        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Video not found with id: " + id));
        return videoMapper.toResponseDTO(video);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VideoResponseDTO> getAllVideos() {
        return videoRepository.findAll().stream()
                .map(videoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public VideoResponseDTO updateVideo(Long id, VideoRequestDTO request) {
        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Video not found with id: " + id));
        videoMapper.updateEntity(video, request);
        Video updated = videoRepository.save(video);
        return videoMapper.toResponseDTO(updated);
    }

    @Override
    public void deleteVideo(Long id) {
        if (!videoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Video not found with id: " + id);
        }
        videoRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VideoResponseDTO> searchByTitle(String title) {
        return videoRepository.searchByTitle(title).stream()
                .map(videoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VideoResponseDTO> getByCategory(Category category) {
        return videoRepository.findByCategory(category).stream()
                .map(videoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VideoResponseDTO> getByType(VideoType type) {
        return videoRepository.findByType(type).stream()
                .map(videoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VideoResponseDTO> getByCategoryAndType(Category category, VideoType type) {
        return videoRepository.findByCategoryAndType(category, type).stream()
                .map(videoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VideoResponseDTO> getByDirector(String director) {
        return videoRepository.findByDirectorContainingIgnoreCase(director).stream()
                .map(videoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VideoResponseDTO> getByReleaseYear(Integer releaseYear) {
        return videoRepository.findByReleaseYear(releaseYear).stream()
                .map(videoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }
}
