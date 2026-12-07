package com.dreamscene.service;

import com.dreamscene.dto.request.VideoRequest;
import com.dreamscene.entity.Video;
import com.dreamscene.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VideoService {

    private final VideoRepository videoRepository;

    public List<Video> getVideos(Boolean activeOnly) {
        if (Boolean.TRUE.equals(activeOnly)) {
            return videoRepository.findByActiveTrueOrderByDisplayOrderAscIdAsc();
        }
        return videoRepository.findAllByOrderByDisplayOrderAscIdAsc();
    }

    public Video getVideoById(Long id) {
        return videoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Video not found with id: " + id));
    }

    @Transactional
    public Video createVideo(VideoRequest request) {
        Video video = new Video();
        applyRequest(video, request);
        return videoRepository.save(video);
    }

    @Transactional
    public Video updateVideo(Long id, VideoRequest request) {
        Video video = getVideoById(id);
        applyRequest(video, request);
        return videoRepository.save(video);
    }

    @Transactional
    public void deleteVideo(Long id) {
        videoRepository.deleteById(id);
    }

    private void applyRequest(Video video, VideoRequest request) {
        video.setTitle(request.getTitle());
        video.setDescription(request.getDescription());
        video.setVideoUrl(request.getVideoUrl());
        video.setThumbnailUrl(request.getThumbnailUrl());
        video.setDisplayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0);
        video.setActive(request.getActive() != null ? request.getActive() : true);
    }
}
