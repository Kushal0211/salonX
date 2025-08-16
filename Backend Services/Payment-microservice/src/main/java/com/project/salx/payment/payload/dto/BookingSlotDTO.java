package com.project.salx.payment.payload.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BookingSlotDTO {
    private LocalDateTime bookingStartTime;

    private LocalDateTime bookingEndTime;
}
