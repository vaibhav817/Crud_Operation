package com.example.demo.basic;

//import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface  BasicRepository extends JpaRepository<EmpEntity, Integer>{

    //EmpEntity findById(int id);

    //List<EmpEntity> findById(int id);
}
