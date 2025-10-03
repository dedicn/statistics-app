package com.statistics_backend.dto;

import com.statistics_backend.model.ActionType;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class ActionRequest {
    private String gameId;
    private String playerApplicationId;
    private ActionType actionType;
    private Instant timestamp;

    public ActionRequest() {
    }

    private ActionRequest(String gameId, String playerApplicationId, ActionType actionType, Instant timestamp) {
        this.gameId = gameId;
        this.playerApplicationId = playerApplicationId;
        this.actionType = actionType;
        this.timestamp = timestamp;
    }
}
