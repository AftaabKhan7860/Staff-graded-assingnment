package com.example.Staff.graded.assingment.controller;

import com.example.Staff.graded.assingment.model.Student;
import com.example.Staff.graded.assingment.service.CourseService;
import com.example.Staff.graded.assingment.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller // This tells Spring this class handles web requests
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private CourseService courseService;

    /**
     * READ Operation (Custom Join Query - Requirement A3)
     * Handles requests to /students and displays the list page.
     */
    @GetMapping("/students")
    public String listStudents(Model model) {
        // Use the custom join query service method
        model.addAttribute("studentCourses", studentService.getStudentsWithCourse());
        return "list-students"; // This tells Spring to show "list-students.jsp"
    }

    /**
     * CREATE Operation (Part 1 - Show Form - Requirement A2)
     * Handles requests to /students/new and shows the "add student" form.
     */
    @GetMapping("/students/new")
    public String showCreateForm(Model model) {
        // Create a new empty student object to bind to the form
        model.addAttribute("student", new Student());
        // Add all courses to the model to populate the <select> dropdown
        model.addAttribute("allCourses", courseService.getAllCourses());
        return "create-student"; // This tells Spring to show "create-student.jsp"
    }

    /**
     * CREATE Operation (Part 2 - Handle Submission - Requirement A2)
     * Handles the form submission from the "add student" page.
     */
    @PostMapping("/students/save")
    public String saveStudent(@ModelAttribute("student") Student student, Model model) {
        try {
            studentService.saveStudent(student);
        } catch (DataIntegrityViolationException e) {
            // Requirement A2: Handle exceptions (e.g., duplicate email)
            model.addAttribute("errorMessage", "Error: Email already exists.");
            // We must also add the courses back, or the form will break
            model.addAttribute("allCourses", courseService.getAllCourses());
            return "create-student"; // Stay on the create page to show the error
        }
        return "redirect:/students"; // Go back to the main student list page
    }

    /**
     * UPDATE Operation (Part 1 - Show Form - Requirement A4)
     * Handles requests like /students/edit/1 and shows the "update" form.
     */
    @GetMapping("/students/edit/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model) {
        // Get the student from the database
        model.addAttribute("student", studentService.getStudentById(id));
        // Add all courses for the dropdown
        model.addAttribute("allCourses", courseService.getAllCourses());
        return "update-student"; // This tells Spring to show "update-student.jsp"
    }

    /**
     * UPDATE Operation (Part 2 - Handle Submission - Requirement A4)
     * Handles the form submission from the "update student" page.
     */
    @PostMapping("/students/update/{id}")
    public String updateStudent(@PathVariable Long id, 
                                @ModelAttribute("student") Student student) {
        studentService.updateStudent(id, student);
        return "redirect:/students"; // Go back to the main student list page
    }
}