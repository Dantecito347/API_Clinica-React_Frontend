import React, { useEffect, useState } from 'react';
import { listarEspecialidades, eliminarEspecialidad } from '../api/especialidadService';

export default function EspecialidadList() {
  const [items, setItems] = useState([]);

  useEffect(() => {
    listarEspecialidades().then(setItems).catch(console.error);
  }, []);

  const handleDelete = async (id) => {
    await eliminarEspecialidad(id);
    setItems(items.filter(i => i.id !== id));
  };

  return (
    <div>
      <h2>Especialidades</h2>
      <ul>
        {items.map(e => (
          <li key={e.id}>
            {e.nombre}
            <button onClick={() => handleDelete(e.id)}>Eliminar</button>
          </li>
        ))}
      </ul>
    </div>
  );
}
