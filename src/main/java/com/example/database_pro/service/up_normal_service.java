package com.example.database_pro.service;

import com.example.database_pro.entity.department_entity;
import com.example.database_pro.entity.people_entity;
import com.example.database_pro.entity.people_shift_entity;
import com.example.database_pro.entity.shift_entity;
import com.example.database_pro.repository.department_repository;
import com.example.database_pro.repository.people_repository;
import com.example.database_pro.repository.people_shift_repository;
import com.example.database_pro.repository.shift_repository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class up_normal_service {

    private final department_repository dep_repo;
    private final people_repository reo_repo;
    private final shift_repository shift_repo;
    private final people_shift_repository peo_shift_repo;


    @Transactional
    public people_entity update_people(people_entity peo_data) {

        // Step 1: Find existing person
        people_entity peo = reo_repo
                .findByPeople_name(peo_data.getPeople_name())
                .orElseThrow(() ->
                        new RuntimeException("People not found"));

        // Step 2: Find new department
        department_entity dep = dep_repo
                .findByDepartment_name(
                        peo_data.getForeign_department_id()
                                .getDepartment_name()
                )
                .orElseThrow(() ->
                        new RuntimeException("Department not found"));

        // Step 3: Update details
        peo.setPeople_name(peo_data.getPeople_name());
        peo.setForeign_department_id(dep);

        // Step 4: Save updated details
        return reo_repo.save(peo);
    }

    @Transactional
    public department_entity update_department(department_entity dep_details){
        department_entity dep_obj=dep_repo.findByDepartment_name(dep_details.getDepartment_name()).orElseThrow(()->new RuntimeException("department not found"));

        dep_obj.setDepartment_name(dep_details.getDepartment_name());

        return dep_repo.save(dep_obj);

    }

    @Transactional
    public shift_entity update_shift(shift_entity shift_details){
        shift_entity shift_obj=shift_repo.findByShift_name(shift_details.getShift_name()).orElseThrow(()->new RuntimeException("shift not found"));

        shift_obj.setShift_name(shift_details.getShift_name());

        return shift_repo.save(shift_obj);
    }

    @Transactional
    public people_shift_entity update_people_shift(Integer id,people_shift_entity data){
        people_shift_entity ps=peo_shift_repo.findById(id).orElseThrow(()->new RuntimeException("assignment not found"));

        people_entity people=reo_repo.findByPeople_name(data.getPeople_foreign().getPeople_name()).orElseThrow(()->new RuntimeException("people not found"));

        shift_entity shift=shift_repo.findByShift_name(data.getShift_foreign().getShift_name()).orElseThrow(()->new RuntimeException("shift not found"));

        ps.setPeople_foreign(people);
        ps.setShift_foreign(shift);

        return peo_shift_repo.save(ps);
    }



}
