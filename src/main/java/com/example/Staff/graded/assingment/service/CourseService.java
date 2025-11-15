package com.example.Staff.graded.assingment.service;

import com.example.Staff.graded.assingment.model.Course;
import com.example.Staff.graded.assingment.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    /**
     * Retrieves all courses from the database.
     * We need this to populate the dropdown list in our forms.
     */
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }
}