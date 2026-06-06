package com.springai.lms.entity;

import jakarta.persistence.*;
import jdk.jfr.StackTrace;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="course")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    private String courseName ;
    private String description ;



    public String setDescription(String description){
        return this.description=description ;
    }

    public String setCourseName(String courseName) {
        return this.courseName=courseName ;
    }
}
