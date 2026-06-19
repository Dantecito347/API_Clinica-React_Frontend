import React, { useState } from 'react';
import { crearTurno } from '../api/TurnoService';

export default function TurnoForm({ onCreated }) {
  const [fechaHora, setFechaHora] = useState('');
  const [estado, setEstado] = useState('Pendiente');
  const [pacienteId, setPacienteId] = useState('');
  const [medicoId, setMedicoId] = useState('');

  const handleSubmit = async (e) => {
    e.preventDefault();
    const nuevo = await crearTurno({ fechaHora, estado, pacienteId, medicoId });
    setFechaHora('');
    setEstado('Pendiente');
    setPacienteId('');
    setMedicoId('');
    if (onCreated) onCreated(nuevo);
  };

  return (
    <form onSubmit={handleSubmit}>
      <input
        type="datetime-local"
        value={fechaHora}
        onChange={(e) => setFechaHora(e.target.value)}
      />
      <select value={estado} onChange={(e) => setEstado(e.target.value)}>
        <option value="Pendiente">Pendiente</option>
        <option value="Confirmado">Confirmado</option>
        <option value="Cancelado">Cancelado</option>
      </select>
      <input
        type="text"
        value={pacienteId}
        onChange={(e) => setPacienteId(e.target.value)}
        placeholder="ID Paciente"
      />
      <input
        type="text"
        value={medicoId}
        onChange={(e) => setMedicoId(e.target.value)}
        placeholder="ID Médico"
      />
      <button type="submit">Crear Turno</button>
    </form>
  );
}
