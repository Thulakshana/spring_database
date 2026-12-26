package com.example.database_pro.repository;

import com.example.database_pro.dto.peo_dep_shift_dto;
import com.example.database_pro.entity.people_entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface people_repository extends JpaRepository<people_entity,Integer> {
    Optional<people_entity>findByPeople_name(String people_name);

    void deleteByForeign_department_id_Dep_id(Integer departmentId);


// get all
    @Query("""
select new com.example.database_pro.dto.peo_dep_shift_dto(p.people_name,d.department_name,s.shift_name)
from people_entity p
inner join p.foreign_department_id d
inner join p.peopleShiftEntityList ps
inner join ps.shift_foreign s
""")
    List<peo_dep_shift_dto>get_all_in_one();


    //get all with null values
    @Query(value = """
select
p.people_name as people_name,
d.department_name as department_name,
s.shift_name as shift_name
from people p
full outer join department d
on p.department_foreign=d.dep_id
full outer join people_shift ps
on p.people_id=ps.people_foreign
full outer join shift s
on ps.shift_foreign=s.shift_id
""",nativeQuery = true)
    List<Object[]>get_all_with_null();
}
