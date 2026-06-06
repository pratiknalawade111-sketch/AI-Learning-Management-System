package com.springai.lms.services;

import com.springai.lms.entity.Student;
import com.springai.lms.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository repository;

    public Student save(Student student){
        return repository.save(student);
    }

    public List<Student> getAll(){
        return repository.findAll() ;
    }

    public Student getById(Long id){
        return repository.findById(id).orElse(null);
    }


    public Student update(Long id, Student student) {

        Student s = repository.findById(id).orElse(null);

        if (s != null) {
            s.setFirstName(student.getFirstName());
            s.setEmail(student.getEmail());
            s.setCourse(student.getCourse());
            s.setCollegeName(student.getCollegeName());
            s.setMobileNumber(student.getMobileNumber());
            s.setGender(student.getGender());
            s.setDateOfBirth(student.getDateOfBirth());
            s.setStatus(student.getStatus());

            return repository.save(s
            );
        }

        return null;
    }


    public String delete(Long id){
        repository.deleteById(id);
        return "Student deleted successfully";
    }
}
