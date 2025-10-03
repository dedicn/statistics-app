package com.statistics_backend.service.group;

import com.statistics_backend.dto.GameRequest;
import com.statistics_backend.dto.GroupDto;

import java.util.List;

public interface GroupService {
    GroupDto getById(String gameId);

    void update(String gameId, GroupDto groupDto);

    List<GroupDto> getByTournamentId(String tournamentId);
}
