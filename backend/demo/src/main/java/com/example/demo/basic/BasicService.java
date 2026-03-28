package com.example.demo.basic;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class BasicService {

   @Autowired
   private BasicRepository basicRepository;

    public String addNewEmployee(Employee1 employee1){
        EmpEntity empEntity = new EmpEntity();
        
        empEntity.setId(employee1.getId());
        empEntity.setDepartment(employee1.getDepartment());
        empEntity.setName(employee1.getName());

        basicRepository.save(empEntity);

        return "All employee details";
    }
    public Employee1 getEmployee(int id){

       Optional<EmpEntity> optional = basicRepository.findById(id);
    
    if (optional.isEmpty()) {
        return null;
    }
    
    EmpEntity empEntity = optional.get();
    Employee1 employee1 = new Employee1();
         employee1.setId(empEntity.getId());
         employee1.setDepartment(empEntity.getDepartment());
         employee1.setName(empEntity.getName());
        return employee1;
    }
}