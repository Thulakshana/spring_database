package com.example.database_pro.controller;

import com.example.database_pro.entity.department_entity;
import com.example.database_pro.entity.people_entity;
import com.example.database_pro.entity.people_shift_entity;
import com.example.database_pro.entity.shift_entity;
import com.example.database_pro.service.up_normal_service;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/normalup")
@AllArgsConstructor
public class up_normal_controller {

    private final up_normal_service up_normal;

    @PutMapping("/people")
    public ResponseEntity<people_entity> update_people(@RequestBody people_entity peo_data){
        return ResponseEntity.ok(up_normal.update_people(peo_data));
    }

    @PutMapping("/people_shift/{id}")
    public ResponseEntity<people_shift_entity>update_people_shift(@PathVariable Integer id,@RequestBody people_shift_entity data){
        return ResponseEntity.ok(up_normal.update_people_shift(id,data));
    }

    @PutMapping("/shift")
    public ResponseEntity<shift_entity>update_shift(@RequestBody shift_entity shift_data){
        return ResponseEntity.ok(up_normal.update_shift(shift_data));
    }

    @PutMapping("/department")
    public ResponseEntity<department_entity>update_department(@RequestBody department_entity dep_details){
        return ResponseEntity.ok(up_normal.update_department(dep_details));
    }


}
