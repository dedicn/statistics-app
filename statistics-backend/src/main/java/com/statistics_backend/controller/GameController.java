package com.statistics_backend.controller;

import com.statistics_backend.dto.GameDto;
import com.statistics_backend.dto.GameRequest;
import com.statistics_backend.service.game.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/games")
public class GameController {

    private final GameService gameService;

    @Autowired
    GameController(final GameService gameService) {
        this.gameService = gameService;
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping("/generate")
    public ResponseEntity<Void> generateGames(@RequestParam final String tournamentId) {
        gameService.generateGamesForTournament(tournamentId);
        return ResponseEntity.ok().build();
    }

    @GetMapping()
    public ResponseEntity<GameDto> getGameByCode(@RequestParam final String gameCode) {
        return ResponseEntity.ok(gameService.getGameByCode(gameCode));
    }

    @GetMapping("/{gameId}")
    public ResponseEntity<GameDto> get(@PathVariable final String gameId) {
        return ResponseEntity.ok(gameService.getById(gameId));
    }

    @PutMapping("/{gameId}")
    public ResponseEntity<Void> update(@PathVariable final String gameId, @RequestBody final GameRequest game) {
        gameService.update(gameId, game);
        return ResponseEntity.ok().build();
    }
}
