package com.casandra.hw.controller;

import com.casandra.hw.dto.CardDTO;
import com.casandra.hw.dto.ReviewDTO;
import com.casandra.hw.models.Card;
import com.casandra.hw.models.Review;
import com.casandra.hw.models.ReviewKey;
import com.casandra.hw.service.CardService;
import com.casandra.hw.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
public class StoreController {

    private final CardService cardService;
    private final ReviewService reviewService;

    @GetMapping("/get/card")
    public ResponseEntity<CardDTO> getCard(@RequestParam String id) {
        return cardService.findById(UUID.fromString(id))
                .map(this::toCardDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/get/review")
    public ResponseEntity<ReviewDTO> getReview(@RequestParam String cardId,
                                               @RequestParam String reviewId) {
        return reviewService.findById(UUID.fromString(cardId), UUID.fromString(reviewId))
                .map(this::toReviewDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/list/reviews")
    public ResponseEntity<List<ReviewDTO>> listReviews(@RequestParam String cardId) {
        List<ReviewDTO> reviews = reviewService.findByCardId(UUID.fromString(cardId))
                .stream()
                .map(this::toReviewDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(reviews);
    }

    @GetMapping("/list/cards")
    public ResponseEntity<List<CardDTO>> listCards() {
        List<CardDTO> cards = cardService.findAll()
                .stream()
                .map(this::toCardDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(cards);
    }

    @PostMapping("/put/card")
    public ResponseEntity<CardDTO> putCard(@RequestBody CardDTO dto) {
        Card card = fromCardDTO(dto);
        Card saved = cardService.save(card);
        return ResponseEntity.ok(toCardDTO(saved));
    }

    @PostMapping("/put/review")
    public ResponseEntity<ReviewDTO> putReview(@RequestBody ReviewDTO dto) {
        Review review = fromReviewDTO(dto);
        Review saved = reviewService.save(review);
        return ResponseEntity.ok(toReviewDTO(saved));
    }

    // Mappers
    private CardDTO toCardDTO(Card card) {
        return new CardDTO(
                card.getCardId().toString(),
                card.getName(),
                card.getPrice(),
                card.getDescription(),
                card.getCreatedAt()
        );
    }

    private Card fromCardDTO(CardDTO dto) {
        return new Card(
                dto.getCardId() != null ? UUID.fromString(dto.getCardId()) : null,
                dto.getName(),
                dto.getPrice(),
                dto.getDescription(),
                null
        );
    }

    private ReviewDTO toReviewDTO(Review review) {
        return new ReviewDTO(
                review.getKey().getReviewId().toString(),
                review.getKey().getCardId().toString(),
                review.getText(),
                review.getImageUrls(),
                review.getVideoUrls(),
                review.getCreatedAt().toString()
        );
    }

    private Review fromReviewDTO(ReviewDTO dto) {
        ReviewKey key = new ReviewKey(UUID.fromString(dto.getCardId()), dto.getReviewId() != null ? UUID.fromString(dto.getReviewId()) : null);
        return new Review(
                key,
                dto.getText(),
                dto.getImageUrls(),
                dto.getVideoUrls(),
                null
        );
    }
}
