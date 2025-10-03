package com.statistics_backend.repository;

import com.statistics_backend.model.Action;
import com.statistics_backend.model.ApplicationPlayer;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ActionRepository extends MongoRepository<Action, String> {
}
