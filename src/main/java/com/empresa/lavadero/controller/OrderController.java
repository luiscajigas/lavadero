package com.empresa.lavadero.controller;

import com.empresa.lavadero.model.OrderStatus;
import com.empresa.lavadero.model.ServiceOrder;
import com.empresa.lavadero.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping
    public List<ServiceOrder> getAll() {
        return orderService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceOrder> getById(@PathVariable Long id) {
        return orderService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ServiceOrder create(@RequestBody OrderRequest request) {
        return orderService.createOrder(request.getVehicleId(), request.getServiceTypeIds());
    }

    @PatchMapping("/{id}/status")
    public ServiceOrder updateStatus(@PathVariable Long id, @RequestParam OrderStatus status) {
        return orderService.updateStatus(id, status);
    }

    public static class OrderRequest {
        private Long vehicleId;
        private List<Long> serviceTypeIds;

        public Long getVehicleId() { return vehicleId; }
        public void setVehicleId(Long vehicleId) { this.vehicleId = vehicleId; }
        public List<Long> getServiceTypeIds() { return serviceTypeIds; }
        public void setServiceTypeIds(List<Long> serviceTypeIds) { this.serviceTypeIds = serviceTypeIds; }
    }
}
