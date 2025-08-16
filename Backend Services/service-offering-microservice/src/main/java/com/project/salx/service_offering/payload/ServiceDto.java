package com.project.salx.service_offering.payload;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Data;


@Data
public class ServiceDto {

    private Long id;

    private String name;

    private String description;

    private int price;

    private int duration;

    private String images;

    private Long salonId;

    private Long categoryId;
}
