package com.car.management.system.Car_System.entity;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity()
@Table(name = "users")
@Data
@Getter
@Setter
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false,unique = true)
    @NotBlank
    private String username;


    @Column(nullable = false)
    @NotBlank
    private String password;



    @Column(nullable = false)
    @NotBlank
    private String address;

    @Column(nullable = false)
    @NotBlank
     private String email;





    @Column(nullable = false)
    @NotNull(message = "Aadhaar number is mandatory")
     private Long  adhaarNumber;

    @Column(nullable = false)
//    @NotBlank
     private String role;




    public User(Long id,String username, String password, String address,String email,Long  adhaarNumber,String role) {

        this.id = id;
        this.username = username;
        this.password = password;
        this.address = address;
        this.email = email;
        this.adhaarNumber = adhaarNumber;
        this.role = role;
    }


    @JsonManagedReference
    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL, orphanRemoval = true)
   private List<Vehicle> vehicleList = new ArrayList<>();

}
