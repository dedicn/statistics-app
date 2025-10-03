package com.statistics_backend.service.tournament;


import com.statistics_backend.dto.TournamentDto;
import com.statistics_backend.dto.TournamentRequest;
import com.statistics_backend.model.Tournament;
import com.statistics_backend.repository.TournamentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;
import java.util.List;

@Service
public class TournamentServiceImpl implements TournamentService {

    private final TournamentRepository tournamentRepository;

    @Autowired
    public TournamentServiceImpl(final TournamentRepository tournamentRepository) {
        this.tournamentRepository = tournamentRepository;
    }
    @Override
    public void create(final Tournament tournament) {
        //validacija..
        tournamentRepository.save(tournament);
    }
    @Override
    public List<TournamentDto> getUpcomingTournaments() {
        List<Tournament> tournaments = tournamentRepository.findByDateOfPlayAfter(
                Instant.now(),
                Sort.by("dateOfPlay").ascending()
        );

        System.out.println("Tournaments found");

        return tournaments.stream().map(TournamentDto::from).toList();
    }
}
