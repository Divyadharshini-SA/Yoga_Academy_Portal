package com.prjgrp.artf.service;

import java.util.List;
import java.util.Optional;

import org.springdoc.core.converters.models.Sort;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.prjgrp.artf.model.User;
import com.prjgrp.artf.repository.UserRepository;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class UserService {
     
    private final UserRepository userRepository;
    
    public User createUser(User user){
        return userRepository.save(user);
    }
    public Optional<User> getUserById(Long id){
        return userRepository.findById(id);
    }
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }
    // public Page<User> getAllUsersPaginateAndSort(int page,int size,String sortBy,String sortOrder){
    //     Sort sort =Sort.by(Sort.Direction.fromString(sortOrder),sortBy);
    //     Pageable pageable=PageRequest.of(page, size,sort);
    //     return userRepository.findAll(pageable);
    // }
        
    public boolean deleteUser(Long id){
        if(userRepository.existsById(id)){
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }
    // public Object updateUser(long anyLong,User any){
    //     throw new UnsupportedOperationException("unimplemented method 'updateUser'");
    // }
    public Optional<User> updateUser(Long id ,User user){
        if(userRepository.existsById(id)){
            user.setId(id);
            return Optional.of(userRepository.save(user));
        }
        return Optional.empty();
    }
    // public Page<User> getAllUsersPaginateAndSort(Pageable pageable){
    //     return userRepository.findAll(pageable);
    // }
    // public Object getAllUsersPaginateAndSort(org.springdoc.core.converters.models.Pageable pageable) {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'getAllUsersPaginateAndSort'");
    // }
}
