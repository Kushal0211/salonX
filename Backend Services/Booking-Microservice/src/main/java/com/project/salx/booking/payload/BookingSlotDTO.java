package com.project.salx.booking.payload;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BookingSlotDTO {
    private LocalDateTime bookingStartTime;

    private LocalDateTime bookingEndTime;
}
