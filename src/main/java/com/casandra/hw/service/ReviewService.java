package com.casandra.hw.service;

import com.casandra.hw.models.Review;
import com.casandra.hw.models.ReviewKey;
import com.casandra.hw.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public Review save(Review review) {
        if (review.getKey().getReviewId() == null) {
            review.getKey().setReviewId(UUID.randomUUID());
        }
        if (review.getCreatedAt() == null) {
            review.setCreatedAt(Instant.now());
        }
        return reviewRepository.save(review);
    }

    public List<Review> findByCardId(UUID cardId) {
        return reviewRepository.findByKeyCardId(cardId);
    }

    public Optional<Review> findById(UUID cardId, UUID reviewId) {
        return reviewRepository.findById(new ReviewKey(cardId, reviewId));
    }
}
