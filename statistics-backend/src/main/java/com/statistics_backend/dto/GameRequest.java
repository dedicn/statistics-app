package com.statistics_backend.dto;

import com.statistics_backend.model.GameStats;
import com.statistics_backend.model.GameStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class GameRequest {

    private String tournamentId;
    private String gameCode;
    private String groupId;
    private String homeApplicationId;
    private String awayApplicationId;
    private Instant dateOfPlay;
    private GameStatus status;
    private Integer homeScore;
    private Integer guestScore;
    private GameStats gameStats;

    public GameRequest() {
    }

    private GameRequest(String tournamentId, String gameCode, String groupId, String homeApplicationId, String awayApplicationId, Instant dateOfPlay, GameStatus status, Integer homeScore, Integer guestScore) {
        this.tournamentId = tournamentId;
        this.gameCode = gameCode;
        this.groupId = groupId;
        this.homeApplicationId = homeApplicationId;
        this.awayApplicationId = awayApplicationId;
        this.dateOfPlay = dateOfPlay;
        this.status = status;
        this.homeScore = homeScore;
        this.guestScore = guestScore;
    }
}
