
package com.driveconnect.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.driveconnect.entity.Car;
import com.driveconnect.service.CarService;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @PostMapping("/register")
    public Car registerCar(@RequestBody Car car) {
        return carService.registerCar(car);
    }

    @GetMapping("/user/{userId}")
    public List<Car> getCarsByUserId(@PathVariable String userId) {
        return carService.getCarsByUserId(userId);
    }
}
