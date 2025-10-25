package com.casandra.hw;

import com.casandra.hw.dto.CardDTO;
import com.casandra.hw.dto.ReviewDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.testcontainers.containers.CassandraContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
public class StoreControllerMockMvcIT {

    @Container
    static CassandraContainer<?> cassandra = new CassandraContainer<>("cassandra:4.1.3")
            .withExposedPorts(9042);

    @DynamicPropertySource
    static void cassandraProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.cassandra.contact-points", cassandra::getHost);
        registry.add("spring.cassandra.port", cassandra::getFirstMappedPort);
        registry.add("spring.cassandra.keyspace-name", () -> "ecommerce_keyspace");
        registry.add("spring.cassandra.username", () -> "cassandra");
        registry.add("spring.cassandra.password", () -> "cassandra");
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testPutAndGetCard() throws Exception {
        CardDTO card = new CardDTO(null, "iPhone", BigDecimal.valueOf(999.99), "Smartphone", null);
        MvcResult putResult = mockMvc.perform(post("/put/card")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(card)))
                .andExpect(status().isOk())
                .andReturn();
        CardDTO saved = objectMapper.readValue(putResult.getResponse().getContentAsString(), CardDTO.class);
        assertThat(saved.getName()).isEqualTo("iPhone");

        mockMvc.perform(get("/get/card")
                .param("id", saved.getCardId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("iPhone"));
    }

    @Test
    void testPutAndGetReview() throws Exception {
        CardDTO card = new CardDTO(null, "Samsung", BigDecimal.valueOf(799.99), "Android phone", null);
        MvcResult cardResult = mockMvc.perform(post("/put/card")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(card)))
                .andExpect(status().isOk())
                .andReturn();
        CardDTO savedCard = objectMapper.readValue(cardResult.getResponse().getContentAsString(), CardDTO.class);

        ReviewDTO review = new ReviewDTO(null, savedCard.getCardId(), "Отличный телефон!", List.of("img1.jpg"), List.of("vid1.mp4"), null);
        MvcResult putResult = mockMvc.perform(post("/put/review")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(review)))
                .andExpect(status().isOk())
                .andReturn();
        ReviewDTO savedReview = objectMapper.readValue(putResult.getResponse().getContentAsString(), ReviewDTO.class);
        assertThat(savedReview.getText()).contains("Отличный");

        mockMvc.perform(get("/get/review")
                .param("cardId", savedCard.getCardId())
                .param("reviewId", savedReview.getReviewId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.text").value("Отличный телефон!"));
    }

    @Test
    void testListCardsAndReviews() throws Exception {
        CardDTO card = new CardDTO(null, "Pixel", BigDecimal.valueOf(599.99), "Google phone", null);
        MvcResult cardResult = mockMvc.perform(post("/put/card")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(card)))
                .andExpect(status().isOk())
                .andReturn();
        CardDTO savedCard = objectMapper.readValue(cardResult.getResponse().getContentAsString(), CardDTO.class);

        ReviewDTO review = new ReviewDTO(null, savedCard.getCardId(), "Good phone", List.of(), List.of(), null);
        mockMvc.perform(post("/put/review")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(review)))
                .andExpect(status().isOk());

        mockMvc.perform(get("/list/cards"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").exists());

        mockMvc.perform(get("/list/reviews")
                .param("cardId", savedCard.getCardId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].text").exists());
    }
}

