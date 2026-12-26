package com.example.database_pro.service;

import com.example.database_pro.repository.department_repository;
import com.example.database_pro.repository.people_repository;
import com.example.database_pro.repository.people_shift_repository;
import com.example.database_pro.repository.shift_repository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class delete_service {

    private final department_repository dep_repo;
    private final people_repository peo_repo;
    private final people_shift_repository peo_shift_repo;
    private final shift_repository shift_repo;

//delete department
    @Transactional
    public String delete_department(Integer departmentId){
        if(!dep_repo.existsById(departmentId)){
            throw new RuntimeException("department not found");
        }

        //delete people_shift records
        peo_shift_repo.deleteByPeople_foreign_Foreign_department_id_Dep_id(departmentId);

        //delete people records

        peo_repo.deleteByForeign_department_id_Dep_id(departmentId);

        //delete department

        dep_repo.deleteById(departmentId);

        return "department deleted succefully";
    }

    @Transactional
    public String delete_people(Integer peopleId){
        if(!peo_repo.existsById(peopleId)){
            throw new RuntimeException("people not found");
        }

        //delete child records first

        peo_shift_repo.deleteByPeople_foreign_Peo_id(peopleId);

        //delete person
        peo_repo.deleteById(peopleId);

        return "people deleted successfully";
    }

    @Transactional
    public String delete_shift(Integer shiftId){
        if(!shift_repo.existsById(shiftId)){
            throw new RuntimeException("shift not found");
        }

        //delete child records first

        peo_shift_repo.deleteByShift_foreign_Shift_id(shiftId);

        //delete shift
        shift_repo.deleteById(shiftId);

        return "shift deleted successfully";
    }
}
