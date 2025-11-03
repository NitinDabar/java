package com.example.osms.service;

import java.util.List;
import com.example.osms.model.Payment;

public interface FeeService {
    Long payFees(Long studentId, double amount);
    Long refundFees(Long studentId, double amount);
    List<Payment> getPayments(Long studentId);
}


