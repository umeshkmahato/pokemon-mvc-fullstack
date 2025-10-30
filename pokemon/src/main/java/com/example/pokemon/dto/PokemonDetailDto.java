package com.example.pokemon.dto;

import java.util.List;

public record PokemonDetailDto(
    int id,
    String name,
    String frontImage,
    String backImage,
    List<String> types,
    String region,
    List<String> weaknesses
) {}