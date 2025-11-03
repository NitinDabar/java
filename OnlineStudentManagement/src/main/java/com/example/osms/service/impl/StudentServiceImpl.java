package com.example.osms.service.impl;

import java.util.List;
import com.example.osms.dao.CourseDAO;
import com.example.osms.dao.StudentDAO;
import com.example.osms.model.Course;
import com.example.osms.model.Student;
import com.example.osms.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentDAO studentDAO;
    private final CourseDAO courseDAO;

    public StudentServiceImpl(StudentDAO studentDAO, CourseDAO courseDAO) {
        this.studentDAO = studentDAO;
        this.courseDAO = courseDAO;
    }

    @Override
    @Transactional
    public Long addStudent(String name, Long courseId) {
        Student s = new Student();
        s.setName(name);
        if (courseId != null) {
            Course c = courseDAO.findById(courseId);
            s.setCourse(c);
        }
        s.setBalance(0.0);
        return studentDAO.save(s);
    }

    @Override
    @Transactional
    public void updateStudent(Long id, String newName, Long newCourseId) {
        Student s = studentDAO.findById(id);
        if (s == null) {
            throw new IllegalArgumentException("Student not found: " + id);
        }
        if (newName != null && !newName.isBlank()) {
            s.setName(newName);
        }
        if (newCourseId != null) {
            Course c = courseDAO.findById(newCourseId);
            s.setCourse(c);
        }
        studentDAO.update(s);
    }

    @Override
    @Transactional
    public void deleteStudent(Long id) {
        studentDAO.delete(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Student getStudent(Long id) {
        return studentDAO.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentDAO.findAll();
    }

    @Override
    @Transactional
    public Course addCourse(String name, String duration) {
        Course c = new Course();
        c.setCourseName(name);
        c.setDuration(duration);
        Long id = courseDAO.save(c);
        c.setId(id);
        return c;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Course> getAllCourses() {
        return courseDAO.findAll();
    }
}


