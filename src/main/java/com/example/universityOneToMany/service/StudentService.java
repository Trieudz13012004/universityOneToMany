package com.example.universityOneToMany.service;

import com.example.universityOneToMany.DTO.StudentWithDepartmentDTO;
import com.example.universityOneToMany.entity.Student;
import com.example.universityOneToMany.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepo studentRepo;

    // GET /students
    public List<StudentWithDepartmentDTO> findAll() {
        List<Student> students = studentRepo.findAll();
        List<StudentWithDepartmentDTO> studentWithDepartmentDTOs = new ArrayList<>();
        for (Student student : students) {
            StudentWithDepartmentDTO studentWithDepartmentDTO = new StudentWithDepartmentDTO();
            studentWithDepartmentDTO.setId(student.getId());
            studentWithDepartmentDTO.setFullName(student.getFullName());
            studentWithDepartmentDTO.setEmail(student.getEmail());
            studentWithDepartmentDTO.setAge(student.getAge());
            studentWithDepartmentDTO.setDepartmentName(student.getDepartment().getName());
            studentWithDepartmentDTOs.add(studentWithDepartmentDTO);
        }

        return studentWithDepartmentDTOs;
    }
}
