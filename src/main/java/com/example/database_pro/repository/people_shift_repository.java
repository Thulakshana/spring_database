package com.example.database_pro.repository;

import com.example.database_pro.entity.people_shift_entity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface people_shift_repository extends JpaRepository<people_shift_entity,Integer> {

    void deleteByPeople_foreign_Peo_id(Integer peopleId);

    void deleteByShift_foreign_Shift_id(Integer shiftId);

    void deleteByPeople_foreign_Foreign_department_id_Dep_id(Integer departmentId);


  //  deleteBy	              Records delete කරන්න
   // People_foreign	      people_shift entity එකේ relationship field එක
   // Peo_id	              people entity එකේ primary key
   // Integer peopleId	      Delete කරන්න අවශ්‍ය Person ID එක



}
