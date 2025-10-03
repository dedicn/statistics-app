package com.statistics_backend.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GameStats {
    private Integer faulsHome = 0;
    private Integer assistsHome = 0;
    private Integer onePMHome = 0;
    private Integer twoPMHome = 0;
    private Integer onePAHome = 0;
    private Integer twoPAHome = 0;
    private Integer OREBHome = 0;
    private Integer DREBHome = 0;

    private Integer faulsGuest = 0;
    private Integer assistsGuest = 0;
    private Integer onePMGuest = 0;
    private Integer twoPMGuest = 0;
    private Integer onePAGuest = 0;
    private Integer twoPAGuest = 0;
    private Integer OREBGuest = 0;
    private Integer DREBGuest = 0;

    private Integer TOHome = 0;
    private Integer TOGuest = 0;
}
