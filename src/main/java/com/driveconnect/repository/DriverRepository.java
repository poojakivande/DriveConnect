
package com.driveconnect.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.driveconnect.entity.Driver;

public interface DriverRepository extends MongoRepository<Driver, String> {

    List<Driver> findByAvailableTrue();

    List<Driver> findByAvailableTrueAndExperienceGreaterThanEqualAndHourlyRateLessThanEqual(
            int experience, double hourlyRate);

    Optional<Driver> findByEmailAndPassword(String email, String password);
}
