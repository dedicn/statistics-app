package com.statistics_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.statistics_backend.model.GroupTeam;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GroupTeamDto {
    private String applicationId;
    private String teamName;
    private int points;
    private int wins;
    private int losses;
    private int scored;
    private int conceded;

    public static GroupTeamDto from(GroupTeam groupTeam) {
        return GroupTeamDto.builder()
                .applicationId(groupTeam.getApplicationId())
                .teamName(groupTeam.getTeamName())
                .points(groupTeam.getPoints())
                .wins(groupTeam.getWins())
                .losses(groupTeam.getLosses())
                .scored(groupTeam.getScored())
                .conceded(groupTeam.getConceded())
                .build();
    }

    public GroupTeam toEntity() {
        GroupTeam entity = new GroupTeam();
        entity.setApplicationId(this.applicationId);
        entity.setTeamName(this.teamName);
        entity.setPoints(this.points);
        entity.setWins(this.wins);
        entity.setLosses(this.losses);
        entity.setScored(this.scored);
        entity.setConceded(this.conceded);
        return entity;
    }
}

