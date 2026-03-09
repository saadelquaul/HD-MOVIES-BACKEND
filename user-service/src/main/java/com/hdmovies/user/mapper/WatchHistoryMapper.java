package com.hdmovies.user.mapper;

import com.hdmovies.user.dto.WatchHistoryRequestDTO;
import com.hdmovies.user.dto.WatchHistoryResponseDTO;
import com.hdmovies.user.entity.WatchHistory;
import org.springframework.stereotype.Component;

@Component
public class WatchHistoryMapper {

    public WatchHistory toEntity(WatchHistoryRequestDTO dto) {
        return WatchHistory.builder()
                .userId(dto.getUserId())
                .videoId(dto.getVideoId())
                .progressTime(dto.getProgressTime())
                .completed(dto.getCompleted())
                .build();
    }

    public WatchHistoryResponseDTO toResponseDTO(WatchHistory history) {
        return WatchHistoryResponseDTO.builder()
                .id(history.getId())
                .userId(history.getUserId())
                .videoId(history.getVideoId())
                .watchedAt(history.getWatchedAt())
                .progressTime(history.getProgressTime())
                .completed(history.getCompleted())
                .build();
    }
}
