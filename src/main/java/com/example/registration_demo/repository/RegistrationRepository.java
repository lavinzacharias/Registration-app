package com.example.registration_demo.repository;
import org.springframework.stereotype.Repository;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.registration_demo.model.*;

@Repository
public interface RegistrationRepository extends MongoRepository<RegistrationModel, String> {

}
