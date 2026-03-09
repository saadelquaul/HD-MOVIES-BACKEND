package com.hdmovies.user.repository;

import com.hdmovies.user.entity.WatchHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WatchHistoryRepository extends JpaRepository<WatchHistory, Long> {

    List<WatchHistory> findByUserId(Long userId);

    List<WatchHistory> findByUserIdAndVideoId(Long userId, Long videoId);

    List<WatchHistory> findByUserIdAndCompleted(Long userId, Boolean completed);
}
