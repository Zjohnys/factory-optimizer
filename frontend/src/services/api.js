import axios from 'axios';

const api = axios.create({
  baseURL: 'http://localhost:8080/api'
});

export async function listRawMaterials() {
  const { data } = await api.get('/raw-materials');
  return data;
}

export async function createRawMaterial(payload) {
  const { data } = await api.post('/raw-materials', payload);
  return data;
}

export async function updateRawMaterial(id, payload) {
  const { data } = await api.put(`/raw-materials/${id}`, payload);
  return data;
}

export async function deleteRawMaterial(id) {
  await api.delete(`/raw-materials/${id}`);
}

export async function listProducts() {
  const { data } = await api.get('/products');
  return data;
}

export async function createProduct(payload) {
  const { data } = await api.post('/products', payload);
  return data;
}

export async function updateProduct(id, payload) {
  const { data } = await api.put(`/products/${id}`, payload);
  return data;
}

export async function deleteProduct(id) {
  await api.delete(`/products/${id}`);
}

export async function suggestProduction() {
  const { data } = await api.get('/optimization/suggestion');
  return data;
}
