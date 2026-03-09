package com.hdmovies.user.controller;

import com.hdmovies.user.dto.WatchlistRequestDTO;
import com.hdmovies.user.dto.WatchlistResponseDTO;
import com.hdmovies.user.service.WatchlistService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/watchlist")
@RequiredArgsConstructor
public class WatchlistController {

    private final WatchlistService watchlistService;

    @PostMapping
    public ResponseEntity<WatchlistResponseDTO> addToWatchlist(@Valid @RequestBody WatchlistRequestDTO request) {
        WatchlistResponseDTO response = watchlistService.addToWatchlist(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<WatchlistResponseDTO>> getWatchlistByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(watchlistService.getWatchlistByUserId(userId));
    }

    @DeleteMapping("/user/{userId}/video/{videoId}")
    public ResponseEntity<Void> removeFromWatchlist(@PathVariable Long userId, @PathVariable Long videoId) {
        watchlistService.removeFromWatchlist(userId, videoId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}/video/{videoId}/check")
    public ResponseEntity<Map<String, Boolean>> checkWatchlist(@PathVariable Long userId,
                                                               @PathVariable Long videoId) {
        boolean exists = watchlistService.isInWatchlist(userId, videoId);
        return ResponseEntity.ok(Map.of("inWatchlist", exists));
    }
}
