package com.statistics_backend.service.application;

import com.statistics_backend.model.Application;
import com.statistics_backend.model.ApplicationPlayer;

import java.util.List;

public interface ApplicationService {
    void saveTeamApplication(Application application);

    void savePlayerApplication(ApplicationPlayer application);

    List<ApplicationPlayer> getPlayersForTeam(String applicationId);
}
