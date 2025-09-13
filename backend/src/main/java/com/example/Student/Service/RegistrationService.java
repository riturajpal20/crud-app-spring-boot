// Author: Rituraj Pal

package com.example.Student.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Student.Entity.RegistrationEntity;
import com.example.Student.Repository.RegistrationRepo;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepo registrationRepo;

    // Save or update a student
    public void saveOrUpdate(RegistrationEntity student) {
        registrationRepo.save(student);
    }

    // Get all students
    public Iterable<RegistrationEntity> listAll() {
        return registrationRepo.findAll();
    }

    // Delete a student by ID
    public void deleteStudent(String id) {
        registrationRepo.deleteById(id);
    }

    // Get a single student by ID
    public RegistrationEntity getStudentById(String studentId) {
        return registrationRepo.findById(studentId).orElse(null);
    }
}
