import React, { useState } from 'react';
import { crearEspecialidad } from '../api/especialidadService';

export default function EspecialidadForm({ onCreated }) {
  const [nombre, setNombre] = useState('');

  const handleSubmit = async (e) => {
    e.preventDefault();
    const nueva = await crearEspecialidad({ nombre });
    setNombre('');
    if (onCreated) onCreated(nueva);
  };

  return (
    <form onSubmit={handleSubmit}>
      <input
        type="text"
        value={nombre}
        onChange={(e) => setNombre(e.target.value)}
        placeholder="Nombre de especialidad"
      />
      <button type="submit">Crear</button>
    </form>
  );
}
