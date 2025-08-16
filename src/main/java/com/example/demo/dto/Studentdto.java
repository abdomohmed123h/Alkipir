package com.example.demo.dto;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Studentdto {
    @NotBlank(message = "field.required")               // مش فاضي أو null

    private String name;
    @Email(message = "field.invalidEmail")
    private String email;
    private int age;
}
