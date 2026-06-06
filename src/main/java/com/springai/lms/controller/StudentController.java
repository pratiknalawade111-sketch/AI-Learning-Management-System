package com.springai.lms.controller;

import com.springai.lms.entity.Student;
import com.springai.lms.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService service;

    // Save Student
    @PostMapping("/save")
    public Student save(@RequestBody Student student) {
        return service.save(student);
    }

    // Get All Students
    @GetMapping
    public List<Student> getAll() {
        return service.getAll();
    }

    // Get Student By Id
    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // Update Student
    @PutMapping("/{id}")
    public Student update(@PathVariable Long id,
                          @RequestBody Student student) {
        return service.update(id, student);
    }

    // Delete Student
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Student deleted successfully";
    }
}
