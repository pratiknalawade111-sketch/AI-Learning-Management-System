package com.springai.lms.controller;

import com.springai.lms.entity.Course;
import com.springai.lms.entity.Student;
import com.springai.lms.services.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
public class CourseController {

    @Autowired
    private CourseService service ;

    // Save course
    @PostMapping("/save")
    public Course save(@RequestBody Course course) {
        return service.save(course);
    }

    // Get All Course
    @GetMapping
    public List<Course> getAll() {
        return service.getAll();
    }

    // Get Course By Id
    @GetMapping("/{id}")
    public Course getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // Update Course
    @PutMapping("/{id}")
    public Course update(@PathVariable Long id,
                          @RequestBody Course course) {
        return service.update(id, course);
    }

    // Delete Course
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Course deleted successfully";
    }
}
