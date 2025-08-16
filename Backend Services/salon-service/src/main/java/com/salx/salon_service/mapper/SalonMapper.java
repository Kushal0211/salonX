package com.salx.salon_service.mapper;

import com.salx.salon_service.modal.Salon;
import com.salx.salon_service.payload.SalonDTO;

public class SalonMapper {

    public static SalonDTO mapToDto(Salon salon){
        SalonDTO salonDTO = new SalonDTO();
        salonDTO.setSalonName(salon.getSalonName());
        salonDTO.setCity(salon.getCity());
        salonDTO.setSalonOpenTime(salon.getSalonOpenTime());
        salonDTO.setSalonCloseTime(salon.getSalonCloseTime());
        salonDTO.setEmail(salon.getEmail());
        salonDTO.setAddress(salon.getAddress());
        salonDTO.setImages(salon.getImages());
        salonDTO.setMobileNumber(salon.getMobileNumber());
        salonDTO.setOwnerId(salon.getOwnerId());

        return salonDTO;
    }
}
