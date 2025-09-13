// Author: Rituraj Pal

package com.example.Student.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.Student.Entity.RegistrationEntity;

public interface RegistrationRepo extends MongoRepository<RegistrationEntity, String> {
}
