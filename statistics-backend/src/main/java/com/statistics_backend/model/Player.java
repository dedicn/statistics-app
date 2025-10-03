package com.statistics_backend.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Document(collection = "players")
public class Player {
    @Id
    private String Id;
    private String jmbg;
    private String fullName;
}
