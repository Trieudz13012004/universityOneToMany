package com.example.universityOneToMany.controller;

import com.example.universityOneToMany.DTO.CreateDepartmentDTO;
import com.example.universityOneToMany.DTO.DepartmentDTO;
import com.example.universityOneToMany.DTO.DepartmentDetailDTO;
import com.example.universityOneToMany.DTO.StudentDTO;
import com.example.universityOneToMany.entity.Department;
import com.example.universityOneToMany.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    // getAll
    @GetMapping()
    public List<DepartmentDTO> getAllDepartments() {
        return departmentService.getAllDepartments();
    }

    // getById
    @GetMapping("/{id}")
    public List<DepartmentDetailDTO> getDepartmentDetail(@PathVariable int id) {
        return departmentService.getDepartmentDetail(id);
    }

    // getStudentsEachDepartment
    @GetMapping("/{id}/students")
    public List<StudentDTO> getAllStudentsEachDepartment(@PathVariable int id) {
        return departmentService.getAllStudentsEachDepartment(id);
    }

    //     post
    @PostMapping()
    public ResponseEntity<Department> addDepartment(@Valid @RequestBody CreateDepartmentDTO dto){
        return ResponseEntity.status(201).body(departmentService.CreateDepartment(dto));
    }

    //     delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Department> deleteDepartment(@PathVariable int id ){
        return ResponseEntity.status(200).body(departmentService.deleteDepartment(id));
    }

    //    update department
    @PutMapping("/{id}")
    public ResponseEntity<String> updateDepartment(@PathVariable int id, @Valid @RequestBody CreateDepartmentDTO dto){
        departmentService.updateDepartment(id,dto);
        return ResponseEntity.status(200).body("Department updated successfully");
    }
}
