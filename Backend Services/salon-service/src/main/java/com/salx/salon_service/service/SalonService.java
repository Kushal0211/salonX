package com.salx.salon_service.service;

import com.salx.salon_service.modal.Salon;
import com.salx.salon_service.payload.SalonDTO;
import com.salx.salon_service.payload.UserDTO;

import java.util.List;

public interface SalonService {

    Salon createSalon (SalonDTO salon, UserDTO user);

    Salon updateSalon (SalonDTO salon, UserDTO userDTO, Long id) throws Exception;

    Salon getSalonById (Long id) throws Exception;

    List<Salon> getAllSalons ();

    Salon getSalonByOwnerId(Long ownerId);

    List<Salon> searchSalonByCity (String city);

}
