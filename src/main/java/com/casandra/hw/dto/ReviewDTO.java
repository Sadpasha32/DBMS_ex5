package com.casandra.hw.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewDTO {
    private String reviewId;
    private String cardId;
    private String text;
    private List<String> imageUrls;
    private List<String> videoUrls;
    private String createdAt;
}
