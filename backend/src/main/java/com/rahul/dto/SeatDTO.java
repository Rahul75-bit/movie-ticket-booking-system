package com.rahul.dto;

import com.rahul.entities.Screen;
import lombok.Data;

@Data
public class SeatDTO {

    private Long seatId;

    private String seatNumber;

    private String seatType;

    private Boolean isBooked = false;

    private Screen screen;
}
