package com.statistics_backend.controller;

import com.statistics_backend.dto.GameDto;
import com.statistics_backend.model.Game;
import com.statistics_backend.model.Player;
import com.statistics_backend.model.PlayerStats;
import com.statistics_backend.service.game.GameService;
import com.statistics_backend.service.player.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/players")
public class PlayerController {

    private final PlayerService playerService;
    private final GameService gameService;

    @Autowired
    public PlayerController(PlayerService playerService, GameService gameService) {
        this.playerService = playerService;
        this.gameService = gameService;
    }

    @GetMapping
    public ResponseEntity<List<Player>> getAll() {
        return ResponseEntity.ok(playerService.getAll());
    }

    @PutMapping("/{playerId}/stats")
    public ResponseEntity<Void> saveStats(@PathVariable String playerId, @RequestBody PlayerStats stats, @RequestParam String gameId) {
        GameDto game = gameService.getById(gameId);

        if (game == null) {
            return ResponseEntity.notFound().build();
        }

        playerService.saveStats(gameId, playerId, stats);
        return ResponseEntity.ok().build();
    }
}
