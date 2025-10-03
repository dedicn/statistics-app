package com.statistics_backend.repository;

import com.statistics_backend.model.Tournament;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Date;
import java.util.List;

@Repository
public interface TournamentRepository extends MongoRepository<Tournament, String> {

    List<Tournament> findByDateOfPlayAfter(Instant date, Sort sort);
}
