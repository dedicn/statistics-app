package com.statistics_backend.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Document(collection = "player_stats")
public class PlayerStats {
    @Id
    private String id;

    private String gameId;
    private String playerApplicationId;
    private String teamApplicationId;
    private String fullName;

    private Integer fauls = 0;
    private Integer assists = 0;
    private Integer onePM = 0;
    private Integer onePA = 0;
    private Integer twoPM = 0;
    private Integer twoPA = 0;
    private Integer OREB = 0;
    private Integer DREB = 0;
    private Integer turnovers = 0;
}

