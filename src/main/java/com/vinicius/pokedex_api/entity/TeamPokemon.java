package com.vinicius.pokedex_api.entity;

import com.vinicius.pokedex_api.dto.EvolutionStage;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.ArrayList;
import java.util.List;

@Entity
public class TeamPokemon {

    private static final String IMAGE_FOLDER = "https://img.pokemondb.net/sprites/home/normal/";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer slot;

    private String name;

    private Integer level;

    private String types;

    private String note;

    private String evolutionLine;

    public TeamPokemon() {
    }

    public Long getId() {
        return id;
    }

    public Integer getSlot() {
        return slot;
    }

    public String getName() {
        return name;
    }

    public Integer getLevel() {
        return level;
    }

    public String getTypes() {
        return types;
    }

    public String getNote() {
        return note;
    }

    public String getImageUrl() {
        return imageUrlOf(name);
    }

    public List<EvolutionStage> getEvolutions() {
        List<EvolutionStage> evolutions = new ArrayList<>();
        for (String stage : evolutionLine.split(",")) {
            evolutions.add(new EvolutionStage(stage, imageUrlOf(stage)));
        }
        return evolutions;
    }

    private static String imageUrlOf(String name) {
        String fileName = name.toLowerCase()
                .replace("♀", "-f")
                .replace("♂", "-m")
                .replace(".", "")
                .replace("'", "")
                .replace(" ", "-");
        return IMAGE_FOLDER + fileName + ".png";
    }
}
