import React, { useState } from 'react';
import TurnoForm from '../components/TurnoForm';
import TurnoList from '../components/TurnoList';

export default function TurnosPage() {
  const [refresh, setRefresh] = useState(false);

  return (
    <div>
      <h1>Gestión de Turnos</h1>
      <TurnoForm onCreated={() => setRefresh(!refresh)} />
      <TurnoList key={refresh} />
    </div>
  );
}
