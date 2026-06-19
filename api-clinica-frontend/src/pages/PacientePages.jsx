import React, { useState } from 'react';
import PacienteForm from '../components/PacienteForm';
import PacienteList from '../components/PacienteList';

export default function PacientesPage() {
  const [refresh, setRefresh] = useState(false);

  return (
    <div>
      <h1>Gestión de Pacientes</h1>
      <PacienteForm onCreated={() => setRefresh(!refresh)} />
      <PacienteList key={refresh} />
    </div>
  );
}
