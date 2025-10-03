package com.statistics_backend.service.player;

import com.statistics_backend.model.Player;
import com.statistics_backend.model.PlayerStats;

import java.util.List;

public interface PlayerService {

    void saveStats(String gameId, String playerId, PlayerStats stats);

    List<Player> getAll();
}
