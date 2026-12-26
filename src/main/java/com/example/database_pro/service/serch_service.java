package com.example.database_pro.service;

import com.example.database_pro.repository.department_repository;
import com.example.database_pro.repository.people_repository;
import com.example.database_pro.repository.people_shift_repository;
import com.example.database_pro.repository.shift_repository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class serch_service {

    private final department_repository dep_repo;
    private final people_repository peo_repo;
    private final shift_repository shift_repo;
    private final people_shift_repository peo_shift_repo;



}
