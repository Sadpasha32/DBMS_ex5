package com.casandra.hw.models;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

import java.time.Instant;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("reviews")
public class Review {
    @PrimaryKey
    private ReviewKey key;

    @Column("text")
    private String text;

    @Column("image_urls")
    private List<String> imageUrls;

    @Column("video_urls")
    private List<String> videoUrls;

    @Column("created_at")
    private Instant createdAt;
}
