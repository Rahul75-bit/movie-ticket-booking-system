package com.rahul.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class MovieDTO {

    private Long movieId;

    private String movieImgUrl;

    private String title;

    private String language;

    private Integer duration;

    private LocalDate releaseDate;


}
