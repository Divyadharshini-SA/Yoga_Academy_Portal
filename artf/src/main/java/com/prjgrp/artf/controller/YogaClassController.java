package com.prjgrp.artf.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prjgrp.artf.model.YogaClass;
import com.prjgrp.artf.service.YogaClassService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
@RestController
@RequestMapping("/api/classes")
public class YogaClassController {
    private final YogaClassService yogaClassService;
    public YogaClassController(YogaClassService yogaClassService ){
        this.yogaClassService=yogaClassService;
    } 
    @PostMapping
    public ResponseEntity<YogaClass> createYogaClass(@RequestBody YogaClass yogaClass){
        YogaClass createdClass=yogaClassService.createYogaClass(yogaClass);
        return ResponseEntity.status(201).body(createdClass);
    }
    @GetMapping("/{id}")
    public ResponseEntity<YogaClass> getYogaClassById(@PathVariable Long id){
        Optional<YogaClass> yogaClass=yogaClassService.getYogaClassById(id);
        return yogaClass.map(ResponseEntity::ok)
        .orElseGet(()->ResponseEntity.status(404).build());
    }
    @GetMapping
    public ResponseEntity<List<YogaClass>> getAllYogaClasses(){
        List<YogaClass> classes=yogaClassService.getAllYogaClasses();
        return ResponseEntity.ok(classes);
    }
    @PutMapping("/{id}")
    public ResponseEntity<YogaClass> updateYogaClass(@PathVariable Long id,@RequestBody YogaClass yogaClass){
        Optional<YogaClass> updatedClass=yogaClassService.updateYogaClass(id, yogaClass);
        return updatedClass.map(ResponseEntity::ok)
        .orElseGet(()->ResponseEntity.status(404).build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteYogaClass(@PathVariable Long id){
        boolean deleted=yogaClassService.deleteYogaClass(id);
        return deleted ? ResponseEntity.noContent().build():ResponseEntity.status(404).build();
    }
}