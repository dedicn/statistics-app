package com.statistics_backend.model;

import com.statistics_backend.dto.GameDto;
import com.statistics_backend.dto.GameRequest;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Getter
@Setter
@Document(collection = "games")
public class Game {
    @Id
    private String id;
    private String tournamentId;
    private String gameCode;
    private String groupId;
    private String homeApplicationId;
    private String awayApplicationId;
    private String homeTeamName;
    private String guestTeamName;
    private Instant dateOfPlay;
    private GameStatus status;
    private Integer homeScore;
    private Integer guestScore;
    private GameStats gameStats;
}
