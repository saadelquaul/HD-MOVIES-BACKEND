package com.hdmovies.user.service;

import com.hdmovies.user.dto.WatchHistoryRequestDTO;
import com.hdmovies.user.dto.WatchHistoryResponseDTO;

import java.util.List;

public interface WatchHistoryService {
    WatchHistoryResponseDTO addWatchHistory(WatchHistoryRequestDTO request);

    List<WatchHistoryResponseDTO> getHistoryByUserId(Long userId);

    WatchHistoryResponseDTO updateProgress(Long id, Integer progressTime, Boolean completed);

    void deleteHistory(Long id);
}
