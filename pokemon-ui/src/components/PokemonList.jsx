import React, { useEffect, useState, useRef, useCallback } from "react";
import { getPokemonList, getPokemonDetails } from "../api/pokemon.js";
import PokemonCard from "../components/PokemonCard";
import PokemonModal from "../components/PokemonModal";
import "./PokemonList.css";

export default function PokemonList() {
  const [pokemons, setPokemons] = useState([]);
  const [offset, setOffset] = useState(0);
  const [limit, setLimitt] = useState(20);
  const [loading, setLoading] = useState(false);
  const [selected, setSelected] = useState(null);
  const [hasMore, setHasMore] = useState(true);
  const observer = useRef();

  const fetchPokemons = useCallback(async () => {
    if (loading || !hasMore) return;
    setLoading(true);
    try {
      const newPokemons = await getPokemonList(offset, limit);
      console.log(newPokemons.data);
      if (newPokemons.length === 0) {
          setHasMore(false);
          return;
        }
      setPokemons((prev) => [...prev, ...newPokemons]);
      
      setOffset((prev) => prev + 20);
    } catch (err) {
      console.error("Error fetching Pokémon:", err);
    } finally {
      setLoading(false);
    }
  }, [offset, loading]);

  const lastElementRef = useCallback(
    (node) => {
      //if (loading) return;
      if (observer.current) observer.current.disconnect();
      observer.current = new IntersectionObserver((entries) => {
        if (entries[0].isIntersecting) {
          fetchPokemons();
        }
      });
      if (node) observer.current.observe(node);
    },
    [loading, fetchPokemons]
  );

  useEffect(() => {
    fetchPokemons();
  }, []);

  return (
    <div className="pokemon-list-container">
      <h1>Bolttech Pokémon List</h1>
      <div className="pokemon-grid">
        {pokemons.map((p, i) => (
          
          <div key={p.id} ref={i === pokemons.length - 1 ? lastElementRef : null}>
            <PokemonCard pokemon={p} onClick={() => setSelected(p.name)} />
          </div>
        ))}
      </div>
      {loading && <p>Loading...</p>}
      {selected && (
        <PokemonModal
          name={selected}
          onClose={() => setSelected(null)}
        />
      )}
    </div>
  );
}
