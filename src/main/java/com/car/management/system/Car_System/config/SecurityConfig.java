package com.car.management.system.Car_System.config;

import com.car.management.system.Car_System.services.MyUserDetailService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig  {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/users/adduser").permitAll()
                        .requestMatchers("/users/{id}").hasAnyRole("USER","ADMIN")
                        .requestMatchers("/users/{username}/vehicle").hasAnyRole("USER","ADMIN")
                        .requestMatchers("/api/vehicle/addvehicle").permitAll()
//                        .requestMatchers("/api/vehicle/**").hasAnyRole("USER","ADMIN")
                        .requestMatchers("/api/vehicle/{id}").hasAnyRole("USER","ADMIN")
                        .requestMatchers("/api/vehicle/username/{username}").hasAnyRole("USER","ADMIN")
                        .requestMatchers("/api/vehicle/get/{vehicleNumber}").hasAnyRole("USER","ADMIN")
                        .requestMatchers("/api/vehicle/delete/{id}").hasRole("ADMIN")
                        .requestMatchers("/auth/jwt").permitAll()
                        .anyRequest().authenticated()
                )
                .httpBasic(b->{});

        return http.build();

    }


    @Bean
    public AuthenticationManager authenticationManager(MyUserDetailService myUserDetailService, PasswordEncoder passwordEncoder){
        DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
        authenticationProvider.setUserDetailsService(myUserDetailService);
        authenticationProvider.setPasswordEncoder(passwordEncoder());
        return new ProviderManager(authenticationProvider);
    }

//    @Bean
//    public AuthenticationProvider authenticationProvider(MyUserDetailService myUserDetailService){
//        DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
//        authenticationProvider.setUserDetailsService(myUserDetailService);
//        authenticationProvider.setPasswordEncoder(passwordEncoder());
//        return authenticationProvider;
//    }


//    @Bean
//    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception{
//        return authenticationConfiguration.getAuthenticationManager();
//    }
}
