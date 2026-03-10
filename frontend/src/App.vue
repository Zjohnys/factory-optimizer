<script setup>
import { useI18n } from 'vue-i18n';
import OptimizationPanel from './components/OptimizationPanel.vue';
import ProductsPanel from './components/ProductsPanel.vue';
import RawMaterialsPanel from './components/RawMaterialsPanel.vue';

const { locale, t } = useI18n();

function switchLocale() {
  locale.value = locale.value === 'pt' ? 'en' : 'pt';
}
</script>

<template>
  <main class="shell">
    <header class="hero">
      <div>
        <h1>{{ t('title') }}</h1>
        <p>{{ t('subtitle') }}</p>
      </div>
      <button class="language" @click="switchLocale">{{ locale.toUpperCase() }}</button>
    </header>

    <section class="grid-layout">
      <RawMaterialsPanel />
      <ProductsPanel />
    </section>

    <OptimizationPanel />
  </main>
</template>

<style>
:root {
  --bg: #f4efe7;
  --ink: #1f2d2d;
  --card: #fffaf2;
  --line: #ded1be;
  --primary: #005f73;
  --primary-dark: #0a4a58;
  --accent: #d97706;
  --danger: #b91c1c;
}

* {
  box-sizing: border-box;
}

body {
  margin: 0;
  font-family: 'Sora', sans-serif;
  color: var(--ink);
  background:
    radial-gradient(circle at 15% 20%, #f9dcc4 0%, transparent 35%),
    radial-gradient(circle at 85% 10%, #c4f1f9 0%, transparent 32%),
    var(--bg);
}

h1, h2 {
  font-family: 'Space Grotesk', sans-serif;
  letter-spacing: 0.02em;
}

.shell {
  width: min(1200px, 92vw);
  margin: 2rem auto 3rem;
  display: grid;
  gap: 1.4rem;
}

.hero {
  background: linear-gradient(125deg, #fffaf2 0%, #fcecd7 48%, #e6f6f9 100%);
  border: 1px solid var(--line);
  border-radius: 18px;
  padding: 1.4rem;
  display: flex;
  justify-content: space-between;
  align-items: center;
  animation: fade-in 500ms ease;
}

.language {
  width: 58px;
  font-weight: 700;
}

.grid-layout {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 1.2rem;
}

.card {
  background: var(--card);
  border: 1px solid var(--line);
  border-radius: 16px;
  padding: 1rem;
  animation: slide-up 420ms ease;
}

.card.accent {
  background: linear-gradient(180deg, #fff7ed, #fffaf2);
}

.grid {
  display: grid;
  gap: 0.6rem;
  margin-bottom: 1rem;
}

input, select {
  border: 1px solid #cfc3b3;
  border-radius: 10px;
  padding: 0.58rem 0.72rem;
  background: white;
  font-family: inherit;
}

button {
  border: none;
  border-radius: 10px;
  padding: 0.55rem 0.75rem;
  background: var(--primary);
  color: white;
  cursor: pointer;
  font-weight: 600;
}

button:hover {
  background: var(--primary-dark);
}

button.ghost {
  background: #e7e0d7;
  color: #36454f;
}

button.mini {
  padding: 0.35rem 0.5rem;
  margin-right: 0.35rem;
}

button.danger {
  background: var(--danger);
}

.actions {
  display: flex;
  gap: 0.5rem;
}

.composition {
  display: grid;
  grid-template-columns: 1fr 1fr auto;
  gap: 0.5rem;
}

.chips {
  display: flex;
  flex-wrap: wrap;
  gap: 0.35rem;
  padding-left: 0;
  margin: 0.25rem 0 0.6rem;
}

.chips li {
  list-style: none;
  background: #efe5d8;
  border-radius: 999px;
  padding: 0.3rem 0.65rem;
}

button.link {
  background: transparent;
  color: #7a1f1f;
  padding: 0;
  margin-left: 0.4rem;
}

table {
  width: 100%;
  border-collapse: collapse;
}

th, td {
  text-align: left;
  border-bottom: 1px solid #e4d6c3;
  padding: 0.5rem 0.3rem;
  vertical-align: top;
}

.tag {
  display: inline-block;
  background: #e9f7fa;
  border: 1px solid #c6e4ea;
  border-radius: 12px;
  padding: 0.2rem 0.5rem;
  margin: 0.1rem;
  font-size: 0.82rem;
}

.headline {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.total {
  font-size: 1.1rem;
  font-weight: 700;
  color: var(--accent);
}

@keyframes fade-in {
  from { opacity: 0; transform: translateY(-8px); }
  to { opacity: 1; transform: translateY(0); }
}

@keyframes slide-up {
  from { opacity: 0; transform: translateY(8px); }
  to { opacity: 1; transform: translateY(0); }
}

@media (max-width: 940px) {
  .grid-layout {
    grid-template-columns: 1fr;
  }

  .composition {
    grid-template-columns: 1fr;
  }
}
</style>
