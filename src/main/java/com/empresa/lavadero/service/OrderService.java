package com.empresa.lavadero.service;

import com.empresa.lavadero.model.*;
import com.empresa.lavadero.repository.ServiceOrderRepository;
import com.empresa.lavadero.repository.ServiceTypeRepository;
import com.empresa.lavadero.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    @Autowired
    private ServiceOrderRepository orderRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private ServiceTypeRepository serviceTypeRepository;

    public List<ServiceOrder> findAll() {
        return orderRepository.findAll();
    }

    public Optional<ServiceOrder> findById(Long id) {
        return orderRepository.findById(id);
    }

    @Transactional
    public ServiceOrder createOrder(Long vehicleId, List<Long> serviceTypeIds) {
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        if (serviceTypeIds == null || serviceTypeIds.isEmpty()) {
            throw new RuntimeException("Order must have at least one service");
        }

        ServiceOrder order = new ServiceOrder();
        order.setVehicle(vehicle);
        order.setStatus(OrderStatus.REGISTERED);
        
        List<OrderDetail> details = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (Long serviceId : serviceTypeIds) {
            ServiceType type = serviceTypeRepository.findById(serviceId)
                    .orElseThrow(() -> new RuntimeException("Service type not found: " + serviceId));
            
            OrderDetail detail = new OrderDetail();
            detail.setServiceOrder(order);
            detail.setServiceType(type);
            detail.setPrice(type.getBasePrice());
            details.add(detail);
            
            total = total.add(type.getBasePrice());
        }

        order.setDetails(details);
        order.setTotalAmount(total);

        return orderRepository.save(order);
    }

    public ServiceOrder updateStatus(Long orderId, OrderStatus status) {
        ServiceOrder order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return orderRepository.save(order);
    }
}
