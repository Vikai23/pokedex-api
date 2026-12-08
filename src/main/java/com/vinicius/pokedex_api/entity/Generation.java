package com.vinicius.pokedex_api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Generation {

    @Id
    private Integer id;

    private String region;

    private String games;

    private String remakes;

    @Column(length = 500)
    private String starterLocation;

    private String mapUrl;
    private Integer mapWidth;
    private Integer mapHeight;

    private Integer mapVisibleHeight;

    private String gymGames;

    private String teamGames;

    public Generation() {
    }

    public Integer getId() {
        return id;
    }

    public String getRegion() {
        return region;
    }

    public String getGames() {
        return games;
    }

    public String getRemakes() {
        return remakes;
    }

    public String getStarterLocation() {
        return starterLocation;
    }

    public String getMapUrl() {
        return mapUrl;
    }

    public Integer getMapWidth() {
        return mapWidth;
    }

    public Integer getMapHeight() {
        return mapHeight;
    }

    public Integer getMapVisibleHeight() {
        return mapVisibleHeight;
    }

    public String getGymGames() {
        return gymGames;
    }

    public String getTeamGames() {
        return teamGames;
    }
}
