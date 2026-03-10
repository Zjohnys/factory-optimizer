<script setup>
import { onMounted, reactive, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { createProduct, deleteProduct, listProducts, listRawMaterials, updateProduct } from '../services/api';

const { t } = useI18n();

const emit = defineEmits(['changed']);

const products = ref([]);
const rawMaterials = ref([]);
const editingId = ref(null);
const compositionInput = reactive({ rawMaterialCode: '', quantity: '' });
const form = reactive({
  code: '',
  name: '',
  value: '',
  composition: []
});

async function load() {
  const [productsData, materialsData] = await Promise.all([listProducts(), listRawMaterials()]);
  products.value = productsData;
  rawMaterials.value = materialsData;
}

function reset() {
  editingId.value = null;
  form.code = '';
  form.name = '';
  form.value = '';
  form.composition = [];
  compositionInput.rawMaterialCode = '';
  compositionInput.quantity = '';
}

function addComposition() {
  if (!compositionInput.rawMaterialCode || !compositionInput.quantity) {
    return;
  }

  form.composition.push({
    rawMaterialCode: compositionInput.rawMaterialCode,
    quantity: Number(compositionInput.quantity)
  });

  compositionInput.rawMaterialCode = '';
  compositionInput.quantity = '';
}

function removeComposition(index) {
  form.composition.splice(index, 1);
}

function edit(product) {
  editingId.value = product.id;
  form.code = product.code;
  form.name = product.name;
  form.value = product.value;
  form.composition = product.composition.map((item) => ({
    rawMaterialCode: item.rawMaterialCode,
    quantity: Number(item.quantity)
  }));
}

async function save() {
  const payload = {
    code: form.code,
    name: form.name,
    value: Number(form.value),
    composition: form.composition
  };

  if (editingId.value) {
    await updateProduct(editingId.value, payload);
  } else {
    await createProduct(payload);
  }

  await load();
  reset();
  emit('changed');
}

async function remove(id) {
  await deleteProduct(id);
  await load();
  emit('changed');
}

onMounted(load);
</script>

<template>
  <section class="card">
    <h2>{{ t('products') }}</h2>
    <form class="grid" @submit.prevent="save">
      <input v-model="form.code" :placeholder="t('field.code')" required />
      <input v-model="form.name" :placeholder="t('field.name')" required />
      <input v-model="form.value" type="number" step="0.01" min="0.01" :placeholder="t('field.value')" required />

      <div class="composition">
        <select v-model="compositionInput.rawMaterialCode">
          <option disabled value="">{{ t('field.rawMaterial') }}</option>
          <option v-for="material in rawMaterials" :key="material.id" :value="material.code">
            {{ material.code }} - {{ material.name }}
          </option>
        </select>
        <input v-model="compositionInput.quantity" type="number" min="0.0001" step="0.0001" :placeholder="t('field.quantity')" />
        <button type="button" class="mini" @click="addComposition">{{ t('action.add') }}</button>
      </div>

      <ul class="chips">
        <li v-for="(item, index) in form.composition" :key="`${item.rawMaterialCode}-${index}`">
          {{ item.rawMaterialCode }}: {{ item.quantity }}
          <button type="button" class="link" @click="removeComposition(index)">x</button>
        </li>
      </ul>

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
          <th>{{ t('field.value') }}</th>
          <th>{{ t('field.composition') }}</th>
          <th>{{ t('field.actions') }}</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in products" :key="item.id">
          <td>{{ item.code }}</td>
          <td>{{ item.name }}</td>
          <td>{{ item.value }}</td>
          <td>
            <span v-for="comp in item.composition" :key="`${item.id}-${comp.rawMaterialCode}`" class="tag">
              {{ comp.rawMaterialCode }}: {{ comp.quantity }}
            </span>
          </td>
          <td>
            <button class="mini" @click="edit(item)">{{ t('action.edit') }}</button>
            <button class="mini danger" @click="remove(item.id)">{{ t('action.delete') }}</button>
          </td>
        </tr>
      </tbody>
    </table>
  </section>
</template>
