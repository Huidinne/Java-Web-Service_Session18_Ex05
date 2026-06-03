package org.example.ex_05.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.ex_05.model.dto.ReviewRequest;
import org.example.ex_05.model.entity.Order;
import org.example.ex_05.model.entity.Product;
import org.example.ex_05.model.entity.Review;
import org.example.ex_05.model.entity.User;
import org.example.ex_05.repository.OrderRepository;
import org.example.ex_05.repository.ProductRepository;
import org.example.ex_05.repository.ReviewRepository;
import org.example.ex_05.repository.UserRepository;
import org.example.ex_05.service.ReviewService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    @Override
    public Review addReview(String username, ReviewRequest request) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User không tồn tại"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product không tồn tại"));

        List<Order> orders = orderRepository.findByUser_Id(user.getId());
        boolean purchased = orders.stream()
                .flatMap(order -> order.getItems().stream())
                .anyMatch(item -> item.getProduct() != null && item.getProduct().getId().equals(product.getId()));

        if (!purchased) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Bạn chưa mua sản phẩm này");
        }

        Review review = new Review();
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        review.setUser(user);
        review.setProduct(product);
        review.setCreatedDate(LocalDateTime.now());

        return reviewRepository.save(review);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Review> getReviewsByProduct(Long productId) {
        return reviewRepository.findByProduct_IdOrderByCreatedDateDesc(productId);
    }
}
