import React, { useEffect, useState } from "react";
import axios from "axios";

function App() {

  const [characters, setCharacters] = useState([]);
  const [name, setName] = useState("");

  const loadCharacters = async () => {
    const response = await axios.get("http://localhost:8080/api/characters");
    setCharacters(response.data);
  };

  const createCharacter = async () => {
    await axios.post("http://localhost:8080/api/characters", {
      name: name,
      franchise: "Disney",
      powerLevel: 100
    });

    setName("");
    loadCharacters();
  };

  useEffect(() => {
    loadCharacters();
  }, []);

  return (
    <div style={{ padding: 20 }}>
      <h1>Disney Infinity Database</h1>

      <input
        value={name}
        onChange={(e) => setName(e.target.value)}
        placeholder="Character name"
      />

      <button onClick={createCharacter}>
        Add Character
      </button>

      <ul>
        {characters.map(c => (
          <li key={c.id}>
            {c.name} - {c.franchise}
          </li>
        ))}
      </ul>
    </div>
  );
}

export default App;
