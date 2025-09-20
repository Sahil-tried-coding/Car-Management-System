package com.car.management.system.Car_System.services;

import com.car.management.system.Car_System.dto.UserRequestDto;
import com.car.management.system.Car_System.dto.UserResponseDto;
import com.car.management.system.Car_System.entity.User;
import com.car.management.system.Car_System.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class UserServiceTest {


    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;


    @Mock
    private PasswordEncoder passwordEncoder;




    @Test
    void createUser() {

        UserRequestDto dto = new UserRequestDto();
        dto.setUsername("batman");
//        dto.setPassword(passwordEncoder.encode("money"));
        dto.setPassword("money");
        dto.setId(786786L);
        dto.setEmail("batman@gmail.com");
        dto.setRole("USER");
        dto.setAddress("Ghotam");
        dto.setAdhaarNumber(12345678L);

//        when(passwordEncoder.encode("money")).thenReturn("encodedPassword");


        User mockUser = new User(786786L,"batman","money","Ghotam","batman@gmail.com",12345678L,"USER");

        when(userRepository.save(any(User.class))).thenReturn(mockUser);
//        when(userRepository.save(mockUser)).thenReturn(mockUser);


        UserResponseDto response = userService.createUser(dto);


        assertEquals(786786L, response.getId());
        assertEquals("batman", response.getUsername());
        assertEquals("Ghotam", response.getAddress());
        assertEquals("USER", response.getRole());
        assertEquals("batman@gmail.com", response.getEmail());
        assertEquals(12345678L, response.getAdhaarNumber());


    }
}