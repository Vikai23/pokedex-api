package com.vinicius.pokedex_api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;

import java.util.List;

@Entity
public class GymLeader {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer generation;

    private Integer badge;

    private String name;

    private String city;

    private String types;

    @Column(name = "map_x")
    private Integer mapX;

    @Column(name = "map_y")
    private Integer mapY;

    private String spriteUrl;

    private String badgeName;
    private String badgeOriginalName;
    private String badgeImageUrl;

    @OneToMany(fetch = FetchType.EAGER)
    @JoinColumn(name = "gym_leader_id")
    @OrderBy("slot")
    private List<TeamPokemon> team;

    public GymLeader() {
    }

    public Long getId() {
        return id;
    }

    public Integer getGeneration() {
        return generation;
    }

    public Integer getBadge() {
        return badge;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public String getTypes() {
        return types;
    }

    public Integer getMapX() {
        return mapX;
    }

    public Integer getMapY() {
        return mapY;
    }

    public String getSpriteUrl() {
        return spriteUrl;
    }

    public String getBadgeName() {
        return badgeName;
    }

    public String getBadgeOriginalName() {
        return badgeOriginalName;
    }

    public String getBadgeImageUrl() {
        return badgeImageUrl;
    }

    public List<TeamPokemon> getTeam() {
        return team;
    }
}
