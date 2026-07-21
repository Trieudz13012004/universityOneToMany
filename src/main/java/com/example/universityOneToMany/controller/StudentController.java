package com.example.universityOneToMany.controller;

import com.example.universityOneToMany.DTO.StudentDTO;
import com.example.universityOneToMany.DTO.StudentWithDepartmentDTO;
import com.example.universityOneToMany.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping()
    public List<StudentWithDepartmentDTO> findAll() {
        return studentService.findAll();
    }
}
