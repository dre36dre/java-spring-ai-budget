# 💰 Budgeting API

### API de Controle Financeiro com Java, Spring Boot e Inteligência Artificial

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.4.3-green)
![Spring AI](https://img.shields.io/badge/Spring_AI-1.0.0--M6-brightgreen)
![Ollama](https://img.shields.io/badge/Ollama-Llama_3.2-blue)
![Maven](https://img.shields.io/badge/Maven-Build-red)

---

## 📌 Sobre o projeto

O **Budgeting** é uma API REST desenvolvida com Java, Spring Boot e Spring AI, com o objetivo de explorar o uso de Inteligência Artificial Generativa no gerenciamento de finanças pessoais.

O projeto está sendo desenvolvido durante o **Bootcamp Java + IA da DIO**, como parte da minha jornada de aprendizado e evolução profissional em desenvolvimento backend.

A proposta é permitir que usuários registrem despesas utilizando linguagem natural e, futuramente, recebam análises e sugestões para melhorar sua organização financeira.

Atualmente, a aplicação possui integração funcional com o **Ollama**, utilizando o modelo **Llama 3.2**, executado localmente.

---

## 🚀 Tecnologias utilizadas

| Tecnologia | Versão | Finalidade |
|------------|--------|------------|
| Java | 21 | Linguagem de programação |
| Spring Boot | 3.4.3 | Framework backend |
| Spring AI | 1.0.0-M6 | Integração com IA |
| Ollama | Local | Execução do modelo |
| Llama | 3.2:3b | Modelo de linguagem |
| Maven | - | Gerenciamento de dependências |
| JUnit 5 | - | Testes automatizados |
| STS | - | Ambiente de desenvolvimento |

---

## ✅ Funcionalidades implementadas

- [x] Configuração inicial do Spring Boot
- [x] Integração com Spring AI
- [x] Configuração do Ollama
- [x] Utilização do modelo Llama 3.2
- [x] Criação do ChatModelController
- [x] Implementação de endpoint REST
- [x] Comunicação com modelo de IA local
- [x] Testes de integração com o modelo

---

## 🏗️ Estrutura do projeto

```text
budgeting/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/andersonfreires/portfolio/
│   │   │       ├── BudgetingApplication.java
│   │   │       └── ChatModelController.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
│           └── com/andersonfreires/portfolio/
│               └── OllamaChatModelTest.java
├── pom.xml
└── README.md
```

---

## ⚙️ Como executar o projeto

### 1. Pré-requisitos

- Java JDK 21
- Maven
- Ollama
- Modelo Llama 3.2

### 2. Clonar o repositório

```bash
git clone URL_DO_REPOSITORIO
cd budgeting
```

### 3. Instalar o modelo

```bash
ollama pull llama3.2:3b
```

### 4. Configurar a aplicação

No arquivo `src/main/resources/application.properties`:

```properties
spring.application.name=budgeting
spring.ai.ollama.base-url=http://localhost:11434
spring.ai.ollama.chat.options.model=llama3.2:3b
spring.ai.ollama.chat.options.temperature=0.8
```

### 5. Executar a aplicação

```bash
mvn spring-boot:run
```

A API estará disponível em:

`http://localhost:8080`

---

## 🌐 Endpoint disponível

### GET /api/chat-model

Permite enviar uma mensagem para o modelo de inteligência artificial.

**Exemplo:**

```http
GET http://localhost:8080/api/chat-model?mensagem=Ola
```

**Resposta esperada:**

```text
Olá! Como posso ajudar você hoje?
```

### Exemplo de geração de despesa

```http
GET http://localhost:8080/api/chat-model?mensagem=Gere%20uma%20despesa%20ficticia
```

**Exemplo ilustrativo de resposta:**

```text
Descrição: Compra de supermercado
Valor: R$ 185,90
Local: Supermercado Central
```

---

## 🗺️ Roadmap

- [ ] Criar entidade Despesa
- [ ] Implementar operações CRUD
- [ ] Integrar banco de dados
- [ ] Converter linguagem natural em JSON
- [ ] Categorizar despesas automaticamente
- [ ] Criar relatórios financeiros
- [ ] Gerar sugestões de economia com IA
- [ ] Documentar API com Swagger/OpenAPI

---

## 🧠 Aprendizados

Durante o desenvolvimento, trabalhei com:

- Configuração de dependências Maven
- Integração de modelos de IA com Java
- Injeção de dependências no Spring
- Desenvolvimento de APIs REST
- Configuração de modelos locais
- Investigação e resolução de erros
- Testes com JUnit

---

## 👨‍💻 Desenvolvedor

**Anderson Freires**

Projeto desenvolvido para estudos e construção de portfólio profissional.

**Bootcamp:** Java + IA | DIO

---

⭐ Se este projeto foi útil, considere deixar uma estrela no repositório!