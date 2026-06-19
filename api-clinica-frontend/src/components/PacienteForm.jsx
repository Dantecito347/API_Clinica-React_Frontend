import React, { useState } from 'react';
import { crearPaciente } from '../api/PacienteService';

export default function PacienteForm({ onCreated }) {
  const [nombre, setNombre] = useState('');
  const [apellido, setApellido] = useState('');
  const [dni, setDni] = useState('');

  const handleSubmit = async (e) => {
    e.preventDefault();
    const nuevo = await crearPaciente({ nombre, apellido, dni });
    setNombre('');
    setApellido('');
    setDni('');
    if (onCreated) onCreated(nuevo);
  };

  return (
    <form onSubmit={handleSubmit}>
      <input
        type="text"
        value={nombre}
        onChange={(e) => setNombre(e.target.value)}
        placeholder="Nombre"
      />
      <input
        type="text"
        value={apellido}
        onChange={(e) => setApellido(e.target.value)}
        placeholder="Apellido"
      />
      <input
        type="text"
        value={dni}
        onChange={(e) => setDni(e.target.value)}
        placeholder="DNI"
      />
      <button type="submit">Crear Paciente</button>
    </form>
  );
}
