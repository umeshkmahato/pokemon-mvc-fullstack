package com.example.pokemon.web;

import com.example.pokemon.dto.PokemonCardDto;
import com.example.pokemon.dto.PokemonDetailDto;
import com.example.pokemon.service.PokemonService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.List;

@RestController
@RequestMapping("/api/pokemon")
@CrossOrigin(origins = "*")
public class PokemonController {

  private final PokemonService service;

  public PokemonController(PokemonService service) {
    this.service = service;
  }

  @GetMapping
  public ResponseEntity<List<PokemonCardDto>> list(@RequestParam(defaultValue = "20") int limit) {
    return ResponseEntity.ok()
        .cacheControl(CacheControl.maxAge(Duration.ofMinutes(10)))
        .body(service.list(limit));
  }

  @GetMapping("/{name}")
  public ResponseEntity<PokemonDetailDto> byName(@PathVariable @NotBlank String name) {
    return ResponseEntity.ok()
    		.cacheControl(CacheControl.maxAge(Duration.ofMinutes(10)))
    		.body(service.byName(name));
  }
}