package com.Pokemon.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Pokemon.Entity.Pokemon;
import com.Pokemon.Service.PokemonService;

import jakarta.validation.Valid;

@RestController
@RequestMapping ("/pokemons")
public class PokemonController {
	
	private PokemonService pokemonService;
	
	public PokemonController(PokemonService pokemonService) {
		this.pokemonService = pokemonService;
	}
	@GetMapping("/{id}")
	public ResponseEntity<Pokemon> buscaPokemonId (@PathVariable Long id) {
		Pokemon pokemon = pokemonService.buscarPokemonId(id);
		if (pokemon != null) {
			return ResponseEntity.ok(pokemon);
		}
		else {
			return ResponseEntity.notFound().build();
		}
	}
	@GetMapping 
	public ResponseEntity<List<Pokemon>> buscaTodosPokemons() {
		List<Pokemon> pokemons = pokemonService.buscarTodosPokemons();
		return ResponseEntity.ok(pokemons);
	}
	@PostMapping
	public ResponseEntity<Pokemon> salvaPokemon(@RequestBody @Valid Pokemon pokemon) {
		Pokemon salvaPokemon = pokemonService.salvaPokemon(pokemon);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvaPokemon);
	}
	@PutMapping ("/{id}")
	public ResponseEntity<Pokemon> alteraPokemon(@PathVariable Long id, @RequestBody @Valid Pokemon pokemon) {
		Pokemon alteraPokemon = pokemonService.alteraPokemon(id, pokemon);
		if (alteraPokemon != null) {
			return ResponseEntity.ok(pokemon);
		}
		else {
			return ResponseEntity.notFound().build();
		}
		
		
	}
	@DeleteMapping
	public ResponseEntity<Pokemon> apagaPokemon (@PathVariable Long id) {
		boolean apagar = pokemonService.apagaPokemon(id);
		if (apagar) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}
		else {
			return ResponseEntity.notFound().build();
		}
	}
}
