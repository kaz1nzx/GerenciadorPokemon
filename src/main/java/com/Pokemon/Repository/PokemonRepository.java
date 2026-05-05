package com.Pokemon.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Pokemon.Entity.Pokemon;

public interface PokemonRepository extends JpaRepository<Pokemon, Long> {

}
