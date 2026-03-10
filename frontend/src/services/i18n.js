import { createI18n } from 'vue-i18n';

const messages = {
  en: {
    title: 'Industrial Production Optimizer',
    subtitle: 'Track stock, manage products, and maximize immediate sales value.',
    materials: 'Raw Materials',
    products: 'Products',
    suggestion: 'Production Suggestion',
    refresh: 'Refresh',
    generate: 'Generate Suggestion',
    field: {
      code: 'Code',
      name: 'Name',
      stock: 'Stock',
      unit: 'Unit',
      value: 'Value',
      composition: 'Composition',
      rawMaterial: 'Raw material',
      quantity: 'Quantity',
      actions: 'Actions'
    },
    action: {
      create: 'Create',
      update: 'Update',
      edit: 'Edit',
      delete: 'Delete',
      clear: 'Clear',
      add: 'Add'
    },
    suggestion_col: {
      product: 'Product',
      quantity: 'Quantity',
      unitValue: 'Unit Value',
      total: 'Total'
    },
    total: 'Total Suggested Value'
  },
  pt: {
    title: 'Otimizador de Producao Industrial',
    subtitle: 'Controle estoque, gerencie produtos e maximize o valor de venda imediato.',
    materials: 'Materias-Primas',
    products: 'Produtos',
    suggestion: 'Sugestao de Producao',
    refresh: 'Atualizar',
    generate: 'Gerar Sugestao',
    field: {
      code: 'Codigo',
      name: 'Nome',
      stock: 'Estoque',
      unit: 'Unidade',
      value: 'Valor',
      composition: 'Composicao',
      rawMaterial: 'Materia-prima',
      quantity: 'Quantidade',
      actions: 'Acoes'
    },
    action: {
      create: 'Cadastrar',
      update: 'Atualizar',
      edit: 'Editar',
      delete: 'Excluir',
      clear: 'Limpar',
      add: 'Adicionar'
    },
    suggestion_col: {
      product: 'Produto',
      quantity: 'Quantidade',
      unitValue: 'Valor Unitario',
      total: 'Total'
    },
    total: 'Valor Total Sugerido'
  }
};

export default createI18n({
  legacy: false,
  locale: 'pt',
  fallbackLocale: 'en',
  messages
});
