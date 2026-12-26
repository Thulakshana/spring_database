package com.example.database_pro.controller;

import com.example.database_pro.service.delete_service;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/delete")
@AllArgsConstructor
public class delete_controller {


    private final delete_service del_service;

    @DeleteMapping("/people/{id}")
    public ResponseEntity<String> delete_people(@PathVariable Integer id) {
        return ResponseEntity.ok(del_service.delete_people(id));
    }

    @DeleteMapping("/shift/{id}")
    public ResponseEntity<String> delete_shift(@PathVariable Integer id) {
        return ResponseEntity.ok(del_service.delete_shift(id));
    }

    @DeleteMapping("/department/{id}")
    public ResponseEntity<String> delete_department(@PathVariable Integer id) {
        return ResponseEntity.ok(del_service.delete_department(id));
    }
}
