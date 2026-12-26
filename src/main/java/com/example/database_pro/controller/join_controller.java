package com.example.database_pro.controller;

import com.example.database_pro.dto.department_name_pople_name_dto;
import com.example.database_pro.dto.peo_dep_shift_dto;
import com.example.database_pro.dto.people_shift_dto;
import com.example.database_pro.service.join_service;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/join")
@AllArgsConstructor
public class join_controller {

    private final join_service j_ser;

    @GetMapping("/department_people")
    public ResponseEntity<List<department_name_pople_name_dto>>inner_join_dep_peo(){
        return ResponseEntity.ok(j_ser.Inner_join_department_name_people_name());
    }

    @GetMapping("/department_people_left")
    public ResponseEntity<List<department_name_pople_name_dto>>left_join_department_people(){
        return ResponseEntity.ok(j_ser.left_join_department_people());
    }

    @GetMapping("/shift_people_inner")
    public ResponseEntity<List<people_shift_dto>>get_shift_people_inner(){
        return ResponseEntity.ok(j_ser.get_all_shift_people());
    }

    @GetMapping("/right_join")
    public ResponseEntity<List<people_shift_dto>> get_all_shift(){
        return ResponseEntity.ok(j_ser.get_all_shits());
    }

    @GetMapping("/full_outer_join")
    public ResponseEntity<List<department_name_pople_name_dto>>get_all_dep_peo_data(){
        return ResponseEntity.ok(j_ser.get_all_dep_peo());
    }

    @GetMapping("/all_in_one")
    public ResponseEntity<List<peo_dep_shift_dto>>all_in(){
        return ResponseEntity.ok(j_ser.all_in_one());
    }

    @GetMapping("/all_in_with_null")
    public ResponseEntity<List<peo_dep_shift_dto>>all_with_null(){
        return ResponseEntity.ok(j_ser.get_all_with_null());
    }





}
