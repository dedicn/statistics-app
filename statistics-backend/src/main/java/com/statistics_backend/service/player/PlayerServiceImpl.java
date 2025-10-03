package com.statistics_backend.service.player;

import com.statistics_backend.model.Player;
import com.statistics_backend.model.PlayerStats;
import com.statistics_backend.repository.PlayerRepository;
import com.statistics_backend.repository.PlayerStatsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerServiceImpl implements PlayerService {

    private final PlayerStatsRepository playerStatsRepository;
    private final PlayerRepository playerRepository;

    @Autowired
    public PlayerServiceImpl(final PlayerStatsRepository playerStatsRepository, final PlayerRepository playerRepository) {
        this.playerStatsRepository = playerStatsRepository;
        this.playerRepository = playerRepository;
    }

    @Override
    public void saveStats(String gameId, String playerId, PlayerStats stats) {
        playerStatsRepository.findByGameIdAndPlayerApplicationId(gameId, playerId)
                .map(existing -> {
                    existing.setFauls(stats.getFauls());
                    existing.setAssists(stats.getAssists());
                    existing.setOnePM(stats.getOnePM());
                    existing.setOnePA(stats.getOnePA());
                    existing.setTwoPM(stats.getTwoPM());
                    existing.setTwoPA(stats.getTwoPA());
                    existing.setOREB(stats.getOREB());
                    existing.setDREB(stats.getDREB());
                    existing.setTurnovers(stats.getTurnovers());
                    return playerStatsRepository.save(existing);
                })
                .orElseGet(() -> {
                    stats.setGameId(gameId);
                    stats.setPlayerApplicationId(playerId);
                    return playerStatsRepository.save(stats);
                });
        System.out.println("Players stats updated.");
    }

    @Override
    public List<Player> getAll() {
        return playerRepository.findAll();
    }
}
