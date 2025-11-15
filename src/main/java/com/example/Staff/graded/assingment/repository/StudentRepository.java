package com.example.Staff.graded.assingment.repository; 

import com.example.Staff.graded.assingment.dto.StudentCourseDTO;
import java.util.List;

import com.example.Staff.graded.assingment.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
     @Query("SELECT new com.example.Staff.graded.assingment.dto.StudentCourseDTO(CONCAT(s.firstName, ' ', s.lastName), s.email, c.name) " +
           "FROM Student s JOIN s.course c")
    List<StudentCourseDTO> findStudentsWithCourse();
}