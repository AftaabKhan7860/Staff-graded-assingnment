package com.example.Staff.graded.assingment.repository; 

import com.example.Staff.graded.assingment.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    // Spring Data JPA automatically creates methods like findAll(), findById(), save()
}