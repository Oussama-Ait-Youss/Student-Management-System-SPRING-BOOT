package com.student_management_system.StudentApp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String FirstName;
    private String LastName;
    private String email;



    public Student() {}
    public Student(String FirstName,String LastName,String email){
        this.FirstName = FirstName;
        this.LastName = LastName;
        this.email = email;
    }

    // getters
    public int getId(){
        return this.id;
    }
    public String getLastName(){
        return this.LastName;
    }
    public String getFirstName(){
        return this.FirstName;
    }
    public String getEmail(){
        return this.email;
    }

    // setter
    public void setId(int id){
        this.id = id;
    }
    public void setLastname(String LastName){
        this.LastName = LastName;
    }
    public void setFirstName(String FirstName){
        this.FirstName = FirstName;
    }
    public void setEmail(String email){
        this.email = email;
    }
}
