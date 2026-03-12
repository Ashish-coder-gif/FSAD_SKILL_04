package com.kluniversity;

public class Student {

    private String studentId;
    private String name;
    private String course;
    private String year;

    // Constructor Injection
    public Student(String studentId, String name, String course, String year) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.year = year;
    }

    // Default Constructor
    public Student() {}

    // Setter Injection
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }
    public void setYear(String year) { this.year = year; }

    // Getters
    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public String getYear() { return year; }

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