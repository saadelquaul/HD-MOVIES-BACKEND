package com.hdmovies.user.service.impl;

import com.hdmovies.user.dto.WatchlistRequestDTO;
import com.hdmovies.user.dto.WatchlistResponseDTO;
import com.hdmovies.user.entity.Watchlist;
import com.hdmovies.user.exception.DuplicateResourceException;
import com.hdmovies.user.exception.ResourceNotFoundException;
import com.hdmovies.user.feign.VideoFeignClient;
import com.hdmovies.user.mapper.WatchlistMapper;
import com.hdmovies.user.repository.UserRepository;
import com.hdmovies.user.repository.WatchlistRepository;
import com.hdmovies.user.service.WatchlistService;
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
public class WatchlistServiceImpl implements WatchlistService {

    private final WatchlistRepository watchlistRepository;
    private final UserRepository userRepository;
    private final VideoFeignClient videoFeignClient;
    private final WatchlistMapper watchlistMapper;

    @Override
    public WatchlistResponseDTO addToWatchlist(WatchlistRequestDTO request) {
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

        // Check for duplicate
        if (watchlistRepository.existsByUserIdAndVideoId(request.getUserId(), request.getVideoId())) {
            throw new DuplicateResourceException("Video already in watchlist");
        }

        Watchlist watchlist = watchlistMapper.toEntity(request);
        Watchlist saved = watchlistRepository.save(watchlist);
        return watchlistMapper.toResponseDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<WatchlistResponseDTO> getWatchlistByUserId(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found with id: " + userId);
        }
        return watchlistRepository.findByUserId(userId).stream()
                .map(watchlistMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void removeFromWatchlist(Long userId, Long videoId) {
        if (!watchlistRepository.existsByUserIdAndVideoId(userId, videoId)) {
            throw new ResourceNotFoundException("Watchlist entry not found");
        }
        watchlistRepository.deleteByUserIdAndVideoId(userId, videoId);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isInWatchlist(Long userId, Long videoId) {
        return watchlistRepository.existsByUserIdAndVideoId(userId, videoId);
    }
}
