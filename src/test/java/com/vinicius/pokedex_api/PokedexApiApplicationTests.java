package com.vinicius.pokedex_api;

import com.vinicius.pokedex_api.entity.EliteFourMember;
import com.vinicius.pokedex_api.entity.GymLeader;
import com.vinicius.pokedex_api.entity.Pokemon;
import com.vinicius.pokedex_api.entity.TeamPokemon;
import com.vinicius.pokedex_api.exception.ResourceNotFoundException;
import com.vinicius.pokedex_api.repository.EliteFourMemberRepository;
import com.vinicius.pokedex_api.repository.GenerationRepository;
import com.vinicius.pokedex_api.repository.GymLeaderRepository;
import com.vinicius.pokedex_api.repository.PokemonRepository;
import com.vinicius.pokedex_api.service.TrainerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class PokedexApiApplicationTests {

	@Autowired
	private GenerationRepository generationRepository;

	@Autowired
	private PokemonRepository pokemonRepository;

	@Autowired
	private GymLeaderRepository gymLeaderRepository;

	@Autowired
	private EliteFourMemberRepository eliteFourMemberRepository;

	@Autowired
	private TrainerService trainerService;

	@Test
	void contextLoads() {
	}

	@Test
	void loadsAllData() {
		assertEquals(5, generationRepository.count());
		assertEquals(45, pokemonRepository.count());
		assertEquals(15, pokemonRepository.findByStarterTrueOrderByIdAsc().size());
		assertEquals(40, gymLeaderRepository.count());
		assertEquals(20, eliteFourMemberRepository.count());
	}

	@Test
	void buildsImageLinks() {
		Pokemon charmander = pokemonRepository.findById(4).orElseThrow();

		assertEquals("https://img.pokemondb.net/sprites/home/normal/charmander.png", charmander.getImageUrl());
		assertEquals("https://img.pokemondb.net/sprites/home/shiny/charmander.png", charmander.getShinyImageUrl());
		assertEquals("https://play.pokemonshowdown.com/audio/cries/charmander.mp3", charmander.getCryUrl());
	}

	@Test
	void loadsTheTeams() {
		List<GymLeader> kantoLeaders = gymLeaderRepository.findByGenerationOrderByBadgeAsc(1);

		TeamPokemon geodude = kantoLeaders.get(0).getTeam().get(0);
		assertEquals("Geodude", geodude.getName());
		assertEquals(12, geodude.getLevel());
		assertEquals("Golem", geodude.getEvolutions().get(2).name());

		TeamPokemon mrMime = kantoLeaders.get(5).getTeam().get(1);
		assertEquals("https://img.pokemondb.net/sprites/home/normal/mr-mime.png", mrMime.getImageUrl());

		EliteFourMember marshal = eliteFourMemberRepository.findByGenerationOrderByPositionAsc(5).get(3);
		assertEquals("Marshal", marshal.getName());
		assertEquals("Throh", marshal.getTeam().get(0).getName());
	}

	@Test
	void loginWithTheSameName() {
		trainerService.create("Ash");

		assertEquals("Ash", trainerService.login(" ash ").getName());
		assertThrows(ResourceNotFoundException.class, () -> trainerService.login("Misty"));
		assertThrows(ResponseStatusException.class, () -> trainerService.create("ASH"));
		assertThrows(ResponseStatusException.class, () -> trainerService.create("   "));
	}

}
