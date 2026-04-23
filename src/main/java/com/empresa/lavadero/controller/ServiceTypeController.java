package com.empresa.lavadero.controller;

import com.empresa.lavadero.model.ServiceType;
import com.empresa.lavadero.service.ServiceTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/service-types")
public class ServiceTypeController {
    @Autowired
    private ServiceTypeService serviceTypeService;

    @GetMapping
    public List<ServiceType> getAll() {
        return serviceTypeService.findAll();
    }

    @PostMapping
    public ServiceType create(@RequestBody ServiceType serviceType) {
        return serviceTypeService.save(serviceType);
    }
}
