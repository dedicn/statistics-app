package com.statistics_backend.service.application;

import com.statistics_backend.model.Application;
import com.statistics_backend.model.ApplicationPlayer;
import com.statistics_backend.repository.ApplicationPlayerRepository;
import com.statistics_backend.repository.ApplicationRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final ApplicationPlayerRepository applicationPlayerRepository;

    @Autowired
    public ApplicationServiceImpl(ApplicationRepository applicationRepository, ApplicationPlayerRepository applicationPlayerRepository) {
        this.applicationRepository = applicationRepository;
        this.applicationPlayerRepository = applicationPlayerRepository;
    }

    @Override
    public void saveTeamApplication(Application application) {
        applicationRepository.save(application);
    }

    @Override
    public void savePlayerApplication(ApplicationPlayer application) {
        applicationPlayerRepository.save(application);
    }

    @Override
    public List<ApplicationPlayer> getPlayersForTeam(String applicationId) {
        ObjectId objId = new ObjectId(applicationId);
        List<ApplicationPlayer> players = applicationPlayerRepository.getByApplicationId(objId);

        if (!players.isEmpty()) {
            System.out.println("Applications of players found");
        } else {
            System.out.println("No players found for appId: " + objId);
        }

        return players;
    }

}
