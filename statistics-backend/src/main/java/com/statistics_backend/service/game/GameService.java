package com.statistics_backend.service.game;

import com.statistics_backend.dto.GameDto;
import com.statistics_backend.dto.GameRequest;
import com.statistics_backend.dto.GroupDto;

import java.util.List;

public interface GameService {
    void generateGamesForTournament(String tournamentId);

    List<GameDto> getGamesForTournament(String tournamentId);

    GameDto getById(String gameId);

    void update(String gameId, GameRequest game);

    GameDto getGameByCode(String gameCode);

    List<GameDto> getByGroupId(String groupId);
}
