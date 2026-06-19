import React, { useState } from 'react';
import { crearMedico } from '../api/MedicoService';

export default function MedicoForm({ onCreated }) {
  const [nombre, setNombre] = useState('');
  const [apellido, setApellido] = useState('');
  const [matricula, setMatricula] = useState('');

  const handleSubmit = async (e) => {
    e.preventDefault();
    const nuevo = await crearMedico({ nombre, apellido, matricula });
    setNombre('');
    setApellido('');
    setMatricula('');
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
        value={matricula}
        onChange={(e) => setMatricula(e.target.value)}
        placeholder="Matrícula"
      />
      <button type="submit">Crear Médico</button>
    </form>
  );
}
