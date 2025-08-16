package com.project.salx.booking.mapper;

import com.project.salx.booking.modal.Booking;
import com.project.salx.booking.payload.BookingDTO;

public class BookingMapper {

    public static BookingDTO mapToDto(Booking booking){
        BookingDTO bookingDTO = new BookingDTO();
        bookingDTO.setId(booking.getId());
        bookingDTO.setBookingStartTime(booking.getBookingStartTime());
        bookingDTO.setBookingEndTime(booking.getBookingEndTime());
        bookingDTO.setStatus(booking.getStatus());
        bookingDTO.setSalonId(booking.getSalonId());
        bookingDTO.setCustomerId(booking.getCustomerId());
        bookingDTO.setTotalPrice(booking.getTotalPrice());
        bookingDTO.setServiceIds(booking.getServiceIds());
        return bookingDTO;
    }
}
