package com.rahul.dto;

import com.rahul.entities.Theater;
import lombok.Data;

@Data
public class ScreenDTO {

    private Long screenId;

    private Integer screenNo;

    private Integer totalSeats;

    private Theater theater;
}
