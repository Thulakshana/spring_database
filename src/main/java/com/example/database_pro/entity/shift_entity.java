package com.example.database_pro.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name="shift")
public class shift_entity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer shift_id;
    @Column(name="shift_name",nullable = false,length = 100)
    private String shift_name;

    @OneToMany(mappedBy = "shift_foreign")
    private List<people_shift_entity> peopleShiftEntityList=new ArrayList<>();






}
