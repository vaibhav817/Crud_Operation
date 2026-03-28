package com.example.demo.basic;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;


@Entity
class EmpEntity{
   @Id
   //@GeneratedValue(strategy = GenerationType.AUTO)
   private int id;
   private String name;
   private String department;

   public void setId(int id){
      this.id=id;
   }
   public int getId(){
      return this.id;
   }
   public void setName(String name){
      this.name=name;
   }
   public String getName(){
      return this.name;
   }
   public void setDepartment(String department){
      this.department=department;
   }
   public String getDepartment(){
      return this.department;
   }
}