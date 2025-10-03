package com.statistics_backend.model;

import com.statistics_backend.dto.TournamentRequest;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@Document(collection = "tournaments")
public class Tournament {
    @Id
    private String id;
    private String name;
    private PlaceForPlay placeForPlay;
    private Instant dateOfPlay;
    private List<Application> applications;
    private String groupStageId;

    public Tournament() {}
    private Tournament(String name, PlaceForPlay placeForPlay, Instant dateOfPlay) {
        this.name = name;
        this.placeForPlay = placeForPlay;
        this.dateOfPlay = dateOfPlay;
        this.applications = new ArrayList<>();
    }

    public static Tournament of(TournamentRequest tournamentRequest) {
        return new Tournament(
                tournamentRequest.getName(),
                tournamentRequest.getPlaceForPlay(),
                tournamentRequest.getDateOfPlay());
    }
}
