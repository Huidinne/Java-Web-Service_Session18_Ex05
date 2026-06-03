package org.example.ex_05.service;

import org.example.ex_05.model.dto.ReviewRequest;
import org.example.ex_05.model.entity.Review;

import java.util.List;

public interface ReviewService {

    Review addReview(
            String username,
            ReviewRequest request
    );

    List<Review> getReviewsByProduct(Long productId);
}
