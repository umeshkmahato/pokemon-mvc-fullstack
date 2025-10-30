import axios from "axios";

const API_BASE = "http://localhost:8080/api";

export async function getPokemonList(offset = 0, limit = 20) {
  const response = await axios.get(`${API_BASE}/pokemon?offset=${offset}&limit=${limit}`);
  //const results = response.data.results;

      return response.data
    
}

export async function getPokemonDetails(name) {
  const res = await axios.get(`${API_BASE}/pokemon/${name}`);
  
 return res.data;
 
}
 
