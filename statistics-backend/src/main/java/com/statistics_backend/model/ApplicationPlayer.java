package com.statistics_backend.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Document(collection = "application_players")
public class ApplicationPlayer {
    @Id
    private String id;
    private String applicationId;
    private String playerId;
    private String fullName;
    private String jersey;
}

