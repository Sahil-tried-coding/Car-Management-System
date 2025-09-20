package com.car.management.system.Car_System.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;


@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class UserRequestDto {


    @NotBlank
    private String username;


    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    @NotBlank
    private Long id;


    @NotBlank
    private  String address;

    @NotBlank
    private String email;

    @NotBlank
    private String role;


    @NotNull(message = "Aadhaar number is mandatory")
    private Long adhaarNumber;

}
