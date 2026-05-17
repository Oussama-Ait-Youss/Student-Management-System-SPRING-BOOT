package com.student_management_system.StudentApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.student_management_system.StudentApp.model.Student;





public interface Studentrepository extends JpaRepository<Student, Integer>{
    
}
