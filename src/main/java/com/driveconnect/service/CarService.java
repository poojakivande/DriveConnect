
package com.driveconnect.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.driveconnect.entity.Car;
import com.driveconnect.repository.CarRepository;

@Service
public class CarService {

    private final CarRepository carRepository;

    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public Car registerCar(Car car) {
        return carRepository.save(car);
    }

    public List<Car> getCarsByUserId(String userId) {
        return carRepository.findByUserId(userId);
    }
}
