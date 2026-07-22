package com.example.universityOneToMany.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateStudentDTO {
    @NotNull(message = "Tên không được để trống")
    @Positive(message = "Tuổi phải lớn hơn 0")
    private int age;
    @NotBlank(message = "Email không được để trống")
    private String email;
    @NotBlank(message = "Tên không được để trống")
    private String fullName;
    @NotNull(message = "departmentId không được để trống")
    @Positive(message = "departmentId phải lớn hơn 0")
    private int departmentId;

    public CreateStudentDTO() {
    }

    public CreateStudentDTO(int age, String email, String fullName, int departmentId) {
        this.age = age;
        this.email = email;
        this.fullName = fullName;
        this.departmentId = departmentId;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }
}
