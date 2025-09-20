package com.car.management.system.Car_System.services;

import com.car.management.system.Car_System.dto.UserResponseDto;
import com.car.management.system.Car_System.dto.VehicleRequestDto;
import com.car.management.system.Car_System.dto.VehicleResponseDto;
import com.car.management.system.Car_System.entity.User;
import com.car.management.system.Car_System.entity.Vehicle;
import com.car.management.system.Car_System.repository.UserRepository;
import com.car.management.system.Car_System.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class VehicleService {

    private UserRepository userRepository;
    private VehicleRepository vehicleRepository;


    public VehicleService(UserRepository userRepository, VehicleRepository vehicleRepository){
        this.userRepository = userRepository;
        this.vehicleRepository = vehicleRepository;

    }

    public VehicleResponseDto vehicleAlreadyRegister(VehicleRequestDto vehicleRequestDto){

        if (vehicleRepository.existsByVehicleNumber(vehicleRequestDto.getVehicleNumber())){
            throw new IllegalArgumentException("Vehicle is already registed");
        }



        User user = userRepository.findById(vehicleRequestDto.getUserId()).orElseThrow(()->new IllegalArgumentException("no user found with the id :" + vehicleRequestDto.getUserId()));



        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleNumber(vehicleRequestDto.getVehicleNumber());
        vehicle.setCarModel(vehicleRequestDto.getCarModel());
        vehicle.setUser(user);
        vehicle.setFuelType(vehicleRequestDto.getFuelType());
        vehicle.setBrand(vehicleRequestDto.getBrand());


        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        VehicleResponseDto response = new VehicleResponseDto();
        response.setId(savedVehicle.getId());
        response.setVehicleNumber(savedVehicle.getVehicleNumber());
        response.setBrand(savedVehicle.getBrand());
        response.setFuelType(savedVehicle.getFuelType());

        response.setCarModel(savedVehicle.getCarModel());

        return response;


    }




    public VehicleResponseDto addVehicle(VehicleRequestDto dto){

        User user = userRepository.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("no user fpound by id"));


        Vehicle vehicle = new Vehicle();
        vehicle.setCarModel(dto.getCarModel());
        vehicle.setVehicleNumber(dto.getVehicleNumber());
        vehicle.setBrand(dto.getBrand());
        vehicle.setFuelType(dto.getFuelType());
        vehicle.setUser(user);

        Vehicle saved = vehicleRepository.save(vehicle);

        VehicleResponseDto response = new VehicleResponseDto();

        response.setId(saved.getId());
        response.setVehicleNumber(saved.getVehicleNumber());
        response.setBrand(saved.getBrand());
        response.setFuelType(saved.getFuelType());
        response.setCarModel(saved.getCarModel());

        return response;


    }


    public List<VehicleResponseDto> findVehicleById(Long id){
        return vehicleRepository.findById(id).stream().map(v->{
            VehicleResponseDto dto = new VehicleResponseDto();

            dto.setId(v.getId());
            dto.setCarModel(v.getCarModel());
            dto.setVehicleNumber(v.getVehicleNumber());
            dto.setFuelType(v.getFuelType());
            dto.setBrand(v.getBrand());

            return dto;
        }).collect(Collectors.toList());
    }


    public List<VehicleResponseDto> findVehicleByUsername(String username){
        return vehicleRepository.findByUser_Username(username)
                .stream()
                .map(v->{
            VehicleResponseDto dto = new VehicleResponseDto();

            dto.setId(v.getId());
            dto.setFuelType(v.getFuelType());
            dto.setBrand(v.getBrand());
            dto.setCarModel(v.getCarModel());
            dto.setVehicleNumber(v.getVehicleNumber());

            return dto;
        }).collect(Collectors.toList());
    }



    public ResponseEntity<String> updateVehicleInfoByID( Long id,  VehicleRequestDto vehicleRequestDto){
        Vehicle vehicle = vehicleRepository.findById(id).orElseThrow(()->new IllegalArgumentException("no user found with the id :" + id));

        vehicle.setBrand(vehicleRequestDto.getBrand());
        vehicle.setCarModel(vehicleRequestDto.getCarModel());
        vehicle.setFuelType(vehicleRequestDto.getFuelType());
        vehicle.setVehicleNumber(vehicleRequestDto.getVehicleNumber());

        if (vehicleRequestDto.getUserId()!=null){
            User user = userRepository.findById(vehicleRequestDto.getUserId()).orElseThrow(()->new IllegalArgumentException("no user found with the id : " + vehicleRequestDto.getUserId()));
            vehicle.setUser(user);
        }

        vehicleRepository.save(vehicle);


        return ResponseEntity.ok("vehicle updated successfully");
    }



//    public Vehicle getVehicleByVehicleNumber(String vehicleNumber){
//
//        Vehicle vehicle = vehicleRepository.findByVehicleNumber(vehicleNumber);
//
////        if (vehicle != null){
////            User u = vehicle.getUser();
////            return u;
////
////        }
//
//        return vehicleRepository.findByVehicleNumber(vehicleNumber)
//
//
//        else {
//        throw new IllegalArgumentException("no user flund with the vehicle");
//
//        }
//
//
//
//    }

public UserResponseDto getUserByVehicleNumber(String vehicleNumber) {
    Vehicle vehicle = vehicleRepository.findByVehicleNumber(vehicleNumber);

    if (vehicle != null && vehicle.getUser() != null) {
        User u = vehicle.getUser();

        UserResponseDto response = new UserResponseDto();
        response.setId(u.getId());
        response.setUsername(u.getUsername());
        response.setEmail(u.getEmail());
        response.setAddress(u.getAddress());
        response.setAdhaarNumber(u.getAdhaarNumber());
        response.setRole(u.getRole());
        response.setVehicleList(u.getVehicleList());


        return response;
    } else {
        throw new IllegalArgumentException("No user found with the vehicle number: " + vehicleNumber);
    }
}


}
