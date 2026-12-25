package com.example.database_pro.service;

import com.example.database_pro.entity.department_entity;
import com.example.database_pro.entity.people_entity;
import com.example.database_pro.entity.people_shift_entity;
import com.example.database_pro.entity.shift_entity;
import com.example.database_pro.repository.department_repository;
import com.example.database_pro.repository.people_repository;
import com.example.database_pro.repository.people_shift_repository;
import com.example.database_pro.repository.shift_repository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class display_normal_service {

    private final department_repository dep_repo;
    private final people_repository peo_repo;
    private final shift_repository shift_repo;
    private final people_shift_repository peo_shift_repo;

    public List<department_entity>get_all_department(){
        return dep_repo.findAll();
    }

    public List<people_entity> get_all_people(){
        return peo_repo.findAll();
    }

    public List<shift_entity> get_all_shift(){
        return shift_repo.findAll();
    }

    public List<people_shift_entity> get_all_people_shift(){
        return peo_shift_repo.findAll();
    }


}
