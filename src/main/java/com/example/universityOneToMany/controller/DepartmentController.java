package com.example.universityOneToMany.controller;

import com.example.universityOneToMany.DTO.DepartmentDTO;
import com.example.universityOneToMany.DTO.DepartmentDetailDTO;
import com.example.universityOneToMany.DTO.StudentDTO;
import com.example.universityOneToMany.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @GetMapping()
    public List<DepartmentDTO> getAllDepartments() {
        return departmentService.getAllDepartments();
    }

    @GetMapping("/{id}")
    public List<DepartmentDetailDTO> getDepartmentDetail(@PathVariable int id) {
        return departmentService.getDepartmentDetail(id);
    }

    @GetMapping("/{id}/students")
    public List<StudentDTO> getAllStudentsEachDepartment(@PathVariable int id) {
        return departmentService.getAllStudentsEachDepartment(id);
    }

}
