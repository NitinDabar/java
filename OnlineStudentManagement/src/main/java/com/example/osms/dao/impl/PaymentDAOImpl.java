package com.example.osms.dao.impl;

import java.util.List;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import com.example.osms.dao.PaymentDAO;
import com.example.osms.model.Payment;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

@Repository
public class PaymentDAOImpl implements PaymentDAO {

    private final SessionFactory sessionFactory;

    public PaymentDAOImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Long save(Payment payment) {
        return (Long) currentSession().save(payment);
    }

    @Override
    public List<Payment> findByStudentId(Long studentId) {
        CriteriaBuilder cb = currentSession().getCriteriaBuilder();
        CriteriaQuery<Payment> cq = cb.createQuery(Payment.class);
        Root<Payment> root = cq.from(Payment.class);
        cq.select(root).where(cb.equal(root.get("student").get("id"), studentId));
        return currentSession().createQuery(cq).getResultList();
    }

    private Session currentSession() {
        return sessionFactory.getCurrentSession();
    }
}


