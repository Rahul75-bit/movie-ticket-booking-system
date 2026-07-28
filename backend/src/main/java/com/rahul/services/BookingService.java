package com.rahul.services;

import com.rahul.dto.BookingDTO;
import org.springframework.web.bind.annotation.RequestParam;


import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Map;

public interface BookingService {

   BookingDTO createBooking(Long userId, Long showId, List<Long> seatIds);

    Map<String, Object> getAllBookingsByFilter(Map<String, Object> filter, Pageable pageable , boolean paginate);

    BookingDTO getBookingById(Long bookingId);

    List<BookingDTO> getBookingsByUserId(Long userId);

    BookingDTO cancelBooking(Long bookingId);

    BookingDTO hideBooking(Long bookingId);

}
