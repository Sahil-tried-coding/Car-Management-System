package com.car.management.system.Car_System.repository;

import com.car.management.system.Car_System.dto.VehicleResponseDto;
import com.car.management.system.Car_System.entity.User;
import com.car.management.system.Car_System.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle,Long> {




//    Vehicle findById(Long id);


    Vehicle findByVehicleNumber(String vehicleNumber);


    List<Vehicle> findByUser_Username(String username);

    boolean existsByVehicleNumber(String vehicleNumber);
}
