package com.dreamscene.repository;

import com.dreamscene.entity.Video;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VideoRepository extends JpaRepository<Video, Long> {

    List<Video> findAllByOrderByDisplayOrderAscIdAsc();

    List<Video> findByActiveTrueOrderByDisplayOrderAscIdAsc();
}
