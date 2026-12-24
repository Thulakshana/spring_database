package com.example.database_pro.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name="people")
public class people_entity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="people_id" ,nullable = false)
    private Integer peo_id;

    @Column(name="people_name",nullable = false,length = 100)
    private String people_name;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="department_foreign",nullable = false)
    private department_entity foreign_department_id;

    @OneToMany(mappedBy = "people_foreign")
    private List<people_shift_entity> peopleShiftEntityList=new ArrayList<>();



}
