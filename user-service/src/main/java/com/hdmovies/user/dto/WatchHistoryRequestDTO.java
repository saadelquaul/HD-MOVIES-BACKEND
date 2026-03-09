package com.hdmovies.user.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WatchHistoryRequestDTO {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Video ID is required")
    private Long videoId;

    private Integer progressTime;

    private Boolean completed;
}
