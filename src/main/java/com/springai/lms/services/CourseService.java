package com.springai.lms.services;

import com.springai.lms.entity.Course;
import com.springai.lms.entity.Student;
import com.springai.lms.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    private CourseRepository repository ;

    public Course save(Course course){
        return repository.save(course);
    }

    public List<Course> getAll(){
        return repository.findAll();
    }

    public Course getById(Long id){
        return  repository.findById(id).orElse(null);
    }

    public Course update(Long id, Course course) {

        Course course1 = repository.findById(id).orElse(null);

        if (course1 != null) {
            course1.setCourseName(course.getCourseName());;
            course1.setDescription(course.getDescription());

            return  repository.save(course1);
        }
        return null;
    }

    public String delete(Long id){
         repository.deleteById(id);
        return  "Course deleted successfully";
    }

}
