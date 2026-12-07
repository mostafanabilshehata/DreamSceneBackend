package com.dreamscene.controller;

import com.dreamscene.dto.request.VideoRequest;
import com.dreamscene.dto.response.ApiResponse;
import com.dreamscene.entity.Video;
import com.dreamscene.service.VideoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class VideoController {

    private final VideoService videoService;

    // Public endpoints
    @GetMapping("/videos")
    public ResponseEntity<ApiResponse<List<Video>>> getVideos(
            @RequestParam(required = false) Boolean active) {
        List<Video> videos = videoService.getVideos(active);
        return ResponseEntity.ok(ApiResponse.success("Videos retrieved successfully", videos));
    }

    @GetMapping("/videos/{id}")
    public ResponseEntity<ApiResponse<Video>> getVideoById(@PathVariable Long id) {
        Video video = videoService.getVideoById(id);
        return ResponseEntity.ok(ApiResponse.success("Video retrieved successfully", video));
    }

    // Admin endpoints
    @PostMapping("/admin/videos")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<ApiResponse<Video>> createVideo(@Valid @RequestBody VideoRequest request) {
        Video video = videoService.createVideo(request);
        return ResponseEntity.ok(ApiResponse.success("Video created successfully", video));
    }

    @PutMapping("/admin/videos/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<ApiResponse<Video>> updateVideo(
            @PathVariable Long id,
            @Valid @RequestBody VideoRequest request) {
        Video video = videoService.updateVideo(id, request);
        return ResponseEntity.ok(ApiResponse.success("Video updated successfully", video));
    }

    @DeleteMapping("/admin/videos/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteVideo(@PathVariable Long id) {
        videoService.deleteVideo(id);
        return ResponseEntity.ok(ApiResponse.success("Video deleted successfully", null));
    }
}
