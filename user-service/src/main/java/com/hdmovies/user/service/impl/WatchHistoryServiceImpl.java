package com.hdmovies.user.service.impl;

import com.hdmovies.user.dto.WatchHistoryRequestDTO;
import com.hdmovies.user.dto.WatchHistoryResponseDTO;
import com.hdmovies.user.entity.WatchHistory;
import com.hdmovies.user.exception.ResourceNotFoundException;
import com.hdmovies.user.feign.VideoFeignClient;
import com.hdmovies.user.mapper.WatchHistoryMapper;
import com.hdmovies.user.repository.UserRepository;
import com.hdmovies.user.repository.WatchHistoryRepository;
import com.hdmovies.user.service.WatchHistoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class WatchHistoryServiceImpl implements WatchHistoryService {

    private final WatchHistoryRepository watchHistoryRepository;
    private final UserRepository userRepository;
    private final VideoFeignClient videoFeignClient;
    private final WatchHistoryMapper watchHistoryMapper;

    @Override
    public WatchHistoryResponseDTO addWatchHistory(WatchHistoryRequestDTO request) {
        // Validate user exists
        if (!userRepository.existsById(request.getUserId())) {
            throw new ResourceNotFoundException("User not found with id: " + request.getUserId());
        }

        // Validate video exists via Feign
        try {
            videoFeignClient.getVideoById(request.getVideoId());
        } catch (Exception e) {
            log.warn("Could not verify video {} via video-service: {}", request.getVideoId(), e.getMessage());
        }

        WatchHistory history = watchHistoryMapper.toEntity(request);
        WatchHistory saved = watchHistoryRepository.save(history);
        return watchHistoryMapper.toResponseDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<WatchHistoryResponseDTO> getHistoryByUserId(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found with id: " + userId);
        }
        return watchHistoryRepository.findByUserId(userId).stream()
                .map(watchHistoryMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public WatchHistoryResponseDTO updateProgress(Long id, Integer progressTime, Boolean completed) {
        WatchHistory history = watchHistoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Watch history not found with id: " + id));
        if (progressTime != null) {
            history.setProgressTime(progressTime);
        }
        if (completed != null) {
            history.setCompleted(completed);
        }
        WatchHistory updated = watchHistoryRepository.save(history);
        return watchHistoryMapper.toResponseDTO(updated);
    }

    @Override
    public void deleteHistory(Long id) {
        if (!watchHistoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Watch history not found with id: " + id);
        }
        watchHistoryRepository.deleteById(id);
    }
}
