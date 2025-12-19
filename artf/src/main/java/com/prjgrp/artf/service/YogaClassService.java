package com.prjgrp.artf.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.prjgrp.artf.model.YogaClass;
import com.prjgrp.artf.repository.YogaClassRepository;

import lombok.Data;
@Service
@Data
public class YogaClassService {
    private final YogaClassRepository yogaClassRepository;
    public YogaClassService(YogaClassRepository yogaClassRepository){
        this.yogaClassRepository=yogaClassRepository;
    }

    public YogaClass createYogaClass(YogaClass yogaClass){
       return yogaClassRepository.save(yogaClass);
    }
    public Optional<YogaClass> getYogaClassById(Long id){
        return  yogaClassRepository.findById(id);
    }
    public List<YogaClass> getAllYogaClasses(){
        return yogaClassRepository.findAll();
    }
    public Optional<YogaClass> updateYogaClass(Long id,YogaClass yogaClass){
            return yogaClassRepository.findById(id)
            .map(existingClass->{
                existingClass.setName(yogaClass.getName());
                existingClass.setDescription(yogaClass.getDescription());
                return yogaClassRepository.save(existingClass);
            });
            
    }
     public boolean deleteYogaClass(Long id){
        if(yogaClassRepository.existsById(id)){
            yogaClassRepository.deleteById(id);
            return true;
        }
        return false;
     }
    
} 
