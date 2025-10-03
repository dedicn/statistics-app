package com.statistics_backend.dto;

import com.statistics_backend.model.Game;
import com.statistics_backend.model.GameStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class GameDto {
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

    public GameDto() {
    }

    private GameDto(String id, String tournamentId, String gameCode, String groupId, String homeApplicationId, String awayApplicationId, String homeTeamName, String guestTeamName, Instant dateOfPlay, GameStatus status, Integer homeScore, Integer guestScore) {
        this.id = id;
        this.tournamentId = tournamentId;
        this.gameCode = gameCode;
        this.groupId = groupId;
        this.homeApplicationId = homeApplicationId;
        this.awayApplicationId = awayApplicationId;
        this.homeTeamName = homeTeamName;
        this.guestTeamName = guestTeamName;
        this.dateOfPlay = dateOfPlay;
        this.status = status;
        this.homeScore = homeScore;
        this.guestScore = guestScore;
    }

    public static GameDto from(Game game) {
        return new GameDto(game.getId(), game.getTournamentId(), game.getGameCode(), game.getGroupId(), game.getHomeApplicationId(), game.getAwayApplicationId(), game.getHomeTeamName(), game.getGuestTeamName(), game.getDateOfPlay(), game.getStatus(), game.getHomeScore(), game.getGuestScore());
    }
}
