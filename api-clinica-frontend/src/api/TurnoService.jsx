import api from './apiClient';

export const crearTurno = (payload) =>
  api.post('/turnos', payload).then(res => res.data);

export const listarTurnos = () =>
  api.get('/turnos').then(res => res.data);

export const turnosConfirmadosPorMedico = (medicoId) =>
  api.get(`/turnos/confirmados/${medicoId}`).then(res => res.data);

export const actualizarTurno = (id, payload) =>
  api.put(`/turnos/${id}`, payload).then(res => res.data);

export const cancelarTurno = (id) =>
  api.delete(`/turnos/${id}`).then(res => res.data);
