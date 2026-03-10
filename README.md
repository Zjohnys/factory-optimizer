# Factory Optimizer

Aplicação para gerenciamento de insumos e otimização de produção industrial.

- **Back-end:** Java 17 + Spring Boot 3
- **Front-end:** Vue 3 + Vite
- **Banco de Dados:** H2 (relacional, em memória)

---

## Pré-requisitos

| Ferramenta | Versão mínima |
|---|---|
| Java (JDK) | 17 |
| Maven | 3.8+ |
| Node.js | 18+ |
| npm | 9+ |

---

## Como rodar localmente

### 1. Clone o repositório

```bash
git clone https://github.com/johnmaikelima/gupy-factory-optimizer.git
cd gupy-factory-optimizer
```

### 2. Suba o Back-end

```bash
cd backend
mvn spring-boot:run
```

A API ficará disponível em **http://localhost:8080**

> Console H2 acessível em: http://localhost:8080/h2-console  
> JDBC URL: `jdbc:h2:mem:factorydb` | User: `sa` | Password: `sa`

### 3. Suba o Front-end

Em um novo terminal:

```bash
cd frontend
npm install
npm run dev
```

A interface ficará disponível em **http://localhost:5173**

---

## Endpoints da API

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/api/raw-materials` | Lista matérias-primas |
| POST | `/api/raw-materials` | Cadastra matéria-prima |
| PUT | `/api/raw-materials/{id}` | Atualiza matéria-prima |
| DELETE | `/api/raw-materials/{id}` | Remove matéria-prima |
| GET | `/api/products` | Lista produtos |
| POST | `/api/products` | Cadastra produto |
| PUT | `/api/products/{id}` | Atualiza produto |
| DELETE | `/api/products/{id}` | Remove produto |
| GET | `/api/optimization/suggestion` | Sugestão de produção otimizada |

---

## Executar os testes

### Back-end

```bash
cd backend
mvn test
```

### Front-end

```bash
cd frontend
npm run test
```

---

## Algoritmo de Otimização

O sistema resolve o seguinte problema: dado o estoque atual, quais produtos fabricar para obter o **maior valor total de venda**?

- Utiliza busca exata (branch-and-bound) explorando todas as combinações possíveis de produção.
- Quando dois produtos disputam a mesma matéria-prima, o algoritmo encontra o plano global ótimo — não apenas o ótimo local por produto.
- Em caso de empate no valor total, prioriza os produtos de maior valor unitário.

---

## Estrutura do Projeto

```
gupy-factory-optimizer/
├── backend/
│   └── src/
│       ├── main/java/com/gupy/factory/
│       │   ├── rawmaterial/       # CRUD de matérias-primas
│       │   ├── product/           # CRUD de produtos e composição
│       │   ├── optimization/      # Algoritmo de sugestão de produção
│       │   ├── config/            # CORS, exception handler
│       │   └── FactoryApplication.java
│       └── test/
│           └── optimization/      # Testes unitários
└── frontend/
    └── src/
        ├── components/            # RawMaterialsPanel, ProductsPanel, OptimizationPanel
        ├── services/              # api.js, i18n.js
        └── utils/                 # currency.js + testes Vitest
```

---

## Internacionalização

A interface suporta **Português** e **Inglês**. Clique no botão `PT` / `EN` no canto superior direito para alternar o idioma.
