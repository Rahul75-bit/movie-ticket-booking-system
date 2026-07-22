package com.rahul.dto;

import com.rahul.entities.Booking;
import com.rahul.entities.Seat;
import lombok.Data;

@Data
public class BookingSeatDTO {

    private Long bookingSeatId;

    private Booking booking;

    private Seat seat;
}
