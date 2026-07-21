package com.example.universityOneToMany.DTO;

import java.util.List;

public class DepartmentDetailDTO {
    private int id;
    private String name;
    private String location;
    private List<StudentDTO> students;

    public DepartmentDetailDTO() {
    }

    public DepartmentDetailDTO(int id, String name, String location, List<StudentDTO> students) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.students = students;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public List<StudentDTO> getStudents() {
        return students;
    }

    public void setStudents(List<StudentDTO> students) {
        this.students = students;
    }
}
