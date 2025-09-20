package com.car.management.system.Car_System.dto;

import com.car.management.system.Car_System.enums.FuelType;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class VehicleRequestDto {


    private String vehicleNumber;

    private String carModel;

    private Long userId;

    private String brand;

    private FuelType fuelType;

}
