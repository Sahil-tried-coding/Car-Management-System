


package com.car.management.system.Car_System.controller;


import com.car.management.system.Car_System.entity.AuthRequest;
import com.car.management.system.Car_System.utils.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

//    @Autowired
//    AuthenticationProvider authenticationProvider;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JWTUtil jwtUtil;


    @PostMapping("/jwt")
    public String authenicated(@RequestBody AuthRequest authRequest){



        try {

            authenticationManager
                    .authenticate(
                            new UsernamePasswordAuthenticationToken(authRequest.getUsername(),authRequest.getPassword()
                            ));


            return jwtUtil.generate(authRequest.getUsername());

        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }



    }
}
