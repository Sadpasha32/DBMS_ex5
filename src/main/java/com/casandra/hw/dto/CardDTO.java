package com.casandra.hw.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CardDTO {
    private String cardId;
    private String name;
    private BigDecimal price;
    private String description;
    private Instant createdAt;
}
