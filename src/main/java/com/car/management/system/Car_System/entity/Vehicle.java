package com.car.management.system.Car_System.entity;


import com.car.management.system.Car_System.enums.FuelType;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;



@Entity()
@Table(name = "vehicles")
@Data
@Getter
@Setter
@NoArgsConstructor
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank
    private String carModel;


    @Column(unique = true)
    @NotBlank
    private String vehicleNumber;


    @Column(unique = true)
    @NotBlank
    private String brand;


    @Column(nullable = false)
    private FuelType fuelType;


    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonBackReference
    private User user;




    public Vehicle(Long id, String carModel, String vehicleNumber) {
        this.id = id;
        this.carModel = carModel;
        this.vehicleNumber = vehicleNumber;
    }
}
