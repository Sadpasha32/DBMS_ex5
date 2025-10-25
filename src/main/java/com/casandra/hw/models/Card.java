package com.casandra.hw.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("cards")
public class Card {

    @PrimaryKey
    @Column("card_id")
    private UUID cardId;

    @Column("name")
    private String name;

    @Column("price")
    private BigDecimal price;

    @Column("description")
    private String description;

    @Column("created_at")
    private Instant createdAt;
}
