package com.project.salx.booking.service.impl;

import com.project.salx.booking.domain.BookingStatus;
import com.project.salx.booking.modal.Booking;
import com.project.salx.booking.modal.SalonReport;
import com.project.salx.booking.payload.BookingRequest;
import com.project.salx.booking.payload.SalonDTO;
import com.project.salx.booking.payload.ServiceDto;
import com.project.salx.booking.payload.UserDTO;
import com.project.salx.booking.repository.BookingRepository;
import com.project.salx.booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor

public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    @Override
    public Booking createBooking(BookingRequest booking, UserDTO user,
                                 SalonDTO salonDto, Set<ServiceDto> serviceDto) throws Exception {

        int totalDuration = serviceDto.stream().mapToInt(ServiceDto::getDuration).sum();

        LocalDateTime bookingStartTime = booking.getStartTime();
        LocalDateTime bookingEndTime = bookingStartTime.plusMinutes(totalDuration);

        Boolean isTimeSlotAvailiable = isSlotAvailiable(salonDto,bookingStartTime,bookingEndTime);

        if(!isTimeSlotAvailiable){
            throw new Exception("Slot is not availaible");
        }

        int totalPrice = serviceDto.stream().mapToInt(ServiceDto::getPrice).sum();

        Set<Long> ids = serviceDto.stream().map(ServiceDto::getId).collect(Collectors.toSet());

        Booking newBooking = new Booking();
        newBooking.setCustomerId(user.getId());
        newBooking.setSalonId(salonDto.getId());
        newBooking.setBookingStartTime(bookingStartTime);
        newBooking.setBookingEndTime(bookingEndTime);
        newBooking.setServiceIds(ids);
        newBooking.setTotalPrice(totalPrice);
        newBooking.setStatus(BookingStatus.PENDING);

        return bookingRepository.save(newBooking);
    }

    public Boolean isSlotAvailiable(SalonDTO salonDTO,
                                    LocalDateTime bookingStartTime,
                                    LocalDateTime bookingendTime) throws Exception {
        List<Booking> existingBookings = getBookingsBySalonId(salonDTO.getId());

        LocalDateTime salonOpenTime =
                salonDTO.getSalonOpenTime().atDate(bookingStartTime.toLocalDate());

        LocalDateTime salonCloseTime =
                salonDTO.getSalonCloseTime().atDate(bookingStartTime.toLocalDate());

        if(bookingStartTime.isBefore(salonOpenTime) || bookingendTime.isAfter(salonCloseTime)){
            throw new Exception("Booking start time and end time must be within Salons open hours");
        }

        for(Booking existingBooking : existingBookings){
            LocalDateTime existingStartTime = existingBooking.getBookingStartTime();
            LocalDateTime existingEndTime = existingBooking.getBookingEndTime();

            if(bookingStartTime.isBefore(existingEndTime)
            && bookingendTime.isAfter(existingStartTime)
                    || bookingStartTime.isEqual(existingStartTime)
                    || bookingendTime.isEqual(existingEndTime)
            ){
                throw new Exception("Slot not availiable");
            }
        }
        return true;
    }

    @Override
    public List<Booking> getBookingsByCustomerId(Long customerId) {
        return bookingRepository.findByCustomerId(customerId);
    }

    @Override
    public List<Booking> getBookingsBySalonId(Long salonId) {
        return bookingRepository.findBySalonId(salonId);
    }

    @Override
    public Booking getBookingById(Long id) throws Exception {
        Booking booking = bookingRepository.findById(id).orElse(null);

        if(booking == null){
            throw new Exception("Booking id not availiable");
        }

        return booking;
    }

    @Override
    public Booking updateBooking(Long bookingId, BookingStatus bookingStatus) throws Exception {
        Booking booking = getBookingById(bookingId);
        booking.setStatus(bookingStatus);
        return bookingRepository.save(booking);
    }

    @Override
    public List<Booking> getBookingsByDate(LocalDate date, Long salonId) {
        List<Booking> bookings = getBookingsBySalonId(salonId);
        if(date == null){
            return bookings;
        }
        return bookings.stream().filter(booking -> isSameDate(booking.getBookingStartTime(),date)
        || isSameDate(booking.getBookingEndTime(),date)).collect(Collectors.toList());
    }

    public boolean isSameDate(LocalDateTime bookingDate, LocalDate date){
            return bookingDate.toLocalDate().isEqual(date);
    }

    @Override
    public SalonReport getSalonReport(Long salonId) {
        List<Booking> allBookings = getBookingsBySalonId(salonId);

        int totalEarnings = allBookings.stream().
                mapToInt(Booking::getTotalPrice).sum();

        List<Booking> cancelBookings = allBookings.stream().
                filter(booking -> booking.getStatus().
                        equals(BookingStatus.CANCELLED)).
                collect(Collectors.toList());

        int totalRefund = cancelBookings.stream().mapToInt(Booking::getTotalPrice).sum();
        int totalBookings = allBookings.size();

        SalonReport salon = new SalonReport();
        salon.setSalonId(salonId);
        salon.setCancelBookings(cancelBookings.size());
        salon.setTotalRefund(totalRefund);
        salon.setTotalBookings(totalBookings);
        return salon;

    }
}
