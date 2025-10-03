package com.statistics_backend.service.game;

import com.statistics_backend.controller.GroupController;
import com.statistics_backend.dto.GameDto;
import com.statistics_backend.dto.GameRequest;
import com.statistics_backend.model.*;
import com.statistics_backend.repository.ApplicationRepository;
import com.statistics_backend.repository.GameRepository;
import com.statistics_backend.repository.GroupRepository;
import com.statistics_backend.repository.TeamRepository;
import com.statistics_backend.service.group.GroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Service
public class GameServiceImpl implements GameService {

    private final GameRepository gameRepository;
    private final ApplicationRepository applicationRepository;
    private final GroupRepository groupRepository;
    private final TeamRepository teamRepository;

    @Autowired
    public GameServiceImpl(
            final GameRepository gameRepository,
            final ApplicationRepository applicationRepository,
            final GroupRepository groupRepository,
            final TeamRepository teamRepository
    ) {
        this.gameRepository = gameRepository;
        this.applicationRepository = applicationRepository;
        this.groupRepository = groupRepository;
        this.teamRepository = teamRepository;
    }

    @Override
    public void generateGamesForTournament(final String tournamentId) {
        List<Application> applications = applicationRepository.findByTournamentId(tournamentId);

        if (applications.size() < 12) {
            throw new IllegalStateException("Tournament must have at least 12 accepted applications!");
        }

        Collections.shuffle(applications);

        List<List<Application>> groups = distributeIntoGroups(applications);

        for (int g = 0; g < groups.size(); g++) {
            List<Application> groupApps = groups.get(g);

            Group group = new Group();
            group.setTournamentId(tournamentId);
            group.setName("Group " + (g + 1));

            List<GroupTeam> teams = new ArrayList<>();
            teamRepository.findAll().forEach(t -> System.out.println(t.getId()));
            for (Application app : groupApps) {
                GroupTeam gt = new GroupTeam();
                Team team = teamRepository.findById(app.getTeamId()).orElseThrow();
                gt.setApplicationId(app.getId());
                gt.setTeamName(team.getName());
                gt.setPoints(0);
                gt.setWins(0);
                gt.setLosses(0);
                gt.setScored(0);
                gt.setConceded(0);
                teams.add(gt);
            }
            group.setTeams(teams);

            Group savedGroup = groupRepository.save(group);

            for (int i = 0; i < groupApps.size(); i++) {
                for (int j = i + 1; j < groupApps.size(); j++) {
                    Application homeApp = groupApps.get(i);
                    Application awayApp = groupApps.get(j);

                    Team homeTeam = teamRepository.findById(homeApp.getTeamId()).orElseThrow();
                    Team guestTeam = teamRepository.findById(awayApp.getTeamId()).orElseThrow();
                    Game game = new Game();
                    game.setTournamentId(tournamentId);
                    game.setHomeTeamName(homeTeam.getName());
                    game.setGuestTeamName(guestTeam.getName());
                    game.setGameCode(generateGameCode());
                    game.setGroupId(savedGroup.getId());
                    game.setHomeApplicationId(groupApps.get(i).getId());
                    game.setAwayApplicationId(groupApps.get(j).getId());
                    game.setStatus(GameStatus.SCHEDULED);
                    game.setHomeScore(0);
                    game.setGuestScore(0);

                    Game saved = gameRepository.save(game);
                    System.out.println("Game created " + saved.getId());
                }
            }
        }
    }

    @Override
    public List<GameDto> getGamesForTournament(String tournamentId) {
        List<Game> games = gameRepository.findByTournamentId(tournamentId);

        if (games.isEmpty()) {
            throw new RuntimeException("There are no games for tournament with id: " + tournamentId);
        }

        return games.stream().map(GameDto::from).toList();
    }

    @Override
    public GameDto getById(String gameId) {
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new RuntimeException("There is no game with id: " + gameId));

        return GameDto.from(game);
    }

    @Override
    public void update(String gameId, GameRequest newGame) {
        Game game = gameRepository.findById(gameId).orElseThrow(() -> new RuntimeException("Game not found"));
        game.setTournamentId(newGame.getTournamentId());
        game.setGameCode(newGame.getGameCode());
        game.setGroupId(newGame.getGroupId());
        game.setHomeApplicationId(newGame.getHomeApplicationId());
        game.setAwayApplicationId(newGame.getAwayApplicationId());
        game.setDateOfPlay(newGame.getDateOfPlay());
        game.setStatus(newGame.getStatus());
        game.setHomeScore(newGame.getHomeScore());
        game.setGuestScore(newGame.getGuestScore());

        if (newGame.getGameStats() != null) {
            game.setGameStats(newGame.getGameStats());
        }

        gameRepository.save(game);
        System.out.println("Game successfully updated!");
    }

    @Override
    public GameDto getGameByCode(String gameCode) {
        Game game = gameRepository.findByGameCode(gameCode).orElseThrow(() -> new RuntimeException("Game not found"));

        System.out.println("Game with code: " + gameCode + " found.");
        return GameDto.from(game);
    }

    @Override
    public List<GameDto> getByGroupId(String groupId) {
        List<Game> games = gameRepository.findByGroupId(groupId);

        if (games.isEmpty()) {
            throw new RuntimeException("There are no games for group with id: " + groupId);
        }

        return games.stream().map(GameDto::from).toList();
    }

    private String generateGameCode() {
        return UUID.randomUUID().toString().replace("-", "")
                .substring(0, 8).toUpperCase();
    }

    private List<List<Application>> distributeIntoGroups(List<Application> applications) {
        int total = applications.size();
        int baseSize = total / 4;
        int remainder = total % 4;

        List<List<Application>> groups = new ArrayList<>();
        int index = 0;

        for (int g = 0; g < 4; g++) {
            int groupSize = baseSize + (remainder > 0 ? 1 : 0);
            remainder = Math.max(0, remainder - 1);

            List<Application> group = applications.subList(index, index + groupSize);
            groups.add(new ArrayList<>(group));
            index += groupSize;
        }

        return groups;
    }
}
