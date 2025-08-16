package com.project.salx.service_offering.controller;


import com.project.salx.service_offering.modal.ServiceOffering;
import com.project.salx.service_offering.payload.CategoryDto;
import com.project.salx.service_offering.payload.SalonDTO;
import com.project.salx.service_offering.payload.ServiceDto;
import com.project.salx.service_offering.service.ServiceOfferingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("api/service-offering/salon-owner")
public class SalonOwnerServiceController {

    @Autowired
    public ServiceOfferingService serviceOfferingService;

    @PostMapping()
    public ResponseEntity<ServiceOffering> saveService(
            @RequestBody ServiceDto serviceDto
            ){

        SalonDTO salonDTO = new SalonDTO();
        salonDTO.setId(1L);

        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setId(1L);

        ServiceOffering serviceOfferings =
                serviceOfferingService.createService(serviceDto,categoryDto,salonDTO);

        return ResponseEntity.ok(serviceOfferings);
    }


    @PatchMapping("{serviceId}")
    public ResponseEntity<ServiceOffering> updateService(
            @PathVariable Long serviceId,
            @RequestBody ServiceOffering serviceOffering
    ) throws Exception {
        ServiceOffering serviceOfferings =
                serviceOfferingService.updateService(serviceId,serviceOffering);

        return ResponseEntity.ok(serviceOfferings);
    }
}
