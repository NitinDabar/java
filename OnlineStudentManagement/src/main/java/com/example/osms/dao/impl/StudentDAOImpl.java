package com.example.osms.dao.impl;

import java.util.List;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import com.example.osms.dao.StudentDAO;
import com.example.osms.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

@Repository
public class StudentDAOImpl implements StudentDAO {

    private final SessionFactory sessionFactory;

    public StudentDAOImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Long save(Student student) {
        return (Long) currentSession().save(student);
    }

    @Override
    public void update(Student student) {
        currentSession().update(student);
    }

    @Override
    public void delete(Long id) {
        Student s = findById(id);
        if (s != null) {
            currentSession().delete(s);
        }
    }

    @Override
    public Student findById(Long id) {
        return currentSession().get(Student.class, id);
    }

    @Override
    public List<Student> findAll() {
        CriteriaBuilder cb = currentSession().getCriteriaBuilder();
        CriteriaQuery<Student> cq = cb.createQuery(Student.class);
        Root<Student> root = cq.from(Student.class);
        cq.select(root);
        return currentSession().createQuery(cq).getResultList();
    }

    private Session currentSession() {
        return sessionFactory.getCurrentSession();
    }
}


