package com.example.database_pro.repository;

import com.example.database_pro.entity.department_entity;
import com.example.database_pro.entity.shift_entity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface shift_repository extends JpaRepository<shift_entity,Integer> {
    Optional<shift_entity> findByShift_name(String shift_name);
}
