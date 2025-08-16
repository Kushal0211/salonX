package com.project.salx.booking.modal;


import lombok.Data;

@Data
public class SalonReport {
    private Long salonId;
    private String salonName;
    private Double totalEarnings;
    private Integer totalBookings;
    private int cancelBookings;
    private int totalRefund;
}
