package com.statistics_backend.dto;

import com.statistics_backend.model.PlaceForPlay;
import com.statistics_backend.model.Tournament;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.Date;

@Getter
@Setter
public class TournamentDto {

    private String id;
    private String name;
    private PlaceForPlay placeForPlay;
    private Instant dateOfPlay;
    public TournamentDto() {}
    private TournamentDto(String id, String name, PlaceForPlay placeForPlay, Instant dateOfPlay) {
        this.id = id;
        this.name = name;
        this.placeForPlay = placeForPlay;
        this.dateOfPlay = dateOfPlay;
    }

    public static TournamentDto from(final Tournament tournament) {
        return new TournamentDto(
                tournament.getId(),
                tournament.getName(),
                tournament.getPlaceForPlay(),
                tournament.getDateOfPlay());
    }
}
