package com.statistics_backend.dto;

import com.statistics_backend.model.PlaceForPlay;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.Date;

@Getter
@Setter
public class TournamentRequest {

    private String name;
    private PlaceForPlay placeForPlay;
    private Instant dateOfPlay;
    public TournamentRequest() {}
    public TournamentRequest(String name, PlaceForPlay placeForPlay, Instant dateOfPlay) {
        this.name = name;
        this.placeForPlay = placeForPlay;
        this.dateOfPlay = dateOfPlay;
    }
}
