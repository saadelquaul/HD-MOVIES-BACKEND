package com.hdmovies.user.controller;

import com.hdmovies.user.dto.WatchHistoryRequestDTO;
import com.hdmovies.user.dto.WatchHistoryResponseDTO;
import com.hdmovies.user.service.WatchHistoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/history")
@RequiredArgsConstructor
public class WatchHistoryController {

    private final WatchHistoryService watchHistoryService;

    @PostMapping
    public ResponseEntity<WatchHistoryResponseDTO> addHistory(@Valid @RequestBody WatchHistoryRequestDTO request) {
        WatchHistoryResponseDTO response = watchHistoryService.addWatchHistory(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<WatchHistoryResponseDTO>> getHistoryByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(watchHistoryService.getHistoryByUserId(userId));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<WatchHistoryResponseDTO> updateProgress(
            @PathVariable Long id,
            @RequestParam(required = false) Integer progressTime,
            @RequestParam(required = false) Boolean completed) {
        return ResponseEntity.ok(watchHistoryService.updateProgress(id, progressTime, completed));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHistory(@PathVariable Long id) {
        watchHistoryService.deleteHistory(id);
        return ResponseEntity.noContent().build();
    }
}
