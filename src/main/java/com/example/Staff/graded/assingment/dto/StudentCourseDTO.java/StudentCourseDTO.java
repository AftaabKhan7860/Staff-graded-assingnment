package com.example.Staff.graded.assingment.dto;

// This is a DTO (Data Transfer Object)
// Its only job is to hold the results of our custom join query.
public class StudentCourseDTO {
    private String studentName;
    private String studentEmail;
    private String courseName;

    // The constructor MUST match the fields in the repository query
    public StudentCourseDTO(String studentName, String studentEmail, String courseName) {
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.courseName = courseName;
    }

    // --- Getters ---
    
    public String getStudentName() {
        return studentName;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public String getCourseName() {
        return courseName;
    }
}