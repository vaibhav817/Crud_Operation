package com.example.demo.basic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class BasicController {
    @Autowired
    private BasicService basicService;

    @GetMapping("/g/{id}")
    public Employee1 getMethodName(@PathVariable int id){
       Employee1 employee1 = basicService.getEmployee(id);
        return employee1;
    }
    @PostMapping("/p")
    public String postMethodName(@RequestBody Employee1 entity) {
        return basicService.addNewEmployee(entity);    
        //return "entity";
    }
    @PutMapping("put/{id}")
    public String putMethodName(@PathVariable String id, @RequestBody String entity) {
        //TODO: process PUT request
        
        return entity;
    }
}
