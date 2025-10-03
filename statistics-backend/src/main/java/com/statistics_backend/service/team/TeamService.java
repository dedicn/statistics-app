package com.statistics_backend.service.team;

import com.statistics_backend.model.Team;

import java.util.List;
import java.util.Optional;

public interface TeamService {

    List<Team> getAllTeams();

    Optional<Team> getTeamById(String id);

    Team createTeam(Team team);

    Team updateTeam(String id, Team teamDetails);

    void deleteTeam(String id);
}
