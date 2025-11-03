package com.example.osms.service;

import java.util.List;
import com.example.osms.model.Course;
import com.example.osms.model.Student;

public interface StudentService {
    Long addStudent(String name, Long courseId);
    void updateStudent(Long id, String newName, Long newCourseId);
    void deleteStudent(Long id);
    Student getStudent(Long id);
    List<Student> getAllStudents();
    Course addCourse(String name, String duration);
    List<Course> getAllCourses();
}


