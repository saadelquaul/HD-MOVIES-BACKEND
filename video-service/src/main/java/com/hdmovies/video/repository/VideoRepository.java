package com.hdmovies.video.repository;

import com.hdmovies.video.entity.Video;
import com.hdmovies.video.enums.Category;
import com.hdmovies.video.enums.VideoType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VideoRepository extends JpaRepository<Video, Long> {

    List<Video> findByCategory(Category category);

    List<Video> findByType(VideoType type);

    List<Video> findByCategoryAndType(Category category, VideoType type);

    @Query("SELECT v FROM Video v WHERE LOWER(v.title) LIKE LOWER(CONCAT('%', :title, '%'))")
    List<Video> searchByTitle(@Param("title") String title);

    @Query("SELECT v FROM Video v WHERE LOWER(v.director) LIKE LOWER(CONCAT('%', :director, '%'))")
    List<Video> findByDirectorContainingIgnoreCase(@Param("director") String director);

    List<Video> findByReleaseYear(Integer releaseYear);
}
