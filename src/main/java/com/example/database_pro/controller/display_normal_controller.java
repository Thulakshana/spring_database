package com.example.database_pro.controller;

import com.example.database_pro.entity.department_entity;
import com.example.database_pro.entity.people_entity;
import com.example.database_pro.service.display_normal_service;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/display_normal")
@AllArgsConstructor
public class display_normal_controller {

    private final display_normal_service normal_ser;

    @GetMapping("/department")
    public ResponseEntity<List<department_entity>> get_all_dep(){
        List<department_entity> deps=normal_ser.get_all_department();
        return ResponseEntity.ok(deps);
    }

    @GetMapping("/people")
    public ResponseEntity<List<people_entity>>get_all_people(){
        List<people_entity> peos=normal_ser.get_all_people();
        return ResponseEntity.ok(peos);
    }



}
