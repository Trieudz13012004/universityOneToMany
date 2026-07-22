package com.example.universityOneToMany.service;

import com.example.universityOneToMany.DTO.CreateDepartmentDTO;
import com.example.universityOneToMany.DTO.DepartmentDTO;
import com.example.universityOneToMany.DTO.DepartmentDetailDTO;
import com.example.universityOneToMany.DTO.StudentDTO;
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
public class DepartmentService {
    @Autowired
    protected DepartmentRepo departmentRepo;
    @Autowired
    protected StudentRepo studentRepo;

    // GET /departments
    public List<DepartmentDTO> getAllDepartments(){
        List<Department> departments = departmentRepo.findAll();
        List<DepartmentDTO> departmentDTOS = new ArrayList<>();
        for (Department department : departments){
            DepartmentDTO departmentDTO = new DepartmentDTO();
            departmentDTO.setId(department.getId());
            departmentDTO.setName(department.getName());
            departmentDTO.setLocation(department.getLocation());
            departmentDTOS.add(departmentDTO);
        }
        return departmentDTOS;
    }

    // GET /departments/{id}
    public List<DepartmentDetailDTO> getDepartmentDetail(int id){
        List<Department> departments = departmentRepo.findByDepartmentDetailId(id);
        List<DepartmentDetailDTO> departmentDetailDTOS = new ArrayList<>();
        for (Department department : departments){
            DepartmentDetailDTO departmentDetailDTO = new DepartmentDetailDTO();
            departmentDetailDTO.setId(department.getId());
            departmentDetailDTO.setName(department.getName());
            departmentDetailDTO.setLocation(department.getLocation());
            List<StudentDTO> studentDTOS = new ArrayList<>();
            for( Student student : department.getStudents()){
                StudentDTO studentDTO = new StudentDTO();
                studentDTO.setId(student.getId());
                studentDTO.setFullName(student.getFullName());
                studentDTO.setEmail(student.getEmail());
                studentDTO.setAge(student.getAge());
                studentDTOS.add(studentDTO);
            }
            departmentDetailDTO.setStudents(studentDTOS);
            departmentDetailDTOS.add(departmentDetailDTO);
        }
        return departmentDetailDTOS;
    }

    // GET /departments/{id}/students
    public List<StudentDTO> getAllStudentsEachDepartment(int departmentId){
        List<Student> students = studentRepo.findByDepartmentId(departmentId);
        List<StudentDTO> studentDTOS = new ArrayList<>();
        for (Student student : students){
            StudentDTO studentDTO = new StudentDTO();
            studentDTO.setId(student.getId());
            studentDTO.setFullName(student.getFullName());
            studentDTO.setEmail(student.getEmail());
            studentDTO.setAge(student.getAge());
            studentDTOS.add(studentDTO);
        }
        return studentDTOS;
    }

    // POST  /departments
    public Department CreateDepartment(CreateDepartmentDTO dto){
        Department department = new Department();
        department.setName(dto.getName());
        department.setLocation(dto.getLocation());
        departmentRepo.save(department);
        return department;
    }

    // DELETE  /departments/{id}
    public Department deleteDepartment(int id){
        Department department = departmentRepo.findById(id).orElseThrow(()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "NOT FOUND"
        ));
        departmentRepo.delete(department);
        return department;
    }

    // PUT  /departments/{id}
    public void updateDepartment(int id, CreateDepartmentDTO dto){
        Department department = departmentRepo.findById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "NOT FOUND"
        ));
        department.setName(dto.getName());
        department.setLocation(dto.getLocation());
        departmentRepo.save(department);
    }
}
