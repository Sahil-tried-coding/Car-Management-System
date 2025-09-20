package com.car.management.system.Car_System.controller;


import com.car.management.system.Car_System.dto.UserResponseDto;
import com.car.management.system.Car_System.dto.VehicleRequestDto;
import com.car.management.system.Car_System.dto.VehicleResponseDto;
import com.car.management.system.Car_System.entity.User;
import com.car.management.system.Car_System.entity.Vehicle;
import com.car.management.system.Car_System.repository.VehicleRepository;
import com.car.management.system.Car_System.services.VehicleService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicle")
public class VehicleController {

    private VehicleService vehicleService;
    private VehicleRepository vehicleRepository;


    public VehicleController(VehicleService vehicleService,VehicleRepository vehicleRepository){
        this.vehicleService = vehicleService;
        this.vehicleRepository=vehicleRepository;
    }


    @GetMapping("/{id}")
    public List<VehicleResponseDto> findVehicleById(@PathVariable Long id){
        return vehicleService.findVehicleById(id);
    }



    @PostMapping("/addvehicle")
    public ResponseEntity<String> addVehicle(@Valid @RequestBody VehicleRequestDto dto){
        vehicleService.vehicleAlreadyRegister(dto);
       return ResponseEntity.ok("Vehicle registered successfully!");
    }

    @GetMapping("/username/{username}")
    public List<VehicleResponseDto> findVehicleByUsername(@PathVariable String username){
        return vehicleService.findVehicleByUsername(username);
    }


//    @DeleteMapping("/delete/{id}")
//    public ResponseEntity<String> deleteVehicleById(@PathVariable Long id){
//        vehicleRepository.deleteById(id);
//        return ResponseEntity.ok("Vehicle Deleted Successfully");
//    }



    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateVehicle(@PathVariable Long id,@RequestBody VehicleRequestDto dto){
        vehicleService.updateVehicleInfoByID(id,dto);
        return  ResponseEntity.ok("vehicle updated successfully");
    }



    @GetMapping("/get/{vehicleNumber}")
    public UserResponseDto getVehicleByVehicleNumber(@PathVariable String vehicleNumber){
        return vehicleService.getUserByVehicleNumber(vehicleNumber);
    }


    @DeleteMapping("/delete/{id}")
    public  ResponseEntity<String> deleteVehicle(@PathVariable Long id){
        vehicleRepository.deleteById(id);
        return ResponseEntity.ok("Vehicle deleted successfully");
    }

}
