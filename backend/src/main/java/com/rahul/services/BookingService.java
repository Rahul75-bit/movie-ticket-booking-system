package com.rahul.services;

import com.rahul.dto.BookingDTO;
import com.rahul.response_wrapper.ResponseWrapper;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface BookingService {

   BookingDTO createBooking(Long userId, Long showId, List<Long> seatIds);

    List<BookingDTO> getAllBookings();

    BookingDTO getBookingById(Long bookingId);

    List<BookingDTO> getBookingsByUserId(Long userId);

    BookingDTO cancelBooking(Long bookingId);

    BookingDTO hideBooking(Long bookingId);


}
