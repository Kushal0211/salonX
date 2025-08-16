package com.project.salx.service_offering.service.impl;

import com.project.salx.service_offering.modal.ServiceOffering;
import com.project.salx.service_offering.payload.CategoryDto;
import com.project.salx.service_offering.payload.SalonDTO;
import com.project.salx.service_offering.payload.ServiceDto;
import com.project.salx.service_offering.repository.ServiceRepository;
import com.project.salx.service_offering.service.ServiceOfferingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@Service
public class ServiceOfferingServiceImpl implements ServiceOfferingService {


    @Autowired
    public ServiceRepository serviceRepository;

    @Override
    public ServiceOffering createService(ServiceDto serviceDto, CategoryDto categoryDto, SalonDTO salonDto) {
       ServiceOffering serviceOffering = new ServiceOffering();
       serviceOffering.setName(serviceDto.getName());
       serviceOffering.setDescription(serviceDto.getDescription());
       serviceOffering.setPrice(serviceDto.getPrice());
       serviceOffering.setDuration(serviceDto.getDuration());
       serviceOffering.setSalonId(salonDto.getId());
       serviceOffering.setCategoryId(categoryDto.getId());
       serviceOffering.setImages(serviceDto.getImages());

       return serviceRepository.save(serviceOffering);
    }

    @Override
    public ServiceOffering updateService(Long serviceId, ServiceOffering serviceOffering) throws Exception {
        ServiceOffering serviceOffering1 = serviceRepository.findById(serviceId).orElse(null);

        if(serviceOffering1==null){
            throw new Exception("service with this " + serviceId + " doesnt exists");
        }

        serviceOffering1.setName(serviceOffering.getName());
        serviceOffering1.setDescription(serviceOffering.getDescription());
        serviceOffering1.setPrice(serviceOffering.getPrice());
        serviceOffering1.setDuration(serviceOffering.getDuration());
        serviceOffering.setImages(serviceOffering.getImages());
        return serviceRepository.save(serviceOffering);
    }

    @Override
    public Set<ServiceOffering> getAllServiceBySalonId(Long salonId, Long categoryId) {

        Set<ServiceOffering> services = serviceRepository.findBySalonId(salonId);

        if(categoryId != null){
            services = services.stream().filter((ser) -> ser.getCategoryId()!=null &&
                    ser.getCategoryId().equals(categoryId)
                    ).collect(Collectors.toSet());
        }

        return services;
    }

    @Override
    public ServiceOffering getServiceById(Long serviceId) throws Exception {
        ServiceOffering serviceOffering = serviceRepository.findById(serviceId).orElse(null);

        if(serviceOffering!=null){
            return serviceOffering;
        }

        throw new Exception("Service with this id doesnt exist");
    }

    @Override
    public Set<ServiceOffering> getServicesByIds(Set<Long> ids) {
        List<ServiceOffering> services = serviceRepository.findAllById(ids);
        return new HashSet<>(services);
    }
}
