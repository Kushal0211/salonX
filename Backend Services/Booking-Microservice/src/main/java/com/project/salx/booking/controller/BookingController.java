package com.project.salx.booking.controller;


import com.project.salx.booking.domain.BookingStatus;
import com.project.salx.booking.mapper.BookingMapper;
import com.project.salx.booking.modal.Booking;
import com.project.salx.booking.modal.SalonReport;
import com.project.salx.booking.payload.*;
import com.project.salx.booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/booking")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<Booking> createBooking (
            @RequestParam Long salonId,
            @RequestBody BookingRequest bookingRequest) throws Exception {

        UserDTO user = new UserDTO();
        user.setId(1L);

        SalonDTO salonDTO = new SalonDTO();
        salonDTO.setId(salonId);
        salonDTO.setSalonOpenTime(LocalTime.of(8,0));
        salonDTO.setSalonCloseTime(LocalTime.of(20,0));

        Set<ServiceDto> serviceDtoSet = new HashSet<>();
        ServiceDto serviceDto = new ServiceDto();
        serviceDto.setId(1L);
        serviceDto.setName("Hair cutting for Men");
        serviceDto.setDuration(45);
        serviceDto.setPrice(2300);

        serviceDtoSet.add(serviceDto);

        Booking booking = bookingService.createBooking(bookingRequest,user,salonDTO,serviceDtoSet);
        return ResponseEntity.ok(booking);
    }

    @GetMapping("/customer")
    private ResponseEntity<Set<BookingDTO>> getBookingsByCustomerId
            (@RequestParam Long customerId){

        List<Booking> bookings = bookingService.getBookingsByCustomerId(customerId);
        return ResponseEntity.ok(getBookings(bookings));
    }

    @GetMapping("/salon")
    private ResponseEntity<Set<BookingDTO>> getBookingsBySalonId
            (@RequestParam Long salonId){

        List<Booking> bookings = bookingService.getBookingsBySalonId(salonId);
        return ResponseEntity.ok(getBookings(bookings));
    }

    @GetMapping("/bookings/{id}")
    private ResponseEntity<BookingDTO> getBookingsById(
            @PathVariable Long id
    ) throws Exception {
        Booking booking = bookingService.getBookingById(id);
        return ResponseEntity.ok(BookingMapper.mapToDto(booking));
    }

    @PutMapping("/bookings/{bookingId}/status")
    private ResponseEntity<BookingDTO> updateStatus(
            @PathVariable Long bookingId,
            @RequestParam BookingStatus status
            ) throws Exception {
        Booking booking = bookingService.updateBooking(bookingId,status);
        return ResponseEntity.ok(BookingMapper.mapToDto(booking));
    }

    @GetMapping("/slots/salon/{salonId}/date/{date}")
    private ResponseEntity<List<BookingSlotDTO>> getBookedSlot(
            @PathVariable LocalDate date,
            @PathVariable Long id
            ){
        List<Booking> bookings = bookingService.getBookingsByDate(date,id);
        List<BookingSlotDTO> bookingSlotDTOS =
                bookings.stream()
                        .map(
                                booking -> {
                                    BookingSlotDTO slot = new BookingSlotDTO();
                                    slot.setBookingEndTime(booking.getBookingEndTime());
                                    slot.setBookingStartTime(booking.getBookingStartTime());
                                    return slot;
                                }
                        ).collect(Collectors.toList());

        return ResponseEntity.ok(bookingSlotDTOS);
    }

    @GetMapping({"/report"})
    private ResponseEntity<SalonReport> getSalonReport(
    ){
        SalonReport salonReport = bookingService.getSalonReport(1L);
        return ResponseEntity.ok(salonReport);
    }
    public Set<BookingDTO> getBookings(List<Booking> bookings){
        return bookings.stream().
                map(booking -> {
                    return BookingMapper.mapToDto(booking);
        }).collect(Collectors.toSet());
    }
}
