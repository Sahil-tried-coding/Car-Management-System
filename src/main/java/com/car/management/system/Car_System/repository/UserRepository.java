package com.car.management.system.Car_System.repository;

import com.car.management.system.Car_System.dto.UserResponseDto;
import com.car.management.system.Car_System.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User,Long> {



    User findByUsername(String username);

    boolean existsById(long id);
    boolean existsByAdhaarNumber(long adhaarNumber);


}



