package com.statistics_backend.service.tournament;


import com.statistics_backend.dto.TournamentDto;
import com.statistics_backend.model.Tournament;

import java.util.List;

public interface TournamentService {
    void create(Tournament tournament);
    List<TournamentDto> getUpcomingTournaments();
}
