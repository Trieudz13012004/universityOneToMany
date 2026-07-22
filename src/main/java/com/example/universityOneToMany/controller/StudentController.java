package com.example.universityOneToMany.controller;

import com.example.universityOneToMany.DTO.CreateStudentDTO;
import com.example.universityOneToMany.DTO.StudentDTO;
import com.example.universityOneToMany.DTO.StudentWithDepartmentDTO;
import com.example.universityOneToMany.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    //    post
    @PostMapping()
    public ResponseEntity<String> createStudent(@Valid @RequestBody CreateStudentDTO dto) {
        studentService.createStudent(dto);
        return ResponseEntity.ok().body("Student created successfully");
    }

    //    delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok().body("deleted successfully");
    }

    //    update
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id, @Valid @RequestBody CreateStudentDTO dto) {
        studentService.updateStudent(id, dto);
        return "Student updated successfully";
    }

}
