import React, { useEffect, useState } from 'react';
import { listarMedicos, eliminarMedico } from '../api/MedicoService';

export default function MedicoList() {
  const [items, setItems] = useState([]);

  useEffect(() => {
    listarMedicos().then(setItems).catch(console.error);
  }, []);

  const handleDelete = async (id) => {
    await eliminarMedico(id);
    setItems(items.filter(i => i.id !== id));
  };

  return (
    <div>
      <h2>Médicos</h2>
      <ul>
        {items.map(m => (
          <li key={m.id}>
            {m.nombre} {m.apellido} - Matrícula: {m.matricula}
            <button onClick={() => handleDelete(m.id)}>Eliminar</button>
          </li>
        ))}
      </ul>
    </div>
  );
}
