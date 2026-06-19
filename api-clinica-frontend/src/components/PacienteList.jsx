import React, { useEffect, useState } from 'react';
import { listarPacientes, eliminarPaciente } from '../api/PacienteService';

export default function PacienteList() {
  const [items, setItems] = useState([]);

  useEffect(() => {
    listarPacientes().then(setItems).catch(console.error);
  }, []);

  const handleDelete = async (id) => {
    await eliminarPaciente(id);
    setItems(items.filter(i => i.id !== id));
  };

  return (
    <div>
      <h2>Pacientes</h2>
      <ul>
        {items.map(p => (
          <li key={p.id}>
            {p.nombre} {p.apellido} - DNI: {p.dni}
            <button onClick={() => handleDelete(p.id)}>Eliminar</button>
          </li>
        ))}
      </ul>
    </div>
  );
}
