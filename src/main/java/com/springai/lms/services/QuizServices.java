package com.springai.lms.services;

import com.springai.lms.entity.Course;
import com.springai.lms.entity.Quiz;
import com.springai.lms.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizServices {

    @Autowired
    private QuizRepository repository ;

    public Quiz save(Quiz quiz){
        return repository.save(quiz);
    }

    public List<Quiz> getAll(){
        return repository.findAll();
    }

    public Quiz getById(Long id){
        return  repository.findById(id).orElse(null);
    }

    public Quiz update(Long id, Quiz quiz) {

        Quiz q = repository.findById(id).orElse(null);

        if (q != null) {
            q.setAnswer(quiz.getAnswer());;
            q.setQuestion(quiz.getQuestion());

            return  repository.save(q);
        }
        return null;
    }

    public String delete(Long id){
        repository.deleteById(id);
        return  "Quiz deleted successfully";
    }

}
