<script setup>
import { onMounted, reactive, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { createRawMaterial, deleteRawMaterial, listRawMaterials, updateRawMaterial } from '../services/api';

const { t } = useI18n();

const emit = defineEmits(['changed']);

const items = ref([]);
const editingId = ref(null);
const form = reactive({
  code: '',
  name: '',
  stockQuantity: '',
  unit: ''
});

async function load() {
  items.value = await listRawMaterials();
}

function reset() {
  editingId.value = null;
  form.code = '';
  form.name = '';
  form.stockQuantity = '';
  form.unit = '';
}

function edit(item) {
  editingId.value = item.id;
  form.code = item.code;
  form.name = item.name;
  form.stockQuantity = item.stockQuantity;
  form.unit = item.unit;
}

async function save() {
  const payload = {
    code: form.code,
    name: form.name,
    stockQuantity: Number(form.stockQuantity),
    unit: form.unit
  };

  if (editingId.value) {
    await updateRawMaterial(editingId.value, payload);
  } else {
    await createRawMaterial(payload);
  }

  await load();
  reset();
  emit('changed');
}

async function remove(id) {
  await deleteRawMaterial(id);
  await load();
  emit('changed');
}

onMounted(load);
</script>

<template>
  <section class="card">
    <h2>{{ t('materials') }}</h2>
    <form class="grid" @submit.prevent="save">
      <input v-model="form.code" :placeholder="t('field.code')" required />
      <input v-model="form.name" :placeholder="t('field.name')" required />
      <input v-model="form.stockQuantity" type="number" min="0" step="0.01" :placeholder="t('field.stock')" required />
      <input v-model="form.unit" :placeholder="t('field.unit')" required />
      <div class="actions">
        <button type="submit">{{ editingId ? t('action.update') : t('action.create') }}</button>
        <button type="button" class="ghost" @click="reset">{{ t('action.clear') }}</button>
      </div>
    </form>

    <table>
      <thead>
        <tr>
          <th>{{ t('field.code') }}</th>
          <th>{{ t('field.name') }}</th>
          <th>{{ t('field.stock') }}</th>
          <th>{{ t('field.unit') }}</th>
          <th>{{ t('field.actions') }}</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in items" :key="item.id">
          <td>{{ item.code }}</td>
          <td>{{ item.name }}</td>
          <td>{{ item.stockQuantity }}</td>
          <td>{{ item.unit }}</td>
          <td>
            <button class="mini" @click="edit(item)">{{ t('action.edit') }}</button>
            <button class="mini danger" @click="remove(item.id)">{{ t('action.delete') }}</button>
          </td>
        </tr>
      </tbody>
    </table>
  </section>
</template>
