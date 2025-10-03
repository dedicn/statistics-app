package com.statistics_backend.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Getter
@Setter
@Document(collection = "applications")
public class Application {
    @Id
    private String id;
    private String teamId;
    private String tournamentId;
    private ApplicationStatus status;
    private Instant submittedAt;
}
