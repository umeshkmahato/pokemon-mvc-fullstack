package com.example.pokemon.service;

import com.example.pokemon.domain.PokemonType;

import java.util.*;
import java.util.stream.Collectors;

public final class TypeMatchups {

	private static final Map<PokemonType, Set<PokemonType>> ATTACK_EFFECTIVE = Map.ofEntries(
			Map.entry(PokemonType.normal, Set.of()),
			Map.entry(PokemonType.fire, Set.of(PokemonType.grass, PokemonType.ice, PokemonType.bug, PokemonType.steel)),
			Map.entry(PokemonType.water, Set.of(PokemonType.fire, PokemonType.ground, PokemonType.rock)),
			Map.entry(PokemonType.electric, Set.of(PokemonType.water, PokemonType.flying)),
			Map.entry(PokemonType.grass, Set.of(PokemonType.water, PokemonType.ground, PokemonType.rock)),
			Map.entry(PokemonType.ice,
					Set.of(PokemonType.grass, PokemonType.ground, PokemonType.flying, PokemonType.dragon)),
			Map.entry(PokemonType.fighting,
					Set.of(PokemonType.normal, PokemonType.ice, PokemonType.rock, PokemonType.dark, PokemonType.steel)),
			Map.entry(PokemonType.poison, Set.of(PokemonType.grass, PokemonType.fairy)),
			Map.entry(PokemonType.ground,
					Set.of(PokemonType.fire, PokemonType.electric, PokemonType.poison, PokemonType.rock,
							PokemonType.steel)),
			Map.entry(PokemonType.flying, Set.of(PokemonType.grass, PokemonType.fighting, PokemonType.bug)),
			Map.entry(PokemonType.psychic, Set.of(PokemonType.fighting, PokemonType.poison)),
			Map.entry(PokemonType.bug, Set.of(PokemonType.grass, PokemonType.psychic, PokemonType.dark)),
			Map.entry(PokemonType.rock, Set.of(PokemonType.fire, PokemonType.ice, PokemonType.flying, PokemonType.bug)),
			Map.entry(PokemonType.ghost, Set.of(PokemonType.psychic, PokemonType.ghost)),
			Map.entry(PokemonType.dragon, Set.of(PokemonType.dragon)),
			Map.entry(PokemonType.dark, Set.of(PokemonType.psychic, PokemonType.ghost)),
			Map.entry(PokemonType.steel, Set.of(PokemonType.ice, PokemonType.rock, PokemonType.fairy)),
			Map.entry(PokemonType.fairy, Set.of(PokemonType.fighting, PokemonType.dragon, PokemonType.dark)));

	private static final Map<PokemonType, Set<PokemonType>> DEFENSE_RESIST = Map.ofEntries(
			Map.entry(PokemonType.normal, Set.of()),
			Map.entry(PokemonType.fire,
					Set.of(PokemonType.fire, PokemonType.grass, PokemonType.ice, PokemonType.bug, PokemonType.steel,
							PokemonType.fairy)),
			Map.entry(PokemonType.water,
					Set.of(PokemonType.fire, PokemonType.water, PokemonType.ice, PokemonType.steel)),
			Map.entry(PokemonType.electric, Set.of(PokemonType.electric, PokemonType.flying, PokemonType.steel)),
			Map.entry(PokemonType.grass,
					Set.of(PokemonType.water, PokemonType.electric, PokemonType.grass, PokemonType.ground)),
			Map.entry(PokemonType.ice, Set.of(PokemonType.ice)),
			Map.entry(PokemonType.fighting, Set.of(PokemonType.rock, PokemonType.bug, PokemonType.dark)),
			Map.entry(PokemonType.poison,
					Set.of(PokemonType.grass, PokemonType.fighting, PokemonType.poison, PokemonType.bug,
							PokemonType.fairy)),
			Map.entry(PokemonType.ground, Set.of(PokemonType.poison, PokemonType.rock)),
			Map.entry(PokemonType.flying, Set.of(PokemonType.grass, PokemonType.fighting, PokemonType.bug)),
			Map.entry(PokemonType.psychic, Set.of(PokemonType.fighting, PokemonType.psychic)),
			Map.entry(PokemonType.bug, Set.of(PokemonType.grass, PokemonType.fighting, PokemonType.ground)),
			Map.entry(PokemonType.rock,
					Set.of(PokemonType.normal, PokemonType.fire, PokemonType.poison, PokemonType.flying)),
			Map.entry(PokemonType.ghost, Set.of(PokemonType.poison, PokemonType.bug)),
			Map.entry(PokemonType.dragon,
					Set.of(PokemonType.fire, PokemonType.water, PokemonType.electric, PokemonType.grass)),
			Map.entry(PokemonType.dark, Set.of(PokemonType.ghost, PokemonType.dark)),
			Map.entry(PokemonType.steel,
					Set.of(PokemonType.normal, PokemonType.grass, PokemonType.ice, PokemonType.flying,
							PokemonType.psychic, PokemonType.bug, PokemonType.rock, PokemonType.dragon,
							PokemonType.steel, PokemonType.fairy)),
			Map.entry(PokemonType.fairy, Set.of(PokemonType.fighting, PokemonType.bug, PokemonType.dark)));

	private static final Map<PokemonType, Set<PokemonType>> DEFENSE_IMMUNE = Map.ofEntries(
			Map.entry(PokemonType.ghost, Set.of(PokemonType.normal, PokemonType.fighting)),
			Map.entry(PokemonType.ground, Set.of(PokemonType.electric)),
			Map.entry(PokemonType.flying, Set.of(PokemonType.ground)),
			Map.entry(PokemonType.dark, Set.of(PokemonType.psychic)),
			Map.entry(PokemonType.fairy, Set.of(PokemonType.dragon)),
			Map.entry(PokemonType.steel, Set.of(PokemonType.poison)), Map.entry(PokemonType.normal, Set.of()),
			Map.entry(PokemonType.fire, Set.of()), Map.entry(PokemonType.water, Set.of()),
			Map.entry(PokemonType.electric, Set.of()), Map.entry(PokemonType.grass, Set.of()),
			Map.entry(PokemonType.ice, Set.of()), Map.entry(PokemonType.fighting, Set.of()),
			Map.entry(PokemonType.poison, Set.of()), Map.entry(PokemonType.psychic, Set.of()),
			Map.entry(PokemonType.bug, Set.of()), Map.entry(PokemonType.rock, Set.of()),
			Map.entry(PokemonType.dragon, Set.of()));
	/*--------------------------------------------------*/
	// AttackingType -> map of DefendingType -> multiplier
	private static final Map<PokemonType, Map<PokemonType, Double>> CHART = build();

	private static Map<PokemonType, Map<PokemonType, Double>> build() {
		Map<PokemonType, Map<PokemonType, Double>> m = new EnumMap<>(PokemonType.class);
		for (PokemonType a : PokemonType.values())
			m.put(a, new EnumMap<>(PokemonType.class));
		// Fill only non neutral entries. Unlisted pairs imply 1.0

		put(m, PokemonType.fire,
				Map.of(PokemonType.grass, 2.0, PokemonType.ice, 2.0, PokemonType.bug, 2.0, PokemonType.steel, 2.0,
						PokemonType.water, 0.5, PokemonType.rock, 0.5, PokemonType.dragon, 0.5, PokemonType.fire, 0.5));
		put(m, PokemonType.water, Map.of(PokemonType.fire, 2.0, PokemonType.rock, 2.0, PokemonType.ground, 2.0,
				PokemonType.water, 0.5, PokemonType.grass, 0.5, PokemonType.dragon, 0.5));
		put(m, PokemonType.electric, Map.of(PokemonType.water, 2.0, PokemonType.flying, 2.0, PokemonType.grass, 0.5,
				PokemonType.electric, 0.5, PokemonType.dragon, 0.5, PokemonType.ground, 0.0));
		put(m, PokemonType.grass,
				Map.of(PokemonType.water, 2.0, PokemonType.ground, 2.0, PokemonType.rock, 2.0, PokemonType.fire, 0.5,
						PokemonType.grass, 0.5, PokemonType.poison, 0.5, PokemonType.flying, 0.5, PokemonType.bug, 0.5,
						PokemonType.dragon, 0.5, PokemonType.steel, 0.5));
		put(m, PokemonType.ice,
				Map.of(PokemonType.grass, 2.0, PokemonType.ground, 2.0, PokemonType.flying, 2.0, PokemonType.dragon,
						2.0, PokemonType.fire, 0.5, PokemonType.water, 0.5, PokemonType.ice, 0.5, PokemonType.steel,
						0.5));
		 put(m, PokemonType.fighting,
				 Map.of(
			        PokemonType.normal, 2.0, PokemonType.ice, 2.0, PokemonType.rock, 2.0, PokemonType.dark, 2.0, PokemonType.steel, 2.0,
			        PokemonType.poison, 0.5, PokemonType.flying, 0.5, PokemonType.psychic, 0.5, PokemonType.fairy, 0.5,
			        PokemonType.ghost, 0.0
			    ));
		
		put(m, PokemonType.poison, Map.of(PokemonType.grass, 2.0, PokemonType.fairy, 2.0, PokemonType.poison, 0.5,
				PokemonType.ground, 0.5, PokemonType.rock, 0.5, PokemonType.ghost, 0.5, PokemonType.steel, 0.0));
		put(m, PokemonType.ground,
				Map.of(PokemonType.fire, 2.0, PokemonType.electric, 2.0, PokemonType.poison, 2.0, PokemonType.rock, 2.0,
						PokemonType.steel, 2.0, PokemonType.grass, 0.5, PokemonType.bug, 0.5, PokemonType.flying, 0.0));
		put(m, PokemonType.flying, Map.of(PokemonType.grass, 2.0, PokemonType.fighting, 2.0, PokemonType.bug, 2.0,
				PokemonType.electric, 0.5, PokemonType.rock, 0.5, PokemonType.steel, 0.5));
		put(m, PokemonType.psychic, Map.of(PokemonType.fighting, 2.0, PokemonType.poison, 2.0, PokemonType.psychic, 0.5,
				PokemonType.steel, 0.5, PokemonType.dark, 0.0));
		put(m, PokemonType.bug,
				Map.of(PokemonType.grass, 2.0, PokemonType.psychic, 2.0, PokemonType.dark, 2.0, PokemonType.fire, 0.5,
						PokemonType.fighting, 0.5, PokemonType.poison, 0.5, PokemonType.flying, 0.5, PokemonType.ghost,
						0.5, PokemonType.steel, 0.5, PokemonType.fairy, 0.5));
		put(m, PokemonType.rock, Map.of(PokemonType.fire, 2.0, PokemonType.ice, 2.0, PokemonType.flying, 2.0,
				PokemonType.bug, 2.0, PokemonType.fighting, 0.5, PokemonType.ground, 0.5, PokemonType.steel, 0.5));
		put(m, PokemonType.ghost, Map.of(PokemonType.psychic, 2.0, PokemonType.ghost, 2.0, PokemonType.dark, 0.5,
				PokemonType.normal, 0.0));
		put(m, PokemonType.dragon, Map.of(PokemonType.dragon, 2.0, PokemonType.steel, 0.5, PokemonType.fairy, 0.0));
		put(m, PokemonType.dark, Map.of(PokemonType.psychic, 2.0, PokemonType.ghost, 2.0, PokemonType.fighting, 0.5,
				PokemonType.dark, 0.5, PokemonType.fairy, 0.5));
		put(m, PokemonType.steel, Map.of(PokemonType.ice, 2.0, PokemonType.rock, 2.0, PokemonType.fairy, 2.0,
				PokemonType.fire, 0.5, PokemonType.water, 0.5, PokemonType.electric, 0.5, PokemonType.steel, 0.5));
		put(m, PokemonType.fairy, Map.of(PokemonType.fighting, 2.0, PokemonType.dragon, 2.0, PokemonType.dark, 2.0,
				PokemonType.fire, 0.5, PokemonType.poison, 0.5, PokemonType.steel, 0.5));
		return m;
	}

	private static void put(Map<PokemonType, Map<PokemonType, Double>> m, PokemonType atk,
			Map<PokemonType, Double> entries) {
		m.get(atk).putAll(entries);
	}

	public static double effectiveness(PokemonType attack, PokemonType defend) {
		return CHART.getOrDefault(attack, Map.of()).getOrDefault(defend, 1.0);
	}

	// Given one or two defending types compute overall weaknesses
	public static Map<PokemonType, Double> weaknesses(Set<PokemonType> defending) {
		Map<PokemonType, Double> result = new EnumMap<>(PokemonType.class);
		for (PokemonType atk : PokemonType.values()) {
			double mult = 1.0;
			for (PokemonType def : defending) {
				mult *= effectiveness(atk, def);
			}
			if (mult > 1.0)
				result.put(atk, mult);
		}
		return result;
	}

	/*--------------------------------------------------*/
	public static List<PokemonType> computeWeaknesses(List<PokemonType> types) {
		Map<PokemonType, Double> mult = new EnumMap<>(PokemonType.class);
		for (PokemonType atk : PokemonType.values())
			mult.put(atk, 1.0);

		for (PokemonType def : types) {
			// attacks that this defense resists
			for (PokemonType r : DEFENSE_RESIST.getOrDefault(def, Set.of())) {
				mult.put(r, mult.get(r) * 0.5);
			}
			// attacks that this defense is immune to
			for (PokemonType i : DEFENSE_IMMUNE.getOrDefault(def, Set.of())) {
				mult.put(i, 0.0);
			}
			// infer weaknesses by checking attacks that are effective against this defense
			for (PokemonType atk : PokemonType.values()) {
				if (ATTACK_EFFECTIVE.getOrDefault(atk, Set.of()).contains(def)) {
					mult.put(atk, mult.get(atk) * 2.0);
				}
			}
		}
		return mult.entrySet().stream().filter(e -> e.getValue() > 1.0).sorted(Map.Entry.comparingByKey())
				.map(Map.Entry::getKey).collect(Collectors.toList());
	}

	private TypeMatchups() {
	}
}