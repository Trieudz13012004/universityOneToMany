package com.example.universityOneToMany.service;

import com.example.universityOneToMany.DTO.CreateStudentDTO;
import com.example.universityOneToMany.DTO.StudentWithDepartmentDTO;
import com.example.universityOneToMany.entity.Department;
import com.example.universityOneToMany.entity.Student;
import com.example.universityOneToMany.repository.DepartmentRepo;
import com.example.universityOneToMany.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepo studentRepo;
    @Autowired
    private DepartmentRepo departmentRepo;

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

    //  POST  /students/{id}
    public void createStudent(CreateStudentDTO dto) {
        Student student = new Student();
        student.setFullName(dto.getFullName());
        student.setEmail(dto.getEmail());
        student.setAge(dto.getAge());
        //  Tìm department dựa vào id
        Department department = departmentRepo.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department Not Found"));
        student.setDepartment(department);
        studentRepo.save(student);
    }

    //    delete   DELETE  /students/{id}
    public void deleteStudent(int id) {
        studentRepo.deleteById(id);
    }

    //    update   PUT  /students/{id}
    public void updateStudent( int id, CreateStudentDTO dto) {
        // Tìm student cần update dựa vào id
        Student student = studentRepo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student Not Found"));
        student.setFullName(dto.getFullName());
        student.setEmail(dto.getEmail());
        student.setAge(dto.getAge());
//       tìm deprartment ứng với id trong dto
        Department department = departmentRepo.findById(dto.getDepartmentId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department Not Found"));
        student.setDepartment(department);
        studentRepo.save(student);
    }
}
