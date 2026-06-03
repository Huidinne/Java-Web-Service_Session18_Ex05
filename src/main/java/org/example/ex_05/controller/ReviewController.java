package org.example.ex_05.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ex_05.model.dto.ReviewRequest;
import org.example.ex_05.model.entity.Review;
import org.example.ex_05.service.ReviewService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping("/reviews")
    @PreAuthorize("hasRole('CUSTOMER')")
    public Review addReview(@Valid @RequestBody ReviewRequest request, Authentication authentication) {
        return reviewService.addReview(authentication.getName(), request);
    }

    @GetMapping("/products/{id}/reviews")
    @PreAuthorize("isAuthenticated()")
    public List<Review> getReviews(@PathVariable Long id) {
        return reviewService.getReviewsByProduct(id);
    }
}
