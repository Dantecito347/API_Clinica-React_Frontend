import React, { useState } from 'react';
import EspecialidadForm from '../components/EspecialidadForm';
import EspecialidadList from '../components/EspecialidadList';

export default function EspecialidadesPage() {
  const [refresh, setRefresh] = useState(false);

  return (
    <div>
      <h1>Gestión de Especialidades</h1>
      <EspecialidadForm onCreated={() => setRefresh(!refresh)} />
      <EspecialidadList key={refresh} />
    </div>
  );
}
