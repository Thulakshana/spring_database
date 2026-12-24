package com.example.database_pro.repository;

import com.example.database_pro.entity.people_entity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface people_repository extends JpaRepository<people_entity,Integer> {
    Optional<people_entity>findByPeople_name(String people_name);
}
