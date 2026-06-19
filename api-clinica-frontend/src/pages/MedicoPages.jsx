import React, { useState } from 'react';
import MedicoForm from '../components/MedicoForm';
import MedicoList from '../components/MedicoList';

export default function MedicosPage() {
  const [refresh, setRefresh] = useState(false);

  return (
    <div>
      <h1>Gestión de Médicos</h1>
      <MedicoForm onCreated={() => setRefresh(!refresh)} />
      <MedicoList key={refresh} />
    </div>
  );
}
