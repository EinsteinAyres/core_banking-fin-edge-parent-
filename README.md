# 🏦 Fin-Edge Core: High-Performance Distributed Ledger

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.1-brightgreen?style=for-the-badge&logo=springboot)
![Kafka](https://img.shields.io/badge/Apache%20Kafka-7.5.0-black?style=for-the-badge&logo=apachekafka)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16.12-blue?style=for-the-badge&logo=postgresql)
![Docker](https://img.shields.io/badge/Docker-Enabled-blue?style=for-the-badge&logo=docker)

O **Fin-Edge Core** é um ecossistema de microsserviços bancários de última geração, focado em processamento transacional de alta integridade e análise de risco assíncrona baseada em inteligência artificial. O sistema foi projetado sob os princípios de **Domain-Driven Design (DDD)** e **Event-Driven Architecture (EDA)**.

---

## 🏗️ Arquitetura e Design

A solução é composta por três módulos principais que operam de forma desacoplada para garantir escalabilidade horizontal e resiliência:

* **`ledger-service`**: O núcleo contábil do sistema, responsável pela gestão de contas, saldos e execução de transferências sob isolamento transacional ACID.
* **`risk-ia-service`**: O motor de inteligência que consome eventos do Kafka em tempo real para validar a legitimidade das transações e persistir vereditos de risco.
* **`common-shared`**: Biblioteca canônica que centraliza os contratos (Records) e eventos compartilhados, mitigando o acoplamento forte entre os serviços.

---

## 🛠️ Stack Tecnológica

* **Runtime**: Java 21 (utilizando Records para imutabilidade de dados).
* **Framework**: Spring Boot 3.4.1.
* **Mensageria**: Apache Kafka (configurado com ErrorHandlingDeserializer para resiliência).
* **Banco de Dados**: PostgreSQL 16.12.
* **Persistência**: Spring Data JPA + Hibernate.
* **Segurança**: Spring Security (Basic Auth) para proteção de endpoints críticos.

---

## 🚀 Guia de Execução

### 1. Requisitos de Ambiente
* Java 21 JDK.
* Docker & Docker Compose.
* Maven 3.9+.

### 2. Preparação da Infraestrutura
Suba os containers de banco de dados e mensageria:
```bash
docker compose up -d
```
### 3. Build e Instalação (Maven Multi-module)
Devido à dependência interna do módulo compartilhado, execute o comando na raiz do projeto:

```Bash
mvn clean install -DskipTests
```
### 4. Inicialização dos Serviços
Execute as aplicações na seguinte ordem:

* Ledger Service: com.elite.finance.ledger_service.LedgerServiceApplication (Porta 8081).

* Risk IA Service: com.elite.finance.risk_ia.RiskIaApplication (Porta 8082).

## 🧪 Fluxo de Teste Integrado (E2E)
Utilize os comandos cURL abaixo para testar o fluxo completo de transação:

### Criar Conta de Origem:

```Bash
curl -X POST http://localhost:8081/v1/accounts \
-u admin:admin_secret_123 \
-H "Content-Type: application/json" \
-d '{"holderName": "Einstein Origem", "balance": 1000.00}'
```

### Criar Conta de Destino:

```Bash
curl -X POST http://localhost:8081/v1/accounts \
-u admin:admin_secret_123 \
-H "Content-Type: application/json" \
-d '{"holderName": "Einstein Destino", "balance": 0.00}'
```

### Executar Transferência:

```Bash
curl -X POST http://localhost:8081/v1/transactions/transfer \
-u admin:admin_secret_123 \
-H "Content-Type: application/json" \
-d '{
  "sourceAccountId": "INSIRA_O_UUID_AQUI",
  "destinationAccountId": "INSIRA_O_UUID_AQUI",
  "amount": 250.00
}'
```

## 🧠 Decisões de Engenharia

- Resiliência a Poison Pills: Implementação de camadas de desserialização personalizadas (ErrorHandlingDeserializer) para evitar que mensagens malformadas travem os consumidores Kafka.

- Consistency over Availability: O Ledger prioriza a consistência dos saldos, utilizando transações ACID para garantir a integridade financeira.

- Loose Coupling: O uso do módulo common-shared garante que a evolução do contrato de eventos não exija refatorações redundantes em múltiplos serviços (Princípio DRY).
