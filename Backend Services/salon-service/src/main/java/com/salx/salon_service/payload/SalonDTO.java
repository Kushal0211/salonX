package com.salx.salon_service.payload;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;
import java.util.List;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SalonDTO {
    private Long id;
    private String SalonName;
    private List<String> images;
    private String address;
    private String mobileNumber;
    private String city;
    private String email;
    private LocalTime SalonOpenTime;
    private LocalTime SalonCloseTime;
    private Long ownerId;
}
