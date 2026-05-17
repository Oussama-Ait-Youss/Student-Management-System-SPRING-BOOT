package com.student_management_system.StudentApp;

import java.util.List;

import org.springframework.stereotype.Service;

import com.student_management_system.StudentApp.model.Student;
import com.student_management_system.StudentApp.repository.Studentrepository;
import com.student_management_system.StudentApp.service.StudentService;



@Service
public class ServiceImpl implements StudentService {
        private final Studentrepository studentRepository;

    public ServiceImpl(Studentrepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> getAllStudentList() {
        List<Student> List = studentRepository.findAll();
        return List;
    }
}
