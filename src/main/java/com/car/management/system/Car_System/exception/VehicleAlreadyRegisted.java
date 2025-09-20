package com.car.management.system.Car_System.exception;

public class VehicleAlreadyRegisted extends RuntimeException {

    private String message;


    public VehicleAlreadyRegisted(String message) {
        super(message);
        this.message = message;
    }
}
