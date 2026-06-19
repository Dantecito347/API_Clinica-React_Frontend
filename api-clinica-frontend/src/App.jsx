import { useState } from 'react'
import EspecialidadPages from './pages/EspecialidadPages';
import MedicoPages from './pages/MedicosPages';
import PacientePages from './pages/PacientePages';
import TurnoPages from './pages/TurnoPages';

function App() {
  const [refresh, setRefresh] = useState(false);

  return (
    <div>
      <h1>Gestión Clinica</h1>
       <h2>Especialidades</h2>
      <EspecialidadPages />
      <hr />
      <MedicoPages />
      <hr/>
      <PacientePages />
      <hr/>
      <TurnoPages />
    </div>
  );
}

export default App;