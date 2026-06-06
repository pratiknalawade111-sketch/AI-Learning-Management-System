package com.springai.lms.controller;


import com.springai.lms.entity.Course;
import com.springai.lms.entity.Quiz;
import com.springai.lms.services.QuizServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    private QuizServices service ;

    // Save Quiz
    @PostMapping("/save")
    public Quiz save(@RequestBody Quiz quiz) {
        return service.save(quiz);
    }

    // Get All quiz
    @GetMapping
    public List<Quiz> getAll() {

        return service.getAll();
    }

    // Get quiz By Id
    @GetMapping("/{id}")
    public Quiz getById(@PathVariable Long id) {

        return service.getById(id);
    }

    // Update quiz
    @PutMapping("/{id}")
    public Quiz update(@PathVariable Long id,
                         @RequestBody Quiz quiz) {
        return service.update(id, quiz);
    }

    // Delete Quiz
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Course deleted successfully";
    }

}
