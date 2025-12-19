
package com.prjgrp.artf.controller;

import java.util.List;
import java.util.Optional;

import org.springdoc.core.converters.models.Pageable;
import org.springdoc.core.converters.models.Sort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.prjgrp.artf.model.User;
import com.prjgrp.artf.service.UserService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User u){
        User createdUser = userService.createUser(u);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
        // return new ResponseEntity<>(createdUser,HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id){
        Optional<User> user=userService.getUserById(id);
        return user.map(ResponseEntity::ok)
        .orElseGet(()->new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(){
        List<User> users=userService.getAllUsers();
        return ResponseEntity.ok(users);
    }
    // @GetMapping("/paginate")
    // public ResponseEntity<Page<User>> getAllUsersPaginateAndSort(
    //     @RequestParam(defaultValue = "0") int page,
    //     @RequestParam(defaultValue = "10")int size,
    //     @RequestParam(defaultValue = "id")String sortBy,
    //     @RequestParam(defaultValue = "asc")String sortOrder){
    //     Page<User> users=userService.getAllUsersPaginateAndSort(page,size,sortBy,sortOrder);
    //     return ResponseEntity.ok(users);
    // }
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id,@RequestBody User user){
        Optional<User> updatedUser=userService.updateUser(id, user);
        return updatedUser.map(ResponseEntity::ok)
        .orElseGet(()->new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){
        if(userService.deleteUser(id)){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    // @GetMapping("/paginate")
    // public ResponseEntity<Object> getAllUsersPaginateAndSort(Pageable pageable){
    //     return ResponseEntity.ok(userService.getAllUsersPaginateAndSort(pageable));
    // }
}

