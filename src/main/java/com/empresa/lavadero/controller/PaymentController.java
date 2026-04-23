package com.empresa.lavadero.controller;

import com.empresa.lavadero.model.Payment;
import com.empresa.lavadero.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    @Autowired
    private PaymentService paymentService;

    @GetMapping
    public List<Payment> getAll() {
        return paymentService.findAll();
    }

    @PostMapping
    public Payment register(@RequestBody PaymentRequest request) {
        return paymentService.registerPayment(request.getOrderId(), request.getPaymentMethod());
    }

    public static class PaymentRequest {
        private Long orderId;
        private String paymentMethod;

        public Long getOrderId() { return orderId; }
        public void setOrderId(Long orderId) { this.orderId = orderId; }
        public String getPaymentMethod() { return paymentMethod; }
        public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    }
}
