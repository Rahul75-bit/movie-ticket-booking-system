package com.rahul.services;

import com.rahul.response_wrapper.ResponseWrapper;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface BookingService {

    ResponseEntity<ResponseWrapper> createBooking(Long userId, Long showId, List<Long> seatIds);

    ResponseEntity<ResponseWrapper> getAllBookings();


    ResponseEntity<ResponseWrapper> getBookingById(Long bookingId);


    ResponseEntity<ResponseWrapper> getBookingsByUserId(Long userId);

    ResponseEntity<ResponseWrapper> cancelBooking(Long bookingId);

    ResponseEntity<ResponseWrapper> hideBooking(Long bookingId);
}
