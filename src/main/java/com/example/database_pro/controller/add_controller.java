package com.example.database_pro.controller;

import com.example.database_pro.entity.department_entity;
import com.example.database_pro.entity.people_entity;
import com.example.database_pro.entity.people_shift_entity;
import com.example.database_pro.entity.shift_entity;
import com.example.database_pro.service.add_service;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/add")
@AllArgsConstructor
public class add_controller {

    private final add_service add_sv;

    @PostMapping("/department")
    public ResponseEntity<department_entity>add_department(@RequestBody department_entity dep_details){
        department_entity result=add_sv.add_department(dep_details);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/people")
    public ResponseEntity<people_entity>add_people(@RequestBody people_entity peo_details){
        people_entity peo_res=add_sv.add_people(peo_details);
        return ResponseEntity.ok(peo_res);
    }

    @PostMapping("/shift")
    public ResponseEntity<shift_entity>add_shift(@RequestBody shift_entity shift_details){
        shift_entity sh_dt=add_sv.add_shift(shift_details);
        return ResponseEntity.ok(sh_dt);
    }

    @PostMapping("/peo_shift")
    public ResponseEntity<people_shift_entity>add_people_shift(@RequestBody people_shift_entity peo_sh_dt){
        people_shift_entity peo_shift_dt=add_sv.add_people_shift(peo_sh_dt);
        return ResponseEntity.ok(peo_shift_dt);
    }

    



}
