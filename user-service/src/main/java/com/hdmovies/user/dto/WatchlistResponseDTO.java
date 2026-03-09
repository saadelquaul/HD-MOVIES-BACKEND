package com.hdmovies.user.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WatchlistResponseDTO {

    private Long id;
    private Long userId;
    private Long videoId;
    private LocalDateTime addedAt;
}
