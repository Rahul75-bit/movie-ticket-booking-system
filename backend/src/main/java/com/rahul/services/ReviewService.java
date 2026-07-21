package com.rahul.services;

import com.rahul.reviewResponseDTO.ReviewResponse;
import org.jspecify.annotations.Nullable;
import reviewRequest.ReviewRequest;

import java.util.List;

public interface ReviewService {

    @Nullable String addReview(Long movieId, ReviewRequest request);

    @Nullable List<ReviewResponse> getReviewsByMovieId(Long movieId);
}
