package com.example.database_pro.service;

import com.example.database_pro.entity.department_entity;
import com.example.database_pro.entity.people_entity;
import com.example.database_pro.entity.people_shift_entity;
import com.example.database_pro.entity.shift_entity;
import com.example.database_pro.repository.department_repository;
import com.example.database_pro.repository.people_repository;
import com.example.database_pro.repository.people_shift_repository;
import com.example.database_pro.repository.shift_repository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class add_service {

    private final department_repository dep_repo;
    private final people_repository peo_repo;
    private final shift_repository shift_repo;
    private final people_shift_repository peo_shift_repo;

public department_entity add_department(department_entity add_dep){
department_entity dp_en=new department_entity();

dp_en.setDepartment_name(add_dep.getDepartment_name());

return dep_repo.save(dp_en);


}

public shift_entity add_shift(shift_entity shift_details){
    shift_entity sh_en=new shift_entity();

    sh_en.setShift_name(shift_details.getShift_name());

    return shift_repo.save(sh_en);
}



public people_entity add_people(people_entity peo_data){
    //find department sing department name
    department_entity dep=dep_repo.findByDepartment_name(peo_data.getForeign_department_id().getDepartment_name()).orElseThrow(()->new RuntimeException("department not found"));

    //create people object
    people_entity peo=new people_entity();

    //set people name
    peo.setPeople_name(peo_data.getPeople_name());

    //set department object
    peo.setForeign_department_id(dep);

    //save people
    return peo_repo.save(peo);


}

public people_shift_entity add_people_shift(people_shift_entity peo_shift_details){
    people_entity people=peo_repo.findByPeople_name(peo_shift_details.getPeople_foreign().getPeople_name()).orElseThrow(()->new RuntimeException("people not found"));
    shift_entity shift=shift_repo.findByShift_name(peo_shift_details.getShift_foreign().getShift_name()).orElseThrow(()->new RuntimeException("shift not found"));

    people_shift_entity peo_sh=new people_shift_entity();


    peo_sh.setShift_foreign(shift);
    peo_sh.setPeople_foreign(people);

    return peo_shift_repo.save(peo_sh);
}

}
