package com.example.Staff.graded.assingment.service;

import com.example.Staff.graded.assingment.dto.StudentCourseDTO;
import com.example.Staff.graded.assingment.model.Student;
import com.example.Staff.graded.assingment.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    /**
     * CREATE operation
     * Saves a new student. The project requires us to handle exceptions,
     * which we will do in the Controller layer that calls this method.
     */
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    /**
     * READ operation
     * Retrieves all students.
     */
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /**
     * READ operation
     * Retrieves a single student by their ID.
     * Used for the update form.
     */
    public Student getStudentById(Long id) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        return optionalStudent.orElse(null); // Returns student or null if not found
    }

    /**
     * UPDATE operation
     * Updates an existing student's details.
     */
    public Student updateStudent(Long id, Student studentDetails) {
        // First, find the existing student
        Student existingStudent = getStudentById(id);
        
        if (existingStudent != null) {
            // Update the fields
            existingStudent.setFirstName(studentDetails.getFirstName());
            existingStudent.setLastName(studentDetails.getLastName());
            existingStudent.setEmail(studentDetails.getEmail());
            existingStudent.setCourse(studentDetails.getCourse());
            
            // Save the updated student back to the database
            return studentRepository.save(existingStudent);
        }
        
        return null; // Or throw an exception
    }
    
     public List<StudentCourseDTO> getStudentsWithCourse() {
        return studentRepository.findStudentsWithCourse();
    }
}
