package com.statistics_backend.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Getter
@Setter
@Document(collection = "groups")
public class Group {
    @Id
    private String id;
    private String tournamentId;
    private String name;
    private List<GroupTeam> teams;
}

