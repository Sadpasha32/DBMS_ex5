package com.casandra.hw.repository;

import com.casandra.hw.models.Card;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CardRepository extends CassandraRepository<Card, UUID> {
}
