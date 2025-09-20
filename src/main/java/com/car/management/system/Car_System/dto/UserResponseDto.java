package com.car.management.system.Car_System.dto;


import com.car.management.system.Car_System.entity.Vehicle;
import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class UserResponseDto {

    private String username;



    private Long id;


    private  String address;


    private String email;


    private String role;


    private Long adhaarNumber;


    private List<Vehicle> vehicleList;





}

