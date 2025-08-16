package com.salx.salon_service.controller;


import com.salx.salon_service.mapper.SalonMapper;
import com.salx.salon_service.modal.Salon;
import com.salx.salon_service.payload.SalonDTO;
import com.salx.salon_service.payload.UserDTO;
import com.salx.salon_service.service.SalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/salon")
@RequiredArgsConstructor
public class SalonController {

    private final SalonService salonService;

    @PostMapping()
    public ResponseEntity<SalonDTO> createSalon(@RequestBody SalonDTO salonDTO){
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);

        Salon salon = salonService.createSalon(salonDTO,userDTO);
        SalonDTO createdSalonDto = SalonMapper.mapToDto(salon);
        return new ResponseEntity<>(createdSalonDto, HttpStatus.CREATED);
    }

    @PatchMapping("{salonId}")
    public ResponseEntity<SalonDTO> updateSalon(
            @RequestBody SalonDTO salonDTO,
            @PathVariable Long salonId) throws Exception {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);

        Salon salon = salonService.updateSalon(salonDTO,userDTO,salonId);
        SalonDTO updatedSalonDto = SalonMapper.mapToDto(salon);
        return new ResponseEntity<>(updatedSalonDto, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<SalonDTO> getSalonById(@PathVariable Long id) throws Exception {
        Salon salon = salonService.getSalonById(id);
        SalonDTO salonDTO = SalonMapper.mapToDto(salon);
        return new ResponseEntity<>(salonDTO,HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<List<SalonDTO>> getAllSalons(){
        List<Salon> allSalons = salonService.getAllSalons();
        List<SalonDTO> allSalonsDto =
                allSalons.stream().map(SalonMapper::mapToDto).toList();

        return new ResponseEntity<>(allSalonsDto,HttpStatus.OK);
    }


    @GetMapping("/owner")
    public ResponseEntity<SalonDTO> getSalonByOwnerId(){
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);

        Salon salon = salonService.getSalonByOwnerId(userDTO.getId());
        SalonDTO salonDTO = SalonMapper.mapToDto(salon);
        return new ResponseEntity<>(salonDTO,HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<List<SalonDTO>> searchSalonByCity(
            @RequestParam String city
    ){
        List<Salon> salon = salonService.searchSalonByCity(city);
        List<SalonDTO> salonDTOS = salon.stream().map(SalonMapper::mapToDto).toList();
        return new ResponseEntity<>(salonDTOS,HttpStatus.OK);
    }
}
