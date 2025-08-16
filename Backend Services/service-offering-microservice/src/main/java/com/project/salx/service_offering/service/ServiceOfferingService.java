package com.project.salx.service_offering.service;

import com.project.salx.service_offering.modal.ServiceOffering;
import com.project.salx.service_offering.payload.CategoryDto;
import com.project.salx.service_offering.payload.SalonDTO;
import com.project.salx.service_offering.payload.ServiceDto;

import java.util.Set;

public interface ServiceOfferingService {

   ServiceOffering createService(ServiceDto serviceDto, CategoryDto categoryDto, SalonDTO salonDto);

   ServiceOffering updateService(Long serviceId, ServiceOffering serviceOffering) throws Exception;

   Set<ServiceOffering> getAllServiceBySalonId(Long salonId, Long categoryId);

   ServiceOffering getServiceById(Long serviceId) throws Exception;

   Set<ServiceOffering> getServicesByIds(Set<Long> ids);
}
