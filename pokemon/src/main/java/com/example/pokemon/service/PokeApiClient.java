package com.example.pokemon.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.*;

@Component
public class PokeApiClient {
  private final String baseUrl;
  private final ObjectMapper om = new ObjectMapper();

  public PokeApiClient(@Value("${pokeapi.base-url}") String baseUrl) {
    this.baseUrl = baseUrl;
  }

  public List<Map<String, Object>> listPokemon(int limit) {
	int offset= limit>20?limit-20:0;
    String url = baseUrl + "/pokemon?limit=" + limit + "&offset=" + offset;
    return get(url).path("results").findValuesAsText("url").stream()
        .map(u -> Map.<String, Object>of("url", u))
        .toList();
  }

  public JsonNode fetch(String url) {
    return get(url);
  }

  private JsonNode get(String url) {
    try (CloseableHttpClient client = HttpClients.createDefault()) {
      ClassicHttpResponse res = (ClassicHttpResponse) client.execute(new HttpGet(url));
      try (InputStream in = res.getEntity().getContent()) {
        return om.readTree(in);
      }
    } catch (Exception e) {
      throw new RuntimeException("PokeAPI call failed " + url, e);
    }
  }
}