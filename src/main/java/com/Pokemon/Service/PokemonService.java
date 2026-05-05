package com.Pokemon.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.Pokemon.Entity.Pokemon;
import com.Pokemon.Repository.PokemonRepository;

@Service
public class PokemonService {

	private final PokemonRepository pokemonRepository;
	
	public PokemonService(PokemonRepository pokemonRepository) {
		this.pokemonRepository = pokemonRepository;
	}
	public List<Pokemon> buscarTodosPokemons() {
		return pokemonRepository.findAll();
	}
	public Pokemon buscarPokemonId(Long id) {
		Optional<Pokemon> pokemon = pokemonRepository.findById(id);
		return pokemon.orElse(null);
	}
	public Pokemon salvaPokemon (Pokemon pokemon) {
		return pokemonRepository.save(pokemon);
	}	
	public Pokemon alteraPokemon (Long id, Pokemon alteraPokemon) {
		Optional<Pokemon> existePokemon = pokemonRepository.findById(id);
		if (existePokemon.isPresent()) {
			alteraPokemon.setId(id);
			return pokemonRepository.save(alteraPokemon);
		}
		else {
			return null;
		}
	}
	public boolean apagaPokemon (Long id) {
		Optional<Pokemon> existePokemon = pokemonRepository.findById(id);
		if (existePokemon.isPresent()) {
			pokemonRepository.deleteById(id);
			return true;
		}
		else {
			return false;
		}
	}
}

