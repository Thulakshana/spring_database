package com.example.database_pro.repository;

import com.example.database_pro.dto.department_name_pople_name_dto;
import com.example.database_pro.entity.department_entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public interface department_repository extends JpaRepository<department_entity,Integer> {
Optional<department_entity>findByDepartment_name(String department_name);

//inner join query
    //for get department name and people name list
@Query("""
SELECT new com.example.database_pro.dto.department_name_pople_name_dto(
d.department_name,
p.people_name
)
from department_entity d
inner join d.peopleList p

""")
    List<department_name_pople_name_dto>get_department_people();

//left join
    // department wala okkoma details ganna (people list ekath ekka)

    @Query("""
select new com.example.database_pro.dto.department_name_pople_name_dto(
d.department_name,
p.people_name
)
from department_entity d
left join d.peopleList p
""")
    List<department_name_pople_name_dto>get_department_people_left();


    //full outter join
    //okkoma department saha okkoma people ganna
    @Query(value = """
select 
d.department_name AS department_name,
p.people_name AS people_name
from department d
full outer join people p
on d.dep_id=p.department_foreign
""",nativeQuery = true)
    List<Object[]>get_all_dep_peo();
}
