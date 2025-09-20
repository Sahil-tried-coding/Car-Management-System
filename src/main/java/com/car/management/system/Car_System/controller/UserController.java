
//import com.car.management.system.Car_System.dto.UserRequestDto;
//import com.car.management.system.Car_System.dto.UserResponseDto;
//import com.car.management.system.Car_System.services.UserService;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/users")
//public class UserController {
//
//    private UserService userService;
//
//
//
//
//    public UserController(UserService userService) {
//        this.userService = userService;
//    }
//
//    @PostMapping()
//    public ResponseEntity<UserResponseDto> createUser(@RequestBody UserRequestDto dto){
//
//        UserResponseDto created = userService.createUser(dto);
//
//        return new ResponseEntity<>(created,HttpStatus.OK);
//
//    }
//
//    @GetMapping
//    public ResponseEntity<List<UserResponseDto>> getAllUsers(){
//
//        return ResponseEntity.ok(userService.getAll());
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id){
//        return ResponseEntity.ok(userService.getById(id));
//    }
//
//
//
//
//
//    @PutMapping("/{id}")
//    public ResponseEntity<UserResponseDto> updateUserById(@PathVariable Long id,@RequestBody UserRequestDto dto){
//
//        UserResponseDto updated = userService.updateUser(id,dto);
//
//        return new ResponseEntity<>(updated,HttpStatus.OK);
//    }
//
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<UserResponseDto> deleteUserById(@PathVariable Long id){
//
//        userService.deleteUser(id);
//
//        return ResponseEntity.noContent().build();
//    }
//
//
//
//
//
//
//}

package com.car.management.system.Car_System.controller;
import com.car.management.system.Car_System.dto.UserRequestDto;
import com.car.management.system.Car_System.dto.UserResponseDto;
import com.car.management.system.Car_System.dto.VehicleResponseDto;
import com.car.management.system.Car_System.entity.User;
import com.car.management.system.Car_System.entity.Vehicle;
import com.car.management.system.Car_System.repository.UserRepository;
import com.car.management.system.Car_System.services.UserService;
import com.car.management.system.Car_System.services.VehicleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {


    private UserService userService;

    private VehicleService vehicleService;

    @Autowired
    private UserRepository userRepository;

    public UserController(UserService userService,VehicleService vehicleService){
        this.userService = userService;
        this.vehicleService = vehicleService;
    }

    @PostMapping("/adduser")
    public ResponseEntity<String> createUser( @RequestBody UserRequestDto dto){

         userService.createUser(dto);

        return ResponseEntity.ok("User created Successfully");

    }

    @GetMapping("/{username}/vehicle")
    public UserResponseDto  findUserByUsername(@PathVariable String username){

        return userService.getUserByUsername(username);
//         return vehicleService.findVehicleById(user.getId());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable long id){
        userService.deleteUser(id);

        return ResponseEntity.ok("user deleted successfully");
    }


    @GetMapping("/{id}")
    public UserResponseDto findUser(@PathVariable long id){
        return userService.findUserById(id);

    }


    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateUser(@PathVariable long id,@RequestBody UserRequestDto userRequestDto){
        User u = userService.updateUser(id,userRequestDto);

        return ResponseEntity.ok("the info of "+u.getUsername() +" is updated successfully");
    }


    @GetMapping("/search")

    public UserResponseDto getUserByAnything(@RequestParam(required = false) String username,@RequestParam(required = false) String vehicleNumber){

        UserResponseDto userResponseDto = userService.getUserByUsername(username);

        if (userResponseDto!=null){
            return userResponseDto;
        }
        UserResponseDto v = vehicleService.getUserByVehicleNumber(vehicleNumber);
        if (v!=null){
            return v;
        }
        return v;

    }


    @GetMapping("v1/search/{content}")
    public UserResponseDto getOne(@PathVariable String content){



        try{
        UserResponseDto u = userService.getUserByUsername(content);

        if (u!=null){
            return u;
        }

        } catch (Exception e) {
//            throw new RuntimeException(e);
        }



        try{

        UserResponseDto v = vehicleService.getUserByVehicleNumber(content);
         if (v!=null){
            return v;
        }
        } catch (Exception e) {
//            throw new RuntimeException(e);
        }





            throw new IllegalArgumentException("no user found with the username :"+content);
    }

}
