package com.casandra.hw.service;

import com.casandra.hw.models.Card;
import com.casandra.hw.repository.CardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository cardRepository;

    public Card save(Card card) {
        if (card.getCardId() == null) {
            card.setCardId(UUID.randomUUID());
        }
        if (card.getCreatedAt() == null) {
            card.setCreatedAt(Instant.now());
        }
        return cardRepository.save(card);
    }

    public Optional<Card> findById(UUID id) {
        return cardRepository.findById(id);
    }

    public List<Card> findAll() {
        return cardRepository.findAll();
    }
}
