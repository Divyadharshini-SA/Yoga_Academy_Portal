package com.prjgrp.artf.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.prjgrp.artf.model.InstructionalVideo;
@Repository
public interface InstructionalVideoRepository extends JpaRepository<InstructionalVideo,Long> {
    @Query("SELECT iv FROM InstructionalVideo iv WHERE iv.user.id = :userId")
    List<InstructionalVideo> findInstructionalVideosByUserId(@Param("userId") Long userId);
    List<InstructionalVideo> findByUserId(Long userId);
}
