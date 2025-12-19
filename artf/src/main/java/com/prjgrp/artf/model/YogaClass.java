package com.prjgrp.artf.model;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;
@Entity
@Data
@Setter
@Getter

@NoArgsConstructor
public class YogaClass {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique=true, nullable=false)
    private String name;
    private String description;
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="user_id",nullable = false)
    private User user;
    @OneToMany(mappedBy="yogaClass",cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonIgnore
    private List<InstructionalVideo> instructionalVideos;
}
