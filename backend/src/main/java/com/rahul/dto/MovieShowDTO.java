package com.rahul.dto;

import com.rahul.entities.Movie;
import com.rahul.entities.Screen;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class MovieShowDTO {

    private Long showId;

    private LocalDate showDate;

    private LocalTime showTime;

    private Double ticketPrice;

    private Movie movie;
    private Screen screen;


}
