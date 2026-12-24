package com.example.database_pro.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="department")
@Getter
@Setter
public class department_entity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer dep_id;

    @Column(name="department_name",nullable = false,length = 100)
    private String department_name;


    @OneToMany(mappedBy = "foreign_department_id")
    private List<people_entity> peopleList=new ArrayList<>();




}
