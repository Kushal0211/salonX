package com.project.salx.booking.service;

import com.project.salx.booking.domain.BookingStatus;
import com.project.salx.booking.modal.Booking;
import com.project.salx.booking.modal.SalonReport;
import com.project.salx.booking.payload.BookingRequest;
import com.project.salx.booking.payload.SalonDTO;
import com.project.salx.booking.payload.ServiceDto;
import com.project.salx.booking.payload.UserDTO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

public interface BookingService {

    Booking createBooking(BookingRequest booking,
                          UserDTO user,
                          SalonDTO salonDto,
                          Set<ServiceDto> serviceDto) throws Exception;

    List<Booking> getBookingsByCustomerId(Long customerId);
    List<Booking> getBookingsBySalonId(Long salonId);

    Booking getBookingById(Long id) throws Exception;
    Booking updateBooking(Long bookingId, BookingStatus bookingStatus) throws Exception;
    List<Booking> getBookingsByDate(LocalDate date, Long salonId);
    SalonReport getSalonReport(Long salonId);
}
