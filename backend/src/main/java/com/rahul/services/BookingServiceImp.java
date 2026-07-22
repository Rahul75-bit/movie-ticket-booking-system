package com.rahul.services;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.rahul.dto.BookingDTO;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.rahul.entities.Booking;
import com.rahul.entities.BookingSeat;
import com.rahul.entities.MovieShow;
import com.rahul.entities.Seat;
import com.rahul.entities.User;
import com.rahul.repositories.BookingRepository;
import com.rahul.repositories.BookingSeatRepository;
import com.rahul.repositories.MoviesShowRepository;
import com.rahul.repositories.SeatRepository;
import com.rahul.repositories.UserRepository;
import com.rahul.response_wrapper.ResponseWrapper;
import com.rahul.response_wrapper.UniversalResponse;


@Service
public class BookingServiceImp implements BookingService {


    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private BookingSeatRepository bookingSeatRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MoviesShowRepository movieShowRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private UniversalResponse response;

    ModelMapper modelMapper = new ModelMapper();


    @Override
    public BookingDTO createBooking(Long userId, Long showId, List<Long> seatIds) {

        if (seatIds == null || seatIds.isEmpty()) {
            throw new RuntimeException("Please select at least one seat");
        }

        Optional<User> userOptional = userRepository.findById(userId);

        if (userOptional.isEmpty()) {
            throw new RuntimeException("User not found ");
        }

        Optional<MovieShow> showOptional = movieShowRepository.findById(showId);

        if (showOptional.isEmpty()) {
            throw new RuntimeException("Show not found ");
        }

        User user = userOptional.get();
        MovieShow movieShow = showOptional.get();

        for (Long seatId : seatIds) {
            Optional<Seat> seatOptional = seatRepository.findById(seatId);

            if (seatOptional.isEmpty()) {
                throw new RuntimeException("Seat not found ");
            }

            boolean alreadyBooked = bookingSeatRepository
                    .existsBySeatSeatIdAndBookingMovieShowShowIdAndBookingBookingStatus(
                            seatId,
                            showId,
                            "CONFIRMED"
                    );

            if (alreadyBooked) {
                throw new RuntimeException("Seat already booked for this show");
            }
        }

        double totalAmount = movieShow.getTicketPrice() * seatIds.size();


        Booking booking = new Booking();
        booking.setUser(user);
        booking.setMovieShow(movieShow);
        booking.setBookingDate(LocalDateTime.now());
        booking.setBookingStatus("CONFIRMED");
        booking.setTotalAmount(totalAmount);

        booking.setNumberOfTickets(seatIds.size());
        booking.setEmail(user.getEmail());
        booking.setPaymentStatus("SUCCESS");
        booking.setHiddenByUser(false);

        Booking savedBooking = bookingRepository.save(booking);

        BookingDTO bookingDTO = new BookingDTO();

        bookingDTO = modelMapper.map(savedBooking,BookingDTO.class );


        for (Long seatId : seatIds) {
            Seat seat = seatRepository.findById(seatId).get();

            BookingSeat bookingSeat = new BookingSeat();
            bookingSeat.setBooking(savedBooking);
            bookingSeat.setSeat(seat);

            bookingSeatRepository.save(bookingSeat);
        }


        return bookingDTO;
    }



@Override

public List<BookingDTO> getAllBookings() {

    List<Booking> bookedBooking = bookingRepository.findAll();

    List<BookingDTO> bookingDTOS = new ArrayList<>();

    for (Booking booking : bookedBooking) {
        BookingDTO bookingDTO = modelMapper.map(booking, BookingDTO.class);

        bookingDTOS.add(bookingDTO);
    }
    return bookingDTOS;

}


@Override
public BookingDTO getBookingById(Long bookingId) {
    BookingDTO bookingDTO = new BookingDTO();

    Optional<Booking> bookingOptional = bookingRepository.findById(bookingId);

    if (bookingOptional.isPresent()) {

        Booking booking = bookingOptional.get();

        bookingDTO = modelMapper.map(booking, BookingDTO.class);
    }

    return bookingDTO;
}


@Override

public List<BookingDTO> getBookingsByUserId(Long userId) {

    List<Booking> existingBookings = bookingRepository.findByUserUserIdAndHiddenByUserFalse(userId);
    List<BookingDTO> bookingDTOS = new ArrayList<>();

    if (!existingBookings.isEmpty()) {

        for (Booking booking : existingBookings) {
            BookingDTO bookingDTO = modelMapper.map(booking, BookingDTO.class);
            bookingDTOS.add(bookingDTO);
        }
    }
    return bookingDTOS;
}


@Override
//    public ResponseEntity<ResponseWrapper> cancelBooking(Long bookingId) {
//        Optional<Booking> bookingOptional = bookingRepository.findById(bookingId);
//
//        if (bookingOptional.isEmpty()) {
//            return response.send(
//                    "Booking not found with id " + bookingId,
//                    null,
//                    HttpStatus.NOT_FOUND
//            );
//        }
//
//        Booking booking = bookingOptional.get();
//        booking.setBookingStatus("CANCELLED");
//        booking.setPaymentStatus("FAILED");
//
//        Booking updatedBooking = bookingRepository.save(booking);
//
//        return response.send(
//                "Booking cancelled successfully",
//                updatedBooking,
//                HttpStatus.OK
//        );
//    }

public BookingDTO cancelBooking(Long bookingId) {

    BookingDTO bookingDTO = new BookingDTO();

    Optional<Booking> bookingOptional = bookingRepository.findById(bookingId);

    if (bookingOptional.isPresent()) {

        Booking booking = bookingOptional.get();

        booking.setBookingStatus("CANCELLED");
        booking.setPaymentStatus("FAILED");

        Booking updatedBooking = bookingRepository.save(booking);

        bookingDTO = modelMapper.map(updatedBooking, BookingDTO.class);
    }

    return bookingDTO;

}


@Override
//    public ResponseEntity<ResponseWrapper> hideBooking(Long bookingId) {
//
//        Optional<Booking> bookingOptional = bookingRepository.findById(bookingId);
//
//        if (bookingOptional.isEmpty()) {
//            return response.send(
//                    "Booking not found with id " + bookingId,
//                    null,
//                    HttpStatus.NOT_FOUND
//            );
//        }
//
//        Booking booking = bookingOptional.get();
//
//        if (!"CANCELLED".equals(booking.getBookingStatus())) {
//            return response.send(
//                    "Only cancelled bookings can be removed",
//                    null,
//                    HttpStatus.BAD_REQUEST
//            );
//        }
//
//        booking.setHiddenByUser(true);
//        bookingRepository.save(booking);
//
//        return response.send(
//                "Booking removed successfully",
//                booking,
//                HttpStatus.OK
//        );
//    }
//}

public BookingDTO hideBooking(Long bookingId) {

    BookingDTO bookingDTO = new BookingDTO();

    Optional<Booking> bookingOptional = bookingRepository.findById(bookingId);

    if (bookingOptional.isPresent()) {

        Booking booking = bookingOptional.get();

        booking.setHiddenByUser(true);

        Booking updatedBooking = bookingRepository.save(booking);

        bookingDTO = modelMapper.map(updatedBooking, BookingDTO.class);
    }

    return bookingDTO;

}

}
