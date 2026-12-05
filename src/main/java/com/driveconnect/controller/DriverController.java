
package com.driveconnect.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.driveconnect.entity.Driver;
import com.driveconnect.service.DriverService;

@RestController
@RequestMapping("/api/drivers")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @PostMapping("/register")
    public Driver registerDriver(@RequestBody Driver driver) {
        return driverService.registerDriver(driver);
    }

    @GetMapping("/available")
    public List<Driver> getAvailableDrivers() {
        return driverService.getAvailableDrivers();
    }

    @GetMapping("/search")
    public List<Driver> searchDrivers(
            @RequestParam int experience,
            @RequestParam double hourlyRate) {

        return driverService.searchDrivers(experience, hourlyRate);
    }

    @PostMapping("/login")
    public Driver loginDriver(@RequestBody Driver driver) {

        return driverService.loginDriver(
                driver.getEmail(),
                driver.getPassword()
        );
    }
}
