package com.example.osms.service.impl;

import java.util.List;
import com.example.osms.dao.PaymentDAO;
import com.example.osms.dao.StudentDAO;
import com.example.osms.model.Payment;
import com.example.osms.model.Student;
import com.example.osms.service.FeeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FeeServiceImpl implements FeeService {

    private final PaymentDAO paymentDAO;
    private final StudentDAO studentDAO;

    public FeeServiceImpl(PaymentDAO paymentDAO, StudentDAO studentDAO) {
        this.paymentDAO = paymentDAO;
        this.studentDAO = studentDAO;
    }

    @Override
    @Transactional
    public Long payFees(Long studentId, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        Student s = studentDAO.findById(studentId);
        if (s == null) {
            throw new IllegalArgumentException("Student not found: " + studentId);
        }
        s.setBalance(s.getBalance() - amount);
        studentDAO.update(s);

        Payment p = new Payment();
        p.setStudent(s);
        p.setAmount(amount);
        return paymentDAO.save(p);
    }

    @Override
    @Transactional
    public Long refundFees(Long studentId, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        Student s = studentDAO.findById(studentId);
        if (s == null) {
            throw new IllegalArgumentException("Student not found: " + studentId);
        }
        s.setBalance(s.getBalance() + amount);
        studentDAO.update(s);

        Payment p = new Payment();
        p.setStudent(s);
        p.setAmount(-amount);
        return paymentDAO.save(p);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Payment> getPayments(Long studentId) {
        return paymentDAO.findByStudentId(studentId);
    }
}


