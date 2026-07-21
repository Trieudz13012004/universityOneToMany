package com.example.universityOneToMany.DTO;

public class StudentWithDepartmentDTO {
    private int id;
    private String fullName;
    private String email;
    private int age;
    private String departmentName;

    public StudentWithDepartmentDTO() {
    }

    public StudentWithDepartmentDTO(int id, String fullName, String email, int age, String departmentName) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.age = age;
        this.departmentName = departmentName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
}
