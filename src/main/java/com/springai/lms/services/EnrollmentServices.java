package com.springai.lms.services;

import com.springai.lms.entity.Enrollment;
import com.springai.lms.entity.Student;
import com.springai.lms.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentServices {

    @Autowired
    private EnrollmentRepository repository ;

    public Enrollment save(Enrollment enrollment){
        return repository.save(enrollment);
    }

    public List<Enrollment> getall(){
        return  repository.findAll() ;
    }

    public Enrollment getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
