package com.example.pokemon.service;

import com.example.pokemon.domain.Pokemon;
import com.example.pokemon.domain.PokemonType;
import com.example.pokemon.dto.PokemonCardDto;
import com.example.pokemon.dto.PokemonDetailDto;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class PokemonService {

  private final PokeApiClient client;
  private final int prefetchLimit;

  public PokemonService(PokeApiClient client,
                        @Value("${pokeapi.prefetch.limit:20}") int prefetchLimit) {
    this.client = client;
    this.prefetchLimit = prefetchLimit;
  }

  @Cacheable("pokemonList")
  public List<PokemonCardDto> list(int limit) {
    List<Map<String, Object>> base = client.listPokemon(limit);
    System.out.println("List of "+limit+" From URL..");
    return base.parallelStream().map(entry -> {
      JsonNode node = client.fetch((String) entry.get("url"));
      int id = node.get("id").asInt();
      String name = node.get("name").asText();
      String image = node.get("sprites").get("front_default").asText(null);
      List<PokemonType> types = readTypes(node);
      List<String> weaknesses = TypeMatchups.computeWeaknesses(types).stream().map(Enum::name).toList();
      return new PokemonCardDto(id, name, image, types.stream().map(Enum::name).toList(), weaknesses);
    }).sorted(Comparator.comparing(PokemonCardDto::name)).toList();
  }

  @Cacheable(value = "pokemonByName", key = "#name")
  public PokemonDetailDto byName(String name) {
    JsonNode node = client.fetch("https://pokeapi.co/api/v2/pokemon/" + name.toLowerCase());
    System.out.println("from URL..");
    int id = node.get("id").asInt();
    List<PokemonType> types = readTypes(node);
    List<String> weaknesses = TypeMatchups.computeWeaknesses(types).stream().map(Enum::name).toList();
    String region = "Unknown";
    String front = node.get("sprites").get("front_default").asText(null);
    String back = node.get("sprites").get("back_default").asText(null);
    return new PokemonDetailDto(id, node.get("name").asText(), front, back,
        types.stream().map(Enum::name).toList(), region, weaknesses);
  }

  private static List<PokemonType> readTypes(JsonNode node) {
    List<PokemonType> types = new ArrayList<>();
    for (JsonNode t : node.get("types")) {
      types.add(PokemonType.valueOf(t.get("type").get("name").asText()));
    }
    return types;
  }
}