package com.example.Staff.graded.assingment.model;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String instructor;

    // This maps the relationship: One course can have many students.
    // "mappedBy" tells JPA that the 'course' field in the Student class owns this relationship.
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private Set<Student> students;

    // --- Getters and Setters ---
    // (These are necessary for JPA and your JSP pages)

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public Set<Student> getStudents() {
        return students;
    }

    public void setStudents(Set<Student> students) {
        this.students = students;
    }
}