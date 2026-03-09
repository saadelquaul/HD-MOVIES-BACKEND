package com.hdmovies.user.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

@FeignClient(name = "video-service", fallback = VideoFeignClientFallback.class)
public interface VideoFeignClient {

    @GetMapping("/api/videos/{id}")
    Map<String, Object> getVideoById(@PathVariable("id") Long id);
}
