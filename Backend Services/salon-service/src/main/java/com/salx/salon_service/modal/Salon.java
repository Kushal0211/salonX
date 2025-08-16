package com.salx.salon_service.modal;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Salon {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String SalonName;

    @ElementCollection
    private List<String> images;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String mobileNumber;

    @Column(nullable = false)
    private String city;


    @Column(nullable = false)
    private String email;


    @Column(nullable = false)
    private LocalTime SalonOpenTime;

    @Column(nullable = false)
    private LocalTime SalonCloseTime;


    @Column(nullable = false)
    private Long ownerId;

}
