package com.empresa.lavadero.service;

import com.empresa.lavadero.model.Payment;
import com.empresa.lavadero.model.ServiceOrder;
import com.empresa.lavadero.repository.PaymentRepository;
import com.empresa.lavadero.repository.ServiceOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {
    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private ServiceOrderRepository orderRepository;

    public List<Payment> findAll() {
        return paymentRepository.findAll();
    }

    public Optional<Payment> findById(Long id) {
        return paymentRepository.findById(id);
    }

    @Transactional
    public Payment registerPayment(Long orderId, String paymentMethod) {
        ServiceOrder order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        Payment payment = new Payment();
        payment.setServiceOrder(order);
        payment.setAmount(order.getTotalAmount());
        payment.setPaymentMethod(paymentMethod);

        return paymentRepository.save(payment);
    }
}
