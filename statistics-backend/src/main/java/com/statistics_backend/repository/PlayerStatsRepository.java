package com.statistics_backend.repository;

import com.statistics_backend.model.PlayerStats;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PlayerStatsRepository extends MongoRepository<PlayerStats, String> {
    Optional<PlayerStats> findByGameIdAndPlayerApplicationId(String gameId, String playerApplicationId);
}
