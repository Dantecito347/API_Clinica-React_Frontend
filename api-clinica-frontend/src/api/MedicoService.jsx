import api from './apiClient';

export const crearMedico = (payload) =>
  api.post('/medicos', payload).then(res => res.data);

export const listarMedicos = () =>
  api.get('/medicos').then(res => res.data);

export const actualizarMedico = (id, payload) =>
  api.put(`/medicos/${id}`, payload).then(res => res.data);

export const eliminarMedico = (id) =>
  api.delete(`/medicos/${id}`).then(res => res.data);
