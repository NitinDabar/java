package com.example.osms.dao;

import java.util.List;
import com.example.osms.model.Student;

public interface StudentDAO {
    Long save(Student student);
    void update(Student student);
    void delete(Long id);
    Student findById(Long id);
    List<Student> findAll();
}


