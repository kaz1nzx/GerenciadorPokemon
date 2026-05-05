package com.Pokemon.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Pokemon {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@NotNull
	@NotBlank
	private String nome;
	@NotNull
	@NotBlank
	private String natureza;
	@NotNull
	@NotBlank
	private String tipo;
	@NotNull
	@NotBlank
	private String evolucao;
	@NotNull
	@NotBlank
	private String fraqueza;
	@NotNull
	private int numPokedex;
	@NotNull
	private int nivel;
	@NotNull
	private int geracao;
	@NotNull
	@NotBlank
	private String experiencia;
	@NotNull
	@NotBlank
	private String habilidade;
	@NotNull
	@NotBlank
	private String hp_base;
}
