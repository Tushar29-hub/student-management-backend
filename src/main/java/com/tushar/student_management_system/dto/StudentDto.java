package com.tushar.student_management_system.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class StudentDto {
    @NotBlank(message = "Name cannot be Blank")
    private String name;
    @Email(message = "Invalid email")
    private String email;
    @NotBlank(message = "Course cannot be empty")
    private String course;
    @Min(value=18,message = "Age must be at least 18")
    private int age;
}
