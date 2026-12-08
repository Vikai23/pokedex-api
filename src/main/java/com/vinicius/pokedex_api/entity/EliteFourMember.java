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
public class EliteFourMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer generation;

    private Integer position;

    private String name;

    private String place;

    private String types;

    @Column(name = "map_x")
    private Integer mapX;

    @Column(name = "map_y")
    private Integer mapY;

    private String spriteUrl;

    @OneToMany(fetch = FetchType.EAGER)
    @JoinColumn(name = "elite_four_member_id")
    @OrderBy("slot")
    private List<TeamPokemon> team;

    public EliteFourMember() {
    }

    public Long getId() {
        return id;
    }

    public Integer getGeneration() {
        return generation;
    }

    public Integer getPosition() {
        return position;
    }

    public String getName() {
        return name;
    }

    public String getPlace() {
        return place;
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

    public List<TeamPokemon> getTeam() {
        return team;
    }
}
