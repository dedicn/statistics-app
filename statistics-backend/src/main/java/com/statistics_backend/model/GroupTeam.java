package com.statistics_backend.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GroupTeam {
    private String applicationId;
    private String teamName;
    private int points;
    private int wins;
    private int losses;
    private int scored;
    private int conceded;
}

