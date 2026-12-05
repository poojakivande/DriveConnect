
package com.driveconnect.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.driveconnect.entity.Driver;
import com.driveconnect.repository.DriverRepository;

@Service
public class DriverService {

    private final DriverRepository driverRepository;

    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    public Driver registerDriver(Driver driver) {
        driver.setAvailable(true);
        return driverRepository.save(driver);
    }

    public List<Driver> getAvailableDrivers() {
        return driverRepository.findByAvailableTrue();
    }

    public List<Driver> searchDrivers(int experience, double hourlyRate) {
        return driverRepository
                .findByAvailableTrueAndExperienceGreaterThanEqualAndHourlyRateLessThanEqual(
                        experience, hourlyRate);
    }

    public Driver loginDriver(String email, String password) {

        return driverRepository.findByEmailAndPassword(email, password)
                .orElseThrow(() ->
                    new RuntimeException("Invalid email or password")
                );
    }
}
