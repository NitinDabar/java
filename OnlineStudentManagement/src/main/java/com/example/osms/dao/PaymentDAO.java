package com.example.osms.dao;

import java.util.List;
import com.example.osms.model.Payment;

public interface PaymentDAO {
    Long save(Payment payment);
    List<Payment> findByStudentId(Long studentId);
}


