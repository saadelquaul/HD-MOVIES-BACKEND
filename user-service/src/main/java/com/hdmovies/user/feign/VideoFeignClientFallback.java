package com.hdmovies.user.feign;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class VideoFeignClientFallback implements VideoFeignClient {

    @Override
    public Map<String, Object> getVideoById(Long id) {
        Map<String, Object> fallback = new HashMap<>();
        fallback.put("id", id);
        fallback.put("title", "Video Service Unavailable");
        fallback.put("available", false);
        return fallback;
    }
}
