package com.salx.salon_service.service.impl;

import com.salx.salon_service.modal.Salon;
import com.salx.salon_service.payload.SalonDTO;
import com.salx.salon_service.payload.UserDTO;
import com.salx.salon_service.repository.SalonRepository;
import com.salx.salon_service.service.SalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class SalonServiceImpl implements SalonService {

    private final SalonRepository salonRepository;

    @Override
    public Salon createSalon(SalonDTO data, UserDTO user) {
        Salon salonStore = new Salon();
        salonStore.setSalonName(data.getSalonName());
        salonStore.setCity(data.getCity());
        salonStore.setSalonOpenTime(data.getSalonOpenTime());
        salonStore.setSalonCloseTime(data.getSalonCloseTime());
        salonStore.setEmail(data.getEmail());
        salonStore.setAddress(data.getAddress());
        salonStore.setImages(data.getImages());
        salonStore.setMobileNumber(data.getMobileNumber());
        salonStore.setOwnerId(data.getOwnerId());

        return salonRepository.save(salonStore);
    }

    @Override
    public Salon updateSalon(SalonDTO data, UserDTO userDTO, Long SalonId) throws Exception {
       Salon existingSalon = salonRepository.findById(SalonId).orElse(null);
       if(existingSalon!=null && existingSalon.getOwnerId().equals(userDTO.getId())){
           existingSalon.setSalonName(data.getSalonName());
           existingSalon.setCity(data.getCity());
           existingSalon.setSalonOpenTime(data.getSalonOpenTime());
           existingSalon.setSalonCloseTime(data.getSalonCloseTime());
           existingSalon.setEmail(data.getEmail());
           existingSalon.setAddress(data.getAddress());
           existingSalon.setImages(data.getImages());
           existingSalon.setMobileNumber(data.getMobileNumber());
           return salonRepository.save(existingSalon);
       }
       throw new Exception("Salon does not exists");
    }

    @Override
    public Salon getSalonById(Long id) throws Exception {
        Salon salon = salonRepository.findById(id).orElse(null);
        if(salon!=null){
            return salon;
        }
        throw new Exception("Salon with this id does not exists");
    }

    @Override
    public List<Salon> getAllSalons() {
        return salonRepository.findAll();
    }

    @Override
    public Salon getSalonByOwnerId(Long ownerId) {
       return salonRepository.findByOwnerId(ownerId);
    }

    @Override
    public List<Salon> searchSalonByCity(String city) {
        return salonRepository.searchSalons(city);
    }
}
