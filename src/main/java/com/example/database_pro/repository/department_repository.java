package com.example.database_pro.repository;

import com.example.database_pro.entity.department_entity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface department_repository extends JpaRepository<department_entity,Integer> {
Optional<department_entity>findByDepartment_name(String department_name);
}
