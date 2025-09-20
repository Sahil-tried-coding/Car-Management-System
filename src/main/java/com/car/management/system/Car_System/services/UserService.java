package com.car.management.system.Car_System.services;


import com.car.management.system.Car_System.dto.UserRequestDto;
import com.car.management.system.Car_System.dto.UserResponseDto;
import com.car.management.system.Car_System.entity.User;
import com.car.management.system.Car_System.exception.AdhaarNumberIsAlreadyregisted;
import com.car.management.system.Car_System.exception.GlobalExceptionHandler;
import com.car.management.system.Car_System.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

//@Service
//@Transactional
//public class UserService {
//
//    private final UserRepository repo;
//
//    private final PasswordEncoder passwordEncoder;
//
//    public UserService(UserRepository repo , PasswordEncoder passwordEncoder){
//        this.repo = repo;
//        this.passwordEncoder = passwordEncoder;
//    }
//
//
//    public UserResponseDto createUser(UserRequestDto dto){
//
////        if (repo.findByUsername(dto.getUsername())){
////            throw new IllegalArgumentException("the user is already registed");
////        }
//
//        if (repo.existsByVehicleNumber(dto.getUsername())){
//            throw  new IllegalArgumentException("the user is already registed");
//
//        }
//
//
//        User user = new User();
//
//
//        user.setUsername(dto.getUsername());
//        user.setPassword(passwordEncoder.encode(dto.getPassword()));
////        user.setVehicleNumber(dto.getVehicleNumber());
////        user.setCarModel(dto.getCarModel());
//        user.setAddress(dto.getAddress());
//
//        User saved = repo.save(user);
//
//        return mapToResponse(saved);
//
//    }
//
//    public List<UserResponseDto> getAll(){
//        return repo.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
//    }
//
//
//
//
//
//
//    public UserResponseDto getById(Long id){
//
//        User u = repo.findById(id).orElseThrow(()-> new ResourceNotFoundException("no user with" + id + "found"));
//
//        return mapToResponse(u);
//    }
//
//    public UserResponseDto updateUser(Long id, UserRequestDto dto) {
//        User user = repo.findById(id)
//                .orElseThrow(() -> new ResourceAccessException("User not found with id: " + id));
//
//
//
////        if (!user.getUsername().equals(dto.getUsername()) && repo.findByUsername(dto.getUsername())){
////            throw  new ResourceAccessException("username already present");
////        }
//
////        if (!user.getVehicleNumber().equals(dto.getVehicleNumber()) && repo.existsByVehicleNumber(dto.getVehicleNumber())){
////            throw new ResourceNotFoundException("vehical  is already present");
////        }
//        user.setId(id);
//        user.setUsername(dto.getUsername());
//        user.setPassword(passwordEncoder.encode(dto.getPassword()));
////        user.setVehicleNumber(dto.getVehicleNumber());
////        user.setCarModel(dto.getCarModel());
//        user.setAddress(dto.getAddress());
//
//        User updated = repo.save(user);
//        return mapToResponse(updated);
//
//    }
//
//
//    public void deleteUser(Long id){
//        if (!repo.existsById(id)){
//            throw new ResourceNotFoundException("user not found with id :" + id);
//        }
//        repo.deleteById(id);
//    }
//
//    private UserResponseDto mapToResponse(User u){
//
//        UserResponseDto userResponseDto = new UserResponseDto();
//
//        userResponseDto.setId(u.getId());
//        userResponseDto.setUsername(u.getUsername());
//        userResponseDto.setAddress(u.getAddress());
////        userResponseDto.setCarModel(u.getCarModel());
////        userResponseDto.setVehicleNumber(u.getVehicleNumber());
//
//        return userResponseDto;
//}
//    }

@Service
public class UserService {

    private PasswordEncoder passwordEncoder;
    private UserRepository userRepository;


    public UserService(UserRepository userRepository,PasswordEncoder passwordEncoder){
        this.userRepository=userRepository;
        this.passwordEncoder=passwordEncoder;
    }

    public UserResponseDto createUser(UserRequestDto dto){

        if (userRepository.existsByAdhaarNumber(dto.getAdhaarNumber())){
            throw new IllegalArgumentException("kya kar ra hai bhai adhaar alredy in  use hai ");
        }


        User user = new User(dto.getId(), dto.getUsername(), passwordEncoder.encode(dto.getPassword()), dto.getAddress(), dto.getEmail(), dto.getAdhaarNumber(),dto.getRole());


        User saved = userRepository.save(user);

        UserResponseDto response = new UserResponseDto();
        response.setId(saved.getId());
        response.setAddress(saved.getAddress());
        response.setUsername(saved.getUsername());
        response.setEmail(saved.getEmail());
        response.setAdhaarNumber(saved.getAdhaarNumber());
        response.setRole(saved.getRole());

        return response;
    }

    public UserResponseDto getUserByUsername(String username){

        User user = userRepository.findByUsername(username);

        if (user == null){
            throw new AdhaarNumberIsAlreadyregisted("no user with the username :"+username);
        }

        UserResponseDto userResponseDto = new UserResponseDto();

        userResponseDto.setUsername(user.getUsername());
        userResponseDto.setRole(user.getRole());
        userResponseDto.setAdhaarNumber(user.getAdhaarNumber());
        userResponseDto.setEmail(user.getEmail());
        userResponseDto.setAddress(user.getAddress());
        userResponseDto.setVehicleList(user.getVehicleList());
        userResponseDto.setId(user.getId());

        return userResponseDto;
    }


    public void deleteUser(long id){

        if (!userRepository.existsById(id)){
            throw new IllegalArgumentException("No user found with id :" +id);
        }

        userRepository.deleteById(id);



    }




    public UserResponseDto findUserById(long id){
        User u = userRepository.findById(id).orElseThrow(()->new IllegalArgumentException("no user found with the id :" + id));
//        if (u==null){
//            throw  new IllegalArgumentException("no user found with the id: "+id);
//        }

        return mappedToRespones(u);
    }


    public UserResponseDto mappedToRespones(User user){

        UserResponseDto userResponseDto = new UserResponseDto();

        userResponseDto.setRole(user.getRole());
        userResponseDto.setAdhaarNumber(user.getAdhaarNumber());
        userResponseDto.setEmail(user.getEmail());
        userResponseDto.setUsername(user.getUsername());
        userResponseDto.setId(user.getId());
        userResponseDto.setAddress(user.getAddress());
        userResponseDto.setVehicleList(user.getVehicleList());


        return userResponseDto;
    }



    public User updateUser(long id, UserRequestDto dto){


        User user = userRepository.findById(id).orElseThrow(()->new IllegalArgumentException("no user found with the id :"+id));
//        User user = userRepository.findByUsername(dto.getUsername());

        if (user == null){
            throw new IllegalArgumentException("There is no user with the username :" + dto.getUsername());
        }

        user.setEmail(dto.getEmail());
        user.setUsername(dto.getUsername());
        user.setAddress(dto.getAddress());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setAdhaarNumber(dto.getAdhaarNumber());
        user.setRole(dto.getRole());

        return user;
//        return ResponseEntity.ok("the info of "+user.getUsername() +" is updated successfully");
    }




}