package com.statistics_backend.dto;

import com.statistics_backend.model.Action;
import com.statistics_backend.model.ActionType;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class ActionDto {
    private String id;
    private String gameId;
    private String playerApplicationId;
    private ActionType actionType;
    private Instant timestamp;

    public ActionDto() {
    }

    private ActionDto(String id, String gameId, String playerApplicationId, ActionType actionType, Instant timestamp) {
        this.id = id;
        this.gameId = gameId;
        this.playerApplicationId = playerApplicationId;
        this.actionType = actionType;
        this.timestamp = timestamp;
    }

    public static ActionDto from(Action action) {
        return new ActionDto(
                action.getId(),
                action.getGameId(),
                action.getPlayerApplicationId(),
                action.getActionType(),
                action.getTimestamp()
        );
    }
}
