package com.prjgrp.artf.service;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.RestController;

import com.prjgrp.artf.model.InstructionalVideo;
import com.prjgrp.artf.repository.InstructionalVideoRepository;

import lombok.Data;
@RestController
@Data
public class InstructionalVideoService {
    private final InstructionalVideoRepository instructionalVideoRepository;
    
    public InstructionalVideoService(InstructionalVideoRepository instructionalVideoRepository){
        this.instructionalVideoRepository=instructionalVideoRepository;
    }
    public InstructionalVideo  createInstructionalVideo(InstructionalVideo video){
        return instructionalVideoRepository.save(video);
    }
    public Optional<InstructionalVideo> getInstructionalVideoById(Long id){
        return instructionalVideoRepository.findById(id);
    }
    public List<InstructionalVideo> getAllInstructionalVideos(){
        return instructionalVideoRepository.findAll();
    }
    public void detetInstructionalVideo(Long id){
        instructionalVideoRepository.deleteById(id);
    }
    public boolean deleteInstructionalVideo(long anyLong) {
        throw new UnsupportedOperationException("Unimplemented method 'deleteInstructionalVideo'");
    }
    
    public Optional<InstructionalVideo> updateInstructionalVideo(Long id, InstructionalVideo video){
        return instructionalVideoRepository.findById(id).map(existingVideo->{
            existingVideo.setTitle(video.getTitle());
            existingVideo.setUrl(video.getUrl());
            return instructionalVideoRepository.save(existingVideo);
        });
    }
}
