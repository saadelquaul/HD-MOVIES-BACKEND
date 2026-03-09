package com.hdmovies.video.controller;

import com.hdmovies.video.dto.VideoRequestDTO;
import com.hdmovies.video.dto.VideoResponseDTO;
import com.hdmovies.video.enums.Category;
import com.hdmovies.video.enums.VideoType;
import com.hdmovies.video.service.VideoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videos")
@RequiredArgsConstructor
public class VideoController {

    private final VideoService videoService;

    @PostMapping
    public ResponseEntity<VideoResponseDTO> createVideo(@Valid @RequestBody VideoRequestDTO request) {
        VideoResponseDTO response = videoService.createVideo(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VideoResponseDTO> getVideoById(@PathVariable Long id) {
        return ResponseEntity.ok(videoService.getVideoById(id));
    }

    @GetMapping
    public ResponseEntity<List<VideoResponseDTO>> getAllVideos() {
        return ResponseEntity.ok(videoService.getAllVideos());
    }

    @PutMapping("/{id}")
    public ResponseEntity<VideoResponseDTO> updateVideo(@PathVariable Long id,
                                                        @Valid @RequestBody VideoRequestDTO request) {
        return ResponseEntity.ok(videoService.updateVideo(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVideo(@PathVariable Long id) {
        videoService.deleteVideo(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<VideoResponseDTO>> searchByTitle(@RequestParam String title) {
        return ResponseEntity.ok(videoService.searchByTitle(title));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<VideoResponseDTO>> getByCategory(@PathVariable Category category) {
        return ResponseEntity.ok(videoService.getByCategory(category));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<VideoResponseDTO>> getByType(@PathVariable VideoType type) {
        return ResponseEntity.ok(videoService.getByType(type));
    }

    @GetMapping("/filter")
    public ResponseEntity<List<VideoResponseDTO>> getByCategoryAndType(
            @RequestParam Category category,
            @RequestParam VideoType type) {
        return ResponseEntity.ok(videoService.getByCategoryAndType(category, type));
    }

    @GetMapping("/director")
    public ResponseEntity<List<VideoResponseDTO>> getByDirector(@RequestParam String name) {
        return ResponseEntity.ok(videoService.getByDirector(name));
    }

    @GetMapping("/year/{year}")
    public ResponseEntity<List<VideoResponseDTO>> getByReleaseYear(@PathVariable Integer year) {
        return ResponseEntity.ok(videoService.getByReleaseYear(year));
    }
}
