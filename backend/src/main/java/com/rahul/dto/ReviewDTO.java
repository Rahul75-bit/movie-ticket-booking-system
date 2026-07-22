package com.rahul.dto;

import com.rahul.entities.Movie;
import lombok.Data;

@Data
public class ReviewDTO {

    private Long reviewId;

    private Integer rating;

    private String comment;

    private Movie movie;
}
