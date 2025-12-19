package com.prjgrp.artf.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;
@Entity
@Data
@NoArgsConstructor
@Setter
@Getter
public class InstructionalVideo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String url;
    
    @ManyToOne
    @JoinColumn(name="user_id",nullable=true)
    private User user;
    @ManyToOne
    @JoinColumn(name="yoga_class_id",nullable=true)
    private YogaClass yogaClass;

}
