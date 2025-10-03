package com.statistics_backend.controller;

import com.statistics_backend.dto.GameDto;
import com.statistics_backend.dto.TournamentDto;
import com.statistics_backend.dto.TournamentRequest;
import com.statistics_backend.model.Tournament;
import com.statistics_backend.service.game.GameService;
import com.statistics_backend.service.tournament.TournamentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/tournaments")
public class TournamentController {
    private final TournamentService tournamentService;
    private final GameService gameService;

    @Autowired
    TournamentController(final TournamentService tournamentService, final GameService gameService) {
        this.tournamentService = tournamentService;
        this.gameService = gameService;
    }

    @PostMapping()
    public ResponseEntity<Void> create(@RequestBody final TournamentRequest tournament) {
        tournamentService.create(Tournament.of(tournament));
        return ResponseEntity.ok().build();
    }

    @GetMapping("/upcoming")
    public ResponseEntity<List<TournamentDto>> getUpcomingTournaments() {
        return ResponseEntity.ok(tournamentService.getUpcomingTournaments());
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @GetMapping("/games")
    public ResponseEntity<List<GameDto>> getGamesForTournament(@RequestParam String tournamentId) {
        return ResponseEntity.ok(gameService.getGamesForTournament(tournamentId));
    }

}
