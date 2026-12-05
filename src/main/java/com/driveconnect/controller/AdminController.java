
package com.driveconnect.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.driveconnect.entity.User;
import com.driveconnect.entity.Driver;
import com.driveconnect.entity.Car;
import com.driveconnect.entity.Booking;

import com.driveconnect.repository.UserRepository;
import com.driveconnect.repository.DriverRepository;
import com.driveconnect.repository.CarRepository;
import com.driveconnect.repository.BookingRepository;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserRepository userRepository;
    private final DriverRepository driverRepository;
    private final CarRepository carRepository;
    private final BookingRepository bookingRepository;

    public AdminController(
            UserRepository userRepository,
            DriverRepository driverRepository,
            CarRepository carRepository,
            BookingRepository bookingRepository) {

        this.userRepository = userRepository;
        this.driverRepository = driverRepository;
        this.carRepository = carRepository;
        this.bookingRepository = bookingRepository;
    }

    // Admin Login
    @PostMapping("/login")
    public ResponseEntity<?> adminLogin(
            @RequestBody Map<String, String> loginData) {

        String email = loginData.get("email");
        String password = loginData.get("password");

        if ("admin@gmail.com".equals(email)
                && "admin123".equals(password)) {

            return ResponseEntity.ok(
                Map.of(
                    "message", "Admin Login Successful",
                    "email", email,
                    "role", "ADMIN"
                )
            );
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("message", "Invalid Admin Email or Password"));
    }

    // Get All Users
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Get All Drivers
    @GetMapping("/drivers")
    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    // Get All Cars
    @GetMapping("/cars")
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    // Get All Bookings
    @GetMapping("/bookings")
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}
