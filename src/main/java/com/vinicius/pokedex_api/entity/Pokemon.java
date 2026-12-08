package com.vinicius.pokedex_api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Pokemon {

    private static final String IMAGE_FOLDER = "https://img.pokemondb.net/sprites/home/normal/";

    private static final String SHINY_IMAGE_FOLDER = "https://img.pokemondb.net/sprites/home/shiny/";

    private static final String CRY_FOLDER = "https://play.pokemonshowdown.com/audio/cries/";

    @Id
    private Integer id;

    private String name;

    private String category;

    @Column(length = 500)
    private String description;

    private String type1;
    private String type2;

    private Double height;
    private Double weight;

    private Integer generation;

    private Boolean starter;

    private Integer firstStageId;

    private Integer evolutionLevel;

    public Pokemon() {
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getType1() {
        return type1;
    }

    public String getType2() {
        return type2;
    }

    public Double getHeight() {
        return height;
    }

    public Double getWeight() {
        return weight;
    }

    public Integer getGeneration() {
        return generation;
    }

    public Boolean getStarter() {
        return starter;
    }

    public Integer getFirstStageId() {
        return firstStageId;
    }

    public Integer getEvolutionLevel() {
        return evolutionLevel;
    }

    public String getImageUrl() {
        return IMAGE_FOLDER + name.toLowerCase() + ".png";
    }

    public String getShinyImageUrl() {
        return SHINY_IMAGE_FOLDER + name.toLowerCase() + ".png";
    }

    public String getCryUrl() {
        return CRY_FOLDER + name.toLowerCase() + ".mp3";
    }
}
