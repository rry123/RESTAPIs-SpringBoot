package com.codingshuttle.youtube.LearningRESTAPIs.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AddStudentRequestDto {

    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 30 , message = "Name should of 3 max 30 characters")
    private String name;

    @Email
    @NotBlank(message= "Email is required")
    private String email;

    public AddStudentRequestDto(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public AddStudentRequestDto() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
