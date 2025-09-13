// Author: Rituraj Pal

package com.example.Student.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Student.Entity.RegistrationEntity;
import com.example.Student.Service.RegistrationService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/rp/students")
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    // Create a new student
    @PostMapping("/save")
    public String saveStudent(@RequestBody RegistrationEntity student) {
        registrationService.saveOrUpdate(student);
        return student.get_id();
    }

    // Get all students
    @GetMapping("/getAll")
    public Iterable<RegistrationEntity> getStudents() {
        return registrationService.listAll();
    }

    // Update a student by ID
    @PutMapping("/edit/{id}")
    public RegistrationEntity update(@RequestBody RegistrationEntity student, @PathVariable("id") String _id) {
        student.set_id(_id);
        registrationService.saveOrUpdate(student);
        return student;
    }

    // Delete a student by ID
    @DeleteMapping("/delete/{id}")
    public void deleteStudent(@PathVariable("id") String _id) {
        registrationService.deleteStudent(_id);
    }

    // Get a single student by ID
    @GetMapping("/student/{id}")
    public RegistrationEntity getStudent(@PathVariable("id") String studentId) {
        return registrationService.getStudentById(studentId);
    }
}
