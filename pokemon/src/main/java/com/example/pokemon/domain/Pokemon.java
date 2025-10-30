package com.example.pokemon.domain;

import java.util.List;

public record Pokemon(
    int id,
    String name,
    String frontImage,
    String backImage,
    List<PokemonType> types,
    String region,
    List<PokemonType> weaknesses
) {}