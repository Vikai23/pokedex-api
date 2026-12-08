package com.vinicius.pokedex_api.repository;

import com.vinicius.pokedex_api.entity.Pokemon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PokemonRepository extends JpaRepository<Pokemon, Integer> {

    List<Pokemon> findByStarterTrueOrderByIdAsc();

    List<Pokemon> findByGenerationAndStarterTrueOrderByIdAsc(Integer generation);

    List<Pokemon> findByFirstStageIdOrderByIdAsc(Integer firstStageId);
}
