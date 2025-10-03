package com.statistics_backend.repository;

import com.statistics_backend.model.Game;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GameRepository extends MongoRepository<Game, String> {
    Optional<Game> findByGameCode(String gameCode);

    List<Game> findByTournamentId(String tournamentId);

    List<Game> findByGroupId(String groupId);
}
