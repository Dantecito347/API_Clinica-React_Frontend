import api from './apiClient';

export const crearPaciente = (payload) =>
  api.post('/pacientes', payload).then(res => res.data);

export const listarPacientes = () =>
  api.get('/pacientes').then(res => res.data);

export const buscarPacientePorDni = (dni) =>
  api.get(`/pacientes/dni/${dni}`).then(res => res.data);

export const actualizarPaciente = (id, payload) =>
  api.put(`/pacientes/${id}`, payload).then(res => res.data);

export const eliminarPaciente = (id) =>
  api.delete(`/pacientes/${id}`).then(res => res.data);
