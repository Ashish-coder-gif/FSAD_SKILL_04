package com.kluniversity;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("studentAnnotation")
public class StudentAnnotation {

    @Value("2400032517")
    private String studentId;

    @Value("Ashish Dohare")
    private String name;

    @Value("Full Stack Application Development")
    private String course;

    @Value("2026")
    private String year;

    @Override
    public String toString() {
        return "\n===========================" +
               "\nStudent ID : " + studentId +
               "\nName       : " + name +
               "\nCourse     : " + course +
               "\nYear       : " + year +
               "\n===========================";
    }
}