package com.hdmovies.user.service;

import com.hdmovies.user.dto.WatchlistRequestDTO;
import com.hdmovies.user.dto.WatchlistResponseDTO;

import java.util.List;

public interface WatchlistService {
    WatchlistResponseDTO addToWatchlist(WatchlistRequestDTO request);

    List<WatchlistResponseDTO> getWatchlistByUserId(Long userId);

    void removeFromWatchlist(Long userId, Long videoId);

    boolean isInWatchlist(Long userId, Long videoId);
}
