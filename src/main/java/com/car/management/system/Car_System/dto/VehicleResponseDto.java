package com.car.management.system.Car_System.dto;

import com.car.management.system.Car_System.enums.FuelType;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class VehicleResponseDto {

    private String vehicleNumber;

    private String carModel;

    private Long id;

    private String brand;

    private FuelType fuelType;

}
