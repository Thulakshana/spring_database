package com.example.database_pro.repository;

import com.example.database_pro.dto.people_shift_dto;
import com.example.database_pro.entity.department_entity;
import com.example.database_pro.entity.shift_entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface shift_repository extends JpaRepository<shift_entity,Integer> {
    Optional<shift_entity> findByShift_name(String shift_name);

    //inner join
    //shift name list ekai shift wala people list ekai ganna
    @Query("""
select new com.example.database_pro.dto.people_shift_dto(
s.shift_name,
p.people_name
)
from shift_entity s
inner join s.peopleShiftEntityList ps
inner join ps.people_foreign p
""")
    List<people_shift_dto> get_shift_people();


    //right join
    //meken peole name list eka enw null wena shift enw
@Query("""
select new com.example.database_pro.dto.people_shift_dto(
s.shift_name,
p.people_name
)
from shift_entity s
right join s.peopleShiftEntityList ps
right join ps.people_foreign p
""")
    List<people_shift_dto>i_dont_know();
}
