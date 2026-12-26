package com.example.database_pro.service;

import com.example.database_pro.dto.department_name_pople_name_dto;
import com.example.database_pro.dto.peo_dep_shift_dto;
import com.example.database_pro.dto.people_shift_dto;
import com.example.database_pro.repository.department_repository;
import com.example.database_pro.repository.people_repository;
import com.example.database_pro.repository.shift_repository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class join_service {

    private final department_repository dep_repo;
    private final shift_repository shift_repo;
    private final people_repository peo_repo;

    public List<department_name_pople_name_dto>Inner_join_department_name_people_name(){
        return dep_repo.get_department_people();
    }

    public List<department_name_pople_name_dto>left_join_department_people(){
        return dep_repo.get_department_people_left();
    }

    public List<people_shift_dto>get_all_shift_people(){
        return shift_repo.get_shift_people();
    }

    public List<people_shift_dto> get_all_shits(){
        return shift_repo.i_dont_know();
    }



    public List<department_name_pople_name_dto>get_all_dep_peo(){

        //repository eken laba dena sql query result eka dto object ekakata convert karanawa

        List<Object[]> data=dep_repo.get_all_dep_peo();
        //department_name saha people_name column dekak laba gannawa
        //e column deke values java waladi object[] elal lesa labenawa

        //exmaple:-
        //      data = [
        // ["IT", "John"],
        //["IT", "Kamal"],
        //["HR", "Nimal"],
        //["Finance", null]];

        //List kiyanne records gananawak thabaganna collection ekak
        //object[] kiyanne eka record ekak values kihipayak thiyaganna array ekak


        List<department_name_pople_name_dto> result=new ArrayList<>();
        //methanadi api alith empty list ekak hadanawa
        //why?
        //repository eken labena object[] data tika api department_people_dto object bawata convert karala me rusult list ekata danna ona

        for(Object[] row : data){ // data list eke thiyana hama record ekakma ekin eka gannwa
            department_name_pople_name_dto dt=new department_name_pople_name_dto( //object data eka dto object ekakt convert karanwa
                    (String) row[0],
                    (String) row[1]
            );
            result.add(dt);
        }
        return result;
    }

    public List<peo_dep_shift_dto>all_in_one(){
        return peo_repo.get_all_in_one();
    }

    public List<peo_dep_shift_dto>get_all_with_null(){

        List<Object[]> dataa=peo_repo.get_all_with_null();

        List<peo_dep_shift_dto> res=new ArrayList<>();

        for(Object[] rows:dataa){
            peo_dep_shift_dto dtt= new peo_dep_shift_dto(
                    (String) rows[0],
                    (String) rows[1],
                    (String) rows[2]
            );
            res.add(dtt);
        }
        return res;
    }


}
