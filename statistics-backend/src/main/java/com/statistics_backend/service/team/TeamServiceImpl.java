package com.statistics_backend.service.team;

import com.statistics_backend.model.Team;
import com.statistics_backend.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TeamServiceImpl implements TeamService {

    private final TeamRepository teamRepository;

    @Autowired
    public TeamServiceImpl(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }

    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    public Optional<Team> getTeamById(String id) {
        return teamRepository.findById(id);
    }

    public Team createTeam(Team team) {
        return teamRepository.save(team);
    }

    public Team updateTeam(String id, Team teamDetails) {
        return teamRepository.findById(id)
                .map(team -> {
                    team.setName(teamDetails.getName());
                    team.setCoach(teamDetails.getCoach());
                    return teamRepository.save(team);
                })
                .orElseThrow(() -> new RuntimeException("Team not found with id " + id));
    }

    public void deleteTeam(String id) {
        teamRepository.deleteById(id);
    }
}
