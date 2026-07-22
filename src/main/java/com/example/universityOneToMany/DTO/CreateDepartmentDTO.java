package com.example.universityOneToMany.DTO;

import jakarta.validation.constraints.NotBlank;

public class CreateDepartmentDTO {
    @NotBlank(message = "Tên không được để trống")
    private String name;
    @NotBlank(message = "Địa chỉ không được để trống")
    private String location;

    public CreateDepartmentDTO() {
    }
    public CreateDepartmentDTO(String name, String location) {
        this.name = name;
        this.location = location;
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
}
