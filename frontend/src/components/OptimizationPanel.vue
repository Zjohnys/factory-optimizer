<script setup>
import { ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { suggestProduction } from '../services/api';

const { t } = useI18n();

const suggestion = ref({ items: [], totalValue: 0 });

async function calculate() {
  suggestion.value = await suggestProduction();
}
</script>

<template>
  <section class="card accent">
    <div class="headline">
      <h2>{{ t('suggestion') }}</h2>
      <button @click="calculate">{{ t('generate') }}</button>
    </div>

    <table>
      <thead>
        <tr>
          <th>{{ t('suggestion_col.product') }}</th>
          <th>{{ t('suggestion_col.quantity') }}</th>
          <th>{{ t('suggestion_col.unitValue') }}</th>
          <th>{{ t('suggestion_col.total') }}</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in suggestion.items" :key="item.productCode">
          <td>{{ item.productCode }} - {{ item.productName }}</td>
          <td>{{ item.quantity }}</td>
          <td>{{ Number(item.unitValue).toFixed(2) }}</td>
          <td>{{ Number(item.totalValue).toFixed(2) }}</td>
        </tr>
      </tbody>
    </table>

    <p class="total">{{ t('total') }}: {{ Number(suggestion.totalValue || 0).toFixed(2) }}</p>
  </section>
</template>
