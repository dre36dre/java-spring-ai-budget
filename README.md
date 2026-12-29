💰 Budgeting API | Java + Spring Boot + Spring AI
https://img.shields.io/badge/Java-21-orange https://img.shields.io/badge/Spring_Boot-3.4.3-green https://img.shields.io/badge/Spring_AI-1.0.0--M6-brightgreen https://img.shields.io/badge/Ollama-Llama_3.2-blue https://img.shields.io/badge/Maven-Build-red

📌 Sobre o projeto
O Budgeting é um projeto de API REST desenvolvido com Java, Spring Boot e Spring AI, com o objetivo de explorar a aplicação de Inteligência Artificial Generativa no gerenciamento de finanças pessoais.

O projeto está sendo desenvolvido durante o Bootcamp Java + IA da DIO, como parte da minha jornada de aprendizado e evolução profissional em desenvolvimento backend.

A proposta é permitir que usuários registrem despesas utilizando linguagem natural e, futuramente, recebam análises e sugestões para melhorar sua organização financeira.

Atualmente, a aplicação já possui integração funcional com o Ollama, utilizando o modelo Llama 3.2, executado localmente.

🚀 Tecnologias utilizadas
Tecnologia	Versão	Finalidade
Java	21	Linguagem de programação
Spring Boot	3.4.3	Framework backend
Spring AI	1.0.0-M6	Integração com IA
Ollama	Local	Execução do modelo
Llama	3.2:3b	Modelo de linguagem
Maven	-	Gerenciamento de dependências
JUnit 5	-	Testes automatizados
STS	-	Ambiente de desenvolvimento
✅ Funcionalidades implementadas
 Configuração inicial do projeto Spring Boot.
 Integração com Spring AI.
 Configuração do Ollama.
 Utilização do modelo Llama 3.2.
 Criação do ChatModelController.
 Implementação de endpoint REST.
 Comunicação com modelo de IA local.
 Testes de integração com o modelo.
🏗️ Estrutura principal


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
⚙️ Como executar o projeto
1. Pré-requisitos
É necessário possuir:

JDK 21
Maven
Ollama
Modelo Llama 3.2