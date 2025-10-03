package com.statistics_backend.model;

import com.statistics_backend.dto.ActionRequest;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Getter
@Setter
@Document(collection = "actions")
public class Action {
    @Id
    private String id;

    private String gameId;
    private String playerApplicationId;
    private ActionType actionType;
    private Instant timestamp;

    public Action() {}

    private Action(String gameId, String playerApplicationId, ActionType actionType, Instant timestamp) {
        this.gameId = gameId;
        this.playerApplicationId = playerApplicationId;
        this.actionType = actionType;
        this.timestamp = timestamp;
    }

    public static Action of(ActionRequest request) {
        return new Action(
                request.getGameId(),
                request.getPlayerApplicationId(),
                request.getActionType(),
                request.getTimestamp()
        );
    }
}

