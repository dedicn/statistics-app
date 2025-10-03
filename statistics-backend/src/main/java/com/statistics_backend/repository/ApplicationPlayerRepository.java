package com.statistics_backend.repository;

import com.statistics_backend.model.ApplicationPlayer;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationPlayerRepository extends MongoRepository<ApplicationPlayer, String> {
    List<ApplicationPlayer> getByApplicationId(ObjectId applicationId);
}
