package com.example.osms.dao.impl;

import java.util.List;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import com.example.osms.dao.CourseDAO;
import com.example.osms.model.Course;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

@Repository
public class CourseDAOImpl implements CourseDAO {

    private final SessionFactory sessionFactory;

    public CourseDAOImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Long save(Course course) {
        return (Long) currentSession().save(course);
    }

    @Override
    public Course findById(Long id) {
        return currentSession().get(Course.class, id);
    }

    @Override
    public Course findByName(String name) {
        CriteriaBuilder cb = currentSession().getCriteriaBuilder();
        CriteriaQuery<Course> cq = cb.createQuery(Course.class);
        Root<Course> root = cq.from(Course.class);
        cq.select(root).where(cb.equal(root.get("courseName"), name));
        List<Course> result = currentSession().createQuery(cq).getResultList();
        return result.isEmpty() ? null : result.get(0);
    }

    @Override
    public List<Course> findAll() {
        CriteriaBuilder cb = currentSession().getCriteriaBuilder();
        CriteriaQuery<Course> cq = cb.createQuery(Course.class);
        Root<Course> root = cq.from(Course.class);
        cq.select(root);
        return currentSession().createQuery(cq).getResultList();
    }

    private Session currentSession() {
        return sessionFactory.getCurrentSession();
    }
}


