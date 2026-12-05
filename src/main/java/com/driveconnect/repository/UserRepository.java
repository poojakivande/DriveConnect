
package com.driveconnect.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.driveconnect.entity.User;

public interface UserRepository extends MongoRepository<User, String> {

    Optional<User> findByEmailAndPassword(String email, String password);

}
