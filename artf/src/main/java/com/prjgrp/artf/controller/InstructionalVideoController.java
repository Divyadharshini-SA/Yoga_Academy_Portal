package com.prjgrp.artf.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prjgrp.artf.model.InstructionalVideo;
import com.prjgrp.artf.service.InstructionalVideoService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/videos")
@RequiredArgsConstructor
public class InstructionalVideoController {
    
    private final InstructionalVideoService instructionalVideoService;
    
    @PostMapping
    public ResponseEntity<InstructionalVideo> createInstructionalVideo(@RequestBody InstructionalVideo video){
        InstructionalVideo createdVideo = instructionalVideoService.createInstructionalVideo(video);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdVideo);
    }
    @GetMapping("/{id}")
    public ResponseEntity<InstructionalVideo> getInstructionalVideoById(@PathVariable Long id){
        Optional<InstructionalVideo> video=instructionalVideoService.getInstructionalVideoById(id);
        return video.map(ResponseEntity::ok)
        .orElseGet(()->ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
    @GetMapping
    public ResponseEntity<List<InstructionalVideo>> getAllInstructionalVideos(){
        List<InstructionalVideo> videos=instructionalVideoService.getAllInstructionalVideos();
        return ResponseEntity.ok(videos);
    }
    @PutMapping("/{id}")
    public ResponseEntity<InstructionalVideo> updateInstructionalVideo(@PathVariable Long id,@RequestBody InstructionalVideo Video){
        Optional<InstructionalVideo> updatedVideo = instructionalVideoService.updateInstructionalVideo(id, Video);
        return updatedVideo.map(ResponseEntity::ok)
            .orElseGet(()->ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstructionalVideo(@PathVariable Long id){
        boolean deleted=instructionalVideoService.deleteInstructionalVideo(id);
        return deleted? ResponseEntity.noContent().build():ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
