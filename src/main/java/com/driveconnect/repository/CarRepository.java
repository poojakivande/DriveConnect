
package com.driveconnect.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.driveconnect.entity.Car;

public interface CarRepository extends MongoRepository<Car, String> {

    List<Car> findByUserId(String userId);

}
