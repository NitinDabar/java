package com.example.osms.dao;

import java.util.List;
import com.example.osms.model.Course;

public interface CourseDAO {
    Long save(Course course);
    Course findById(Long id);
    Course findByName(String name);
    List<Course> findAll();
}


