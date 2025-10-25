package com.casandra.hw.repository;

import com.casandra.hw.models.Review;
import com.casandra.hw.models.ReviewKey;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ReviewRepository extends CassandraRepository<Review, ReviewKey> {
    List<Review> findByKeyCardId(UUID cardId);
}
