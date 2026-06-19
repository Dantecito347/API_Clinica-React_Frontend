import api from './apiClient';

export const crearEspecialidad = (payload) =>
  api.post('/especialidades', payload).then(res => res.data);

export const listarEspecialidades = () =>
  api.get('/especialidades').then(res => res.data);

export const actualizarEspecialidad = (id, payload) =>
  api.put(`/especialidades/${id}`, payload).then(res => res.data);

export const eliminarEspecialidad = (id) =>
  api.delete(`/especialidades/${id}`).then(res => res.data);
