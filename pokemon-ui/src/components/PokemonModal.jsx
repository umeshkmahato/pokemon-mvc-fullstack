import React, { useEffect, useState } from "react";
import { getPokemonDetails } from "../api/pokemon";
import "./PokemonModal.css";

export default function PokemonModal({ name, onClose }) {
  const [details, setDetails] = useState(null);

  useEffect(() => {
    getPokemonDetails(name).then(setDetails);
  }, [name]);

  if (!details) return <div className="modal-backdrop"><div className="modal">Loading...</div></div>;

  return (
    <div className="modal-backdrop" onClick={onClose}>
      <div className="modal" onClick={(e) => e.stopPropagation()}>
        <button className="close-btn" onClick={onClose}>✖</button>
        <h2>{details.name}</h2>
        <div className="images">
          <img src={details.frontImage} alt="front" />
          <img src={details.backImage} alt="back" />
        </div>
        <p><strong>Type(s):</strong> {details.types.join(", ")}</p>
        <p><strong>Region:</strong> {details.region}</p>
        <p><strong>Weaknesses:</strong> {details.weaknesses.join(", ")}</p>
      </div>
    </div>
  );
}
