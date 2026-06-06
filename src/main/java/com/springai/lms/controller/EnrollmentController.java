package com.springai.lms.controller;

import com.springai.lms.entity.Enrollment;
import com.springai.lms.services.EnrollmentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentServices services ;

    @PostMapping
    public Enrollment save(@RequestBody Enrollment enrollment){
        return services.save(enrollment);
    }

    @GetMapping
    public List<Enrollment> getAll(){
        return services.getall() ;
    }

    @GetMapping("/{id}")
    public Enrollment getById(@PathVariable Long id){
        return services.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
         services.delete(id);
    }
}
