package com.prjgrp.artf.repository;

import org.springdoc.core.converters.models.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.prjgrp.artf.model.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    // Page<User> findAll(Pageable pageable);
    // // Page<User> findAll(org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Pageable pageable);

    // Page<User> findAll(org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Pageable pageable);

    
    
    // org.springframework.boot.autoconfigure.security.SecurityProperties.User save(
    //         org.springframework.boot.autoconfigure.security.SecurityProperties.User user);

}
