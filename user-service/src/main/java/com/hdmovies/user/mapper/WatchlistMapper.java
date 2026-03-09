package com.hdmovies.user.mapper;

import com.hdmovies.user.dto.WatchlistRequestDTO;
import com.hdmovies.user.dto.WatchlistResponseDTO;
import com.hdmovies.user.entity.Watchlist;
import org.springframework.stereotype.Component;

@Component
public class WatchlistMapper {

    public Watchlist toEntity(WatchlistRequestDTO dto) {
        return Watchlist.builder()
                .userId(dto.getUserId())
                .videoId(dto.getVideoId())
                .build();
    }

    public WatchlistResponseDTO toResponseDTO(Watchlist watchlist) {
        return WatchlistResponseDTO.builder()
                .id(watchlist.getId())
                .userId(watchlist.getUserId())
                .videoId(watchlist.getVideoId())
                .addedAt(watchlist.getAddedAt())
                .build();
    }
}
