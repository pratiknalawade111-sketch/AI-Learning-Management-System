package com.springai.lms.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import javax.naming.Name;

@Entity
@Getter
@Setter
@Table(name = "enrollment")
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    private Long studentId ;
    private  Long couresId ;

    public void setStudentId(){
        this.studentId=studentId ;
    }

    public void setCourseId(){
        this.couresId=couresId ;
    }
}
