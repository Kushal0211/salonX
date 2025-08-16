package com.project.salx.service_offering.controller;


import com.project.salx.service_offering.modal.ServiceOffering;
import com.project.salx.service_offering.service.ServiceOfferingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/service-offering")

public class ServiceOfferingController {


    @Autowired
    public ServiceOfferingService serviceOfferingService;


    @GetMapping("salon/{salonId}")
    public ResponseEntity<Set<ServiceOffering>> getAllServiceBySalonId(
            @PathVariable Long salonId,
            @RequestParam(required = false) Long categoryId
    ){
        Set<ServiceOffering> serviceOfferings =
                serviceOfferingService.getAllServiceBySalonId(salonId,categoryId);

        return ResponseEntity.ok(serviceOfferings);
    }


    @GetMapping("{serviceId}")
    public ResponseEntity<ServiceOffering> getServiceById(@PathVariable Long serviceId) throws Exception {
        ServiceOffering serviceOffering = serviceOfferingService.getServiceById(serviceId);
        return ResponseEntity.ok(serviceOffering);
    }


    @GetMapping("list/{ids}")
    public ResponseEntity<Set<ServiceOffering>> getServicesByIds(
            @PathVariable Set<Long> ids
    ){
        Set<ServiceOffering> serviceOfferings = serviceOfferingService.getServicesByIds(ids);
        return ResponseEntity.ok(serviceOfferings);
    }
}
