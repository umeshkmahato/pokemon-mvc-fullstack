package com.example.pokemon.dto;

import java.util.List;

public record PokemonCardDto(
    int id,
    String name,
    String image,
    List<String> types,
    List<String> weaknesses
) {}