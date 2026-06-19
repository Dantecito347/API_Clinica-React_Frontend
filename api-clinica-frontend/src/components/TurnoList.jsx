import React, { useEffect, useState } from 'react';
import { listarTurnos, eliminarTurno } from '../api/TurnoService';

export default function TurnoList() {
  const [items, setItems] = useState([]);

  useEffect(() => {
    listarTurnos().then(setItems).catch(console.error);
  }, []);

  const handleDelete = async (id) => {
    await eliminarTurno(id);
    setItems(items.filter(i => i.id !== id));
  };

  return (
    <div>
      <h2>Turnos</h2>
      <ul>
        {items.map(t => (
          <li key={t.id}>
            {new Date(t.fechaHora).toLocaleString()} - Estado: {t.estado}  
            Paciente: {t.pacienteNombre} - Médico: {t.medicoNombre}
            <button onClick={() => handleDelete(t.id)}>Cancelar</button>
          </li>
        ))}
      </ul>
    </div>
  );
}
